package org.mycore.oai.pmh.dataprovider;

import java.io.Serial;

/**
 * Is thrown if the implementation of the oai provider/adapter is invalid.
 * 
 * @author Matthias Eichner
 */
public class OAIImplementationException extends RuntimeException {

    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Creates a new exception with the given message.
     *
     * @param message the detail message
     */
    public OAIImplementationException(String message) {
        super(message);
    }

    /**
     * Creates a new exception with the given cause.
     *
     * @param cause the cause
     */
    public OAIImplementationException(Throwable cause) {
        super(cause);
    }

    /**
     * Creates a new exception with the given message and cause.
     *
     * @param message the detail message
     * @param cause the cause
     */
    public OAIImplementationException(String message, Throwable cause) {
        super(message, cause);
    }

}
