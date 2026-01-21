/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl.k8s;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.GKEIngressDomainService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class GKEIngressDomainService_Factory
implements Factory<GKEIngressDomainService> {
    private final Provider<KubernetesClient> kubernetesClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public GKEIngressDomainService_Factory(Provider<KubernetesClient> kubernetesClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public GKEIngressDomainService get() {
        return GKEIngressDomainService_Factory.newInstance((KubernetesClient)this.kubernetesClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static GKEIngressDomainService_Factory create(Provider<KubernetesClient> kubernetesClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new GKEIngressDomainService_Factory(kubernetesClientProvider, clusterMetadataProvider);
    }

    public static GKEIngressDomainService newInstance(KubernetesClient kubernetesClient, ClusterMetadata clusterMetadata) {
        return new GKEIngressDomainService(kubernetesClient, clusterMetadata);
    }
}

