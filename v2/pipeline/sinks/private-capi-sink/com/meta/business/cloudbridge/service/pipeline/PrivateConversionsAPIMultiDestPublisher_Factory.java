/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.meta.business.cloudbridge.service.pipeline.SinkDataMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServiceCAPIPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PrivateConversionsAPIMultiDestPublisher_Factory
implements Factory<PrivateConversionsAPIMultiDestPublisher> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PrivatePipelineServiceCAPIPublisherFactory> factoryProvider;
    private final Provider<CloudbridgeMetrics> cbMetricsProvider;
    private final Provider<UserDataFieldProcessor> userDataFieldProcessorProvider;
    private final Provider<TextHasher> textHasherProvider;
    private final Provider<SinkDataMapper> sinkDataMapperProvider;

    public PrivateConversionsAPIMultiDestPublisher_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PrivatePipelineServiceCAPIPublisherFactory> factoryProvider, Provider<CloudbridgeMetrics> cbMetricsProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider, Provider<TextHasher> textHasherProvider, Provider<SinkDataMapper> sinkDataMapperProvider) {
        this.scopesProvider = scopesProvider;
        this.factoryProvider = factoryProvider;
        this.cbMetricsProvider = cbMetricsProvider;
        this.userDataFieldProcessorProvider = userDataFieldProcessorProvider;
        this.textHasherProvider = textHasherProvider;
        this.sinkDataMapperProvider = sinkDataMapperProvider;
    }

    public PrivateConversionsAPIMultiDestPublisher get() {
        return PrivateConversionsAPIMultiDestPublisher_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PrivatePipelineServiceCAPIPublisherFactory)this.factoryProvider.get(), (CloudbridgeMetrics)this.cbMetricsProvider.get(), (UserDataFieldProcessor)this.userDataFieldProcessorProvider.get(), (TextHasher)this.textHasherProvider.get(), (SinkDataMapper)this.sinkDataMapperProvider.get());
    }

    public static PrivateConversionsAPIMultiDestPublisher_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PrivatePipelineServiceCAPIPublisherFactory> factoryProvider, Provider<CloudbridgeMetrics> cbMetricsProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider, Provider<TextHasher> textHasherProvider, Provider<SinkDataMapper> sinkDataMapperProvider) {
        return new PrivateConversionsAPIMultiDestPublisher_Factory(scopesProvider, factoryProvider, cbMetricsProvider, userDataFieldProcessorProvider, textHasherProvider, sinkDataMapperProvider);
    }

    public static PrivateConversionsAPIMultiDestPublisher newInstance(CloudBridgeScopes scopes, PrivatePipelineServiceCAPIPublisherFactory factory, CloudbridgeMetrics cbMetrics, UserDataFieldProcessor userDataFieldProcessor, TextHasher textHasher, SinkDataMapper sinkDataMapper) {
        return new PrivateConversionsAPIMultiDestPublisher(scopes, factory, cbMetrics, userDataFieldProcessor, textHasher, sinkDataMapper);
    }
}

