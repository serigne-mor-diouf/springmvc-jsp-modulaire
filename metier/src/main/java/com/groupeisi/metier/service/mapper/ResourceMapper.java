package com.groupeisi.metier.service.mapper;

import com.groupeisi.common.dto.Resource;
import com.groupeisi.repository.entity.ResourceEntity;

public interface ResourceMapper {
    static ResourceEntity toResourceEntity(Resource resource){
        return new ResourceEntity(resource.getId(), resource.getNom(), resource.getNature(), resource.isEtat());
    }
    static Resource toResourceDto(ResourceEntity resourceEntity){
        return new Resource(resourceEntity.getId(), resourceEntity.getNom(), resourceEntity.getNature(), resourceEntity.isEtat());
    }
}
