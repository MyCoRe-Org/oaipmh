/**
 * OAI-PMH data provider API: request and response abstractions and the adapter interfaces a
 * repository implements to expose its content via OAI-PMH.
 */
module org.mycore.oai.pmh.dataprovider {
    requires org.mycore.oai.pmh;
    requires org.apache.logging.log4j;
    requires org.jdom2;
    exports org.mycore.oai.pmh.dataprovider;
}
