/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEQPSService;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class GKEQPSService_Factory
implements Factory<GKEQPSService> {
    private final Provider<KubernetesClient> kubernetesClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<WebClientFactory> webClientFactoryProvider;

    public GKEQPSService_Factory(Provider<KubernetesClient> kubernetesClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.webClientFactoryProvider = webClientFactoryProvider;
    }

    public GKEQPSService get() {
        return GKEQPSService_Factory.newInstance((KubernetesClient)this.kubernetesClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (WebClientFactory)this.webClientFactoryProvider.get());
    }

    public static GKEQPSService_Factory create(Provider<KubernetesClient> kubernetesClientProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        return new GKEQPSService_Factory(kubernetesClientProvider, clusterMetadataProvider, webClientFactoryProvider);
    }

    public static GKEQPSService newInstance(KubernetesClient kubernetesClient, ClusterMetadata clusterMetadata, WebClientFactory webClientFactory) {
        return new GKEQPSService(kubernetesClient, clusterMetadata, webClientFactory);
    }
}

