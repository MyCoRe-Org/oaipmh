package org.mycore.oai.pmh;

import java.io.Serial;

/**
 * Thrown if the value of the identifier argument is unknown or illegal in this
 * repository.
 * 
 * @author Matthias Eichner
 */
public class IdDoesNotExistException extends OAIException {
    @Serial
    private static final long serialVersionUID = 1L;

    /** The unknown or illegal identifier. */
    private String id;

    /** Custom error message, overrides the generated one if set. */
    private String message;

    /**
     * Creates a new exception without an identifier.
     */
    public IdDoesNotExistException() {
        this("");
    }

    /**
     * Creates a new exception for the given identifier.
     *
     * @param id the unknown or illegal identifier
     */
    public IdDoesNotExistException(String id) {
        this.id = id;
    }

    @Override
    public ErrorCode getCode() {
        return ErrorCode.ID_DOES_NOT_EXIST;
    }

    /**
     * Sets a custom error message.
     *
     * @param message the error message
     * @return this exception
     */
    public IdDoesNotExistException setMessage(String message) {
        this.message = message;
        return this;
    }

    @Override
    public String getMessage() {
        if (this.message != null) {
            return this.message;
        }
        return "Unknown or illegal id: " + this.id;
    }

}
