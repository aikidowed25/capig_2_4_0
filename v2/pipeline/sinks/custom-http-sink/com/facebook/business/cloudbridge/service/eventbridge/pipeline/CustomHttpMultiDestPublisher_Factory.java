/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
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
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceCustomHttpPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CustomHttpMultiDestPublisher_Factory
implements Factory<CustomHttpMultiDestPublisher> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeMetrics> cbMetricsProvider;
    private final Provider<PipelineServiceCustomHttpPublisherFactory> factoryProvider;
    private final Provider<SinkDataMapper> sinkDataMapperProvider;

    public CustomHttpMultiDestPublisher_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetrics> cbMetricsProvider, Provider<PipelineServiceCustomHttpPublisherFactory> factoryProvider, Provider<SinkDataMapper> sinkDataMapperProvider) {
        this.scopesProvider = scopesProvider;
        this.cbMetricsProvider = cbMetricsProvider;
        this.factoryProvider = factoryProvider;
        this.sinkDataMapperProvider = sinkDataMapperProvider;
    }

    public CustomHttpMultiDestPublisher get() {
        return CustomHttpMultiDestPublisher_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeMetrics)this.cbMetricsProvider.get(), (PipelineServiceCustomHttpPublisherFactory)this.factoryProvider.get(), (SinkDataMapper)this.sinkDataMapperProvider.get());
    }

    public static CustomHttpMultiDestPublisher_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetrics> cbMetricsProvider, Provider<PipelineServiceCustomHttpPublisherFactory> factoryProvider, Provider<SinkDataMapper> sinkDataMapperProvider) {
        return new CustomHttpMultiDestPublisher_Factory(scopesProvider, cbMetricsProvider, factoryProvider, sinkDataMapperProvider);
    }

    public static CustomHttpMultiDestPublisher newInstance(CloudBridgeScopes scopes, CloudbridgeMetrics cbMetrics, PipelineServiceCustomHttpPublisherFactory factory, SinkDataMapper sinkDataMapper) {
        return new CustomHttpMultiDestPublisher(scopes, cbMetrics, factory, sinkDataMapper);
    }
}

