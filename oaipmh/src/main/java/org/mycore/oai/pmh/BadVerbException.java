package org.mycore.oai.pmh;

import java.io.Serial;

/**
 * Value of the verb argument is not a legal OAI-PMH verb, the verb argument is missing,
 * or the verb argument is repeated.
 * 
 * @author Matthias Eichner
 */
public class BadVerbException extends OAIException {
    @Serial
    private static final long serialVersionUID = 1L;

    /** The illegal value of the verb argument. */
    private String badVerb;

    @Override
    public ErrorCode getCode() {
        return ErrorCode.BAD_VERB;
    }

    /**
     * Creates a new exception for the given verb.
     *
     * @param badVerb the illegal value of the verb argument
     */
    public BadVerbException(String badVerb) {
        this.badVerb = badVerb;
    }

    @Override
    public String getMessage() {
        return "Bad verb: " + this.badVerb;
    }
}

