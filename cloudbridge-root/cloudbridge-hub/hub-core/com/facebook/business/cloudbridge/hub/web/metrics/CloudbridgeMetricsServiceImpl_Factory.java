/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.metrics;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsCollector;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsServiceImpl;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsTelemetryTransformer;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeMetricsServiceImpl_Factory
implements Factory<CloudbridgeMetricsServiceImpl> {
    private final Provider<CloudbridgeMetricsCollector> collectorProvider;
    private final Provider<CloudbridgeMetricsTelemetryTransformer> transformerProvider;
    private final Provider<TelemetryPublisher> publisherProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public CloudbridgeMetricsServiceImpl_Factory(Provider<CloudbridgeMetricsCollector> collectorProvider, Provider<CloudbridgeMetricsTelemetryTransformer> transformerProvider, Provider<TelemetryPublisher> publisherProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.collectorProvider = collectorProvider;
        this.transformerProvider = transformerProvider;
        this.publisherProvider = publisherProvider;
        this.scopesProvider = scopesProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.metricsProvider = metricsProvider;
    }

    public CloudbridgeMetricsServiceImpl get() {
        return CloudbridgeMetricsServiceImpl_Factory.newInstance((CloudbridgeMetricsCollector)this.collectorProvider.get(), (CloudbridgeMetricsTelemetryTransformer)this.transformerProvider.get(), (TelemetryPublisher)this.publisherProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static CloudbridgeMetricsServiceImpl_Factory create(Provider<CloudbridgeMetricsCollector> collectorProvider, Provider<CloudbridgeMetricsTelemetryTransformer> transformerProvider, Provider<TelemetryPublisher> publisherProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new CloudbridgeMetricsServiceImpl_Factory(collectorProvider, transformerProvider, publisherProvider, scopesProvider, configAccessorProvider, metricsProvider);
    }

    public static CloudbridgeMetricsServiceImpl newInstance(CloudbridgeMetricsCollector collector, CloudbridgeMetricsTelemetryTransformer transformer, TelemetryPublisher publisher, CloudBridgeScopes scopes, ConfigAccessor configAccessor, CloudbridgeMetrics metrics) {
        return new CloudbridgeMetricsServiceImpl(collector, transformer, publisher, scopes, configAccessor, metrics);
    }
}

