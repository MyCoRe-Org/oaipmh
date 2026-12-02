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

    private String id;

    private String message;

    public IdDoesNotExistException() {
        this("");
    }

    public IdDoesNotExistException(String id) {
        this.id = id;
    }

    @Override
    public ErrorCode getCode() {
        return ErrorCode.ID_DOES_NOT_EXIST;
    }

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
