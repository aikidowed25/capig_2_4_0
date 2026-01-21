/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import com.meta.business.cloudbridge.service.pipeline.PipelineServiceCAPIPublisherFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class PipelineServiceCAPIPublisherFactory_Factory
implements Factory<PipelineServiceCAPIPublisherFactory> {
    private final Provider<Counters> countersProvider;
    private final Provider<PartnerAgentService> partnerAgentServiceProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<AHPConfigFeatures> configFeaturesProvider;
    private final Provider<QueueService> queueServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<String> capiBasePublisherPathProvider;
    private final Provider<Boolean> capiBasePublisherPathSslEnabledProvider;
    private final Provider<WebClientFactory> webClientFactoryProvider;

    public PipelineServiceCAPIPublisherFactory_Factory(Provider<Counters> countersProvider, Provider<PartnerAgentService> partnerAgentServiceProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<AHPConfigFeatures> configFeaturesProvider, Provider<QueueService> queueServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<String> capiBasePublisherPathProvider, Provider<Boolean> capiBasePublisherPathSslEnabledProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        this.countersProvider = countersProvider;
        this.partnerAgentServiceProvider = partnerAgentServiceProvider;
        this.metricsProvider = metricsProvider;
        this.dataDestDbDaoProvider = dataDestDbDaoProvider;
        this.flagsProvider = flagsProvider;
        this.configFeaturesProvider = configFeaturesProvider;
        this.queueServiceProvider = queueServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.capiBasePublisherPathProvider = capiBasePublisherPathProvider;
        this.capiBasePublisherPathSslEnabledProvider = capiBasePublisherPathSslEnabledProvider;
        this.webClientFactoryProvider = webClientFactoryProvider;
    }

    public PipelineServiceCAPIPublisherFactory get() {
        return PipelineServiceCAPIPublisherFactory_Factory.newInstance((Counters)this.countersProvider.get(), (PartnerAgentService)this.partnerAgentServiceProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (DataDestinationDbDaoCacheWrapper)this.dataDestDbDaoProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (AHPConfigFeatures)this.configFeaturesProvider.get(), (QueueService)this.queueServiceProvider.get(), (ConfigDao)this.configDaoProvider.get(), (String)this.capiBasePublisherPathProvider.get(), (Boolean)this.capiBasePublisherPathSslEnabledProvider.get(), (WebClientFactory)this.webClientFactoryProvider.get());
    }

    public static PipelineServiceCAPIPublisherFactory_Factory create(Provider<Counters> countersProvider, Provider<PartnerAgentService> partnerAgentServiceProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestDbDaoProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<AHPConfigFeatures> configFeaturesProvider, Provider<QueueService> queueServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<String> capiBasePublisherPathProvider, Provider<Boolean> capiBasePublisherPathSslEnabledProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        return new PipelineServiceCAPIPublisherFactory_Factory(countersProvider, partnerAgentServiceProvider, metricsProvider, dataDestDbDaoProvider, flagsProvider, configFeaturesProvider, queueServiceProvider, configDaoProvider, capiBasePublisherPathProvider, capiBasePublisherPathSslEnabledProvider, webClientFactoryProvider);
    }

    public static PipelineServiceCAPIPublisherFactory newInstance(Counters counters, PartnerAgentService partnerAgentService, CloudbridgeMetrics metrics, DataDestinationDbDaoCacheWrapper dataDestDbDao, CloudbridgeFlags flags, AHPConfigFeatures configFeatures, QueueService queueService, ConfigDao configDao, String capiBasePublisherPath, boolean capiBasePublisherPathSslEnabled, WebClientFactory webClientFactory) {
        return new PipelineServiceCAPIPublisherFactory(counters, partnerAgentService, metrics, dataDestDbDao, flags, configFeatures, queueService, configDao, capiBasePublisherPath, capiBasePublisherPathSslEnabled, webClientFactory);
    }
}

