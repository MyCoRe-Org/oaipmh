package org.mycore.oai.pmh;

import java.io.Serial;

/**
 * Thrown if there are no metadata formats available for the specified item.
 * 
 * @author Matthias Eichner
 */
public class NoMetadataFormatsException extends OAIException {
    @Serial
    private static final long serialVersionUID = 1L;

    /** Identifier of the item without metadata formats. */
    private String id;

    /** Custom error message, overrides the generated one if set. */
    private String message;

    /**
     * Creates a new exception without an identifier.
     */
    public NoMetadataFormatsException() {
        this("");
    }

    /**
     * Creates a new exception for the given item.
     *
     * @param id identifier of the item
     */
    public NoMetadataFormatsException(String id) {
        this.id = id;
    }

    /**
     * Sets a custom error message.
     *
     * @param message the error message
     * @return this exception
     */
    public NoMetadataFormatsException setMessage(String message) {
        this.message = message;
        return this;
    }

    /**
     * Returns the identifier of the item without metadata formats.
     *
     * @return the item identifier
     */
    public String getId() {
        return id;
    }

    @Override
    public ErrorCode getCode() {
        return ErrorCode.NO_METADATA_FORMATS;
    }

    @Override
    public String getMessage() {
        if (this.message != null) {
            return this.message;
        }
        return "No metadata format available for id: " + this.id;
    }

}
