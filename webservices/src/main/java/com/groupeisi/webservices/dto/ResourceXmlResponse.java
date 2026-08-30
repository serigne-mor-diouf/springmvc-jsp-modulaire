package com.groupeisi.webservices.dto;

import javax.xml.bind.annotation.XmlAccessType;
import javax.xml.bind.annotation.XmlAccessorType;
import javax.xml.bind.annotation.XmlElement;
import javax.xml.bind.annotation.XmlRootElement;
import javax.xml.bind.annotation.XmlType;

@XmlAccessorType(XmlAccessType.FIELD)
@XmlType(name = "resourceXmlResponse", propOrder = { "resource" })
@XmlRootElement(name = "resourceXmlResponse")
public class ResourceXmlResponse {

    @XmlElement(name = "resource", required = true)
    private ResourceXml resource;

    public ResourceXmlResponse() {}

    public ResourceXmlResponse(ResourceXml resource) {
        this.resource = resource;
    }

    public ResourceXml getResource() { return resource; }
    public void setResource(ResourceXml resource) { this.resource = resource; }
}
