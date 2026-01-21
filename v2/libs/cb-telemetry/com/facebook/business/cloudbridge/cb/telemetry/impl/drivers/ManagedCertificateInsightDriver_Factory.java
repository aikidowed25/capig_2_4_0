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
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.ManagedCertificateInsightDriver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.openshift.client.OpenShiftClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class ManagedCertificateInsightDriver_Factory
implements Factory<ManagedCertificateInsightDriver> {
    private final Provider<OpenShiftClient> kubernetesClientProvider;

    public ManagedCertificateInsightDriver_Factory(Provider<OpenShiftClient> kubernetesClientProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
    }

    public ManagedCertificateInsightDriver get() {
        return ManagedCertificateInsightDriver_Factory.newInstance((OpenShiftClient)this.kubernetesClientProvider.get());
    }

    public static ManagedCertificateInsightDriver_Factory create(Provider<OpenShiftClient> kubernetesClientProvider) {
        return new ManagedCertificateInsightDriver_Factory(kubernetesClientProvider);
    }

    public static ManagedCertificateInsightDriver newInstance(OpenShiftClient kubernetesClient) {
        return new ManagedCertificateInsightDriver(kubernetesClient);
    }
}

