/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.autoscale.impl.gcp;

import com.facebook.business.cloudbridge.autoscale.impl.gcp.GKEClusterAutoscaleService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class GKEClusterAutoscaleService_Factory
implements Factory<GKEClusterAutoscaleService> {
    private final Provider<KubernetesClient> kubeClientProvider;

    public GKEClusterAutoscaleService_Factory(Provider<KubernetesClient> kubeClientProvider) {
        this.kubeClientProvider = kubeClientProvider;
    }

    public GKEClusterAutoscaleService get() {
        return GKEClusterAutoscaleService_Factory.newInstance((KubernetesClient)this.kubeClientProvider.get());
    }

    public static GKEClusterAutoscaleService_Factory create(Provider<KubernetesClient> kubeClientProvider) {
        return new GKEClusterAutoscaleService_Factory(kubeClientProvider);
    }

    public static GKEClusterAutoscaleService newInstance(KubernetesClient kubeClient) {
        return new GKEClusterAutoscaleService(kubeClient);
    }
}

