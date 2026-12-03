package org.mycore.oai.pmh.dataprovider;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.mycore.oai.pmh.BadArgumentException;
import org.mycore.oai.pmh.BadVerbException;
import org.mycore.oai.pmh.DateUtils;
import org.mycore.oai.pmh.OAIException;
import org.mycore.oai.pmh.Verb;

/**
 * Base implementation of an {@link OAIProvider}. 
 *
 * @param <V> the type of verb handler used by this provider
 * @author Matthias Eichner
 */
public abstract class OAIBaseProvider<V extends OAIVerbHandler<?>> implements OAIProvider {

    private static final Logger LOGGER = LogManager.getLogger();

    /**
     * The adapter which provides access to the repository content.
     */
    protected OAIAdapter oaiAdapter;

    /**
     * Creates a new provider using the given adapter.
     *
     * @param oaiAdapter the adapter which provides access to the repository content
     */
    public OAIBaseProvider(OAIAdapter oaiAdapter) {
        this();
        setAdapter(oaiAdapter);
    }

    /**
     * Creates a new provider without an adapter. The adapter has to be set with {@link #setAdapter(OAIAdapter)}
     * before handling requests.
     */
    public OAIBaseProvider() {
    }

    @Override
    public OAIResponse handleRequest(OAIRequest request) {
        long startTime = System.currentTimeMillis();
        try {
            // set global granularity
            DateUtils.setGranularity(this.getAdapter().getIdentify().getGranularity());
            // get verb handler
            V verbHandler;
            try {
                Verb verb = Verb.fromValue(request.getVerb());
                verbHandler = getVerbHandler(verb);
            } catch (BadVerbException exc) {
                return getErrorResponse(exc, request);
            } catch (Exception exc) {
                return getErrorResponse(new BadVerbException(request.getVerb()), request);
            }
            // check arguments
            try {
                request.checkBadArgument(verbHandler.getArgumentMap(), this.getAdapter());
            } catch (BadArgumentException exc) {
                return getErrorResponse(exc, request);
            }
            // handle request
            try {
                return handle(request, verbHandler);
            } catch (OAIException oaiExc) {
                return getErrorResponse(oaiExc, request);
            }
        } finally {
            long duration = System.currentTimeMillis() - startTime;
            LOGGER.info("OAI-PMH request {} took {}ms to process.", request, duration);
        }
    }

    @Override
    public OAIAdapter getAdapter() {
        return this.oaiAdapter;
    }

    @Override
    public void setAdapter(OAIAdapter adapter) {
        this.oaiAdapter = adapter;
    }

    /**
     * Returns the verb handler responsible for the given verb.
     *
     * @param verb the requested verb
     * @return the verb handler
     * @throws BadVerbException if the verb is not supported
     */
    protected abstract V getVerbHandler(Verb verb) throws BadVerbException;

    /**
     * Handles the request with the given verb handler.
     *
     * @param request the request to handle
     * @param verbHandler the verb handler responsible for the request
     * @return the response
     * @throws OAIException if an OAI-PMH error occurs while handling the request
     */
    protected abstract OAIResponse handle(OAIRequest request, V verbHandler) throws OAIException;

    /**
     * Creates an error response for the given exception.
     *
     * @param oaiExc the OAI-PMH error
     * @param request the request which caused the error
     * @return the error response
     */
    protected abstract OAIResponse getErrorResponse(OAIException oaiExc, OAIRequest request);

}
