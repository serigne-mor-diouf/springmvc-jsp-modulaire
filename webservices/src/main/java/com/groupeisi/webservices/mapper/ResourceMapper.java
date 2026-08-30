package com.groupeisi.webservices.mapper;

import com.groupeisi.common.dto.Resource;
import com.groupeisi.webservices.dto.ResourceXml;

public interface ResourceMapper {
    static ResourceXml toResourceXml(Resource resource){
        ResourceXml resourceXml = new ResourceXml();
        resourceXml.setId(resource.getId());
        resourceXml.setNom(resource.getNom());
        resourceXml.setNature(resource.getNature());
        resourceXml.setEtat(resource.isEtat());

        return resourceXml;
    }

    static Resource toResource(ResourceXml resourceXml){
        Resource resource = new Resource();
        resource.setId(resourceXml.getId());
        resource.setNom(resourceXml.getNom());
        resource.setNature(resourceXml.getNature());
        resource.setEtat(resourceXml.isEtat());

        return resource;
    }
}
