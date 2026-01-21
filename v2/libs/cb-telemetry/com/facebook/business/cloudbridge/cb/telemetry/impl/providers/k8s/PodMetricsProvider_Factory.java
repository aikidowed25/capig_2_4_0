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
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.k8s.PodMetricsProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PodMetricsProvider_Factory
implements Factory<PodMetricsProvider> {
    private final Provider<PodsMetricsDriver> podsMetricsDriverProvider;

    public PodMetricsProvider_Factory(Provider<PodsMetricsDriver> podsMetricsDriverProvider) {
        this.podsMetricsDriverProvider = podsMetricsDriverProvider;
    }

    public PodMetricsProvider get() {
        return PodMetricsProvider_Factory.newInstance((PodsMetricsDriver)this.podsMetricsDriverProvider.get());
    }

    public static PodMetricsProvider_Factory create(Provider<PodsMetricsDriver> podsMetricsDriverProvider) {
        return new PodMetricsProvider_Factory(podsMetricsDriverProvider);
    }

    public static PodMetricsProvider newInstance(PodsMetricsDriver podsMetricsDriver) {
        return new PodMetricsProvider(podsMetricsDriver);
    }
}

