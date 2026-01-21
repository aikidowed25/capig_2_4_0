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

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.IngressCertificateInsightDriver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.openshift.client.OpenShiftClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class IngressCertificateInsightDriver_Factory
implements Factory<IngressCertificateInsightDriver> {
    private final Provider<OpenShiftClient> kubernetesClientProvider;

    public IngressCertificateInsightDriver_Factory(Provider<OpenShiftClient> kubernetesClientProvider) {
        this.kubernetesClientProvider = kubernetesClientProvider;
    }

    public IngressCertificateInsightDriver get() {
        return IngressCertificateInsightDriver_Factory.newInstance((OpenShiftClient)this.kubernetesClientProvider.get());
    }

    public static IngressCertificateInsightDriver_Factory create(Provider<OpenShiftClient> kubernetesClientProvider) {
        return new IngressCertificateInsightDriver_Factory(kubernetesClientProvider);
    }

    public static IngressCertificateInsightDriver newInstance(OpenShiftClient kubernetesClient) {
        return new IngressCertificateInsightDriver(kubernetesClient);
    }
}

