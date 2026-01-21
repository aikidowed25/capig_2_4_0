/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.config;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.ConfigCacheQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigCacheQuery_Factory
implements Factory<ConfigCacheQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigImageCacheWrapper> cacheProvider;

    public ConfigCacheQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigImageCacheWrapper> cacheProvider) {
        this.scopesProvider = scopesProvider;
        this.cacheProvider = cacheProvider;
    }

    public ConfigCacheQuery get() {
        return ConfigCacheQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigImageCacheWrapper)this.cacheProvider.get());
    }

    public static ConfigCacheQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigImageCacheWrapper> cacheProvider) {
        return new ConfigCacheQuery_Factory(scopesProvider, cacheProvider);
    }

    public static ConfigCacheQuery newInstance(CloudBridgeScopes scopes, ConfigImageCacheWrapper cache2) {
        return new ConfigCacheQuery(scopes, cache2);
    }
}

