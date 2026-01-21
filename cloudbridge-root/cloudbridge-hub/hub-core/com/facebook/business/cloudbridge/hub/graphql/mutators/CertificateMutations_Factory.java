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
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.CertificateMutations;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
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
public final class CertificateMutations_Factory
implements Factory<CertificateMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DomainHandler> domainHandlerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CertificateMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<DomainHandler> domainHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.domainHandlerProvider = domainHandlerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CertificateMutations get() {
        return CertificateMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (DomainHandler)this.domainHandlerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CertificateMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<DomainHandler> domainHandlerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CertificateMutations_Factory(scopesProvider, configDaoProvider, domainHandlerProvider, clusterMetadataProvider);
    }

    public static CertificateMutations newInstance(CloudBridgeScopes scopes, ConfigDao configDao, DomainHandler domainHandler, ClusterMetadata clusterMetadata) {
        return new CertificateMutations(scopes, configDao, domainHandler, clusterMetadata);
    }
}

