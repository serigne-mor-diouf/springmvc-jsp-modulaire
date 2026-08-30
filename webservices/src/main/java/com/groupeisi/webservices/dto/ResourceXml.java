package com.groupeisi.webservices.dto;

import javax.xml.bind.annotation.*;
import java.io.Serializable;

@XmlRootElement
@XmlAccessorType(XmlAccessType.FIELD)
public class ResourceXml implements Serializable {
    @XmlElement(name = "id", required = true)
    private String id;
    @XmlElement(name = "nom", required = true)
    private String nom;
    @XmlElement(name = "nature", required = true)
    private String nature;
    @XmlElement(name = "etat", required = true)
    private boolean etat;

    public ResourceXml() {
    }

    public ResourceXml(String id, String nom, String nature, boolean etat) {
        this.id = id;
        this.nom = nom;
        this.nature = nature;
        this.etat = etat;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public String getNom() {
        return nom;
    }

    public void setNom(String nom) {
        this.nom = nom;
    }

    public String getNature() {
        return nature;
    }

    public void setNature(String nature) {
        this.nature = nature;
    }

    public boolean isEtat() {
        return etat;
    }

    public void setEtat(boolean etat) {
        this.etat = etat;
    }
}
