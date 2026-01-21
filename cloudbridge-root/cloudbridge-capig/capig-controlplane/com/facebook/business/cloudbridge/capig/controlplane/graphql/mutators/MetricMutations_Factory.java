/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.MetricMutations;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MetricMutations_Factory
implements Factory<MetricMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<CloudbridgeFlags> cloudbridgeFlagsProvider;

    public MetricMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<CloudbridgeFlags> cloudbridgeFlagsProvider) {
        this.scopesProvider = scopesProvider;
        this.metricsProvider = metricsProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.cloudbridgeFlagsProvider = cloudbridgeFlagsProvider;
    }

    public MetricMutations get() {
        return MetricMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (CloudbridgeFlags)this.cloudbridgeFlagsProvider.get());
    }

    public static MetricMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<CloudbridgeFlags> cloudbridgeFlagsProvider) {
        return new MetricMutations_Factory(scopesProvider, metricsProvider, telemetryLoggerProvider, cloudbridgeFlagsProvider);
    }

    public static MetricMutations newInstance(CloudBridgeScopes scopes, CloudbridgeMetrics metrics2, InfraTelemetryPublisher telemetryLogger, CloudbridgeFlags cloudbridgeFlags) {
        return new MetricMutations(scopes, metrics2, telemetryLogger, cloudbridgeFlags);
    }
}

