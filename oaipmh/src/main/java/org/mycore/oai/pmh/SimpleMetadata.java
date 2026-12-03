package org.mycore.oai.pmh;

import org.jdom2.Element;

/**
 * Simple implementation of the {@link Metadata} interface.
 * 
 * @author Matthias Eichner
 */
public class SimpleMetadata implements Metadata {

    private Element metadataElement;

    /**
     * Creates a new metadata instance.
     *
     * @param metadataElement the root element of the metadata
     */
    public SimpleMetadata(Element metadataElement) {
        this.metadataElement = metadataElement;
    }

    @Override
    public Element toXML() {
        return this.metadataElement;
    }

    /**
     * Sets the root element of the metadata.
     *
     * @param metadataElement the root element of the metadata
     */
    public void setMetadataElement(Element metadataElement) {
        this.metadataElement = metadataElement;
    }

}
