/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics;

import com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics.EventMetricsHandler;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventMetricsHandler_Factory
implements Factory<EventMetricsHandler> {
    private final Provider<Counters> countersProvider;

    public EventMetricsHandler_Factory(Provider<Counters> countersProvider) {
        this.countersProvider = countersProvider;
    }

    public EventMetricsHandler get() {
        return EventMetricsHandler_Factory.newInstance((Counters)this.countersProvider.get());
    }

    public static EventMetricsHandler_Factory create(Provider<Counters> countersProvider) {
        return new EventMetricsHandler_Factory(countersProvider);
    }

    public static EventMetricsHandler newInstance(Counters counters) {
        return new EventMetricsHandler(counters);
    }
}

