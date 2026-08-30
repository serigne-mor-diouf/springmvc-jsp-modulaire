package com.groupeisi.ihm.controller;

import com.groupeisi.common.dto.Resource;
import com.groupeisi.metier.service.IResourceService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

@Controller
public class ResourceController {

    @Autowired
    private IResourceService resourceService;

    @GetMapping("/")
    public String home() {
        return "redirect:/resources";
    }

    @GetMapping("/resources")
    public String index(@RequestParam(value = "id", required = false) String id, Model model) {
        if (id != null && !id.isEmpty()) {
            model.addAttribute("searchId", id);
            try {
                model.addAttribute("resources", java.util.Collections.singletonList(resourceService.get(id)));
            } catch (RuntimeException e) {
                model.addAttribute("resources", java.util.Collections.emptyList());
            }
        } else {
            model.addAttribute("resources", resourceService.getAll());
        }
        return "listeRessources";
    }

    @GetMapping("/resources/save")
    public String saveForm(Model model) {
        model.addAttribute("resource", new Resource());
        model.addAttribute("editMode", false);
        return "ajouterRessource";
    }

    @PostMapping("/resources/save")
    public String save(@ModelAttribute Resource resource) {
        resourceService.save(resource);
        return "redirect:/resources";
    }

    @GetMapping("/resources/edit/{id}")
    public String editForm(@PathVariable("id") String id, Model model) {
        model.addAttribute("resource", resourceService.get(id));
        model.addAttribute("editMode", true);
        return "ajouterRessource";
    }

    @GetMapping("/resources/delete/{id}")
    public String delete(@PathVariable("id") String id) {
        resourceService.delete(id);
        return "redirect:/resources";
    }
}
