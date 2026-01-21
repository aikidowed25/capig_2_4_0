/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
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
import com.facebook.business.cloudbridge.dataplane.ImagePixelRequestParamsHandler;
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
public final class ImagePixelRequestParamsHandler_Factory
implements Factory<ImagePixelRequestParamsHandler> {
    private final Provider<Meters> metersProvider;
    private final Provider<PipelineDispatcher> dispatcherProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<UserDataFieldProcessor> userDataFieldProcessorProvider;

    public ImagePixelRequestParamsHandler_Factory(Provider<Meters> metersProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider) {
        this.metersProvider = metersProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.metricsProvider = metricsProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.userDataFieldProcessorProvider = userDataFieldProcessorProvider;
    }

    public ImagePixelRequestParamsHandler get() {
        return ImagePixelRequestParamsHandler_Factory.newInstance((Meters)this.metersProvider.get(), (PipelineDispatcher)this.dispatcherProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (UserDataFieldProcessor)this.userDataFieldProcessorProvider.get());
    }

    public static ImagePixelRequestParamsHandler_Factory create(Provider<Meters> metersProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider) {
        return new ImagePixelRequestParamsHandler_Factory(metersProvider, dispatcherProvider, metricsProvider, dataSourceIdHelperProvider, clusterMetadataProvider, userDataFieldProcessorProvider);
    }

    public static ImagePixelRequestParamsHandler newInstance(Meters meters, PipelineDispatcher dispatcher, CloudbridgeMetrics metrics, DataSourceIdHelper dataSourceIdHelper, ClusterMetadata clusterMetadata, UserDataFieldProcessor userDataFieldProcessor) {
        return new ImagePixelRequestParamsHandler(meters, dispatcher, metrics, dataSourceIdHelper, clusterMetadata, userDataFieldProcessor);
    }
}

