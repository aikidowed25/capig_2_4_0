/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.GraphQLError
 *  graphql.execution.DataFetcherResult
 *  graphql.execution.DataFetcherResult$Builder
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
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventActivityPipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineMetricsDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationActivityDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceActivityDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.GraphQLError;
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
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000~\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 ,2\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001:\u0001,B/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ@\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u00182\f\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u001b0\u001aH\u0082@\u00a2\u0006\u0002\u0010\u001cJ.\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001e\u001a\u00020\u00132\u0006\u0010\u001f\u001a\u00020 2\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0082@\u00a2\u0006\u0002\u0010!J\u001f\u0010\"\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010#\u001a\u0004\u0018\u00010$H\u0096\u0002JP\u0010%\u001a\b\u0012\u0004\u0012\u00020&0\u00162\u0006\u0010\u001e\u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00162\f\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00162\f\u0010)\u001a\b\u0012\u0004\u0012\u00020*0\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0082@\u00a2\u0006\u0002\u0010+R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006-"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineMetricsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineMetricsDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "fetcher", "fetchMetricsWithErrorHandling", "", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "ids", "", "timeWindow", "", "errors", "", "Lgraphql/GraphQLError;", "(Ljava/util/List;Ljava/lang/Integer;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPipelineMetrics", "tenantId", "pipeline", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getEventMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventActivityPipelineDTO;", "sourceTypes", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "destinationTypes", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineMetricsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineMetricsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,212:1\n1557#2:213\n1628#2,3:214\n1557#2:217\n1628#2,3:218\n774#2:221\n865#2,2:222\n1557#2:224\n1628#2,3:225\n774#2:228\n865#2,2:229\n1557#2:231\n1628#2,3:232\n1557#2:235\n1628#2,3:236\n1557#2:239\n1628#2,3:240\n1279#2,2:243\n1293#2,4:245\n126#3:249\n153#3,3:250\n*S KotlinDebug\n*F\n+ 1 PipelineMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineMetricsQuery\n*L\n69#1:213\n69#1:214,3\n70#1:217\n70#1:218,3\n89#1:221\n89#1:222,2\n90#1:224\n90#1:225,3\n97#1:228\n97#1:229,2\n98#1:231\n98#1:232,3\n111#1:235\n111#1:236,3\n112#1:239\n112#1:240,3\n144#1:243,2\n144#1:245,4\n191#1:249\n191#1:250,3\n*E\n"})
public final class PipelineMetricsQuery
implements DataFetcher<CompletionStage<DataFetcherResult<PipelineMetricsDTO>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<PipelineMetricsDTO>>> fetcher;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PipelineMetricsQuery(@NotNull CloudBridgeScopes scopes, @NotNull MetricsAggregator metricsAggregator, @NotNull PipelineManager pipelineManager, @NotNull CloudbridgeFlags flags, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.metricsAggregator = metricsAggregator;
        this.pipelineManager = pipelineManager;
        this.flags = flags;
        this.clusterMetadata = clusterMetadata;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<PipelineMetricsDTO>>, Object>(this, null){
            Object L$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ PipelineMetricsQuery this$0;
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
                        timeWindowMin = (Integer)env.getArgument("timeWindowMin");
                        v0 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v0);
                        pipelineId = (String)v0;
                        v1 = PipelineMetricsQuery.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.L$1 = timeWindowMin;
                        this.label = 1;
                        v2 = PipelineManager.getPipeline$default(v1, tenantId, pipelineId, null, null, null, false, (Continuation)this, 60, null);
                        if (v2 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl25
                    }
                    case 1: {
                        timeWindowMin = (Integer)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl25:
                        // 2 sources

                        pipeline = (PipelineDTO)v2;
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 2;
                        v3 = PipelineMetricsQuery.access$fetchPipelineMetrics(this.this$0, tenantId, pipeline, timeWindowMin, (Continuation)this);
                        if (v3 == var7_2) {
                            return var7_2;
                        }
                        ** GOTO lbl37
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl37:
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<PipelineMetricsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object fetchPipelineMetrics(String var1_1, PipelineDTO var2_2, Integer var3_3, Continuation<? super DataFetcherResult<PipelineMetricsDTO>> $completion) {
        if (!($completion instanceof fetchPipelineMetrics.1)) ** GOTO lbl-1000
        var34_5 = $completion;
        if ((var34_5.label & -2147483648) != 0) {
            var34_5.label -= -2147483648;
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
                Object L$7;
                Object L$8;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineMetricsQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineMetricsQuery.access$fetchPipelineMetrics(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var39_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$map$iv = pipeline.getDataSources();
                $i$f$map = false;
                var8_11 = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    var13_21 = (DataSourceDTO)item$iv$iv;
                    var26_25 = destination$iv$iv /* !! */ ;
                    $i$a$-map-PipelineMetricsQuery$fetchPipelineMetrics$dataSourceIds$1 = false;
                    var26_25.add(it.getId());
                }
                dataSourceIds = (List)destination$iv$iv /* !! */ ;
                $this$map$iv = pipeline.getDataDestinations();
                $i$f$map = false;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (E item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-map-PipelineMetricsQuery$fetchPipelineMetrics$dataSourceIds$1 = (DataDestinationDTO)item$iv$iv;
                    var26_25 = destination$iv$iv;
                    $i$a$-map-PipelineMetricsQuery$fetchPipelineMetrics$dataDestinationIds$1 = false;
                    var26_25.add(it.getId());
                }
                dataDestinationIds = (List)destination$iv$iv;
                ids = CollectionsKt.plus((Collection)dataSourceIds, (Iterable)dataDestinationIds);
                errors = new ArrayList<E>();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipeline;
                $continuation.L$3 = timeWindow;
                $continuation.L$4 = dataSourceIds;
                $continuation.L$5 = dataDestinationIds;
                $continuation.L$6 = ids;
                $continuation.L$7 = errors;
                $continuation.label = 1;
                v0 = this.fetchMetricsWithErrorHandling(ids, timeWindow, errors, (Continuation<? super Map<String, EventMetricsSnapshot>>)$continuation);
                if (v0 == var39_7) {
                    return var39_7;
                }
                ** GOTO lbl64
            }
            case 1: {
                errors = (List)$continuation.L$7;
                ids = (List)$continuation.L$6;
                dataDestinationIds = (List)$continuation.L$5;
                dataSourceIds = (List)$continuation.L$4;
                timeWindow = (Integer)$continuation.L$3;
                pipeline = (PipelineDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineMetricsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl64:
                // 2 sources

                metrics = (Map)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipeline;
                $continuation.L$3 = timeWindow;
                $continuation.L$4 = dataSourceIds;
                $continuation.L$5 = dataDestinationIds;
                $continuation.L$6 = ids;
                $continuation.L$7 = errors;
                $continuation.L$8 = metrics;
                $continuation.label = 2;
                v1 = this.flags.get("UI_METRICS", (Continuation)$continuation);
                if (v1 == var39_7) {
                    return var39_7;
                }
                ** GOTO lbl91
            }
            case 2: {
                metrics = (Map)$continuation.L$8;
                errors = (List)$continuation.L$7;
                ids = (List)$continuation.L$6;
                dataDestinationIds = (List)$continuation.L$5;
                dataSourceIds = (List)$continuation.L$4;
                timeWindow = (Integer)$continuation.L$3;
                pipeline = (PipelineDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (PipelineMetricsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl91:
                // 2 sources

                v2 = ((CloudbridgeFlagSet)v1).getBool("enabled");
                isUiMetricsEnabled = v2 != null ? v2 : true;
                liteMetricsEnabled = this.clusterMetadata.getLiteMetricsEnabled();
                snapshotId = ((Collection)errors).isEmpty() == false != false || isUiMetricsEnabled == false ? "PipelineMetricsSnapshot:global-placeholder" : (liteMetricsEnabled != false ? "PipelineMetricsSnapshot:global-lite" : "PipelineMetricsSnapshot:global");
                $this$filter$iv = metrics.entrySet();
                $i$f$filter = false;
                var16_29 = $this$filter$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Map.Entry)element$iv$iv;
                    $i$a$-filter-PipelineMetricsQuery$fetchPipelineMetrics$dataSourceActivities$1 = false;
                    if (!dataSourceIds.contains(it.getKey())) continue;
                    destination$iv$iv /* !! */ .add(element$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv /* !! */ ;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    it = (Map.Entry)item$iv$iv;
                    var26_25 = destination$iv$iv /* !! */ ;
                    $i$a$-map-PipelineMetricsQuery$fetchPipelineMetrics$dataSourceActivities$2 = false;
                    sourceId = (String)it.getKey();
                    metrics = (EventMetricsSnapshot)it.getValue();
                    var26_25.add(new DataSourceActivityDTO(sourceId, metrics.getEventsReceived().getCount()));
                }
                dataSourceActivities = (List)destination$iv$iv /* !! */ ;
                $this$filter$iv = metrics.entrySet();
                $i$f$filter = false;
                destination$iv$iv /* !! */  = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (E element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Map.Entry)element$iv$iv;
                    $i$a$-filter-PipelineMetricsQuery$fetchPipelineMetrics$dataDestinationActivities$1 = false;
                    if (!dataDestinationIds.contains(it.getKey())) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (E item$iv$iv : $this$mapTo$iv$iv) {
                    it = (Map.Entry)item$iv$iv;
                    var26_25 = destination$iv$iv;
                    $i$a$-map-PipelineMetricsQuery$fetchPipelineMetrics$dataDestinationActivities$2 = false;
                    destinationId = (String)it.getKey();
                    metrics = (EventMetricsSnapshot)it.getValue();
                    var26_25.add(new DataDestinationActivityDTO(destinationId, metrics.getEventsSent().getCount()));
                }
                dataDestinationActivities = (List)destination$iv$iv;
                var27_56 = snapshotId;
                var26_25 = DataFetcherResult.newResult();
                $i$f$map = pipeline.getDataSources();
                var30_57 = ids;
                var29_58 = var1_1;
                var28_59 = this;
                $i$f$map = false;
                destination$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-map-PipelineMetricsQuery$fetchPipelineMetrics$dataDestinationActivities$2 = (DataSourceDTO)item$iv$iv;
                    var31_60 = destination$iv$iv;
                    $i$a$-map-PipelineMetricsQuery$fetchPipelineMetrics$2 = false;
                    var31_60.add(it.getType());
                }
                var31_60 = (List)destination$iv$iv;
                $this$map$iv = pipeline.getDataDestinations();
                $i$f$map = false;
                $this$mapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    it = (DataDestinationDTO)item$iv$iv;
                    var32_61 = destination$iv$iv;
                    $i$a$-map-PipelineMetricsQuery$fetchPipelineMetrics$3 = false;
                    var32_61.add(it.getType());
                }
                var32_61 = (List)destination$iv$iv;
                $continuation.L$0 = dataSourceActivities;
                $continuation.L$1 = dataDestinationActivities;
                $continuation.L$2 = var26_25;
                $continuation.L$3 = var27_56;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 3;
                v3 = super.getEventMetrics(var29_58, var30_57, (List<? extends DataSourceType>)var31_60, (List<? extends DataDestinationType>)var32_61, timeWindow, (Continuation<? super List<EventActivityPipelineDTO>>)$continuation);
                if (v3 == var39_7) {
                    return var39_7;
                }
                ** GOTO lbl202
            }
            case 3: {
                var27_56 = (String)$continuation.L$3;
                var26_25 = (DataFetcherResult.Builder)$continuation.L$2;
                dataDestinationActivities = (List)$continuation.L$1;
                dataSourceActivities = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl202:
                // 2 sources

                var28_59 = v3;
                var35_62 = dataDestinationActivities;
                var36_63 = dataSourceActivities;
                var37_64 = (List)var28_59;
                var38_65 = var27_56;
                v4 = var26_25.data((Object)new PipelineMetricsDTO(var38_65, var37_64, var36_63, var35_62)).build();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"build(...)");
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchMetricsWithErrorHandling(List<String> var1_1, Integer var2_2, List<GraphQLError> var3_3, Continuation<? super Map<String, EventMetricsSnapshot>> $completion) {
        block13: {
            if (!($completion instanceof fetchMetricsWithErrorHandling.1)) ** GOTO lbl-1000
            var20_5 = $completion;
            if ((var20_5.label & -2147483648) != 0) {
                var20_5.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    /* synthetic */ Object result;
                    final /* synthetic */ PipelineMetricsQuery this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return PipelineMetricsQuery.access$fetchMetricsWithErrorHandling(this.this$0, null, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var21_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = timeWindow;
                    $continuation.L$0 = this;
                    $continuation.L$1 = ids;
                    $continuation.L$2 = errors;
                    $continuation.label = 1;
                    v1 = MetricsAggregator.DefaultImpls.fetchEventMetricsPerPixel$default((MetricsAggregator)this.metricsAggregator, (List)ids, (int)(v0 != null ? v0.intValue() : 60), (long)0L, (Continuation)$continuation, (int)4, null);
                    ** if (v1 != var21_7) goto lbl22
lbl21:
                    // 1 sources

                    return var21_7;
lbl22:
                    // 1 sources

                    ** GOTO lbl31
                }
                case 1: {
                    errors = (List)$continuation.L$2;
                    ids = (List)$continuation.L$1;
                    this = (PipelineMetricsQuery)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl31:
                        // 2 sources

                        var5_8 = (Map)v1;
                        break block13;
                    }
                    catch (Exception e) {
                        PipelineMetricsQuery.logger.error((Throwable)e, (Function0)fetchMetricsWithErrorHandling.2.INSTANCE);
                        var3_3.add((GraphQLError)new InternalServerSGException("Failed to get latest events numbers.", null, 2, null));
                        $this$associateWith$iv = ids;
                        $i$f$associateWith = false;
                        result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                        $this$associateWithTo$iv$iv = $this$associateWith$iv;
                        $i$f$associateWithTo = false;
                        var12_15 = $this$associateWithTo$iv$iv.iterator();
lbl43:
                        // 2 sources

                        while (var12_15.hasNext()) {
                            element$iv$iv = var12_15.next();
                            var14_17 = (String)element$iv$iv;
                            var17_20 = element$iv$iv;
                            var16_19 = result$iv;
                            $i$a$-associateWith-PipelineMetricsQuery$fetchMetricsWithErrorHandling$3 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = result$iv;
                            $continuation.L$2 = var12_15;
                            $continuation.L$3 = var16_19;
                            $continuation.L$4 = var17_20;
                            $continuation.label = 2;
                            v2 = this.metricsAggregator.fetchEventMetricsPlaceholder(CollectionsKt.listOf((Object)it), (Continuation)$continuation);
                            if (v2 == var21_7) {
                                return var21_7;
                            }
                            ** GOTO lbl71
                        }
                        break;
                    }
                }
                case 2: {
                    $i$f$associateWith = false;
                    $i$f$associateWithTo = false;
                    $i$a$-associateWith-PipelineMetricsQuery$fetchMetricsWithErrorHandling$3 = false;
                    var17_20 = $continuation.L$4;
                    var16_19 = (Map)$continuation.L$3;
                    var12_15 = (Iterator<T>)$continuation.L$2;
                    result$iv = (LinkedHashMap<K, V>)$continuation.L$1;
                    this = (PipelineMetricsQuery)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl71:
                    // 2 sources

                    var18_21 = (EventMetricsSnapshot)v2;
                    var16_19.put(var17_20, var18_21);
                    ** GOTO lbl43
                }
            }
            var5_8 = result$iv;
        }
        return var5_8;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object getEventMetrics(String var1_1, List<String> var2_2, List<? extends DataSourceType> var3_3, List<? extends DataDestinationType> var4_4, Integer var5_5, Continuation<? super List<EventActivityPipelineDTO>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [7[CASE], 4[SWITCH]], but top level block is 2[TRYBLOCK]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    @NotNull
    public CompletionStage<DataFetcherResult<PipelineMetricsDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ Object access$fetchPipelineMetrics(PipelineMetricsQuery $this, String tenantId, PipelineDTO pipeline, Integer timeWindow, Continuation $completion) {
        return $this.fetchPipelineMetrics(tenantId, pipeline, timeWindow, (Continuation<? super DataFetcherResult<PipelineMetricsDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$fetchMetricsWithErrorHandling(PipelineMetricsQuery $this, List ids, Integer timeWindow, List errors, Continuation $completion) {
        return $this.fetchMetricsWithErrorHandling(ids, timeWindow, errors, (Continuation<? super Map<String, EventMetricsSnapshot>>)$completion);
    }

    public static final /* synthetic */ Object access$getEventMetrics(PipelineMetricsQuery $this, String tenantId, List ids, List sourceTypes, List destinationTypes, Integer timeWindow, Continuation $completion) {
        return $this.getEventMetrics(tenantId, ids, sourceTypes, destinationTypes, timeWindow, (Continuation<? super List<EventActivityPipelineDTO>>)$completion);
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(PipelineMetricsQuery $this) {
        return $this.pipelineManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineMetricsQuery$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

