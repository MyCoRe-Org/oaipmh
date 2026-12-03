package org.mycore.oai.pmh;

import org.jdom2.Namespace;
import org.mycore.oai.pmh.dc.DCMetadataFormat;

/**
 * MetadataFormat represents a metadata format with its prefix, namespace and schema.
 * OAI-PMH supports the dissemination of records in multiple metadata formats
 * from a repository.
 * 
 * @see DCMetadataFormat
 * @author Matthias Eichner
 */
public class MetadataFormat {

    /** Namespace of the metadata format; its prefix is the metadataPrefix. */
    protected Namespace namespace;

    /** URL of the XML schema of the metadata format. */
    protected String schema;

    /**
     * Creates a new metadata format.
     * 
     * @param prefix
     *            prefix of the metadata format
     * @param namespaceURI
     *            uri as string
     * @param schema
     *            schema url
     */
    public MetadataFormat(String prefix, String namespaceURI, String schema) {
        this(Namespace.getNamespace(prefix, namespaceURI), schema);
    }

    /**
     * Creates a new metadata format.
     * 
     * @param namespace jdom namespace
     * @param schema the schema
     */
    public MetadataFormat(Namespace namespace, String schema) {
        this.schema = schema;
        this.namespace = namespace;
    }

    /**
     * Returns the unique metadata prefix, a string to specify the metadata format in OAI-PMH requests
     * issued to the repository.
     * The prefix consists of any valid URI unreserved characters.
     * metadataPrefix arguments are used in ListRecords, ListIdentifiers, and GetRecord requests to retrieve records,
     * or the headers of records that include metadata in the format specified by the metadataPrefix
     * 
     * @return prefix of the namespace
     */
    public String getPrefix() {
        return this.namespace.getPrefix();
    }

    /**
     * Returns the schema uri.
     * 
     * @return schema as string
     */
    public String getSchema() {
        return this.schema;
    }

    /**
     * Returns the namespace uri.
     * 
     * @return namespace uri as string
     */
    public String getNamespace() {
        return this.namespace.getURI();
    }

    @Override
    public int hashCode() {
        return namespace.hashCode();
    }

    @Override
    public boolean equals(Object obj) {
        return super.equals(obj)
            || obj instanceof MetadataFormat other && other.namespace.equals(this.namespace);
    }

    /* (non-Javadoc)
     * @see java.lang.Object#toString()
     */
    @Override
    public String toString() {
        return namespace.getPrefix() + " (" + this.namespace.getURI() + ")";
    }
}

