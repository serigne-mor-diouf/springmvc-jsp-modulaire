package com.groupeisi.repository.dao.impl;

import com.groupeisi.repository.dao.IResourceRepository;
import com.groupeisi.repository.entity.ResourceEntity;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;

import javax.persistence.EntityManager;
import javax.persistence.PersistenceContext;
import java.util.List;

@Component
public class ResourceRepositoryImpl implements IResourceRepository {

    @PersistenceContext
    private EntityManager entityManager;

    @Override
    @Transactional
    public ResourceEntity save(ResourceEntity resourceEntity) {
        return entityManager.merge(resourceEntity);
    }

    @Override
    public ResourceEntity get(String id) {
        return entityManager.find(ResourceEntity.class, id);
    }

    @Override
    public List<ResourceEntity> getAll() {
        return entityManager.createQuery("SELECT r FROM ResourceEntity r", ResourceEntity.class).getResultList();
    }

    @Override
    @Transactional
    public void delete(String id) {
        ResourceEntity resourceEntity = entityManager.find(ResourceEntity.class, id);
        if (resourceEntity != null) {
            entityManager.remove(resourceEntity);
        }
    }
}
