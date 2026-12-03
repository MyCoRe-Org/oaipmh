/**
 * Core OAI-PMH model: records, headers, sets, metadata formats, identify information, resumption tokens and the
 * OAI-PMH error conditions.
 */
module org.mycore.oai.pmh {
    requires org.jdom2;
    requires java.xml;
    exports org.mycore.oai.pmh.dc;
    exports org.mycore.oai.pmh;
}
