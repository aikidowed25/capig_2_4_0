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

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventCountProvider;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventCountProvider_Factory
implements Factory<EventCountProvider> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;

    public EventCountProvider_Factory(Provider<MetricsAggregator> metricsAggregatorProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
    }

    public EventCountProvider get() {
        return EventCountProvider_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get());
    }

    public static EventCountProvider_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider) {
        return new EventCountProvider_Factory(metricsAggregatorProvider);
    }

    public static EventCountProvider newInstance(MetricsAggregator metricsAggregator) {
        return new EventCountProvider(metricsAggregator);
    }
}

