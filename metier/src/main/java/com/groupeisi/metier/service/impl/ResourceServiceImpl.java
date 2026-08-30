package com.groupeisi.metier.service.impl;

import com.groupeisi.common.dto.Resource;
import com.groupeisi.metier.service.IResourceService;
import com.groupeisi.metier.service.mapper.ResourceMapper;
import com.groupeisi.repository.dao.IResourceRepository;
import com.groupeisi.repository.entity.ResourceEntity;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ResourceServiceImpl implements IResourceService {

    @Autowired
    private IResourceRepository resourceRepository;

    @Override
    public Resource save(Resource resource) {
        return ResourceMapper.toResourceDto(resourceRepository.save(ResourceMapper.toResourceEntity(resource)));
    }

    @Override
    public Resource get(String id) {
        ResourceEntity resourceEntity = resourceRepository.get(id);
        if (resourceEntity == null) {
            throw new RuntimeException("Aucune donnée trouver pour cet id");
        }
        return ResourceMapper.toResourceDto(resourceEntity);
    }

    @Override
    public List<Resource> getAll() {
        return resourceRepository.getAll().stream()
                .map(ResourceMapper::toResourceDto)
                .collect(Collectors.toList());
    }

    @Override
    public void delete(String id) {
        resourceRepository.delete(id);
    }
}
