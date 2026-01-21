/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 */
package com.facebook.business.cloudbridge.datamodels.user;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@JsonIgnoreProperties(ignoreUnknown=true)
public class User
implements Serializable {
    private static final long serialVersionUID = 1547302861125807980L;
    @JsonProperty(value="id")
    private String id;
    @JsonProperty(value="roles")
    private List<String> roles;
    @JsonProperty(value="attributes")
    private Map<String, List<String>> attributes;

    public User() {
    }

    public User(String id) {
        this.id = id;
        this.roles = new ArrayList<String>();
        this.attributes = new HashMap<String, List<String>>();
    }

    public User(String id, List<String> roles) {
        this.id = id;
        this.roles = roles;
        this.attributes = new HashMap<String, List<String>>();
    }

    public User(String id, List<String> roles, Map<String, List<String>> attributes) {
        this.id = id;
        this.roles = roles;
        this.attributes = attributes;
    }

    public String getId() {
        return this.id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public List<String> getRoles() {
        return this.roles;
    }

    public void setRoles(List<String> roles) {
        this.roles = roles;
    }

    public Map<String, List<String>> getAttributes() {
        return this.attributes;
    }

    public void setAttributes(Map<String, List<String>> attributes) {
        this.attributes = attributes;
    }
}

