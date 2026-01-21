/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder
 *  com.facebook.business.cloudbridge.dataplane.QueueConsumerHandler
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineSink
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.meta.business.pipeline.core.PipelineService
 *  dagger.Lazy
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.DoubleCheck
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.Router
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder;
import com.facebook.business.cloudbridge.dataplane.DataPlaneVerticle;
import com.facebook.business.cloudbridge.dataplane.QueueConsumerHandler;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineEmitter;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopic;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.PipelineSink;
import com.facebook.business.pipeline.api.PipelineSource;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.meta.business.pipeline.core.PipelineService;
import dagger.Lazy;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.Router;
import java.util.List;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class DataPlaneVerticle_Factory
implements Factory<DataPlaneVerticle> {
    private final Provider<List<PipelineSource>> sourcesProvider;
    private final Provider<List<PreProcessingPipelineObserver>> observersProvider;
    private final Provider<List<PipelineProcessor>> processorsProvider;
    private final Provider<List<PipelineSink>> sinksProvider;
    private final Provider<KinesisPipelineEmitter> kinesisPipelineEmitterProvider;
    private final Provider<KinesisPipelineImplTopic> kinesisPipelineImplTopicProvider;
    private final Provider<PipelineService> pipelineServiceProvider;
    private final Provider<QueueConsumerHandler> queueConsumerHandlerProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<OpenApiRouteBuilder> openApiRouteBuilderProvider;
    private final Provider<Router> routerProvider;

    public DataPlaneVerticle_Factory(Provider<List<PipelineSource>> sourcesProvider, Provider<List<PreProcessingPipelineObserver>> observersProvider, Provider<List<PipelineProcessor>> processorsProvider, Provider<List<PipelineSink>> sinksProvider, Provider<KinesisPipelineEmitter> kinesisPipelineEmitterProvider, Provider<KinesisPipelineImplTopic> kinesisPipelineImplTopicProvider, Provider<PipelineService> pipelineServiceProvider, Provider<QueueConsumerHandler> queueConsumerHandlerProvider, Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<OpenApiRouteBuilder> openApiRouteBuilderProvider, Provider<Router> routerProvider) {
        this.sourcesProvider = sourcesProvider;
        this.observersProvider = observersProvider;
        this.processorsProvider = processorsProvider;
        this.sinksProvider = sinksProvider;
        this.kinesisPipelineEmitterProvider = kinesisPipelineEmitterProvider;
        this.kinesisPipelineImplTopicProvider = kinesisPipelineImplTopicProvider;
        this.pipelineServiceProvider = pipelineServiceProvider;
        this.queueConsumerHandlerProvider = queueConsumerHandlerProvider;
        this.configDaoProvider = configDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.openApiRouteBuilderProvider = openApiRouteBuilderProvider;
        this.routerProvider = routerProvider;
    }

    public DataPlaneVerticle get() {
        return DataPlaneVerticle_Factory.newInstance((List)this.sourcesProvider.get(), (List)this.observersProvider.get(), (List)this.processorsProvider.get(), (List)this.sinksProvider.get(), (Lazy<KinesisPipelineEmitter>)DoubleCheck.lazy(this.kinesisPipelineEmitterProvider), (Lazy<KinesisPipelineImplTopic>)DoubleCheck.lazy(this.kinesisPipelineImplTopicProvider), (PipelineService)this.pipelineServiceProvider.get(), (QueueConsumerHandler)this.queueConsumerHandlerProvider.get(), (ConfigDao)this.configDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (OpenApiRouteBuilder)this.openApiRouteBuilderProvider.get(), (Router)this.routerProvider.get());
    }

    public static DataPlaneVerticle_Factory create(Provider<List<PipelineSource>> sourcesProvider, Provider<List<PreProcessingPipelineObserver>> observersProvider, Provider<List<PipelineProcessor>> processorsProvider, Provider<List<PipelineSink>> sinksProvider, Provider<KinesisPipelineEmitter> kinesisPipelineEmitterProvider, Provider<KinesisPipelineImplTopic> kinesisPipelineImplTopicProvider, Provider<PipelineService> pipelineServiceProvider, Provider<QueueConsumerHandler> queueConsumerHandlerProvider, Provider<ConfigDao> configDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<OpenApiRouteBuilder> openApiRouteBuilderProvider, Provider<Router> routerProvider) {
        return new DataPlaneVerticle_Factory(sourcesProvider, observersProvider, processorsProvider, sinksProvider, kinesisPipelineEmitterProvider, kinesisPipelineImplTopicProvider, pipelineServiceProvider, queueConsumerHandlerProvider, configDaoProvider, clusterMetadataProvider, openApiRouteBuilderProvider, routerProvider);
    }

    public static DataPlaneVerticle newInstance(List<PipelineSource> sources, List<PreProcessingPipelineObserver> observers, List<PipelineProcessor> processors, List<PipelineSink> sinks, Lazy<KinesisPipelineEmitter> kinesisPipelineEmitter, Lazy<KinesisPipelineImplTopic> kinesisPipelineImplTopic, PipelineService pipelineService, QueueConsumerHandler queueConsumerHandler, ConfigDao configDao, ClusterMetadata clusterMetadata, OpenApiRouteBuilder openApiRouteBuilder, Router router) {
        return new DataPlaneVerticle(sources, observers, processors, sinks, kinesisPipelineEmitter, kinesisPipelineImplTopic, pipelineService, queueConsumerHandler, configDao, clusterMetadata, openApiRouteBuilder, router);
    }
}

