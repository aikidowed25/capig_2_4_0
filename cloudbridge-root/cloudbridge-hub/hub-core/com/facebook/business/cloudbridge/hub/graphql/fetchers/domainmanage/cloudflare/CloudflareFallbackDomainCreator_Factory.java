/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareFallbackDomainCreator;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.fasterxml.jackson.databind.ObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class CloudflareFallbackDomainCreator_Factory
implements Factory<CloudflareFallbackDomainCreator> {
    private final Provider<CloudflareClient> cloudflareClientProvider;
    private final Provider<ObjectMapper> objectMapperProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public CloudflareFallbackDomainCreator_Factory(Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider, Provider<ConfigDao> configDaoProvider) {
        this.cloudflareClientProvider = cloudflareClientProvider;
        this.objectMapperProvider = objectMapperProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public CloudflareFallbackDomainCreator get() {
        return CloudflareFallbackDomainCreator_Factory.newInstance((CloudflareClient)this.cloudflareClientProvider.get(), (ObjectMapper)this.objectMapperProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static CloudflareFallbackDomainCreator_Factory create(Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider, Provider<ConfigDao> configDaoProvider) {
        return new CloudflareFallbackDomainCreator_Factory(cloudflareClientProvider, objectMapperProvider, configDaoProvider);
    }

    public static CloudflareFallbackDomainCreator newInstance(CloudflareClient cloudflareClient, ObjectMapper objectMapper, ConfigDao configDao) {
        return new CloudflareFallbackDomainCreator(cloudflareClient, objectMapper, configDao);
    }
}

