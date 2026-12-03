package org.mycore.oai.pmh;

import org.jdom2.Namespace;

/**
 * Contains some usefull constants.
 * 
 * @author Matthias Eichner
 */
public final class OAIConstants {

    /** XML Schema instance namespace. */
    public final static Namespace NS_XSI = Namespace.getNamespace("xsi", "http://www.w3.org/2001/XMLSchema-instance");

    /** OAI-PMH 2.0 namespace. */
    public static final Namespace NS_OAI = Namespace.getNamespace("http://www.openarchives.org/OAI/2.0/");

    /** Namespace of the oai-identifier description. */
    public final static Namespace NS_OAI_ID = Namespace
        .getNamespace("http://www.openarchives.org/OAI/2.0/oai-identifier");

    /** Namespace of the friends description. */
    public final static Namespace NS_OAI_FRIENDS = Namespace
        .getNamespace("http://www.openarchives.org/OAI/2.0/friends/");

    /** Namespace of the <code>oai_dc</code> metadata format. */
    public final static Namespace NS_OAI_DC = Namespace.getNamespace("oai_dc",
        "http://www.openarchives.org/OAI/2.0/oai_dc/");

    /** Dublin Core elements 1.1 namespace. */
    public final static Namespace NS_DC = Namespace.getNamespace("dc", "http://purl.org/dc/elements/1.1/");

    /** Schema URL of OAI-PMH 2.0. */
    public static final String SCHEMA_OAI = "http://www.openarchives.org/OAI/2.0/OAI-PMH.xsd";

    /** Schema URL of the oai-identifier description. */
    public static final String SCHEMA_OAI_ID = "http://www.openarchives.org/OAI/2.0/oai-identifier.xsd";

    /** Schema URL of the friends description. */
    public static final String SCHEMA_OAI_FRIENDS = "http://www.openarchives.org/OAI/2.0/friends.xsd";

    /** Schema URL of the <code>oai_dc</code> metadata format. */
    public final static String SCHEMA_DC = "http://www.openarchives.org/OAI/2.0/oai_dc.xsd";

    /** Value of <code>xsi:schemaLocation</code> for OAI-PMH 2.0. */
    public static final String SCHEMA_LOC_OAI = NS_OAI.getURI() + " " + SCHEMA_OAI;

    /** Value of <code>xsi:schemaLocation</code> for the oai-identifier description. */
    public static final String SCHEMA_LOC_OAI_ID = NS_OAI_ID.getURI() + " " + SCHEMA_OAI_ID;

    /** Value of <code>xsi:schemaLocation</code> for the friends description. */
    public static final String SCHEMA_LOC_OAI_FRIENDS = NS_OAI_FRIENDS.getURI() + " " + SCHEMA_OAI_FRIENDS;

    /** Value of <code>xsi:schemaLocation</code> for the <code>oai_dc</code> metadata format. */
    public final static String SCHEMA_LOC_OAI_DC = NS_OAI_DC.getURI() + " " + SCHEMA_DC;

    /** Name of the OAI-PMH root element. */
    public static final String XML_OAI_ROOT = "OAI-PMH";

    private OAIConstants() {
    }

}
