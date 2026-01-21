/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.AhUnverifiedEventBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhUnverifiedEventBlockingProcessor_Factory
implements Factory<AhUnverifiedEventBlockingProcessor> {
    private final Provider<Counters> countersProvider;
    private final Provider<AhintegrityProcessorUtil> ahintegrityProcessorUtilProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public AhUnverifiedEventBlockingProcessor_Factory(Provider<Counters> countersProvider, Provider<AhintegrityProcessorUtil> ahintegrityProcessorUtilProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.countersProvider = countersProvider;
        this.ahintegrityProcessorUtilProvider = ahintegrityProcessorUtilProvider;
        this.metricsProvider = metricsProvider;
    }

    public AhUnverifiedEventBlockingProcessor get() {
        return AhUnverifiedEventBlockingProcessor_Factory.newInstance((Counters)this.countersProvider.get(), (AhintegrityProcessorUtil)this.ahintegrityProcessorUtilProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static AhUnverifiedEventBlockingProcessor_Factory create(Provider<Counters> countersProvider, Provider<AhintegrityProcessorUtil> ahintegrityProcessorUtilProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new AhUnverifiedEventBlockingProcessor_Factory(countersProvider, ahintegrityProcessorUtilProvider, metricsProvider);
    }

    public static AhUnverifiedEventBlockingProcessor newInstance(Counters counters, AhintegrityProcessorUtil ahintegrityProcessorUtil, CloudbridgeMetrics metrics) {
        return new AhUnverifiedEventBlockingProcessor(counters, ahintegrityProcessorUtil, metrics);
    }
}

