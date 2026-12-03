package org.mycore.oai.pmh;

import java.io.Serial;

/**
 * Thrown if the {@link MetadataFormat} identified by the value given for the metadataPrefix argument
 * is not supported by the item or by the repository.
 * 
 * @author Matthias Eichner
 */
public class CannotDisseminateFormatException extends OAIException {
    @Serial
    private static final long serialVersionUID = 1L;

    /** The unsupported metadata prefix. */
    private String metadataPrefix;

    /** Identifier of the item, <code>null</code> if the format is not supported by the repository at all. */
    private String id;

    /** Custom error message, overrides the generated one if set. */
    private String message;

    /**
     * Sets the identifier of the item that does not support the metadata format.
     *
     * @param id the item identifier
     * @return this exception
     */
    public CannotDisseminateFormatException setId(String id) {
        this.id = id;
        return this;
    }

    /**
     * Sets the unsupported metadata prefix.
     *
     * @param metadataPrefix the metadata prefix
     * @return this exception
     */
    public CannotDisseminateFormatException setMetadataPrefix(String metadataPrefix) {
        this.metadataPrefix = metadataPrefix;
        return this;
    }

    /**
     * Sets a custom error message.
     *
     * @param message the error message
     * @return this exception
     */
    public CannotDisseminateFormatException setMessage(String message) {
        this.message = message;
        return this;
    }

    /**
     * Returns the unsupported metadata prefix.
     *
     * @return the metadata prefix
     */
    public String getMetadataPrefix() {
        return metadataPrefix;
    }

    /**
     * Returns the identifier of the item that does not support the metadata format.
     *
     * @return the item identifier or <code>null</code>
     */
    public String getId() {
        return id;
    }

    @Override
    public ErrorCode getCode() {
        return ErrorCode.CANNOT_DISSEMINATE_FORMAT;
    }

    @Override
    public String getMessage() {
        if (this.message != null) {
            return this.message;
        }
        if (id != null && id.length() > 0 && metadataPrefix != null) {
            return "The item " + this.id + " does not support the metadata format " + metadataPrefix;
        } else if (metadataPrefix != null) {
            return "The metadata prefix argument is not supported by the repository: " + metadataPrefix;
        }
        return "";
    }

}
