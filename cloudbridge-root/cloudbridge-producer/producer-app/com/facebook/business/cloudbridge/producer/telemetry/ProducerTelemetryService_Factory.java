/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.producer.telemetry;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProviderList;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.producer.telemetry.ProducerTelemetryService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class ProducerTelemetryService_Factory
implements Factory<ProducerTelemetryService> {
    private final Provider<MetricsProviderList> metricProviderListProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public ProducerTelemetryService_Factory(Provider<MetricsProviderList> metricProviderListProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.metricProviderListProvider = metricProviderListProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public ProducerTelemetryService get() {
        return ProducerTelemetryService_Factory.newInstance((MetricsProviderList)this.metricProviderListProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static ProducerTelemetryService_Factory create(Provider<MetricsProviderList> metricProviderListProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new ProducerTelemetryService_Factory(metricProviderListProvider, metricsAggregatorProvider, clusterMetadataProvider);
    }

    public static ProducerTelemetryService newInstance(MetricsProviderList metricProviderList, MetricsAggregator metricsAggregator, ClusterMetadata clusterMetadata) {
        return new ProducerTelemetryService(metricProviderList, metricsAggregator, clusterMetadata);
    }
}

