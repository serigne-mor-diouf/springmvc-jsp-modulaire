package com.groupeisi.webservices.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlRootElement(name = "resourceRequestSav")
public class ResourceRequestSave {

    @XmlElement(name = "resource", required = true)
    private ResourceXml resource;

    public ResourceRequestSave() {
    }

    public ResourceRequestSave(ResourceXml resource) {
        this.resource = resource;
    }

    public ResourceXml getResource() {
        return resource;
    }

    public void setResource(ResourceXml resource) {
        this.resource = resource;
    }
}
