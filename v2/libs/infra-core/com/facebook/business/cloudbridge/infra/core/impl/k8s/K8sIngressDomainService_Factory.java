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
package com.facebook.business.cloudbridge.infra.core.impl.k8s;

import com.facebook.business.cloudbridge.infra.core.impl.k8s.K8sIngressDomainService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class K8sIngressDomainService_Factory
implements Factory<K8sIngressDomainService> {
    private final Provider<KubernetesClient> kubeClientProvider;

    public K8sIngressDomainService_Factory(Provider<KubernetesClient> kubeClientProvider) {
        this.kubeClientProvider = kubeClientProvider;
    }

    public K8sIngressDomainService get() {
        return K8sIngressDomainService_Factory.newInstance((KubernetesClient)this.kubeClientProvider.get());
    }

    public static K8sIngressDomainService_Factory create(Provider<KubernetesClient> kubeClientProvider) {
        return new K8sIngressDomainService_Factory(kubeClientProvider);
    }

    public static K8sIngressDomainService newInstance(KubernetesClient kubeClient) {
        return new K8sIngressDomainService(kubeClient);
    }
}

