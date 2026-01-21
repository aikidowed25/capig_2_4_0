/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.GKEIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.K8sIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.impl.lcs.LcsIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraCoreModule_ProvideIngressDomainServiceFactory
implements Factory<IngressDomainService> {
    private final InfraCoreModule module;
    private final Provider<K8sIngressDomainService> k8sClusterIngressDomainServiceProvider;
    private final Provider<GKEIngressDomainService> gkeIngressDomainServiceProvider;
    private final Provider<LcsIngressDomainService> lcsIngressDomainServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public InfraCoreModule_ProvideIngressDomainServiceFactory(InfraCoreModule module, Provider<K8sIngressDomainService> k8sClusterIngressDomainServiceProvider, Provider<GKEIngressDomainService> gkeIngressDomainServiceProvider, Provider<LcsIngressDomainService> lcsIngressDomainServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.k8sClusterIngressDomainServiceProvider = k8sClusterIngressDomainServiceProvider;
        this.gkeIngressDomainServiceProvider = gkeIngressDomainServiceProvider;
        this.lcsIngressDomainServiceProvider = lcsIngressDomainServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public IngressDomainService get() {
        return InfraCoreModule_ProvideIngressDomainServiceFactory.provideIngressDomainService(this.module, this.k8sClusterIngressDomainServiceProvider, this.gkeIngressDomainServiceProvider, this.lcsIngressDomainServiceProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static InfraCoreModule_ProvideIngressDomainServiceFactory create(InfraCoreModule module, Provider<K8sIngressDomainService> k8sClusterIngressDomainServiceProvider, Provider<GKEIngressDomainService> gkeIngressDomainServiceProvider, Provider<LcsIngressDomainService> lcsIngressDomainServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new InfraCoreModule_ProvideIngressDomainServiceFactory(module, k8sClusterIngressDomainServiceProvider, gkeIngressDomainServiceProvider, lcsIngressDomainServiceProvider, clusterMetadataProvider);
    }

    public static IngressDomainService provideIngressDomainService(InfraCoreModule instance, Provider<K8sIngressDomainService> k8sClusterIngressDomainService, Provider<GKEIngressDomainService> gkeIngressDomainService, Provider<LcsIngressDomainService> lcsIngressDomainService, ClusterMetadata clusterMetadata) {
        return (IngressDomainService)Preconditions.checkNotNullFromProvides((Object)instance.provideIngressDomainService(k8sClusterIngressDomainService, gkeIngressDomainService, lcsIngressDomainService, clusterMetadata));
    }
}

