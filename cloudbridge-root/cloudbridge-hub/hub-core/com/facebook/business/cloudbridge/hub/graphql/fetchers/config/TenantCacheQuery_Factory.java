/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.config;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.config.TenantCacheQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantCacheQuery_Factory
implements Factory<TenantCacheQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantDbDaoCacheWrapper> cacheProvider;

    public TenantCacheQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDaoCacheWrapper> cacheProvider) {
        this.scopesProvider = scopesProvider;
        this.cacheProvider = cacheProvider;
    }

    public TenantCacheQuery get() {
        return TenantCacheQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantDbDaoCacheWrapper)this.cacheProvider.get());
    }

    public static TenantCacheQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDaoCacheWrapper> cacheProvider) {
        return new TenantCacheQuery_Factory(scopesProvider, cacheProvider);
    }

    public static TenantCacheQuery newInstance(CloudBridgeScopes scopes, TenantDbDaoCacheWrapper cache2) {
        return new TenantCacheQuery(scopes, cache2);
    }
}

