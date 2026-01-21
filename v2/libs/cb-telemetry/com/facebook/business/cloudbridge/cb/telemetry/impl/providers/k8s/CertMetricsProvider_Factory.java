/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s;

import com.facebook.business.cloudbridge.cb.telemetry.drivers.CertificateInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.CertMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CertMetricsProvider_Factory
implements Factory<CertMetricsProvider> {
    private final Provider<CertificateInsightDriver> certificateInsightDriverProvider;

    public CertMetricsProvider_Factory(Provider<CertificateInsightDriver> certificateInsightDriverProvider) {
        this.certificateInsightDriverProvider = certificateInsightDriverProvider;
    }

    public CertMetricsProvider get() {
        return CertMetricsProvider_Factory.newInstance((CertificateInsightDriver)this.certificateInsightDriverProvider.get());
    }

    public static CertMetricsProvider_Factory create(Provider<CertificateInsightDriver> certificateInsightDriverProvider) {
        return new CertMetricsProvider_Factory(certificateInsightDriverProvider);
    }

    public static CertMetricsProvider newInstance(CertificateInsightDriver certificateInsightDriver) {
        return new CertMetricsProvider(certificateInsightDriver);
    }
}

