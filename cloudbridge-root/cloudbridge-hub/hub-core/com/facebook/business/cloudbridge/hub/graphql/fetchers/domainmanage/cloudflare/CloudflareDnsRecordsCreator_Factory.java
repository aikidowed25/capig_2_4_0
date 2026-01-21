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
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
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
public final class CloudflareDnsRecordsCreator_Factory
implements Factory<CloudflareDnsRecordsCreator> {
    private final Provider<CloudflareClient> cloudflareClientProvider;
    private final Provider<ObjectMapper> objectMapperProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public CloudflareDnsRecordsCreator_Factory(Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider, Provider<ConfigDao> configDaoProvider) {
        this.cloudflareClientProvider = cloudflareClientProvider;
        this.objectMapperProvider = objectMapperProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public CloudflareDnsRecordsCreator get() {
        return CloudflareDnsRecordsCreator_Factory.newInstance((CloudflareClient)this.cloudflareClientProvider.get(), (ObjectMapper)this.objectMapperProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static CloudflareDnsRecordsCreator_Factory create(Provider<CloudflareClient> cloudflareClientProvider, Provider<ObjectMapper> objectMapperProvider, Provider<ConfigDao> configDaoProvider) {
        return new CloudflareDnsRecordsCreator_Factory(cloudflareClientProvider, objectMapperProvider, configDaoProvider);
    }

    public static CloudflareDnsRecordsCreator newInstance(CloudflareClient cloudflareClient, ObjectMapper objectMapper, ConfigDao configDao) {
        return new CloudflareDnsRecordsCreator(cloudflareClient, objectMapper, configDao);
    }
}

