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

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventBreakdownProvider;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventBreakdownProvider_Factory
implements Factory<EventBreakdownProvider> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;

    public EventBreakdownProvider_Factory(Provider<MetricsAggregator> metricsAggregatorProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
    }

    public EventBreakdownProvider get() {
        return EventBreakdownProvider_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get());
    }

    public static EventBreakdownProvider_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider) {
        return new EventBreakdownProvider_Factory(metricsAggregatorProvider);
    }

    public static EventBreakdownProvider newInstance(MetricsAggregator metricsAggregator) {
        return new EventBreakdownProvider(metricsAggregator);
    }
}

