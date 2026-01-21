/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.BrowserEventsHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserEventsHandler_Factory
implements Factory<BrowserEventsHandler> {
    private final Provider<Meters> metersProvider;
    private final Provider<PipelineDispatcher> dispatcherProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AHPConfigFeatures> configFeaturesProvider;
    private final Provider<UserDataFieldProcessor> userDataFieldProcessorProvider;

    public BrowserEventsHandler_Factory(Provider<Meters> metersProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> configFeaturesProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider) {
        this.metersProvider = metersProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.metricsProvider = metricsProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.configFeaturesProvider = configFeaturesProvider;
        this.userDataFieldProcessorProvider = userDataFieldProcessorProvider;
    }

    public BrowserEventsHandler get() {
        return BrowserEventsHandler_Factory.newInstance((Meters)this.metersProvider.get(), (PipelineDispatcher)this.dispatcherProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (AHPConfigFeatures)this.configFeaturesProvider.get(), (UserDataFieldProcessor)this.userDataFieldProcessorProvider.get());
    }

    public static BrowserEventsHandler_Factory create(Provider<Meters> metersProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> configFeaturesProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider) {
        return new BrowserEventsHandler_Factory(metersProvider, dispatcherProvider, metricsProvider, dataSourceIdHelperProvider, clusterMetadataProvider, configFeaturesProvider, userDataFieldProcessorProvider);
    }

    public static BrowserEventsHandler newInstance(Meters meters, PipelineDispatcher dispatcher, CloudbridgeMetrics metrics, DataSourceIdHelper dataSourceIdHelper, ClusterMetadata clusterMetadata, AHPConfigFeatures configFeatures, UserDataFieldProcessor userDataFieldProcessor) {
        return new BrowserEventsHandler(meters, dispatcher, metrics, dataSourceIdHelper, clusterMetadata, configFeatures, userDataFieldProcessor);
    }
}

