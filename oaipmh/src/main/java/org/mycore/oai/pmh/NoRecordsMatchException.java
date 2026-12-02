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

    private String message;

    public NoRecordsMatchException() {
        this(null);
    }

    public NoRecordsMatchException(String message) {
        this.message = message;
    }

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

