package com.groupeisi.api.config;

import com.groupeisi.api.controller.ResourceController;
import io.swagger.v3.jaxrs2.integration.resources.OpenApiResource;
import io.swagger.v3.oas.annotations.OpenAPIDefinition;
import io.swagger.v3.oas.annotations.info.Info;
import io.swagger.v3.oas.annotations.servers.Server;

import javax.ws.rs.ApplicationPath;
import javax.ws.rs.core.Application;
import java.util.HashSet;
import java.util.Set;

@ApplicationPath("/rest")
@OpenAPIDefinition(
        info = @Info(title = "Resource API", version = "1.0", description = "API REST de gestion des ressources"),
        servers = @Server(url = "/api")
)
public class ConfigApplication extends Application {

    Set<Object> singletons = new HashSet<>();

    public ConfigApplication() {
        this.singletons.add(new ResourceController());
        this.singletons.add(new OpenApiResource());
    }

    @Override
    public Set<Object> getSingletons() {
        return singletons;
    }
}