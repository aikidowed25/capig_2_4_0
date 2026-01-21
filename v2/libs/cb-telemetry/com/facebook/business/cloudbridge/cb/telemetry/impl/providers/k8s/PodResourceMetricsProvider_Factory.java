/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.PodsMetricsDriver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s;

import com.facebook.business.cloudbridge.cb.telemetry.drivers.PodsMetricsDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.PodResourceMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PodResourceMetricsProvider_Factory
implements Factory<PodResourceMetricsProvider> {
    private final Provider<PodsMetricsDriver> podsMetricsDriverProvider;

    public PodResourceMetricsProvider_Factory(Provider<PodsMetricsDriver> podsMetricsDriverProvider) {
        this.podsMetricsDriverProvider = podsMetricsDriverProvider;
    }

    public PodResourceMetricsProvider get() {
        return PodResourceMetricsProvider_Factory.newInstance((PodsMetricsDriver)this.podsMetricsDriverProvider.get());
    }

    public static PodResourceMetricsProvider_Factory create(Provider<PodsMetricsDriver> podsMetricsDriverProvider) {
        return new PodResourceMetricsProvider_Factory(podsMetricsDriverProvider);
    }

    public static PodResourceMetricsProvider newInstance(PodsMetricsDriver podsMetricsDriver) {
        return new PodResourceMetricsProvider(podsMetricsDriver);
    }
}

