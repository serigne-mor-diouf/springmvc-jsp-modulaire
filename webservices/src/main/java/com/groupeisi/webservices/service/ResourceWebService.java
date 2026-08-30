package com.groupeisi.webservices.service;

import com.groupeisi.webservices.dto.ResourceRequestGet;
import com.groupeisi.webservices.dto.ResourceRequestSave;
import com.groupeisi.webservices.dto.ResourceXmlResponse;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

@WebService
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL, parameterStyle = SOAPBinding.ParameterStyle.BARE)
public interface ResourceWebService {

    @WebMethod(operationName = "getResource")
    @WebResult(name = "getResourceResponse")
    ResourceXmlResponse get(@WebParam(name = "resourceRequestGet") ResourceRequestGet request);

    @WebMethod(operationName = "saveResource")
    @WebResult(name = "saveResourceResponse")
    ResourceXmlResponse save(@WebParam(name = "resourceRequestSav") ResourceRequestSave request);
}
