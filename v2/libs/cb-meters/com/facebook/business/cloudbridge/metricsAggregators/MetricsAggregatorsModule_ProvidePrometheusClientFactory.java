/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.metricsAggregators;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientCacheWrapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class MetricsAggregatorsModule_ProvidePrometheusClientFactory
implements Factory<PrometheusClientCacheWrapper> {
    private final MetricsAggregatorsModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<WebClientFactory> webClientFactoryProvider;

    public MetricsAggregatorsModule_ProvidePrometheusClientFactory(MetricsAggregatorsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.webClientFactoryProvider = webClientFactoryProvider;
    }

    public PrometheusClientCacheWrapper get() {
        return MetricsAggregatorsModule_ProvidePrometheusClientFactory.providePrometheusClient(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), (WebClientFactory)this.webClientFactoryProvider.get());
    }

    public static MetricsAggregatorsModule_ProvidePrometheusClientFactory create(MetricsAggregatorsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        return new MetricsAggregatorsModule_ProvidePrometheusClientFactory(module, clusterMetadataProvider, webClientFactoryProvider);
    }

    public static PrometheusClientCacheWrapper providePrometheusClient(MetricsAggregatorsModule instance, ClusterMetadata clusterMetadata, WebClientFactory webClientFactory) {
        return (PrometheusClientCacheWrapper)Preconditions.checkNotNullFromProvides((Object)instance.providePrometheusClient(clusterMetadata, webClientFactory));
    }
}

