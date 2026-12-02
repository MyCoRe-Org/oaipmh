package org.mycore.oai.pmh;

import java.io.Serial;

/**
 * Instances of this class represent a oai specific exception.
 * 
 * @author Matthias Eichner
 */
public abstract class OAIException extends Exception {
    @Serial
    private static final long serialVersionUID = 1L;

    /**
     * Enum of all possible oai error codes.
     */
    public enum ErrorCode {

        BAD_ARGUMENT("badArgument"),
        BAD_RESUMPTION_TOKEN("badResumptionToken"),
        BAD_VERB("badVerb"),
        CANNOT_DISSEMINATE_FORMAT("cannotDisseminateFormat"),
        ID_DOES_NOT_EXIST("idDoesNotExist"),
        NO_RECORDS_MATCH("noRecordsMatch"),
        NO_METADATA_FORMATS("noMetadataFormats"),
        NO_SET_HIERARCHY("noSetHierarchy");

        private final String value;

        ErrorCode(String value) {
            this.value = value;
        }

        /**
         * Returns the error code as written in OAI-PMH requests and responses.
         *
         * @return the value, e.g. <code>badArgument</code>
         */
        public String value() {
            return value;
        }

        /**
         * Returns the constant for a error code as written in OAI-PMH requests and responses.
         *
         * @param value the value, e.g. <code>badArgument</code>
         * @return the matching constant
         * @throws IllegalArgumentException if no constant matches the value
         */
        public static ErrorCode fromValue(String value) {
            for (ErrorCode constant : values()) {
                if (constant.value.equals(value)) {
                    return constant;
                }
            }
            throw new IllegalArgumentException("Unknown error code: " + value);
        }

        @Override
        public String toString() {
            return value;
        }
    }

    public OAIException() {
        super();
    }

    public OAIException(String message) {
        super(message);
    }

    public OAIException(Throwable cause) {
        super(cause);
    }

    public OAIException(String message, Throwable cause) {
        super(message, cause);
    }

    /**
     * Returns the error code of the exception.
     * 
     * @return code of exception
     */
    public abstract ErrorCode getCode();

}
