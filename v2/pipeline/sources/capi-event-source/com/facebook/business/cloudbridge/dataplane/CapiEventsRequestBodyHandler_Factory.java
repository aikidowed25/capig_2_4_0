/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher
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
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dataplane.CapiEventsRequestBodyHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapiEventsRequestBodyHandler_Factory
implements Factory<CapiEventsRequestBodyHandler> {
    private final Provider<Meters> metersProvider;
    private final Provider<PipelineDispatcher> dispatcherProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AhSdkApiVersioningHelper> versioningHelperProvider;
    private final Provider<TextHasher> textHasherProvider;
    private final Provider<UserDataFieldProcessor> userDataFieldProcessorProvider;

    public CapiEventsRequestBodyHandler_Factory(Provider<Meters> metersProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AhSdkApiVersioningHelper> versioningHelperProvider, Provider<TextHasher> textHasherProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider) {
        this.metersProvider = metersProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.scopesProvider = scopesProvider;
        this.metricsProvider = metricsProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.versioningHelperProvider = versioningHelperProvider;
        this.textHasherProvider = textHasherProvider;
        this.userDataFieldProcessorProvider = userDataFieldProcessorProvider;
    }

    public CapiEventsRequestBodyHandler get() {
        return CapiEventsRequestBodyHandler_Factory.newInstance((Meters)this.metersProvider.get(), (PipelineDispatcher)this.dispatcherProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (AhSdkApiVersioningHelper)this.versioningHelperProvider.get(), (TextHasher)this.textHasherProvider.get(), (UserDataFieldProcessor)this.userDataFieldProcessorProvider.get());
    }

    public static CapiEventsRequestBodyHandler_Factory create(Provider<Meters> metersProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AhSdkApiVersioningHelper> versioningHelperProvider, Provider<TextHasher> textHasherProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider) {
        return new CapiEventsRequestBodyHandler_Factory(metersProvider, dispatcherProvider, scopesProvider, metricsProvider, dataSourceIdHelperProvider, clusterMetadataProvider, versioningHelperProvider, textHasherProvider, userDataFieldProcessorProvider);
    }

    public static CapiEventsRequestBodyHandler newInstance(Meters meters, PipelineDispatcher dispatcher, CloudBridgeScopes scopes, CloudbridgeMetrics metrics, DataSourceIdHelper dataSourceIdHelper, ClusterMetadata clusterMetadata, AhSdkApiVersioningHelper versioningHelper, TextHasher textHasher, UserDataFieldProcessor userDataFieldProcessor) {
        return new CapiEventsRequestBodyHandler(meters, dispatcher, scopes, metrics, dataSourceIdHelper, clusterMetadata, versioningHelper, textHasher, userDataFieldProcessor);
    }
}

