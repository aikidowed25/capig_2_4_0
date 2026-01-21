/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FeaturesConfigFetcher;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class FeaturesConfigFetcher_Factory
implements Factory<FeaturesConfigFetcher> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;

    public FeaturesConfigFetcher_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
    }

    public FeaturesConfigFetcher get() {
        return FeaturesConfigFetcher_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get());
    }

    public static FeaturesConfigFetcher_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        return new FeaturesConfigFetcher_Factory(scopesProvider, configDaoProvider, clusterMetadataProvider, ingressDomainServiceProvider);
    }

    public static FeaturesConfigFetcher newInstance(CloudBridgeScopes scopes, ConfigDao configDao, ClusterMetadata clusterMetadata, IngressDomainService ingressDomainService) {
        return new FeaturesConfigFetcher(scopes, configDao, clusterMetadata, ingressDomainService);
    }
}

