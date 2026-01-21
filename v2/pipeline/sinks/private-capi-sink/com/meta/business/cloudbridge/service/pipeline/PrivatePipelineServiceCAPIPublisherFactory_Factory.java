/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.meta.business.cloudbridge.service.pipeline.PartnerAgentService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServiceCAPIPublisherFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class PrivatePipelineServiceCAPIPublisherFactory_Factory
implements Factory<PrivatePipelineServiceCAPIPublisherFactory> {
    private final Provider<Counters> countersProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<QueueService> queueServiceProvider;
    private final Provider<WebClientFactory> webClientFactoryProvider;
    private final Provider<PartnerAgentService> partnerAgentServiceProvider;

    public PrivatePipelineServiceCAPIPublisherFactory_Factory(Provider<Counters> countersProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<ConfigDao> configDaoProvider, Provider<QueueService> queueServiceProvider, Provider<WebClientFactory> webClientFactoryProvider, Provider<PartnerAgentService> partnerAgentServiceProvider) {
        this.countersProvider = countersProvider;
        this.metricsProvider = metricsProvider;
        this.configDaoProvider = configDaoProvider;
        this.queueServiceProvider = queueServiceProvider;
        this.webClientFactoryProvider = webClientFactoryProvider;
        this.partnerAgentServiceProvider = partnerAgentServiceProvider;
    }

    public PrivatePipelineServiceCAPIPublisherFactory get() {
        return PrivatePipelineServiceCAPIPublisherFactory_Factory.newInstance((Counters)this.countersProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (ConfigDao)this.configDaoProvider.get(), (QueueService)this.queueServiceProvider.get(), (WebClientFactory)this.webClientFactoryProvider.get(), (PartnerAgentService)this.partnerAgentServiceProvider.get());
    }

    public static PrivatePipelineServiceCAPIPublisherFactory_Factory create(Provider<Counters> countersProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<ConfigDao> configDaoProvider, Provider<QueueService> queueServiceProvider, Provider<WebClientFactory> webClientFactoryProvider, Provider<PartnerAgentService> partnerAgentServiceProvider) {
        return new PrivatePipelineServiceCAPIPublisherFactory_Factory(countersProvider, metricsProvider, configDaoProvider, queueServiceProvider, webClientFactoryProvider, partnerAgentServiceProvider);
    }

    public static PrivatePipelineServiceCAPIPublisherFactory newInstance(Counters counters, CloudbridgeMetrics metrics, ConfigDao configDao, QueueService queueService, WebClientFactory webClientFactory, PartnerAgentService partnerAgentService) {
        return new PrivatePipelineServiceCAPIPublisherFactory(counters, metrics, configDao, queueService, webClientFactory, partnerAgentService);
    }
}

