/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.openshift.client.OpenShiftClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.NamespacedPodsMeticsDriver;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.openshift.client.OpenShiftClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class NamespacedPodsMeticsDriver_Factory {
    private final Provider<OpenShiftClient> kubernetesClientProvider;

    public NamespacedPodsMeticsDriver_Factory(Provider<OpenShiftClient> kubernetesClientProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
    }

    public NamespacedPodsMeticsDriver get(String[] namespaces) {
        return NamespacedPodsMeticsDriver_Factory.newInstance((OpenShiftClient)this.kubernetesClientProvider.get(), namespaces);
    }

    public static NamespacedPodsMeticsDriver_Factory create(Provider<OpenShiftClient> kubernetesClientProvider) {
        return new NamespacedPodsMeticsDriver_Factory(kubernetesClientProvider);
    }

    public static NamespacedPodsMeticsDriver newInstance(OpenShiftClient kubernetesClient, String[] namespaces) {
        return new NamespacedPodsMeticsDriver(kubernetesClient, namespaces);
    }
}

