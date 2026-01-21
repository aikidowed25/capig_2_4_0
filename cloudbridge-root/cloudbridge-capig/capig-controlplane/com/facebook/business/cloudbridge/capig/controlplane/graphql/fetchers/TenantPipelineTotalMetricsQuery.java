/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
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
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TenantPipelineTotalMetricsQuery;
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
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ,\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0013J\u001f\u0010\u0014\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096\u0002R \u0010\f\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineTotalMetricsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineTotalMetricsDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;)V", "fetcher", "fetchPipelineTotalMetrics", "pipeline", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "startTimestamp", "", "endTimestamp", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantPipelineTotalMetricsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantPipelineTotalMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineTotalMetricsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,87:1\n1557#2:88\n1628#2,3:89\n1557#2:92\n1628#2,3:93\n1279#2,2:96\n1293#2,4:98\n774#2:102\n865#2,2:103\n774#2:106\n865#2,2:107\n1#3:105\n*S KotlinDebug\n*F\n+ 1 TenantPipelineTotalMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineTotalMetricsQuery\n*L\n46#1:88\n46#1:89,3\n47#1:92\n47#1:93,3\n62#1:96,2\n62#1:98,4\n67#1:102\n67#1:103,2\n72#1:106\n72#1:107,2\n*E\n"})
public final class TenantPipelineTotalMetricsQuery
implements DataFetcher<CompletionStage<DataFetcherResult<PipelineTotalMetricsDTO>>> {
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<PipelineTotalMetricsDTO>>> fetcher;

    @Inject
    public TenantPipelineTotalMetricsQuery(@NotNull CloudBridgeScopes scopes, @NotNull MetricsAggregator metricsAggregator, @NotNull PipelineManager pipelineManager) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        this.metricsAggregator = metricsAggregator;
        this.pipelineManager = pipelineManager;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<PipelineTotalMetricsDTO>>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantPipelineTotalMetricsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var8_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = (String)env.getGraphQlContext().get((Object)"tenantId");
                        v0 = env.getArgument("pipelineId");
                        Intrinsics.checkNotNull((Object)v0);
                        pipelineId = (String)v0;
                        v1 = env.getArgument("startTimestamp");
                        Intrinsics.checkNotNull((Object)v1);
                        startTimestamp = (String)v1;
                        v2 = env.getArgument("endTimestamp");
                        Intrinsics.checkNotNull((Object)v2);
                        endTimestamp = (String)v2;
                        v3 = TenantPipelineTotalMetricsQuery.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = startTimestamp;
                        this.L$1 = endTimestamp;
                        this.label = 1;
                        v4 = PipelineManager.getPipeline$default(v3, tenantId, pipelineId, null, null, null, false, (Continuation)this, 60, null);
                        if (v4 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl30
                    }
                    case 1: {
                        endTimestamp = (String)this.L$1;
                        startTimestamp = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl30:
                        // 2 sources

                        pipeline = (PipelineDTO)v4;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        v5 = TenantPipelineTotalMetricsQuery.access$fetchPipelineTotalMetrics(this.this$0, pipeline, Long.parseLong(startTimestamp), Long.parseLong(endTimestamp), (Continuation)this);
                        if (v5 == var8_2) {
                            return var8_2;
                        }
                        ** GOTO lbl41
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl41:
                        // 2 sources

                        return v5;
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
    private final Object fetchPipelineTotalMetrics(PipelineDTO var1_1, long var2_2, long var4_3, Continuation<? super DataFetcherResult<PipelineTotalMetricsDTO>> $completion) {
        block19: {
            if (!($completion instanceof fetchPipelineTotalMetrics.1)) ** GOTO lbl-1000
            var32_5 = $completion;
            if ((var32_5.label & -2147483648) != 0) {
                var32_5.label -= -2147483648;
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
                    final /* synthetic */ TenantPipelineTotalMetricsQuery this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return TenantPipelineTotalMetricsQuery.access$fetchPipelineTotalMetrics(this.this$0, null, 0L, 0L, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var33_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$map$iv = pipeline.getDataSources();
                    $i$f$map = false;
                    var10_11 = $this$map$iv;
                    destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (Object item$iv$iv : $this$mapTo$iv$iv) {
                        var15_23 = (DataSourceDTO)item$iv$iv;
                        var27_30 = destination$iv$iv /* !! */ ;
                        $i$a$-map-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataSourceIds$1 = false;
                        var27_30.add(it.getId());
                    }
                    dataSourceIds = (List)destination$iv$iv /* !! */ ;
                    $this$map$iv = pipeline.getDataDestinations();
                    $i$f$map = false;
                    destination$iv$iv /* !! */  = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (E item$iv$iv : $this$mapTo$iv$iv) {
                        $i$a$-map-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataSourceIds$1 = (DataDestinationDTO)item$iv$iv;
                        var27_30 = destination$iv$iv;
                        $i$a$-map-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataDestinationIds$1 = false;
                        var27_30.add(it.getId());
                    }
                    dataDestinationIds = (List)destination$iv$iv;
                    ids = CollectionsKt.plus((Collection)dataSourceIds, (Iterable)dataDestinationIds);
                    timeDiffSeconds = Math.abs((long)(endTimestamp - startTimestamp));
                    timeWindow = (int)(timeDiffSeconds / (long)60);
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataSourceIds;
                    $continuation.L$2 = dataDestinationIds;
                    $continuation.L$3 = ids;
                    $continuation.label = 1;
                    v0 = this.metricsAggregator.fetchEventMetricsPerPixel(ids, timeWindow, (long)endTimestamp, (Continuation)$continuation);
                    ** if (v0 != var33_7) goto lbl51
lbl50:
                    // 1 sources

                    return var33_7;
lbl51:
                    // 1 sources

                    ** GOTO lbl61
                }
                case 1: {
                    ids = (List)$continuation.L$3;
                    dataDestinationIds = (List)$continuation.L$2;
                    dataSourceIds = (List)$continuation.L$1;
                    this = (TenantPipelineTotalMetricsQuery)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl61:
                        // 2 sources

                        item$iv$iv = (Map)v0;
                        break block19;
                    }
                    catch (Exception var15_24) {
                        $this$associateWith$iv = ids;
                        $i$f$associateWith = false;
                        result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                        $this$associateWithTo$iv$iv = $this$associateWith$iv;
                        $i$f$associateWithTo = false;
                        var21_43 = $this$associateWithTo$iv$iv.iterator();
lbl70:
                        // 2 sources

                        while (var21_43.hasNext()) {
                            element$iv$iv = var21_43.next();
                            var23_48 = (String)element$iv$iv;
                            var28_53 = element$iv$iv;
                            var27_30 = result$iv;
                            $i$a$-associateWith-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$metrics$1 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = dataSourceIds;
                            $continuation.L$2 = dataDestinationIds;
                            $continuation.L$3 = result$iv;
                            $continuation.L$4 = var21_43;
                            $continuation.L$5 = var27_30;
                            $continuation.L$6 = var28_53;
                            $continuation.label = 2;
                            v1 = this.metricsAggregator.fetchEventMetricsPlaceholder(CollectionsKt.listOf((Object)it), (Continuation)$continuation);
                            if (v1 == var33_7) {
                                return var33_7;
                            }
                            ** GOTO lbl102
                        }
                        break;
                    }
                }
                case 2: {
                    $i$f$associateWith = false;
                    $i$f$associateWithTo = false;
                    $i$a$-associateWith-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$metrics$1 = false;
                    var28_53 = $continuation.L$6;
                    var27_30 = (Map)$continuation.L$5;
                    var21_43 = (Iterator<T>)$continuation.L$4;
                    result$iv = (LinkedHashMap)$continuation.L$3;
                    dataDestinationIds = (List)$continuation.L$2;
                    dataSourceIds = (List)$continuation.L$1;
                    this = (TenantPipelineTotalMetricsQuery)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl102:
                    // 2 sources

                    var29_54 = (EventMetricsSnapshot)v1;
                    var27_30.put(var28_53, var29_54);
                    ** GOTO lbl70
                }
            }
            item$iv$iv = result$iv;
        }
        metrics = item$iv$iv;
        $this$filter$iv = metrics.entrySet();
        $i$f$filter = false;
        result$iv = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (T element$iv$iv : $this$filterTo$iv$iv) {
            it = (Map.Entry)element$iv$iv;
            $i$a$-filter-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataSourceActivities$1 = false;
            if (!dataSourceIds.contains(it.getKey())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        var17_35 = 0L;
        for (E $i$f$filterTo : $this$filter$iv) {
            var21_43 = (Map.Entry)$i$f$filterTo;
            var27_31 = var17_35;
            $i$a$-sumOfLong-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataSourceActivities$2 = false;
            metrics = (EventMetricsSnapshot)var21_43.getValue();
            var29_55 = metrics.getEventsReceived().getCount();
            var17_35 = var27_31 + var29_55;
        }
        dataSourceActivities = var17_35;
        $this$filter$iv = metrics.entrySet();
        $i$f$filter = false;
        $i$f$filterTo = $this$filter$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$filterTo = false;
        for (E element$iv$iv : $this$filterTo$iv$iv) {
            it = (Map.Entry)element$iv$iv;
            $i$a$-filter-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataDestinationActivities$1 = false;
            if (!dataDestinationIds.contains(it.getKey())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        $this$filter$iv = (List)destination$iv$iv;
        var19_39 = 0L;
        for (T var22_47 : $this$filter$iv) {
            var23_48 = (Map.Entry)var22_47;
            var27_32 = var19_39;
            $i$a$-sumOfLong-TenantPipelineTotalMetricsQuery$fetchPipelineTotalMetrics$dataDestinationActivities$2 = false;
            metrics = (EventMetricsSnapshot)var23_48.getValue();
            var29_56 = metrics.getEventsSent().getCount();
            var19_39 = var27_32 + var29_56;
        }
        dataDestinationActivities = var19_39;
        pipelineActivity = new PipelineTotalMetricsDTO(dataSourceActivities, dataDestinationActivities);
        v2 = DataFetcherResult.newResult().data((Object)pipelineActivity).build();
        Intrinsics.checkNotNullExpressionValue((Object)v2, (String)"build(...)");
        return v2;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<DataFetcherResult<PipelineTotalMetricsDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$fetchPipelineTotalMetrics(TenantPipelineTotalMetricsQuery $this, PipelineDTO pipeline, long startTimestamp, long endTimestamp, Continuation $completion) {
        return $this.fetchPipelineTotalMetrics(pipeline, startTimestamp, endTimestamp, (Continuation<? super DataFetcherResult<PipelineTotalMetricsDTO>>)$completion);
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(TenantPipelineTotalMetricsQuery $this) {
        return $this.pipelineManager;
    }
}

