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

    private String id;

    private String message;

    public NoMetadataFormatsException() {
        this("");
    }

    public NoMetadataFormatsException(String id) {
        this.id = id;
    }

    public NoMetadataFormatsException setMessage(String message) {
        this.message = message;
        return this;
    }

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
