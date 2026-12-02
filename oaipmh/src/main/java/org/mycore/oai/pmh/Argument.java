package org.mycore.oai.pmh;

/**
 * OAI-PMH URL parameter.
 * 
 * @author Matthias Eichner
 */
public enum Argument {

    /** The OAI-PMH request type. */
    VERB("verb"),

    /** The unique identifier of an item in the repository. */
    IDENTIFIER("identifier"),

    /** The prefix of the metadata format to disseminate. */
    METADATA_PREFIX("metadataPrefix"),

    /** Lower bound of datestamp-based selective harvesting. */
    FROM("from"),

    /** Upper bound of datestamp-based selective harvesting. */
    UNTIL("until"),

    /** Set membership for selective harvesting. */
    SET("set"),

    /** Flow control token returned by a previous incomplete list request. */
    RESUMPTION_TOKEN("resumptionToken");

    private final String value;

    Argument(String value) {
        this.value = value;
    }

    /**
     * Returns the parameter name as written in OAI-PMH requests and responses.
     *
     * @return the value, e.g. <code>metadataPrefix</code>
     */
    public String value() {
        return value;
    }

    /**
     * Returns the constant for a parameter name as written in OAI-PMH requests and responses.
     *
     * @param value the value, e.g. <code>metadataPrefix</code>
     * @return the matching constant
     * @throws IllegalArgumentException if no constant matches the value
     */
    public static Argument fromValue(String value) {
        for (Argument constant : values()) {
            if (constant.value.equals(value)) {
                return constant;
            }
        }
        throw new IllegalArgumentException("Unknown parameter name: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
