/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.EventHandlerUtils;
import com.facebook.business.cloudbridge.dataplane.QueueConsumerHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class QueueConsumerHandler_Factory
implements Factory<QueueConsumerHandler> {
    private final Provider<Counters> countersProvider;
    private final Provider<QueueService> queueServiceProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<PipelineDispatcher> dispatcherProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<EventHandlerUtils> eventHandlerUtilsProvider;

    public QueueConsumerHandler_Factory(Provider<Counters> countersProvider, Provider<QueueService> queueServiceProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<EventHandlerUtils> eventHandlerUtilsProvider) {
        this.countersProvider = countersProvider;
        this.queueServiceProvider = queueServiceProvider;
        this.metricsProvider = metricsProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.eventHandlerUtilsProvider = eventHandlerUtilsProvider;
    }

    public QueueConsumerHandler get() {
        return QueueConsumerHandler_Factory.newInstance((Counters)this.countersProvider.get(), (QueueService)this.queueServiceProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (PipelineDispatcher)this.dispatcherProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (EventHandlerUtils)this.eventHandlerUtilsProvider.get());
    }

    public static QueueConsumerHandler_Factory create(Provider<Counters> countersProvider, Provider<QueueService> queueServiceProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<EventHandlerUtils> eventHandlerUtilsProvider) {
        return new QueueConsumerHandler_Factory(countersProvider, queueServiceProvider, metricsProvider, dispatcherProvider, dataSourceIdHelperProvider, clusterMetadataProvider, eventHandlerUtilsProvider);
    }

    public static QueueConsumerHandler newInstance(Counters counters, QueueService queueService, CloudbridgeMetrics metrics, PipelineDispatcher dispatcher, DataSourceIdHelper dataSourceIdHelper, ClusterMetadata clusterMetadata, EventHandlerUtils eventHandlerUtils) {
        return new QueueConsumerHandler(counters, queueService, metrics, dispatcher, dataSourceIdHelper, clusterMetadata, eventHandlerUtils);
    }
}

