/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceAudienceStorePublisherFactory
 *  com.meta.business.cloudbridge.service.pipeline.SinkDataMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.service.eventbridge.pipeline;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceAudienceStorePublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceStoreMultiDestPublisher_Factory
implements Factory<AudienceStoreMultiDestPublisher> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeMetrics> cbMetricsProvider;
    private final Provider<PipelineServiceAudienceStorePublisherFactory> factoryProvider;
    private final Provider<SinkDataMapper> sinkDataMapperProvider;

    public AudienceStoreMultiDestPublisher_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetrics> cbMetricsProvider, Provider<PipelineServiceAudienceStorePublisherFactory> factoryProvider, Provider<SinkDataMapper> sinkDataMapperProvider) {
        this.scopesProvider = scopesProvider;
        this.cbMetricsProvider = cbMetricsProvider;
        this.factoryProvider = factoryProvider;
        this.sinkDataMapperProvider = sinkDataMapperProvider;
    }

    public AudienceStoreMultiDestPublisher get() {
        return AudienceStoreMultiDestPublisher_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeMetrics)this.cbMetricsProvider.get(), (PipelineServiceAudienceStorePublisherFactory)this.factoryProvider.get(), (SinkDataMapper)this.sinkDataMapperProvider.get());
    }

    public static AudienceStoreMultiDestPublisher_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetrics> cbMetricsProvider, Provider<PipelineServiceAudienceStorePublisherFactory> factoryProvider, Provider<SinkDataMapper> sinkDataMapperProvider) {
        return new AudienceStoreMultiDestPublisher_Factory(scopesProvider, cbMetricsProvider, factoryProvider, sinkDataMapperProvider);
    }

    public static AudienceStoreMultiDestPublisher newInstance(CloudBridgeScopes scopes, CloudbridgeMetrics cbMetrics, PipelineServiceAudienceStorePublisherFactory factory, SinkDataMapper sinkDataMapper) {
        return new AudienceStoreMultiDestPublisher(scopes, cbMetrics, factory, sinkDataMapper);
    }
}

