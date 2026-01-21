/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl;

import com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.TelemetryModule;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.IngressCertificateInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.ManagedCertificateInsightDriver;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TelemetryModule_ProvidesCertificateInsightDriverFactory
implements Factory<CertificateInsightDriver> {
    private final TelemetryModule module;
    private final Provider<IngressCertificateInsightDriver> ingressCertificateInsightDriverProvider;
    private final Provider<ManagedCertificateInsightDriver> managedCertificateInsightDriverProvider;
    private final Provider<CertificateInsightDriver> lcsCertificateInsightDriverProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public TelemetryModule_ProvidesCertificateInsightDriverFactory(TelemetryModule module, Provider<IngressCertificateInsightDriver> ingressCertificateInsightDriverProvider, Provider<ManagedCertificateInsightDriver> managedCertificateInsightDriverProvider, Provider<CertificateInsightDriver> lcsCertificateInsightDriverProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.ingressCertificateInsightDriverProvider = ingressCertificateInsightDriverProvider;
        this.managedCertificateInsightDriverProvider = managedCertificateInsightDriverProvider;
        this.lcsCertificateInsightDriverProvider = lcsCertificateInsightDriverProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CertificateInsightDriver get() {
        return TelemetryModule_ProvidesCertificateInsightDriverFactory.providesCertificateInsightDriver(this.module, this.ingressCertificateInsightDriverProvider, this.managedCertificateInsightDriverProvider, this.lcsCertificateInsightDriverProvider, (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static TelemetryModule_ProvidesCertificateInsightDriverFactory create(TelemetryModule module, Provider<IngressCertificateInsightDriver> ingressCertificateInsightDriverProvider, Provider<ManagedCertificateInsightDriver> managedCertificateInsightDriverProvider, Provider<CertificateInsightDriver> lcsCertificateInsightDriverProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new TelemetryModule_ProvidesCertificateInsightDriverFactory(module, ingressCertificateInsightDriverProvider, managedCertificateInsightDriverProvider, lcsCertificateInsightDriverProvider, clusterMetadataProvider);
    }

    public static CertificateInsightDriver providesCertificateInsightDriver(TelemetryModule instance, Provider<IngressCertificateInsightDriver> ingressCertificateInsightDriver, Provider<ManagedCertificateInsightDriver> managedCertificateInsightDriver, Provider<CertificateInsightDriver> lcsCertificateInsightDriver, ClusterMetadata clusterMetadata) {
        return (CertificateInsightDriver)Preconditions.checkNotNullFromProvides((Object)instance.providesCertificateInsightDriver(ingressCertificateInsightDriver, managedCertificateInsightDriver, lcsCertificateInsightDriver, clusterMetadata));
    }
}

