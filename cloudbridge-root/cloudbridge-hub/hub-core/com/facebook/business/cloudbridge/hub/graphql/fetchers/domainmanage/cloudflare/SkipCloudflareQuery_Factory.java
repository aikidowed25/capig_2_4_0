/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.SkipCloudflareQuery;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SkipCloudflareQuery_Factory
implements Factory<SkipCloudflareQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public SkipCloudflareQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public SkipCloudflareQuery get() {
        return SkipCloudflareQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static SkipCloudflareQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigDao> configDaoProvider) {
        return new SkipCloudflareQuery_Factory(scopesProvider, clusterMetadataProvider, configDaoProvider);
    }

    public static SkipCloudflareQuery newInstance(CloudBridgeScopes scopes, ClusterMetadata clusterMetadata, ConfigDao configDao) {
        return new SkipCloudflareQuery(scopes, clusterMetadata, configDao);
    }
}

