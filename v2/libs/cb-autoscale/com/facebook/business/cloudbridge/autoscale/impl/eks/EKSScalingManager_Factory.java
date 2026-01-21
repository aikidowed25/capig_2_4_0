/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClientWrapper;
import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSScalingManager;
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
public final class EKSScalingManager_Factory
implements Factory<EKSScalingManager> {
    private final Provider<EKSClientWrapper> eksClientWrapperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public EKSScalingManager_Factory(Provider<EKSClientWrapper> eksClientWrapperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ConfigDao> configDaoProvider) {
        this.eksClientWrapperProvider = eksClientWrapperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public EKSScalingManager get() {
        return EKSScalingManager_Factory.newInstance((EKSClientWrapper)this.eksClientWrapperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static EKSScalingManager_Factory create(Provider<EKSClientWrapper> eksClientWrapperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<ConfigDao> configDaoProvider) {
        return new EKSScalingManager_Factory(eksClientWrapperProvider, clusterMetadataProvider, ingressDomainServiceProvider, configDaoProvider);
    }

    public static EKSScalingManager newInstance(EKSClientWrapper eksClientWrapper, ClusterMetadata clusterMetadata, IngressDomainService ingressDomainService, ConfigDao configDao) {
        return new EKSScalingManager(eksClientWrapper, clusterMetadata, ingressDomainService, configDao);
    }
}

