/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.openshift.client.OpenShiftClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.K8sVersionMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.openshift.client.OpenShiftClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class K8sVersionMetricsProvider_Factory
implements Factory<K8sVersionMetricsProvider> {
    private final Provider<OpenShiftClient> kubernetesClientProvider;

    public K8sVersionMetricsProvider_Factory(Provider<OpenShiftClient> kubernetesClientProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
    }

    public K8sVersionMetricsProvider get() {
        return K8sVersionMetricsProvider_Factory.newInstance((OpenShiftClient)this.kubernetesClientProvider.get());
    }

    public static K8sVersionMetricsProvider_Factory create(Provider<OpenShiftClient> kubernetesClientProvider) {
        return new K8sVersionMetricsProvider_Factory(kubernetesClientProvider);
    }

    public static K8sVersionMetricsProvider newInstance(OpenShiftClient kubernetesClient) {
        return new K8sVersionMetricsProvider(kubernetesClient);
    }
}

