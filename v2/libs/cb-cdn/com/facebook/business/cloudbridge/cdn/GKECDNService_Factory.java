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
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.GKECDNService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class GKECDNService_Factory
implements Factory<GKECDNService> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<KubernetesClient> kubernetesClientProvider;

    public GKECDNService_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<KubernetesClient> kubernetesClientProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.kubernetesClientProvider = kubernetesClientProvider;
    }

    public GKECDNService get() {
        return GKECDNService_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (KubernetesClient)this.kubernetesClientProvider.get());
    }

    public static GKECDNService_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<KubernetesClient> kubernetesClientProvider) {
        return new GKECDNService_Factory(clusterMetadataProvider, kubernetesClientProvider);
    }

    public static GKECDNService newInstance(ClusterMetadata clusterMetadata, KubernetesClient kubernetesClient) {
        return new GKECDNService(clusterMetadata, kubernetesClient);
    }
}

