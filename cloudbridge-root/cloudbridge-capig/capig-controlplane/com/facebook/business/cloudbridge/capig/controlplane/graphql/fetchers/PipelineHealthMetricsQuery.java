/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineHealthMetricsConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsService
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.comparisons.ComparisonsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineHealthMetricsDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineHealthMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineHealthMetricsConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.comparisons.ComparisonsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000B\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00172\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001:\u0001\u0017B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u000f2\u0006\u0010\u0011\u001a\u00020\u0012H\u0082@\u00a2\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineHealthMetricsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineHealthMetricsDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "pipelineHealthMetricsService", "Lcom/facebook/business/pipeline/health/PipelineHealthMetricsService;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/pipeline/health/PipelineHealthMetricsService;)V", "fetcher", "fetchPipelineHealthMetrics", "tenantId", "", "pipelineId", "shouldRefreshMetrics", "", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineHealthMetricsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineHealthMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineHealthMetricsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,83:1\n1557#2:84\n1628#2,3:85\n1062#2:88\n*S KotlinDebug\n*F\n+ 1 PipelineHealthMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineHealthMetricsQuery\n*L\n72#1:84\n72#1:85,3\n74#1:88\n*E\n"})
public final class PipelineHealthMetricsQuery
implements DataFetcher<CompletionStage<List<? extends PipelineHealthMetricsDTO>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final PipelineHealthMetricsService pipelineHealthMetricsService;
    @NotNull
    private final DataFetcher<CompletionStage<List<PipelineHealthMetricsDTO>>> fetcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PipelineHealthMetricsQuery(@NotNull CloudBridgeScopes scopes, @NotNull PipelineManager pipelineManager, @NotNull PipelineHealthMetricsService pipelineHealthMetricsService) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)pipelineHealthMetricsService, (String)"pipelineHealthMetricsService");
        this.pipelineManager = pipelineManager;
        this.pipelineHealthMetricsService = pipelineHealthMetricsService;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends PipelineHealthMetricsDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PipelineHealthMetricsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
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
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        Object object3 = env.getArgument("pipelineId");
                        Intrinsics.checkNotNull((Object)object3);
                        String pipelineId = (String)object3;
                        Boolean bl = (Boolean)env.getArgument("shouldRefreshMetrics");
                        if (bl == null) {
                            bl = Boxing.boxBoolean((boolean)false);
                        }
                        boolean shouldRefreshMetrics = bl;
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object4 = PipelineHealthMetricsQuery.access$fetchPipelineHealthMetrics(this.this$0, tenantId, pipelineId, shouldRefreshMetrics, (Continuation)this);
                        if (object4 != object2) return object4;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return object4;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<PipelineHealthMetricsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public CompletionStage<List<PipelineHealthMetricsDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchPipelineHealthMetrics(String var1_1, String var2_2, boolean var3_3, Continuation<? super List<PipelineHealthMetricsDTO>> $completion) {
        if (!($completion instanceof fetchPipelineHealthMetrics.1)) ** GOTO lbl-1000
        var18_5 = $completion;
        if ((var18_5.label & -2147483648) != 0) {
            var18_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthMetricsQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthMetricsQuery.access$fetchPipelineHealthMetrics(this.this$0, null, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var19_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.Z$0 = shouldRefreshMetrics;
                $continuation.label = 1;
                v0 = PipelineManager.getPipeline$default(this.pipelineManager, tenantId, pipelineId, null, null, null, false, (Continuation)$continuation, 60, null);
                ** if (v0 != var19_7) goto lbl22
lbl21:
                // 1 sources

                return var19_7;
lbl22:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                shouldRefreshMetrics = $continuation.Z$0;
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineHealthMetricsQuery)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
                }
                catch (Exception e) {
                    PipelineHealthMetricsQuery.logger.error((Throwable)e, (Function0)new Function0<Object>(pipelineId, tenantId){
                        final /* synthetic */ String $pipelineId;
                        final /* synthetic */ String $tenantId;
                        {
                            this.$pipelineId = $pipelineId;
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Pipeline " + this.$pipelineId + " does not exist for tenant " + this.$tenantId;
                        }
                    });
                    throw e;
                }
lbl37:
                // 3 sources

                if (!shouldRefreshMetrics) ** GOTO lbl63
                v1 = this.pipelineHealthMetricsService.runPipelineHealthMetrics(tenantId, pipelineId);
                Intrinsics.checkNotNull((Object)v1);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineId;
                $continuation.label = 2;
                v2 = v1.join((Continuation)$continuation);
                ** if (v2 != var19_7) goto lbl50
lbl49:
                // 1 sources

                return var19_7;
lbl50:
                // 1 sources

                ** GOTO lbl63
            }
            case 2: {
                pipelineId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineHealthMetricsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
                {
                    catch (Exception e) {
                        PipelineHealthMetricsQuery.logger.error((Throwable)e, (Function0)new Function0<Object>(tenantId, pipelineId){
                            final /* synthetic */ String $tenantId;
                            final /* synthetic */ String $pipelineId;
                            {
                                this.$tenantId = $tenantId;
                                this.$pipelineId = $pipelineId;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Failed to refresh health metrics for tenant " + this.$tenantId + ", pipeline " + this.$pipelineId;
                            }
                        });
                    }
                }
lbl63:
                // 4 sources

                $continuation.L$0 = tenantId;
                $continuation.L$1 = pipelineId;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = this.pipelineHealthMetricsService.getPipelineMetricsLookback(pipelineId, (Continuation)$continuation);
                ** if (v3 != var19_7) goto lbl70
lbl69:
                // 1 sources

                return var19_7;
lbl70:
                // 1 sources

                ** GOTO lbl78
            }
            case 3: {
                pipelineId = (String)$continuation.L$1;
                tenantId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl78:
                    // 2 sources

                    configs = (List)v3;
                    $this$map$iv = configs;
                    $i$f$map = false;
                    var9_14 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var14_19 = (PipelineHealthMetricsConfig)item$iv$iv;
                        var16_21 = destination$iv$iv;
                        $i$a$-map-PipelineHealthMetricsQuery$fetchPipelineHealthMetrics$metrics$1 = false;
                        var16_21.add(PipelineHealthMetricsDTO.Companion.fromConfig((PipelineHealthMetricsConfig)config));
                    }
                    metrics = (List)destination$iv$iv;
                    $this$sortedByDescending$iv = metrics;
                    $i$f$sortedByDescending = false;
                    return CollectionsKt.sortedWith((Iterable)$this$sortedByDescending$iv, (Comparator)new Comparator(){

                        public final int compare(T a, T b) {
                            PipelineHealthMetricsDTO it = (PipelineHealthMetricsDTO)b;
                            boolean bl = false;
                            Comparable comparable = Long.valueOf(it.getTimestamp());
                            it = (PipelineHealthMetricsDTO)a;
                            Comparable comparable2 = comparable;
                            bl = false;
                            return ComparisonsKt.compareValues((Comparable)comparable2, (Comparable)Long.valueOf(it.getTimestamp()));
                        }
                    });
                }
                catch (Exception e) {
                    PipelineHealthMetricsQuery.logger.error((Throwable)e, (Function0)new Function0<Object>(tenantId, pipelineId){
                        final /* synthetic */ String $tenantId;
                        final /* synthetic */ String $pipelineId;
                        {
                            this.$tenantId = $tenantId;
                            this.$pipelineId = $pipelineId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to fetch health metrics for tenant " + this.$tenantId + ", pipeline " + this.$pipelineId;
                        }
                    });
                    throw e;
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$fetchPipelineHealthMetrics(PipelineHealthMetricsQuery $this, String tenantId, String pipelineId, boolean shouldRefreshMetrics, Continuation $completion) {
        return $this.fetchPipelineHealthMetrics(tenantId, pipelineId, shouldRefreshMetrics, (Continuation<? super List<PipelineHealthMetricsDTO>>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineHealthMetricsQuery$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

