package org.mycore.oai.pmh;

/**
 * Enumeration of all possible OAI-PMH verbs.
 * 
 * @author Matthias Eichner
 */
public enum Verb {

    GET_RECORD("GetRecord"),
    IDENTIFY("Identify"),
    LIST_IDENTIFIERS("ListIdentifiers"),
    LIST_METADATA_FORMATS("ListMetadataFormats"),
    LIST_RECORDS("ListRecords"),
    LIST_SETS("ListSets");

    private final String value;

    Verb(String value) {
        this.value = value;
    }

    /**
     * Returns the verb as written in OAI-PMH requests and responses.
     *
     * @return the value, e.g. <code>GetRecord</code>
     */
    public String value() {
        return value;
    }

    /**
     * Returns the constant for a verb as written in OAI-PMH requests and responses.
     *
     * @param value the value, e.g. <code>GetRecord</code>
     * @return the matching constant
     * @throws IllegalArgumentException if no constant matches the value
     */
    public static Verb fromValue(String value) {
        for (Verb constant : values()) {
            if (constant.value.equals(value)) {
                return constant;
            }
        }
        throw new IllegalArgumentException("Unknown verb: " + value);
    }

    @Override
    public String toString() {
        return value;
    }
}
