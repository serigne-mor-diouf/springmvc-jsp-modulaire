package com.groupeisi.webservices.service;

import com.groupeisi.common.dto.Resource;
import com.groupeisi.metier.service.IResourceService;

import com.groupeisi.webservices.dto.ResourceRequestGet;
import com.groupeisi.webservices.dto.ResourceRequestSave;
import com.groupeisi.webservices.dto.ResourceXmlResponse;
import com.groupeisi.webservices.mapper.ResourceMapper;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.jws.WebMethod;
import javax.jws.WebParam;
import javax.jws.WebResult;
import javax.jws.WebService;
import javax.jws.soap.SOAPBinding;

@WebService(endpointInterface = "com.groupeisi.webservices.service.ResourceWebService", name = "ResourceWebService")
@SOAPBinding(style = SOAPBinding.Style.DOCUMENT, use = SOAPBinding.Use.LITERAL, parameterStyle = SOAPBinding.ParameterStyle.BARE)
public class ResourceWebServiceImpl implements ResourceWebService {

    private final IResourceService resourceService;

    public ResourceWebServiceImpl() {
        ApplicationContext context = new AnnotationConfigApplicationContext(
                "com.groupeisi.metier", "com.groupeisi.repository.config");
        this.resourceService = context.getBean(IResourceService.class);
    }

    @Override
    @WebMethod(operationName = "getResource")
    @WebResult(name = "getResourceResponse")
    public ResourceXmlResponse get(@WebParam(name = "resourceRequestGet") ResourceRequestGet request) {
        return new ResourceXmlResponse(ResourceMapper.toResourceXml(resourceService.get(request.getId())));
    }

    @Override
    @WebMethod(operationName = "saveResource")
    @WebResult(name = "saveResourceResponse")
    public ResourceXmlResponse save(@WebParam(name = "resourceRequestSav") ResourceRequestSave request) {
        Resource resource = ResourceMapper.toResource(request.getResource());
        return new ResourceXmlResponse(ResourceMapper.toResourceXml(resourceService.save(resource)));
    }

}
