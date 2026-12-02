package org.mycore.oai.pmh;

import org.jdom2.Element;

/**
 * The OAI identifier format is intended to provide persistent resource identifiers for items in repositories that
 * implement OAI-PMH. This is just one possible format that may be used for identifiers within OAI-PMH.
 * 
 * @author Matthias Eichner
 */
public class OAIIdentifierDescription implements Description {

    private final static String SCHEME = "oai";

    private final static String DELIMITER = ":";

    private String repositoryIdentifier;

    private String sampleId;

    /**
     * Creates an empty oai-identifier description.
     */
    public OAIIdentifierDescription() {
        this("", "");
    }

    /**
     * Creates a new oai-identifier description.
     *
     * @param repositoryIdentifier the repository identifier, e.g. a domain name
     * @param sampleId local part of a sample identifier, without the prefix
     */
    public OAIIdentifierDescription(String repositoryIdentifier, String sampleId) {
        this.repositoryIdentifier = repositoryIdentifier;
        this.sampleId = sampleId;
    }

    @Override
    public Element toXML() {
        Element oaiIdentifier = new Element("oai-identifier", OAIConstants.NS_OAI_ID);
        oaiIdentifier.setAttribute("schemaLocation", OAIConstants.SCHEMA_LOC_OAI_ID, OAIConstants.NS_XSI);
        oaiIdentifier.addNamespaceDeclaration(OAIConstants.NS_XSI);
        oaiIdentifier.addContent(new Element("scheme", OAIConstants.NS_OAI_ID).setText(SCHEME));
        oaiIdentifier
            .addContent(new Element("repositoryIdentifier", OAIConstants.NS_OAI_ID).setText(this.repositoryIdentifier));
        oaiIdentifier.addContent(new Element("delimiter", OAIConstants.NS_OAI_ID).setText(DELIMITER));
        oaiIdentifier
            .addContent(new Element("sampleIdentifier", OAIConstants.NS_OAI_ID).setText(getSampleIdentifier()));
        return oaiIdentifier;
    }

    @Override
    public void fromXML(Element oaiIdentifier) {
        this.repositoryIdentifier = oaiIdentifier.getChildText("repositoryIdentifier", OAIConstants.NS_OAI_ID);
        this.sampleId = oaiIdentifier.getChildText("sampleIdentifier", OAIConstants.NS_OAI_ID);
    }

    /**
     * Returns the identifier prefix, e.g. <code>oai:example.org:</code>.
     *
     * @return the prefix of all identifiers of the repository
     */
    public String getPrefix() {
        return SCHEME + DELIMITER + this.repositoryIdentifier + DELIMITER;
    }

    /**
     * Returns a sample identifier including the prefix.
     *
     * @return the sample identifier
     */
    public String getSampleIdentifier() {
        return getPrefix() + this.sampleId;
    }

    /**
     * Returns the repository identifier.
     *
     * @return the repository identifier
     */
    public String getRepositoryIdentifier() {
        return repositoryIdentifier;
    }

    /**
     * Returns the delimiter between the parts of an oai-identifier.
     *
     * @return the delimiter <code>:</code>
     */
    public static String getDelimiter() {
        return DELIMITER;
    }

    /**
     * Checks if the given identifier starts with the prefix of this description.
     *
     * @param id the identifier to check
     * @return true if the identifier belongs to this repository
     */
    public boolean isValid(String id) {
        // TODO check pattern
        // oai:[a-zA-Z][a-zA-Z0-9\-]*(\.[a-zA-Z][a-zA-Z0-9\-]*)+:[a-zA-Z0-9\-_\.!~\*'\(\);/\?:@&=\+$,%]+
        return id != null && id.startsWith(getPrefix());
    }

    @Override
    public String toString() {
        return getSampleIdentifier();
    }
}
