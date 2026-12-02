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

        /**
         * The request includes illegal arguments, is missing required arguments, includes a repeated argument, or
         * values for arguments have an illegal syntax.
         */
        BAD_ARGUMENT("badArgument"),

        /** The value of the resumptionToken argument is invalid or expired. */
        BAD_RESUMPTION_TOKEN("badResumptionToken"),

        /**
         * Value of the verb argument is not a legal OAI-PMH verb, the verb argument is missing, or the verb argument is
         * repeated.
         */
        BAD_VERB("badVerb"),

        /**
         * The metadata format identified by the value given for the metadataPrefix argument is not supported by the
         * item or by the repository.
         */
        CANNOT_DISSEMINATE_FORMAT("cannotDisseminateFormat"),

        /** The value of the identifier argument is unknown or illegal in this repository. */
        ID_DOES_NOT_EXIST("idDoesNotExist"),

        /**
         * The combination of the values of the from, until, set and metadataPrefix arguments results in an empty list.
         */
        NO_RECORDS_MATCH("noRecordsMatch"),

        /** There are no metadata formats available for the specified item. */
        NO_METADATA_FORMATS("noMetadataFormats"),

        /** The repository does not support sets. */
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

    /**
     * Creates a new exception.
     */
    public OAIException() {
        super();
    }

    /**
     * Creates a new exception with the given message.
     *
     * @param message the detail message
     */
    public OAIException(String message) {
        super(message);
    }

    /**
     * Creates a new exception with the given cause.
     *
     * @param cause the cause
     */
    public OAIException(Throwable cause) {
        super(cause);
    }

    /**
     * Creates a new exception with the given message and cause.
     *
     * @param message the detail message
     * @param cause the cause
     */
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
