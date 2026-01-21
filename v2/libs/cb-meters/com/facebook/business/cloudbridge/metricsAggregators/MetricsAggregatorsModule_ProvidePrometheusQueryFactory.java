/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.metricsAggregators;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientCacheWrapper;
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
public final class MetricsAggregatorsModule_ProvidePrometheusQueryFactory
implements Factory<PrometheusQueries> {
    private final MetricsAggregatorsModule module;
    private final Provider<PrometheusClientCacheWrapper> prometheusClientProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public MetricsAggregatorsModule_ProvidePrometheusQueryFactory(MetricsAggregatorsModule module, Provider<PrometheusClientCacheWrapper> prometheusClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.module = module;
        this.prometheusClientProvider = prometheusClientProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public PrometheusQueries get() {
        return MetricsAggregatorsModule_ProvidePrometheusQueryFactory.providePrometheusQuery(this.module, (PrometheusClientCacheWrapper)this.prometheusClientProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static MetricsAggregatorsModule_ProvidePrometheusQueryFactory create(MetricsAggregatorsModule module, Provider<PrometheusClientCacheWrapper> prometheusClientProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new MetricsAggregatorsModule_ProvidePrometheusQueryFactory(module, prometheusClientProvider, clusterMetadataProvider);
    }

    public static PrometheusQueries providePrometheusQuery(MetricsAggregatorsModule instance, PrometheusClientCacheWrapper prometheusClient, ClusterMetadata clusterMetadata) {
        return (PrometheusQueries)Preconditions.checkNotNullFromProvides((Object)instance.providePrometheusQuery(prometheusClient, clusterMetadata));
    }
}

