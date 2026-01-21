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

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.EventPublishErrorCodeProvider;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventPublishErrorCodeProvider_Factory
implements Factory<EventPublishErrorCodeProvider> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;

    public EventPublishErrorCodeProvider_Factory(Provider<MetricsAggregator> metricsAggregatorProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
    }

    public EventPublishErrorCodeProvider get() {
        return EventPublishErrorCodeProvider_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get());
    }

    public static EventPublishErrorCodeProvider_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider) {
        return new EventPublishErrorCodeProvider_Factory(metricsAggregatorProvider);
    }

    public static EventPublishErrorCodeProvider newInstance(MetricsAggregator metricsAggregator) {
        return new EventPublishErrorCodeProvider(metricsAggregator);
    }
}

