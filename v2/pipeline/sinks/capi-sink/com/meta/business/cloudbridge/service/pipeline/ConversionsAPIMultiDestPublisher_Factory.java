/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dataplane.processors.AhIntegrityPayloadBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhProhibitedSourceBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnverifiedEventBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedDataFilteringProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedEventNameBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor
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
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.processors.AhIntegrityPayloadBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhProhibitedSourceBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnverifiedEventBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedDataFilteringProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedEventNameBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.meta.business.cloudbridge.service.pipeline.ConversionsAPIMultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiTestEventPublisher;
import com.meta.business.cloudbridge.service.pipeline.PipelineServiceCAPIPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConversionsAPIMultiDestPublisher_Factory
implements Factory<ConversionsAPIMultiDestPublisher> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineServiceCAPIPublisherFactory> factoryProvider;
    private final Provider<CloudbridgeMetrics> cbMetricsProvider;
    private final Provider<ConversionsApiTestEventPublisher> testEventPublisherProvider;
    private final Provider<AhSdkPipelineProcessor> ahSdkPipelineProcessorProvider;
    private final Provider<AhUnwantedDataFilteringProcessor> ahUnwantedDataFilteringProcessorProvider;
    private final Provider<AhProhibitedSourceBlockingProcessor> ahProhibitedSourceBlockingProcessorProvider;
    private final Provider<AhUnverifiedEventBlockingProcessor> ahUnverifiedEventBlockingProcessorProvider;
    private final Provider<AhUnwantedEventNameBlockingProcessor> ahUnwantedEventNameBlockingProcessorProvider;
    private final Provider<AhIntegrityPayloadBlockingProcessor> ahIntegrityPayloadBlockingProcessorProvider;
    private final Provider<CCRuleEvaluateProcessor> ccRuleEvaluateProcessorProvider;
    private final Provider<UserDataFieldProcessor> userDataFieldProcessorProvider;
    private final Provider<TextHasher> textHasherProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<SinkDataMapper> sinkDataMapperProvider;

    public ConversionsAPIMultiDestPublisher_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineServiceCAPIPublisherFactory> factoryProvider, Provider<CloudbridgeMetrics> cbMetricsProvider, Provider<ConversionsApiTestEventPublisher> testEventPublisherProvider, Provider<AhSdkPipelineProcessor> ahSdkPipelineProcessorProvider, Provider<AhUnwantedDataFilteringProcessor> ahUnwantedDataFilteringProcessorProvider, Provider<AhProhibitedSourceBlockingProcessor> ahProhibitedSourceBlockingProcessorProvider, Provider<AhUnverifiedEventBlockingProcessor> ahUnverifiedEventBlockingProcessorProvider, Provider<AhUnwantedEventNameBlockingProcessor> ahUnwantedEventNameBlockingProcessorProvider, Provider<AhIntegrityPayloadBlockingProcessor> ahIntegrityPayloadBlockingProcessorProvider, Provider<CCRuleEvaluateProcessor> ccRuleEvaluateProcessorProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider, Provider<TextHasher> textHasherProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<SinkDataMapper> sinkDataMapperProvider) {
        this.scopesProvider = scopesProvider;
        this.factoryProvider = factoryProvider;
        this.cbMetricsProvider = cbMetricsProvider;
        this.testEventPublisherProvider = testEventPublisherProvider;
        this.ahSdkPipelineProcessorProvider = ahSdkPipelineProcessorProvider;
        this.ahUnwantedDataFilteringProcessorProvider = ahUnwantedDataFilteringProcessorProvider;
        this.ahProhibitedSourceBlockingProcessorProvider = ahProhibitedSourceBlockingProcessorProvider;
        this.ahUnverifiedEventBlockingProcessorProvider = ahUnverifiedEventBlockingProcessorProvider;
        this.ahUnwantedEventNameBlockingProcessorProvider = ahUnwantedEventNameBlockingProcessorProvider;
        this.ahIntegrityPayloadBlockingProcessorProvider = ahIntegrityPayloadBlockingProcessorProvider;
        this.ccRuleEvaluateProcessorProvider = ccRuleEvaluateProcessorProvider;
        this.userDataFieldProcessorProvider = userDataFieldProcessorProvider;
        this.textHasherProvider = textHasherProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.sinkDataMapperProvider = sinkDataMapperProvider;
    }

    public ConversionsAPIMultiDestPublisher get() {
        return ConversionsAPIMultiDestPublisher_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineServiceCAPIPublisherFactory)this.factoryProvider.get(), (CloudbridgeMetrics)this.cbMetricsProvider.get(), (ConversionsApiTestEventPublisher)this.testEventPublisherProvider.get(), (AhSdkPipelineProcessor)this.ahSdkPipelineProcessorProvider.get(), (AhUnwantedDataFilteringProcessor)this.ahUnwantedDataFilteringProcessorProvider.get(), (AhProhibitedSourceBlockingProcessor)this.ahProhibitedSourceBlockingProcessorProvider.get(), (AhUnverifiedEventBlockingProcessor)this.ahUnverifiedEventBlockingProcessorProvider.get(), (AhUnwantedEventNameBlockingProcessor)this.ahUnwantedEventNameBlockingProcessorProvider.get(), (AhIntegrityPayloadBlockingProcessor)this.ahIntegrityPayloadBlockingProcessorProvider.get(), (CCRuleEvaluateProcessor)this.ccRuleEvaluateProcessorProvider.get(), (UserDataFieldProcessor)this.userDataFieldProcessorProvider.get(), (TextHasher)this.textHasherProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (SinkDataMapper)this.sinkDataMapperProvider.get());
    }

    public static ConversionsAPIMultiDestPublisher_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineServiceCAPIPublisherFactory> factoryProvider, Provider<CloudbridgeMetrics> cbMetricsProvider, Provider<ConversionsApiTestEventPublisher> testEventPublisherProvider, Provider<AhSdkPipelineProcessor> ahSdkPipelineProcessorProvider, Provider<AhUnwantedDataFilteringProcessor> ahUnwantedDataFilteringProcessorProvider, Provider<AhProhibitedSourceBlockingProcessor> ahProhibitedSourceBlockingProcessorProvider, Provider<AhUnverifiedEventBlockingProcessor> ahUnverifiedEventBlockingProcessorProvider, Provider<AhUnwantedEventNameBlockingProcessor> ahUnwantedEventNameBlockingProcessorProvider, Provider<AhIntegrityPayloadBlockingProcessor> ahIntegrityPayloadBlockingProcessorProvider, Provider<CCRuleEvaluateProcessor> ccRuleEvaluateProcessorProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider, Provider<TextHasher> textHasherProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<SinkDataMapper> sinkDataMapperProvider) {
        return new ConversionsAPIMultiDestPublisher_Factory(scopesProvider, factoryProvider, cbMetricsProvider, testEventPublisherProvider, ahSdkPipelineProcessorProvider, ahUnwantedDataFilteringProcessorProvider, ahProhibitedSourceBlockingProcessorProvider, ahUnverifiedEventBlockingProcessorProvider, ahUnwantedEventNameBlockingProcessorProvider, ahIntegrityPayloadBlockingProcessorProvider, ccRuleEvaluateProcessorProvider, userDataFieldProcessorProvider, textHasherProvider, ahpConfigFeaturesProvider, sinkDataMapperProvider);
    }

    public static ConversionsAPIMultiDestPublisher newInstance(CloudBridgeScopes scopes, PipelineServiceCAPIPublisherFactory factory, CloudbridgeMetrics cbMetrics, ConversionsApiTestEventPublisher testEventPublisher, AhSdkPipelineProcessor ahSdkPipelineProcessor, AhUnwantedDataFilteringProcessor ahUnwantedDataFilteringProcessor, AhProhibitedSourceBlockingProcessor ahProhibitedSourceBlockingProcessor, AhUnverifiedEventBlockingProcessor ahUnverifiedEventBlockingProcessor, AhUnwantedEventNameBlockingProcessor ahUnwantedEventNameBlockingProcessor, AhIntegrityPayloadBlockingProcessor ahIntegrityPayloadBlockingProcessor, CCRuleEvaluateProcessor ccRuleEvaluateProcessor, UserDataFieldProcessor userDataFieldProcessor, TextHasher textHasher, AHPConfigFeatures ahpConfigFeatures, SinkDataMapper sinkDataMapper) {
        return new ConversionsAPIMultiDestPublisher(scopes, factory, cbMetrics, testEventPublisher, ahSdkPipelineProcessor, ahUnwantedDataFilteringProcessor, ahProhibitedSourceBlockingProcessor, ahUnverifiedEventBlockingProcessor, ahUnwantedEventNameBlockingProcessor, ahIntegrityPayloadBlockingProcessor, ccRuleEvaluateProcessor, userDataFieldProcessor, textHasher, ahpConfigFeatures, sinkDataMapper);
    }
}

