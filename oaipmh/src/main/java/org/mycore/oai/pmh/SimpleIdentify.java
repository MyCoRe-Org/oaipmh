package org.mycore.oai.pmh;

import java.time.Instant;
import java.util.ArrayList;
import java.util.List;

/**
 * Simple getter/setter implementation of the {@link Identify} interface.
 * 
 * @author Matthias Eichner
 */
public class SimpleIdentify implements Identify {

    /** The base URL of the repository. */
    protected String baseURL;

    /** Email addresses of the repository administrators. */
    protected List<String> adminEmailList = new ArrayList<>();

    /** Descriptions of the repository. */
    protected List<Description> descriptionList = new ArrayList<>();

    /** The support of deleted records. */
    protected DeletedRecordPolicy deletedRecordPolicy;

    /** The lower limit of all datestamps in the repository. */
    protected Instant earliestDatestamp;

    /** The finest harvesting granularity supported by the repository. */
    protected Granularity granularity;

    /** The human readable name of the repository. */
    protected String repositoryName;

    /** A compression encoding supported by the repository. */
    protected String compression;

    /** The OAI-PMH protocol version, defaults to <code>2.0</code>. */
    protected String protocolVersion = "2.0";

    @Override
    public List<String> getAdminEmailList() {
        return this.adminEmailList;
    }

    @Override
    public String getBaseURL() {
        return this.baseURL;
    }

    @Override
    public DeletedRecordPolicy getDeletedRecordPolicy() {
        return this.deletedRecordPolicy;
    }

    @Override
    public Instant getEarliestDatestamp() {
        return this.earliestDatestamp;
    }

    @Override
    public Granularity getGranularity() {
        return this.granularity;
    }

    @Override
    public String getProtocolVersion() {
        return this.protocolVersion;
    }

    @Override
    public String getRepositoryName() {
        return this.repositoryName;
    }

    @Override
    public List<Description> getDescriptionList() {
        return this.descriptionList;
    }

    @Override
    public String getCompression() {
        return this.compression;
    }

    /**
     * Sets the email addresses of the repository administrators.
     *
     * @param adminEmailList list of emails
     */
    public void setAdminEmailList(List<String> adminEmailList) {
        this.adminEmailList = adminEmailList;
    }

    /**
     * Sets the base URL of the repository.
     *
     * @param baseURL base url as string
     */
    public void setBaseURL(String baseURL) {
        this.baseURL = baseURL;
    }

    /**
     * Sets the support of deleted records.
     *
     * @param deletedRecordPolicy policy of deleted records
     */
    public void setDeletedRecordPolicy(DeletedRecordPolicy deletedRecordPolicy) {
        this.deletedRecordPolicy = deletedRecordPolicy;
    }

    /**
     * Sets the descriptions of the repository.
     *
     * @param descriptionList list of descriptions
     */
    public void setDescriptionList(List<Description> descriptionList) {
        this.descriptionList = descriptionList;
    }

    /**
     * Sets the lower limit of all datestamps in the repository.
     *
     * @param earliestDatestamp earliest date in repository
     */
    public void setEarliestDatestamp(Instant earliestDatestamp) {
        this.earliestDatestamp = earliestDatestamp;
    }

    /**
     * Sets the finest harvesting granularity supported by the repository.
     *
     * @param granularity granularity of the repository
     */
    public void setGranularity(Granularity granularity) {
        this.granularity = granularity;
    }

    /**
     * Sets the OAI-PMH protocol version.
     *
     * @param protocolVersion protocol version as string
     */
    public void setProtocolVersion(String protocolVersion) {
        this.protocolVersion = protocolVersion;
    }

    /**
     * Sets a compression encoding supported by the repository.
     *
     * @param compression compression as string
     */
    public void setCompression(String compression) {
        this.compression = compression;
    }

    /**
     * Sets the human readable name of the repository.
     *
     * @param repositoryName name of the repository
     */
    public void setRepositoryName(String repositoryName) {
        this.repositoryName = repositoryName;
    }

}
