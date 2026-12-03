package org.mycore.oai.pmh;

import java.io.Serial;

/**
 * Thrown if the combination of the values of the from, until, set
 * and metadataPrefix arguments results in an empty list.
 * 
 * @author Matthias Eichner
 */
public class NoRecordsMatchException extends OAIException {
    @Serial
    private static final long serialVersionUID = 1L;

    /** Custom error message, overrides the default one if set. */
    private String message;

    /**
     * Creates a new exception with the default message.
     */
    public NoRecordsMatchException() {
        this(null);
    }

    /**
     * Creates a new exception with a custom error message.
     *
     * @param message the error message
     */
    public NoRecordsMatchException(String message) {
        this.message = message;
    }

    /**
     * Sets a custom error message.
     *
     * @param message the error message
     * @return this exception
     */
    public NoRecordsMatchException setMessage(String message) {
        this.message = message;
        return this;
    }

    @Override
    public ErrorCode getCode() {
        return ErrorCode.NO_RECORDS_MATCH;
    }

    @Override
    public String getMessage() {
        if (this.message != null) {
            return this.message;
        }
        return "No records match.";
    }

}

