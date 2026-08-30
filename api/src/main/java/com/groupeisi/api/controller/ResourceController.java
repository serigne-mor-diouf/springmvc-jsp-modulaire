package com.groupeisi.api.controller;

import com.groupeisi.common.dto.Resource;
import com.groupeisi.metier.service.IResourceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;

import javax.ws.rs.*;
import javax.ws.rs.core.MediaType;
import javax.ws.rs.core.Response;

@Path("/resources")
@Tag(name = "Resources", description = "Gestion des ressources")
public class ResourceController {

    private final IResourceService resourceService;

    public ResourceController() {
        ApplicationContext context = new AnnotationConfigApplicationContext(
                "com.groupeisi.metier", "com.groupeisi.repository.config");
        this.resourceService = context.getBean(IResourceService.class);
    }

    @POST
    @Path("/save")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Créer une ressource")
    public Response save(Resource resource) {

        resourceService.save(resource);
        return Response.status(201).entity(resource).build();
    }

    @PUT
    @Path("/update/{id}")
    @Consumes(MediaType.APPLICATION_JSON)
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Mettre à jour une ressource")
    public Response update(Resource resource, @PathParam("id") String id) {
        resource.setId(id);
        resourceService.save(resource);
        return Response.status(200).entity(resource).build();
    }

    @GET
    @Path("/{id}")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Récupérer une ressource par id")
    public Response get(@PathParam("id") String id) {

        Resource resource = resourceService.get(id);
        return Response.status(200).entity(resource).build();
    }

    @GET
    @Path("/all")
    @Produces(MediaType.APPLICATION_JSON)
    @Operation(summary = "Lister toutes les ressources")
    public Response all() {

        return Response.status(200).entity(resourceService.getAll()).build();
    }
}
