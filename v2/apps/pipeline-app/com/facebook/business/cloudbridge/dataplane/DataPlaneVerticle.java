/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic
 *  com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder
 *  com.facebook.business.cloudbridge.dataplane.QueueConsumerHandler
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.queue.QueueConfig
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.pipeline.api.PipelineEmitter
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineSink
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.meta.business.pipeline.core.KotlinFlowBasedDataPipeline
 *  com.meta.business.pipeline.core.PipelineService
 *  com.meta.business.pipeline.core.ShutdownManager
 *  dagger.Lazy
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.openapi.router.RouterBuilder
 *  io.vertx.kotlin.coroutines.CoroutineVerticle
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic;
import com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder;
import com.facebook.business.cloudbridge.dataplane.DataPlaneVerticle;
import com.facebook.business.cloudbridge.dataplane.QueueConsumerHandler;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineEmitter;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopic;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.queue.QueueConfig;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.pipeline.api.PipelineEmitter;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.PipelineSink;
import com.facebook.business.pipeline.api.PipelineSource;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.meta.business.pipeline.core.KotlinFlowBasedDataPipeline;
import com.meta.business.pipeline.core.PipelineService;
import com.meta.business.pipeline.core.ShutdownManager;
import dagger.Lazy;
import io.vertx.core.Handler;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.openapi.router.RouterBuilder;
import io.vertx.kotlin.coroutines.CoroutineVerticle;
import java.lang.invoke.LambdaMetafactory;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0006\u0018\u0000 ,2\u00020\u0001:\u0001,B\u00ab\u0001\b\u0007\u0012\u0013\b\u0001\u0010\u0002\u001a\r\u0012\t\u0012\u00070\u0004\u00a2\u0006\u0002\b\u00050\u0003\u0012\u0013\b\u0001\u0010\u0006\u001a\r\u0012\t\u0012\u00070\u0007\u00a2\u0006\u0002\b\u00050\u0003\u0012\u0013\b\u0001\u0010\b\u001a\r\u0012\t\u0012\u00070\t\u00a2\u0006\u0002\b\u00050\u0003\u0012\u0013\b\u0001\u0010\n\u001a\r\u0012\t\u0012\u00070\u000b\u00a2\u0006\u0002\b\u00050\u0003\u0012\u000e\b\u0001\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\r\u0012\u000e\b\u0001\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\r\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u0012\u0006\u0010\u001b\u001a\u00020\u001c\u00a2\u0006\u0002\u0010\u001dJ\u001c\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\r2\f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\u000e0\rH\u0002J\u001c\u0010#\u001a\b\u0012\u0004\u0012\u00020$0\r2\f\u0010%\u001a\b\u0012\u0004\u0012\u00020\u00100\rH\u0002J\u000e\u0010&\u001a\u00020'H\u0094@\u00a2\u0006\u0002\u0010(J\u000e\u0010)\u001a\u00020'H\u0082@\u00a2\u0006\u0002\u0010(J\u000e\u0010*\u001a\u00020'H\u0082@\u00a2\u0006\u0002\u0010(J\u000e\u0010+\u001a\u00020'H\u0094@\u00a2\u0006\u0002\u0010(R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u000e0\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00100\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\r\u0012\t\u0012\u00070\u0007\u00a2\u0006\u0002\b\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\b\u001a\r\u0012\t\u0012\u00070\t\u00a2\u0006\u0002\b\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u001cX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\n\u001a\r\u0012\t\u0012\u00070\u000b\u00a2\u0006\u0002\b\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0002\u001a\r\u0012\t\u0012\u00070\u0004\u00a2\u0006\u0002\b\u00050\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/DataPlaneVerticle;", "Lio/vertx/kotlin/coroutines/CoroutineVerticle;", "sources", "", "Lcom/facebook/business/pipeline/api/PipelineSource;", "Lkotlin/jvm/JvmSuppressWildcards;", "observers", "Lcom/facebook/business/pipeline/api/PreProcessingPipelineObserver;", "processors", "Lcom/facebook/business/pipeline/api/PipelineProcessor;", "sinks", "Lcom/facebook/business/pipeline/api/PipelineSink;", "kinesisPipelineEmitter", "Ldagger/Lazy;", "Lcom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineEmitter;", "kinesisPipelineImplTopic", "Lcom/facebook/business/cloudbridge/dataplane/channels/KinesisPipelineImplTopic;", "pipelineService", "Lcom/meta/business/pipeline/core/PipelineService;", "queueConsumerHandler", "Lcom/facebook/business/cloudbridge/dataplane/QueueConsumerHandler;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "openApiRouteBuilder", "Lcom/facebook/business/cloudbridge/controlplane/account/OpenApiRouteBuilder;", "router", "Lio/vertx/ext/web/Router;", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ldagger/Lazy;Ldagger/Lazy;Lcom/meta/business/pipeline/core/PipelineService;Lcom/facebook/business/cloudbridge/dataplane/QueueConsumerHandler;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/controlplane/account/OpenApiRouteBuilder;Lio/vertx/ext/web/Router;)V", "shutdownManager", "Lcom/meta/business/pipeline/core/ShutdownManager;", "convertToPipelineEmitter", "Lcom/facebook/business/pipeline/api/PipelineEmitter;", "lazyEmitter", "convertToPipelineTopic", "Lcom/facebook/business/capig/coordinator/pipeline/PipelineImplTopic;", "lazyTopic", "start", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startPipelineSources", "startQueueConsumer", "stop", "Companion", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataPlaneVerticle.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataPlaneVerticle.kt\ncom/facebook/business/cloudbridge/dataplane/DataPlaneVerticle\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,110:1\n1863#2,2:111\n*S KotlinDebug\n*F\n+ 1 DataPlaneVerticle.kt\ncom/facebook/business/cloudbridge/dataplane/DataPlaneVerticle\n*L\n89#1:111,2\n*E\n"})
public final class DataPlaneVerticle
extends CoroutineVerticle {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final List<PipelineSource> sources;
    @NotNull
    private final List<PreProcessingPipelineObserver> observers;
    @NotNull
    private final List<PipelineProcessor> processors;
    @NotNull
    private final List<PipelineSink> sinks;
    @NotNull
    private final Lazy<KinesisPipelineEmitter> kinesisPipelineEmitter;
    @NotNull
    private final Lazy<KinesisPipelineImplTopic> kinesisPipelineImplTopic;
    @NotNull
    private final PipelineService pipelineService;
    @NotNull
    private final QueueConsumerHandler queueConsumerHandler;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final OpenApiRouteBuilder openApiRouteBuilder;
    @NotNull
    private final Router router;
    @NotNull
    private final ShutdownManager shutdownManager;

    @Inject
    public DataPlaneVerticle(@Named(value="PipelineSources") @NotNull List<PipelineSource> sources, @Named(value="PreProcessingPipelineObserverList") @NotNull List<PreProcessingPipelineObserver> observers, @Named(value="PipelineServiceProcessorList") @NotNull List<PipelineProcessor> processors, @Named(value="PipelineServiceSinks") @NotNull List<PipelineSink> sinks, @Named(value="KinesisEmitter") @NotNull Lazy<KinesisPipelineEmitter> kinesisPipelineEmitter, @Named(value="KinesisTopic") @NotNull Lazy<KinesisPipelineImplTopic> kinesisPipelineImplTopic, @NotNull PipelineService pipelineService, @NotNull QueueConsumerHandler queueConsumerHandler, @NotNull ConfigDao configDao, @NotNull ClusterMetadata clusterMetadata, @NotNull OpenApiRouteBuilder openApiRouteBuilder, @NotNull Router router) {
        Intrinsics.checkNotNullParameter(sources, (String)"sources");
        Intrinsics.checkNotNullParameter(observers, (String)"observers");
        Intrinsics.checkNotNullParameter(processors, (String)"processors");
        Intrinsics.checkNotNullParameter(sinks, (String)"sinks");
        Intrinsics.checkNotNullParameter(kinesisPipelineEmitter, (String)"kinesisPipelineEmitter");
        Intrinsics.checkNotNullParameter(kinesisPipelineImplTopic, (String)"kinesisPipelineImplTopic");
        Intrinsics.checkNotNullParameter((Object)pipelineService, (String)"pipelineService");
        Intrinsics.checkNotNullParameter((Object)queueConsumerHandler, (String)"queueConsumerHandler");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)openApiRouteBuilder, (String)"openApiRouteBuilder");
        Intrinsics.checkNotNullParameter((Object)router, (String)"router");
        this.sources = sources;
        this.observers = observers;
        this.processors = processors;
        this.sinks = sinks;
        this.kinesisPipelineEmitter = kinesisPipelineEmitter;
        this.kinesisPipelineImplTopic = kinesisPipelineImplTopic;
        this.pipelineService = pipelineService;
        this.queueConsumerHandler = queueConsumerHandler;
        this.configDao = configDao;
        this.clusterMetadata = clusterMetadata;
        this.openApiRouteBuilder = openApiRouteBuilder;
        this.router = router;
        this.shutdownManager = new ShutdownManager();
    }

    private final Lazy<PipelineEmitter> convertToPipelineEmitter(Lazy<KinesisPipelineEmitter> lazyEmitter) {
        return () -> DataPlaneVerticle.convertToPipelineEmitter$lambda$0(lazyEmitter);
    }

    private final Lazy<PipelineImplTopic> convertToPipelineTopic(Lazy<KinesisPipelineImplTopic> lazyTopic) {
        return () -> DataPlaneVerticle.convertToPipelineTopic$lambda$1(lazyTopic);
    }

    @Nullable
    protected Object start(@NotNull Continuation<? super Unit> $completion) {
        Companion.getLogger().info((Function0)start.2.INSTANCE);
        this.pipelineService.start(new KotlinFlowBasedDataPipeline(this.observers, this.processors, this.sinks), this.convertToPipelineEmitter(this.kinesisPipelineEmitter), this.convertToPipelineTopic(this.kinesisPipelineImplTopic));
        boolean bl = this.clusterMetadata.isQueueConsumer();
        if (bl) {
            Object object = this.startQueueConsumer($completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        if (!bl) {
            Object object = this.startPipelineSources($completion);
            if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
                return object;
            }
            return Unit.INSTANCE;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object startQueueConsumer(Continuation<? super Unit> $completion) {
        if (!($completion instanceof startQueueConsumer.1)) ** GOTO lbl-1000
        var5_2 = $completion;
        if ((var5_2.label & -2147483648) != 0) {
            var5_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataPlaneVerticle this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataPlaneVerticle.access$startQueueConsumer(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.configDao.readConfigFast(Reflection.getOrCreateKotlinClass(QueueConfig.class), (Continuation)$continuation);
                if (v0 == var6_4) {
                    return var6_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (DataPlaneVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                queuePollingIntervalInMills = ((QueueConfig)v0).getQueuePollingIntervalInMills();
                this.getVertx().setPeriodic(queuePollingIntervalInMills, (Handler)LambdaMetafactory.metafactory(null, null, null, (Ljava/lang/Object;)V, startQueueConsumer$lambda$2(com.facebook.business.cloudbridge.dataplane.DataPlaneVerticle java.lang.Long ), (Ljava/lang/Long;)V)((DataPlaneVerticle)this));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object startPipelineSources(Continuation<? super Unit> $completion) {
        if (!($completion instanceof startPipelineSources.1)) ** GOTO lbl-1000
        var10_2 = $completion;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ DataPlaneVerticle this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return DataPlaneVerticle.access$startPipelineSources(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.openApiRouteBuilder.buildRouter("dataplane-openapi.yaml", (Continuation)$continuation);
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (DataPlaneVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                dataplaneRouterBuilder = (RouterBuilder)v0;
                $this$forEach$iv = this.sources;
                $i$f$forEach = false;
                var5_8 = $this$forEach$iv.iterator();
lbl26:
                // 2 sources

                while (var5_8.hasNext()) {
                    element$iv = var5_8.next();
                    source = (PipelineSource)element$iv;
                    $i$a$-forEach-DataPlaneVerticle$startPipelineSources$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataplaneRouterBuilder;
                    $continuation.L$2 = var5_8;
                    $continuation.L$3 = source;
                    $continuation.label = 2;
                    v1 = source.start((Continuation)$continuation);
                    if (v1 == var11_4) {
                        return var11_4;
                    }
                    ** GOTO lbl49
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-DataPlaneVerticle$startPipelineSources$2 = false;
                source = (PipelineSource)$continuation.L$3;
                var5_8 = (Iterator<T>)$continuation.L$2;
                dataplaneRouterBuilder = (RouterBuilder)$continuation.L$1;
                this = (DataPlaneVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = dataplaneRouterBuilder;
                $continuation.L$2 = var5_8;
                $continuation.L$3 = source;
                $continuation.label = 3;
                v2 = source.addRoutes(dataplaneRouterBuilder, (Continuation)$continuation);
                if (v2 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl67
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-DataPlaneVerticle$startPipelineSources$2 = false;
                source = (PipelineSource)$continuation.L$3;
                var5_8 = (Iterator)$continuation.L$2;
                dataplaneRouterBuilder = (RouterBuilder)$continuation.L$1;
                this = (DataPlaneVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl67:
                // 2 sources

                this.shutdownManager.registerClosable((Function1)new Function1<Continuation<? super Unit>, Object>(source, null){
                    int label;
                    final /* synthetic */ PipelineSource $source;
                    {
                        this.$source = $source;
                        super(1, $completion);
                    }

                    /*
                     * WARNING - void declaration
                     * Enabled force condition propagation
                     * Lifted jumps to return sites
                     */
                    public final Object invokeSuspend(Object object) {
                        Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)object);
                                this.label = 1;
                                Object object3 = this.$source.stop((Continuation)this);
                                if (object3 != object2) return Unit.INSTANCE;
                                return object2;
                            }
                            case 1: {
                                void $result;
                                ResultKt.throwOnFailure((Object)$result);
                                Object object3 = $result;
                                return Unit.INSTANCE;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(Continuation<? super Unit> p1) {
                        return (this.create(p1)).invokeSuspend(Unit.INSTANCE);
                    }
                });
                ** GOTO lbl26
            }
        }
        this.router.route().subRouter(dataplaneRouterBuilder.createRouter());
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    protected Object stop(@NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof stop.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataPlaneVerticle this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.stop((Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                DataPlaneVerticle.Companion.getLogger().info((Function0)stop.2.INSTANCE);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.shutdownManager.shutdownAll((Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl23
            }
            case 1: {
                this = (DataPlaneVerticle)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.pipelineService.stop((Continuation)$continuation);
                if (v1 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private static final PipelineEmitter convertToPipelineEmitter$lambda$0(Lazy $lazyEmitter) {
        Object object = $lazyEmitter.get();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type com.facebook.business.pipeline.api.PipelineEmitter");
        return (PipelineEmitter)object;
    }

    private static final PipelineImplTopic convertToPipelineTopic$lambda$1(Lazy $lazyTopic) {
        Object object = $lazyTopic.get();
        Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type com.facebook.business.capig.coordinator.pipeline.PipelineImplTopic");
        return (PipelineImplTopic)object;
    }

    private static final void startQueueConsumer$lambda$2(DataPlaneVerticle this$0, Long it) {
        this$0.queueConsumerHandler.runJob();
    }

    public static final /* synthetic */ Object access$startQueueConsumer(DataPlaneVerticle $this, Continuation $completion) {
        return $this.startQueueConsumer((Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$startPipelineSources(DataPlaneVerticle $this, Continuation $completion) {
        return $this.startPipelineSources((Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/DataPlaneVerticle$Companion;", "Lmu/KLogging;", "()V", "signals.cloudbridge.v2.apps.pipeline-app.jar-java17"})
    public static final class Companion
    extends KLogging {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

