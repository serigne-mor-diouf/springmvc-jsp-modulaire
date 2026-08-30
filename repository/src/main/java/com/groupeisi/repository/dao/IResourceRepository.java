package com.groupeisi.repository.dao;

import com.groupeisi.repository.entity.ResourceEntity;

import java.util.List;

public interface IResourceRepository {
    ResourceEntity save(ResourceEntity resourceEntity);
    ResourceEntity get(String id);
    List<ResourceEntity> getAll();
    void delete(String id);
}
