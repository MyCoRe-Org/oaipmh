package org.mycore.oai.pmh.harvester;

import java.io.IOException;
import java.io.InputStream;
import java.io.UnsupportedEncodingException;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.URLEncoder;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.zip.GZIPInputStream;
import java.util.zip.InflaterInputStream;
import java.util.zip.ZipInputStream;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mycore.oai.pmh.Argument;
import org.mycore.oai.pmh.Verb;

/**
 * Provides methods to read from OAI-PMH data providers via HTTP. This class should only be used by a {@link Harvester}.
 * 
 * @author Matthias Eichner
 */
public class DataProviderConnection {

    private static final Logger LOGGER = LogManager.getLogger();

    /**
     * HTTP content codings supported for responses of a data provider.
     */
    public enum Encoding {

        /** Content compressed in ZIP format. */
        COMPRESS("compress"),
        /** Content compressed in GZIP format. */
        GZIP("gzip"),
        /** Uncompressed content. */
        IDENTITY("identity"),
        /** Content compressed in DEFLATE format. */
        DEFLATE("deflate");

        private final String value;

        Encoding(String value) {
            this.value = value;
        }

        /**
         * Returns the content coding as written in HTTP headers.
         *
         * @return the value, e.g. <code>gzip</code>
         */
        public String value() {
            return value;
        }

        /**
         * Returns the constant for a content coding as written in HTTP headers.
         *
         * @param value the value, e.g. <code>gzip</code>
         * @return the matching constant
         * @throws IllegalArgumentException if no constant matches the value
         */
        public static Encoding fromValue(String value) {
            for (Encoding constant : values()) {
                if (constant.value.equals(value)) {
                    return constant;
                }
            }
            throw new IllegalArgumentException("Unknown content coding: " + value);
        }

        @Override
        public String toString() {
            return value;
        }
    }

    /** The base URL of the OAI-PMH data provider. */
    protected String baseURL;

    /**
     * Creates a new connection to the data provider at the given base URL.
     *
     * @param baseURL the base URL of the OAI-PMH data provider
     */
    public DataProviderConnection(String baseURL) {
        this.baseURL = baseURL;
    }

    /**
     * Sends an <code>Identify</code> request.
     *
     * @return the response of the data provider
     * @throws HarvestException if the request fails
     */
    public InputStream identify() {
        String requestURL = baseURL;
        requestURL = addParameter(requestURL, Argument.VERB, Verb.IDENTIFY.value());
        return doRequest(requestURL);
    }

    /**
     * Sends a <code>ListSets</code> request.
     *
     * @param resumptionToken the resumption token of a previous request, or <code>null</code> for the first request
     * @return the response of the data provider
     * @throws HarvestException if the request fails
     */
    public InputStream listSets(String resumptionToken) {
        String requestURL = baseURL;
        requestURL = addParameter(requestURL, Argument.VERB, Verb.LIST_SETS.value());
        requestURL = addParameter(requestURL, Argument.RESUMPTION_TOKEN, resumptionToken);
        return doRequest(requestURL);
    }

    /**
     * Sends a <code>ListMetadataFormats</code> request.
     *
     * @param identifier the identifier of an item, or <code>null</code> to list all formats of the repository
     * @return the response of the data provider
     * @throws HarvestException if the request fails
     */
    public InputStream listMetadataFormats(String identifier) {
        String requestURL = baseURL;
        requestURL = addParameter(requestURL, Argument.VERB, Verb.LIST_METADATA_FORMATS.value());
        requestURL = addParameter(requestURL, Argument.IDENTIFIER, identifier);
        return doRequest(requestURL);
    }

    /**
     * Sends a <code>ListIdentifiers</code> request.
     *
     * @param metadataPrefix the metadata prefix, required
     * @param from optional lower bound for datestamp-based selective harvesting, may be <code>null</code>
     * @param until optional upper bound for datestamp-based selective harvesting, may be <code>null</code>
     * @param setSpec optional set for set-based selective harvesting, may be <code>null</code>
     * @return the response of the data provider
     * @throws IllegalArgumentException if <code>metadataPrefix</code> is <code>null</code>
     * @throws HarvestException if the request fails
     */
    public InputStream listIdentifiers(String metadataPrefix, String from, String until, String setSpec) {
        if (metadataPrefix == null) {
            throw new IllegalArgumentException("metadataPrefix is null");
        }
        String requestURL = baseURL;
        requestURL = addParameter(requestURL, Argument.VERB, Verb.LIST_IDENTIFIERS.value());
        requestURL = addParameter(requestURL, Argument.METADATA_PREFIX, metadataPrefix);
        requestURL = addParameter(requestURL, Argument.FROM, from);
        requestURL = addParameter(requestURL, Argument.UNTIL, until);
        requestURL = addParameter(requestURL, Argument.SET, setSpec);
        return doRequest(requestURL);
    }

    /**
     * Sends a <code>ListIdentifiers</code> request to continue an incomplete list.
     *
     * @param resumptionToken the resumption token of a previous request
     * @return the response of the data provider
     * @throws IllegalArgumentException if <code>resumptionToken</code> is <code>null</code>
     * @throws HarvestException if the request fails
     */
    public InputStream listIdentifiers(String resumptionToken) {
        if (resumptionToken == null) {
            throw new IllegalArgumentException("resumptionToken is null");
        }
        String requestURL = baseURL;
        requestURL = addParameter(requestURL, Argument.VERB, Verb.LIST_IDENTIFIERS.value());
        requestURL = addParameter(requestURL, Argument.RESUMPTION_TOKEN, resumptionToken);
        return doRequest(requestURL);
    }

    /**
     * Sends a <code>ListRecords</code> request.
     *
     * @param metadataPrefix the metadata prefix, required
     * @param from optional lower bound for datestamp-based selective harvesting, may be <code>null</code>
     * @param until optional upper bound for datestamp-based selective harvesting, may be <code>null</code>
     * @param setSpec optional set for set-based selective harvesting, may be <code>null</code>
     * @return the response of the data provider
     * @throws IllegalArgumentException if <code>metadataPrefix</code> is <code>null</code>
     * @throws HarvestException if the request fails
     */
    public InputStream listRecords(String metadataPrefix, String from, String until, String setSpec) {
        if (metadataPrefix == null) {
            throw new IllegalArgumentException("metadataPrefix is null");
        }
        String requestURL = baseURL;
        requestURL = addParameter(requestURL, Argument.VERB, Verb.LIST_RECORDS.value());
        requestURL = addParameter(requestURL, Argument.METADATA_PREFIX, metadataPrefix);
        requestURL = addParameter(requestURL, Argument.FROM, from);
        requestURL = addParameter(requestURL, Argument.UNTIL, until);
        requestURL = addParameter(requestURL, Argument.SET, setSpec);
        return doRequest(requestURL);
    }

    /**
     * Sends a <code>ListRecords</code> request to continue an incomplete list.
     *
     * @param resumptionToken the resumption token of a previous request
     * @return the response of the data provider
     * @throws IllegalArgumentException if <code>resumptionToken</code> is <code>null</code>
     * @throws HarvestException if the request fails
     */
    public InputStream listRecords(String resumptionToken) {
        if (resumptionToken == null) {
            throw new IllegalArgumentException("resumptionToken is null");
        }
        String requestURL = baseURL;
        requestURL = addParameter(requestURL, Argument.VERB, Verb.LIST_RECORDS.value());
        requestURL = addParameter(requestURL, Argument.RESUMPTION_TOKEN, resumptionToken);
        return doRequest(requestURL);
    }

    /**
     * Sends a <code>GetRecord</code> request.
     *
     * @param identifier the identifier of the item
     * @param metadataPrefix the metadata prefix
     * @return the response of the data provider
     * @throws IllegalArgumentException if <code>identifier</code> or <code>metadataPrefix</code> is <code>null</code>
     * @throws HarvestException if the request fails
     */
    public InputStream getRecord(String identifier, String metadataPrefix) {
        if (identifier == null || metadataPrefix == null) {
            throw new IllegalArgumentException("identifier or metadataPrefix is null");
        }
        String requestURL = baseURL;
        requestURL = addParameter(requestURL, Argument.VERB, Verb.GET_RECORD.value());
        requestURL = addParameter(requestURL, Argument.IDENTIFIER, identifier);
        requestURL = addParameter(requestURL, Argument.METADATA_PREFIX, metadataPrefix);
        return doRequest(requestURL);
    }

    /**
     * Sends a HTTP GET request and returns the decoded response body.
     *
     * @param requestString the complete request URL
     * @return the response body, decompressed according to its content coding
     * @throws HarvestException if the request fails or the HTTP status is not <code>200</code>
     */
    protected InputStream doRequest(String requestString) throws HarvestException {
        URL requestURL = buildRequestURL(requestString);
        // open connection
        HttpURLConnection con;
        try {
            con = (HttpURLConnection) requestURL.openConnection();
            setRequestProperties(con);
            // get response code
            int responseCode = con.getResponseCode();
            if (responseCode != HttpURLConnection.HTTP_OK) {
                throw new HarvestException("HTTP connection error " + con.getResponseCode() + " "
                    + con.getResponseMessage() + " for " + requestURL.toString());
            }
            // get content
            return getContent(con);
        } catch (IOException ioExc) {
            throw new HarvestException("Unable to handle connection " + requestURL.toString(), ioExc);
        }
    }

    private URL buildRequestURL(String requestString) {
        try {
            LOGGER.info("Request {}", requestString);
            return URI.create(requestString).toURL();
        } catch (Exception exc) {
            throw new HarvestException("Unable to request " + requestString, exc);
        }
    }

    private InputStream getContent(HttpURLConnection con) {
        String contentEncoding = con.getHeaderField("Content-Encoding");
        try {
            InputStream in = con.getInputStream();
            if (Encoding.COMPRESS.value().equals(contentEncoding)) {
                ZipInputStream zis = new ZipInputStream(in);
                zis.getNextEntry();
                return zis;
            } else if (Encoding.GZIP.value().equals(contentEncoding)) {
                return new GZIPInputStream(in);
            } else if (Encoding.DEFLATE.value().equals(contentEncoding)) {
                return new InflaterInputStream(in);
            } else {
                return in;
            }
        } catch (IOException ioExc) {
            throw new HarvestException("Unable to decode content for " + con.getURL().toString(), ioExc);
        }
    }

    private void setRequestProperties(HttpURLConnection con) {
        // set request properties
        con.setRequestProperty("User-Agent", "OAIHarvester/2.0");
        String encodings = Arrays.stream(Encoding.values()).map(Encoding::value).collect(Collectors.joining(", "));
        con.setRequestProperty("Accept-Encoding", encodings);
    }

    /**
     * Appends a URL encoded query parameter to the given URL. A fragment of the URL is preserved.
     *
     * @param url the URL to extend
     * @param arg the OAI-PMH argument used as parameter name
     * @param value the parameter value; if <code>null</code> or empty, the URL is returned unchanged
     * @return the URL with the parameter appended
     */
    protected String addParameter(String url, Argument arg, String value) {
        if (value == null || value.length() <= 0) {
            return url;
        }
        int qpos = url.indexOf('?');
        int hpos = url.indexOf('#');
        char sep = qpos == -1 ? '?' : '&';
        String seg = sep + encodeUrl(arg.value()) + '=' + encodeUrl(value);
        return hpos == -1 ? url + seg : url.substring(0, hpos) + seg + url.substring(hpos);
    }

    /**
     * The same behaviour as Web.escapeUrl, only without the "funky encoding" of the characters ? and ;
     * (uses JDK URLEncoder directly).
     * 
     * @param url
     *            The string to encode.
     * @return <code>toencode</code> fully escaped using URL rules.
     */
    public static String encodeUrl(String url) {
        try {
            return URLEncoder.encode(url, "UTF-8");
        } catch (UnsupportedEncodingException uee) {
            throw new IllegalArgumentException(uee);
        }
    }
}
