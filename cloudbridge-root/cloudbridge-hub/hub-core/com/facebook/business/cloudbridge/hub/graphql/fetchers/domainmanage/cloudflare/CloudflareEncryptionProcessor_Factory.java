/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareEncryptionProcessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CloudflareEncryptionProcessor_Factory
implements Factory<CloudflareEncryptionProcessor> {
    private final Provider<CloudflareClient> cloudflareClientProvider;
    private final Provider<ObjectMapper> objectMapperProvider;

    public CloudflareEncryptionProcessor_Factory(Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider) {
        this.cloudflareClientProvider = cloudflareClientProvider;
        this.objectMapperProvider = objectMapperProvider;
    }

    public CloudflareEncryptionProcessor get() {
        return CloudflareEncryptionProcessor_Factory.newInstance((CloudflareClient)this.cloudflareClientProvider.get(), (ObjectMapper)this.objectMapperProvider.get());
    }

    public static CloudflareEncryptionProcessor_Factory create(Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider) {
        return new CloudflareEncryptionProcessor_Factory(cloudflareClientProvider, objectMapperProvider);
    }

    public static CloudflareEncryptionProcessor newInstance(CloudflareClient cloudflareClient, ObjectMapper objectMapper) {
        return new CloudflareEncryptionProcessor(cloudflareClient, objectMapper);
    }
}

