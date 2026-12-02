package org.mycore.oai.pmh;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

/**
 * Contains the unique identifier of the item and properties necessary for selective harvesting.
 * 
 * @author Matthias Eichner
 */
public class Header {

    /**
     * Status of a record.
     */
    public enum Status {

        /** The record has been deleted. */
        DELETED("deleted");

        private final String value;

        Status(String value) {
            this.value = value;
        }

        /**
         * Returns the header status as written in OAI-PMH requests and responses.
         *
         * @return the value, e.g. <code>deleted</code>
         */
        public String value() {
            return value;
        }

        /**
         * Returns the constant for a header status as written in OAI-PMH requests and responses.
         *
         * @param value the value, e.g. <code>deleted</code>
         * @return the matching constant
         * @throws IllegalArgumentException if no constant matches the value
         */
        public static Status fromValue(String value) {
            for (Status constant : values()) {
                if (constant.value.equals(value)) {
                    return constant;
                }
            }
            throw new IllegalArgumentException("Unknown header status: " + value);
        }

        @Override
        public String toString() {
            return value;
        }
    }

    private String id;

    private Instant datestamp;

    private List<Set> setList;

    private Status status;

    /**
     * Creates a new header.
     * 
     * @param id
     *            the unique identifier of an item in a repository. See <a
     *            href="http://www.openarchives.org/OAI/openarchivesprotocol.html#UniqueIdentifier">here</a> for more information.
     * @param datestamp
     *            the date of creation, modification or deletion
     */
    public Header(String id, Instant datestamp) {
        this(id, datestamp, null);
    }

    /**
     * Creates a new header.
     * 
     * @param id
     *            the unique identifier of an item in a repository. See <a
     *            href="http://www.openarchives.org/OAI/openarchivesprotocol.html#UniqueIdentifier">here</a> for more information.
     * @param datestamp
     *            the date of creation, modification or deletion
     * @param status
     *            status attribute with a value of deleted indicates the withdrawal of availability
     *            of the specified metadata format for the item
     */
    public Header(String id, Instant datestamp, Status status) {
        this.id = id;
        this.datestamp = datestamp;
        this.status = status;
        this.setList = new ArrayList<>();
    }

    /**
     * Returns the unique identifier. See <a href="http://www.openarchives.org/OAI/openarchivesprotocol.html#UniqueIdentifier">here</a> for more information.
     * 
     * @return id as string
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the date of creation, modification or deletion of the record for the purpose of selective harvesting.
     * 
     * @return date
     */
    public Instant getDatestamp() {
        return datestamp;
    }

    /**
     * Returns the set membership of the item.
     * 
     * @return a list of sets
     */
    public List<Set> getSetList() {
        return setList;
    }

    /**
     * Sets the deleted status.
     * 
     * @param deleted if the header/record is deleted
     */
    public void setDeleted(boolean deleted) {
        this.status = deleted ? Status.DELETED : null;
    }

    /**
     * Is the item is deleted.
     * 
     * @return true if deleted, otherwise false
     */
    public boolean isDeleted() {
        return this.status != null && this.status.equals(Status.DELETED);
    }

    @Override
    public boolean equals(Object obj) {
        return obj instanceof Header other && Objects.equals(this.id, other.id)
            && Objects.equals(this.datestamp, other.datestamp) && Objects.equals(this.status, other.status);
    }

    @Override
    public int hashCode() {
        int statusCode = this.status != null ? this.status.hashCode() : 0;
        return this.id.hashCode() + this.datestamp.hashCode() + statusCode;
    }

    @Override
    public String toString() {
        String deleted = isDeleted() ? " (deleted)" : "";
        return this.id + deleted;
    }

}

