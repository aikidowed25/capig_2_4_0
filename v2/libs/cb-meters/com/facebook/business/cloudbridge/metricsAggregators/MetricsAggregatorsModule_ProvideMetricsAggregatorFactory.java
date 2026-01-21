/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.metricsAggregators;

import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries.PrometheusQueries;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class MetricsAggregatorsModule_ProvideMetricsAggregatorFactory
implements Factory<MetricsAggregator> {
    private final MetricsAggregatorsModule module;
    private final Provider<Counters> countersProvider;
    private final Provider<PrometheusQueries> prometheusQueriesProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<EventMetricsService> eventMetricsServiceProvider;

    public MetricsAggregatorsModule_ProvideMetricsAggregatorFactory(MetricsAggregatorsModule module, Provider<Counters> countersProvider, Provider<PrometheusQueries> prometheusQueriesProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<EventMetricsService> eventMetricsServiceProvider) {
        this.module = module;
        this.countersProvider = countersProvider;
        this.prometheusQueriesProvider = prometheusQueriesProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.eventMetricsServiceProvider = eventMetricsServiceProvider;
    }

    public MetricsAggregator get() {
        return MetricsAggregatorsModule_ProvideMetricsAggregatorFactory.provideMetricsAggregator(this.module, (Counters)this.countersProvider.get(), (PrometheusQueries)this.prometheusQueriesProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (EventMetricsService)this.eventMetricsServiceProvider.get());
    }

    public static MetricsAggregatorsModule_ProvideMetricsAggregatorFactory create(MetricsAggregatorsModule module, Provider<Counters> countersProvider, Provider<PrometheusQueries> prometheusQueriesProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<EventMetricsService> eventMetricsServiceProvider) {
        return new MetricsAggregatorsModule_ProvideMetricsAggregatorFactory(module, countersProvider, prometheusQueriesProvider, clusterMetadataProvider, eventMetricsServiceProvider);
    }

    public static MetricsAggregator provideMetricsAggregator(MetricsAggregatorsModule instance, Counters counters, PrometheusQueries prometheusQueries, ClusterMetadata clusterMetadata, EventMetricsService eventMetricsService) {
        return (MetricsAggregator)Preconditions.checkNotNullFromProvides((Object)instance.provideMetricsAggregator(counters, prometheusQueries, clusterMetadata, eventMetricsService));
    }
}

