package com.groupeisi.metier.service;

import com.groupeisi.common.dto.Resource;

import java.util.List;

public interface IResourceService {
    Resource save(Resource resource);
    Resource get(String id);
    List<Resource> getAll();
    void delete(String id);
}
