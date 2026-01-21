/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.metrics;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsCollector;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeMetricsCollector_Factory
implements Factory<CloudbridgeMetricsCollector> {
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public CloudbridgeMetricsCollector_Factory(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.flagsProvider = flagsProvider;
        this.metricsProvider = metricsProvider;
    }

    public CloudbridgeMetricsCollector get() {
        return CloudbridgeMetricsCollector_Factory.newInstance((MetricsAggregator)this.metricsAggregatorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static CloudbridgeMetricsCollector_Factory create(Provider<MetricsAggregator> metricsAggregatorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new CloudbridgeMetricsCollector_Factory(metricsAggregatorProvider, clusterMetadataProvider, flagsProvider, metricsProvider);
    }

    public static CloudbridgeMetricsCollector newInstance(MetricsAggregator metricsAggregator, ClusterMetadata clusterMetadata, CloudbridgeFlags flags, CloudbridgeMetrics metrics) {
        return new CloudbridgeMetricsCollector(metricsAggregator, clusterMetadata, flags, metrics);
    }
}

