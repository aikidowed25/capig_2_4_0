/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.InboundEventTrafficCheck;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InboundEventTrafficCheck_Factory
implements Factory<InboundEventTrafficCheck> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;

    public InboundEventTrafficCheck_Factory(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
    }

    public InboundEventTrafficCheck get() {
        return InboundEventTrafficCheck_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get());
    }

    public static InboundEventTrafficCheck_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider) {
        return new InboundEventTrafficCheck_Factory(metricsAggregatorProvider, telemetryLoggerProvider);
    }

    public static InboundEventTrafficCheck newInstance(MetricsAggregator metricsAggregator, InfraTelemetryPublisher telemetryLogger) {
        return new InboundEventTrafficCheck(metricsAggregator, telemetryLogger);
    }
}

