/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s;

import com.facebook.business.cloudbridge.cb.telemetry.impl.drivers.HelmMetricsInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.HelmMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HelmMetricsProvider_Factory
implements Factory<HelmMetricsProvider> {
    private final Provider<HelmMetricsInsightDriver> helmMetricsInsightDriverProvider;

    public HelmMetricsProvider_Factory(Provider<HelmMetricsInsightDriver> helmMetricsInsightDriverProvider) {
        this.helmMetricsInsightDriverProvider = helmMetricsInsightDriverProvider;
    }

    public HelmMetricsProvider get() {
        return HelmMetricsProvider_Factory.newInstance((HelmMetricsInsightDriver)this.helmMetricsInsightDriverProvider.get());
    }

    public static HelmMetricsProvider_Factory create(Provider<HelmMetricsInsightDriver> helmMetricsInsightDriverProvider) {
        return new HelmMetricsProvider_Factory(helmMetricsInsightDriverProvider);
    }

    public static HelmMetricsProvider newInstance(HelmMetricsInsightDriver helmMetricsInsightDriver) {
        return new HelmMetricsProvider(helmMetricsInsightDriver);
    }
}

