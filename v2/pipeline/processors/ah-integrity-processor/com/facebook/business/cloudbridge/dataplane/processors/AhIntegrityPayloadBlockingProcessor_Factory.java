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

import com.facebook.business.cloudbridge.dataplane.processors.AhIntegrityPayloadBlockingProcessor;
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
public final class AhIntegrityPayloadBlockingProcessor_Factory
implements Factory<AhIntegrityPayloadBlockingProcessor> {
    private final Provider<Counters> countersProvider;
    private final Provider<AhintegrityProcessorUtil> ahIntegrityProcessorUtilProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public AhIntegrityPayloadBlockingProcessor_Factory(Provider<Counters> countersProvider, Provider<AhintegrityProcessorUtil> ahIntegrityProcessorUtilProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.countersProvider = countersProvider;
        this.ahIntegrityProcessorUtilProvider = ahIntegrityProcessorUtilProvider;
        this.metricsProvider = metricsProvider;
    }

    public AhIntegrityPayloadBlockingProcessor get() {
        return AhIntegrityPayloadBlockingProcessor_Factory.newInstance((Counters)this.countersProvider.get(), (AhintegrityProcessorUtil)this.ahIntegrityProcessorUtilProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static AhIntegrityPayloadBlockingProcessor_Factory create(Provider<Counters> countersProvider, Provider<AhintegrityProcessorUtil> ahIntegrityProcessorUtilProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new AhIntegrityPayloadBlockingProcessor_Factory(countersProvider, ahIntegrityProcessorUtilProvider, metricsProvider);
    }

    public static AhIntegrityPayloadBlockingProcessor newInstance(Counters counters, AhintegrityProcessorUtil ahIntegrityProcessorUtil, CloudbridgeMetrics metrics) {
        return new AhIntegrityPayloadBlockingProcessor(counters, ahIntegrityProcessorUtil, metrics);
    }
}

