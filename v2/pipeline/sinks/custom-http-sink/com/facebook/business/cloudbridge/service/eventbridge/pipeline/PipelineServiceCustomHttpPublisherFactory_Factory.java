/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceCustomHttpPublisherFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class PipelineServiceCustomHttpPublisherFactory_Factory
implements Factory<PipelineServiceCustomHttpPublisherFactory> {
    private final Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider;
    private final Provider<Counters> countersProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<ClusterSecretServiceCacheWrapper> secretServiceProvider;
    private final Provider<EventCustomSchemaParser> eventCustomSchemaParserProvider;
    private final Provider<WebRequestScreener> webRequestScreenerProvider;
    private final Provider<WebClientFactory> webClientFactoryProvider;

    public PipelineServiceCustomHttpPublisherFactory_Factory(Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider, Provider<Counters> countersProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<ClusterSecretServiceCacheWrapper> secretServiceProvider, Provider<EventCustomSchemaParser> eventCustomSchemaParserProvider, Provider<WebRequestScreener> webRequestScreenerProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        this.dataDestDbDaoProvider = dataDestDbDaoProvider;
        this.countersProvider = countersProvider;
        this.flagsProvider = flagsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.metricsProvider = metricsProvider;
        this.secretServiceProvider = secretServiceProvider;
        this.eventCustomSchemaParserProvider = eventCustomSchemaParserProvider;
        this.webRequestScreenerProvider = webRequestScreenerProvider;
        this.webClientFactoryProvider = webClientFactoryProvider;
    }

    public PipelineServiceCustomHttpPublisherFactory get() {
        return PipelineServiceCustomHttpPublisherFactory_Factory.newInstance((DataDestinationDbDaoCacheWrapper)this.dataDestDbDaoProvider.get(), (Counters)this.countersProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (ClusterSecretServiceCacheWrapper)this.secretServiceProvider.get(), (EventCustomSchemaParser)this.eventCustomSchemaParserProvider.get(), (WebRequestScreener)this.webRequestScreenerProvider.get(), (WebClientFactory)this.webClientFactoryProvider.get());
    }

    public static PipelineServiceCustomHttpPublisherFactory_Factory create(Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider, Provider<Counters> countersProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<ClusterSecretServiceCacheWrapper> secretServiceProvider, Provider<EventCustomSchemaParser> eventCustomSchemaParserProvider, Provider<WebRequestScreener> webRequestScreenerProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        return new PipelineServiceCustomHttpPublisherFactory_Factory(dataDestDbDaoProvider, countersProvider, flagsProvider, clusterMetadataProvider, metricsProvider, secretServiceProvider, eventCustomSchemaParserProvider, webRequestScreenerProvider, webClientFactoryProvider);
    }

    public static PipelineServiceCustomHttpPublisherFactory newInstance(DataDestinationDbDaoCacheWrapper dataDestDbDao, Counters counters, CloudbridgeFlags flags, ClusterMetadata clusterMetadata, CloudbridgeMetrics metrics, ClusterSecretServiceCacheWrapper secretService, EventCustomSchemaParser eventCustomSchemaParser, WebRequestScreener webRequestScreener, WebClientFactory webClientFactory) {
        return new PipelineServiceCustomHttpPublisherFactory(dataDestDbDao, counters, flags, clusterMetadata, metrics, secretService, eventCustomSchemaParser, webRequestScreener, webClientFactory);
    }
}

