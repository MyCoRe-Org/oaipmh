package org.mycore.oai.pmh;

import java.io.Serial;

/**
 * Thrown if the value of the resumptionToken argument is invalid or expired.
 * 
 * @author Matthias Eichner
 *
 */
public class BadResumptionTokenException extends OAIException {
    @Serial
    private static final long serialVersionUID = 1L;

    /** The invalid or expired resumption token. */
    private String resumptionToken;

    /** Custom error message, overrides the generated one if set. */
    private String message;

    /**
     * Creates a new exception without a resumption token value.
     */
    public BadResumptionTokenException() {
        this("");
    }

    /**
     * Creates a new exception for the given resumption token.
     *
     * @param resumptionToken the invalid or expired resumption token
     */
    public BadResumptionTokenException(String resumptionToken) {
        this.resumptionToken = resumptionToken;
    }

    /**
     * Returns the invalid or expired resumption token.
     *
     * @return the resumption token
     */
    public String getResumptionToken() {
        return resumptionToken;
    }

    /**
     * Sets a custom error message.
     *
     * @param message the error message
     * @return this exception
     */
    public BadResumptionTokenException setMessage(String message) {
        this.message = message;
        return this;
    }

    @Override
    public String getMessage() {
        if (this.message != null) {
            return this.message;
        }
        return "The value of the resumptionToken argument is invalid or expired " + this.resumptionToken;
    }

    @Override
    public ErrorCode getCode() {
        return ErrorCode.BAD_RESUMPTION_TOKEN;
    }

}
