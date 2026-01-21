/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.AhpEventCountProvider;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhpEventCountProvider_Factory
implements Factory<AhpEventCountProvider> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;

    public AhpEventCountProvider_Factory(Provider<MetricsAggregator> metricsAggregatorProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
    }

    public AhpEventCountProvider get() {
        return AhpEventCountProvider_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get());
    }

    public static AhpEventCountProvider_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider) {
        return new AhpEventCountProvider_Factory(metricsAggregatorProvider);
    }

    public static AhpEventCountProvider newInstance(MetricsAggregator metricsAggregator) {
        return new AhpEventCountProvider(metricsAggregator);
    }
}

