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
package com.facebook.business.cloudbridge.autoscale.impl.eks;

import com.facebook.business.cloudbridge.autoscale.impl.eks.EKSClusterAutoscaleService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class EKSClusterAutoscaleService_Factory
implements Factory<EKSClusterAutoscaleService> {
    private final Provider<KubernetesClient> kubeClientProvider;

    public EKSClusterAutoscaleService_Factory(Provider<KubernetesClient> kubeClientProvider) {
        this.kubeClientProvider = kubeClientProvider;
    }

    public EKSClusterAutoscaleService get() {
        return EKSClusterAutoscaleService_Factory.newInstance((KubernetesClient)this.kubeClientProvider.get());
    }

    public static EKSClusterAutoscaleService_Factory create(Provider<KubernetesClient> kubeClientProvider) {
        return new EKSClusterAutoscaleService_Factory(kubeClientProvider);
    }

    public static EKSClusterAutoscaleService newInstance(KubernetesClient kubeClient) {
        return new EKSClusterAutoscaleService(kubeClient);
    }
}

