/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineTotalMetricsDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineTotalMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineTotalMetricsQueryKt;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ&\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u001f\u0010\u0013\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u0014\u001a\u0004\u0018\u00010\u0015H\u0096\u0002R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineTotalMetricsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineTotalMetricsDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;)V", "fetcher", "fetchPipelineTotalMetrics", "pipeline", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "timeWindow", "", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineTotalMetricsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineTotalMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineTotalMetricsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,83:1\n1557#2:84\n1628#2,3:85\n1557#2:88\n1628#2,3:89\n1279#2,2:92\n1293#2,4:94\n774#2:98\n865#2,2:99\n774#2:102\n865#2,2:103\n1#3:101\n*S KotlinDebug\n*F\n+ 1 PipelineTotalMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineTotalMetricsQuery\n*L\n46#1:84\n46#1:85,3\n47#1:88\n47#1:89,3\n58#1:92,2\n58#1:94,4\n63#1:98\n63#1:99,2\n68#1:102\n68#1:103,2\n*E\n"})
public final class PipelineTotalMetricsQuery
implements DataFetcher<CompletionStage<DataFetcherResult<PipelineTotalMetricsDTO>>> {
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<PipelineTotalMetricsDTO>>> fetcher;

    @Inject
    public PipelineTotalMetricsQuery(@NotNull CloudBridgeScopes scopes, @NotNull MetricsAggregator metricsAggregator, @NotNull PipelineManager pipelineManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        this.metricsAggregator = metricsAggregator;
        this.pipelineManager = pipelineManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<PipelineTotalMetricsDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PipelineTotalMetricsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var7_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v0);
                        pipelineId = (String)v0;
                        timeWindowMin = (Integer)env.getArgument("timeWindowMin");
                        v1 = PipelineTotalMetricsQuery.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = timeWindowMin;
                        this.label = 1;
                        v2 = PipelineManager.getPipeline$default(v1, tenantId, pipelineId, null, null, null, false, (Continuation)this, 60, null);
                        if (v2 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl23
                    }
                    case 1: {
                        timeWindowMin = (Integer)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl23:
                        // 2 sources

                        pipeline = (PipelineDTO)v2;
                        this.L$0 = null;
                        this.label = 2;
                        v3 = PipelineTotalMetricsQuery.access$fetchPipelineTotalMetrics(this.this$0, pipeline, timeWindowMin, (Continuation)this);
                        if (v3 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl33
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl33:
                        // 2 sources

                        return v3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<PipelineTotalMetricsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object fetchPipelineTotalMetrics(PipelineDTO var1_1, Integer var2_2, Continuation<? super DataFetcherResult<PipelineTotalMetricsDTO>> $completion) {
        block19: {
            if (!($completion instanceof fetchPipelineTotalMetrics.1)) ** GOTO lbl-1000
            var26_4 = $completion;
            if ((var26_4.label & -2147483648) != 0) {
                var26_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    Object L$5;
                    Object L$6;
                    /* synthetic */ Object result;
                    final /* synthetic */ PipelineTotalMetricsQuery this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return PipelineTotalMetricsQuery.access$fetchPipelineTotalMetrics(this.this$0, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var27_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$map$iv = pipeline.getDataSources();
                    $i$f$map = false;
                    var7_10 = $this$map$iv;
                    destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        var12_27 = (DataSourceDTO)item$iv$iv;
                        var21_34 = destination$iv$iv /* !! */ ;
                        $i$a$-map-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataSourceIds$1 = false;
                        var21_34.add(it.getId());
                    }
                    dataSourceIds = (List)destination$iv$iv /* !! */ ;
                    $this$map$iv = pipeline.getDataDestinations();
                    $i$f$map = false;
                    destination$iv$iv /* !! */  = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    item$iv$iv = $this$mapTo$iv$iv.iterator();
                    while (item$iv$iv.hasNext()) {
                        item$iv$iv = item$iv$iv.next();
                        $i$a$-map-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataSourceIds$1 = (DataDestinationDTO)item$iv$iv;
                        var21_34 = destination$iv$iv;
                        $i$a$-map-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataDestinationIds$1 = false;
                        var21_34.add(it.getId());
                    }
                    dataDestinationIds = (List)destination$iv$iv;
                    ids = CollectionsKt.plus((Collection)dataSourceIds, (Iterable)dataDestinationIds);
                    v0 = timeWindow;
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataSourceIds;
                    $continuation.L$2 = dataDestinationIds;
                    $continuation.L$3 = ids;
                    $continuation.label = 1;
                    v1 = MetricsAggregator.DefaultImpls.fetchEventMetricsPerPixel$default((MetricsAggregator)this.metricsAggregator, (List)ids, (int)(v0 != null ? v0.intValue() : 60), (long)0L, (Continuation)$continuation, (int)4, null);
                    ** if (v1 != var27_6) goto lbl52
lbl51:
                    // 1 sources

                    return var27_6;
lbl52:
                    // 1 sources

                    ** GOTO lbl62
                }
                case 1: {
                    ids = (List)$continuation.L$3;
                    dataDestinationIds = (List)$continuation.L$2;
                    dataSourceIds = (List)$continuation.L$1;
                    this = (PipelineTotalMetricsQuery)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl62:
                        // 2 sources

                        $this$mapTo$iv$iv = (Map)v1;
                        break block19;
                    }
                    catch (Exception e) {
                        PipelineTotalMetricsQueryKt.access$getLogger$p().error((Throwable)e, (Function0)fetchPipelineTotalMetrics.metrics.1.INSTANCE);
                        $this$associateWith$iv = ids;
                        $i$f$associateWith = false;
                        result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                        $this$associateWithTo$iv$iv = $this$associateWith$iv;
                        $i$f$associateWithTo = false;
                        var15_41 = $this$associateWithTo$iv$iv.iterator();
lbl72:
                        // 2 sources

                        while (var15_41.hasNext()) {
                            element$iv$iv = var15_41.next();
                            var17_46 = (String)element$iv$iv;
                            var22_51 = element$iv$iv;
                            var21_34 = result$iv;
                            $i$a$-associateWith-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$metrics$2 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = dataSourceIds;
                            $continuation.L$2 = dataDestinationIds;
                            $continuation.L$3 = result$iv;
                            $continuation.L$4 = var15_41;
                            $continuation.L$5 = var21_34;
                            $continuation.L$6 = var22_51;
                            $continuation.label = 2;
                            v2 = this.metricsAggregator.fetchEventMetricsPlaceholder(CollectionsKt.listOf((Object)it), (Continuation)$continuation);
                            if (v2 == var27_6) {
                                return var27_6;
                            }
                            ** GOTO lbl104
                        }
                        break;
                    }
                }
                case 2: {
                    $i$f$associateWith = false;
                    $i$f$associateWithTo = false;
                    $i$a$-associateWith-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$metrics$2 = false;
                    var22_51 = $continuation.L$6;
                    var21_34 = (Map)$continuation.L$5;
                    var15_41 = (Iterator<T>)$continuation.L$4;
                    result$iv = (LinkedHashMap)$continuation.L$3;
                    dataDestinationIds = (List)$continuation.L$2;
                    dataSourceIds = (List)$continuation.L$1;
                    this = (PipelineTotalMetricsQuery)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl104:
                    // 2 sources

                    var23_52 = (EventMetricsSnapshot)v2;
                    var21_34.put(var22_51, var23_52);
                    ** GOTO lbl72
                }
            }
            $this$mapTo$iv$iv = result$iv;
        }
        metrics = $this$mapTo$iv$iv;
        $this$filter$iv = metrics.entrySet();
        $i$f$filter = false;
        result$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            it = (Map.Entry)element$iv$iv;
            $i$a$-filter-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataSourceActivities$1 = false;
            if (!dataSourceIds.contains(it.getKey())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        var11_26 = 0L;
        for (E $i$f$filterTo : $this$filter$iv) {
            var15_41 = (Map.Entry)$i$f$filterTo;
            var21_35 = var11_26;
            $i$a$-sumOfLong-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataSourceActivities$2 = false;
            metrics = (EventMetricsSnapshot)var15_41.getValue();
            var23_53 = metrics.getEventsReceived().getCount();
            var11_26 = var21_35 + var23_53;
        }
        dataSourceActivities = var11_26;
        $this$filter$iv = metrics.entrySet();
        $i$f$filter = false;
        $i$f$filterTo = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (E element$iv$iv : $this$filterTo$iv$iv) {
            it = (Map.Entry)element$iv$iv;
            $i$a$-filter-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataDestinationActivities$1 = false;
            if (!dataDestinationIds.contains(it.getKey())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        var13_33 = 0L;
        for (T var16_45 : $this$filter$iv) {
            var17_46 = (Map.Entry)var16_45;
            var21_36 = var13_33;
            $i$a$-sumOfLong-PipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataDestinationActivities$2 = false;
            metrics = (EventMetricsSnapshot)var17_46.getValue();
            var23_54 = metrics.getEventsSent().getCount();
            var13_33 = var21_36 + var23_54;
        }
        dataDestinationActivities = var13_33;
        pipelineActivity = new PipelineTotalMetricsDTO(dataSourceActivities, dataDestinationActivities);
        v3 = DataFetcherResult.newResult().data((Object)pipelineActivity).build();
        Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"build(...)");
        return v3;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<DataFetcherResult<PipelineTotalMetricsDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$fetchPipelineTotalMetrics(PipelineTotalMetricsQuery $this, PipelineDTO pipeline, Integer timeWindow, Continuation $completion) {
        return $this.fetchPipelineTotalMetrics(pipeline, timeWindow, (Continuation<? super DataFetcherResult<PipelineTotalMetricsDTO>>)$completion);
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(PipelineTotalMetricsQuery $this) {
        return $this.pipelineManager;
    }
}

