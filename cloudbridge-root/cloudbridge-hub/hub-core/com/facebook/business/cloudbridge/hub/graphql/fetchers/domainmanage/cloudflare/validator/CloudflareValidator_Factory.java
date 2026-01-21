/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  okhttp3.OkHttpClient
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.validator;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.validator.CloudflareValidator;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CloudflareValidator_Factory
implements Factory<CloudflareValidator> {
    private final Provider<ObjectMapper> objectMapperProvider;
    private final Provider<OkHttpClient> httpClientProvider;

    public CloudflareValidator_Factory(Provider<ObjectMapper> objectMapperProvider, Provider<OkHttpClient> httpClientProvider) {
        this.objectMapperProvider = objectMapperProvider;
        this.httpClientProvider = httpClientProvider;
    }

    public CloudflareValidator get() {
        return CloudflareValidator_Factory.newInstance((ObjectMapper)this.objectMapperProvider.get(), (OkHttpClient)this.httpClientProvider.get());
    }

    public static CloudflareValidator_Factory create(Provider<ObjectMapper> objectMapperProvider, Provider<OkHttpClient> httpClientProvider) {
        return new CloudflareValidator_Factory(objectMapperProvider, httpClientProvider);
    }

    public static CloudflareValidator newInstance(ObjectMapper objectMapper, OkHttpClient httpClient) {
        return new CloudflareValidator(objectMapper, httpClient);
    }
}

