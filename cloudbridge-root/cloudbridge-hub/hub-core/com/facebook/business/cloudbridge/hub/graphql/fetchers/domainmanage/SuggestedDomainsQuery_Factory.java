/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SuggestedDomainsQuery;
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
public final class SuggestedDomainsQuery_Factory
implements Factory<SuggestedDomainsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ObjectMapper> objectMapperProvider;
    private final Provider<CloudflareClient> cloudflareClientProvider;

    public SuggestedDomainsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<ObjectMapper> objectMapperProvider, Provider<CloudflareClient> cloudflareClientProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.objectMapperProvider = objectMapperProvider;
        this.cloudflareClientProvider = cloudflareClientProvider;
    }

    public SuggestedDomainsQuery get() {
        return SuggestedDomainsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (ObjectMapper)this.objectMapperProvider.get(), (CloudflareClient)this.cloudflareClientProvider.get());
    }

    public static SuggestedDomainsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<ObjectMapper> objectMapperProvider, Provider<CloudflareClient> cloudflareClientProvider) {
        return new SuggestedDomainsQuery_Factory(scopesProvider, configDaoProvider, objectMapperProvider, cloudflareClientProvider);
    }

    public static SuggestedDomainsQuery newInstance(CloudBridgeScopes scopes, ConfigDao configDao, ObjectMapper objectMapper, CloudflareClient cloudflareClient) {
        return new SuggestedDomainsQuery(scopes, configDao, objectMapper, cloudflareClient);
    }
}

