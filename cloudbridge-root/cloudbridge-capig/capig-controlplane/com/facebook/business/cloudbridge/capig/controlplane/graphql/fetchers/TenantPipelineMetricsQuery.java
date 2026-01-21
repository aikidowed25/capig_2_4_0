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
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TenantPipelineMetricsQuery;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0084\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 /2\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001:\u0001/B/\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJF\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0013\u0012\u0004\u0012\u00020\u00140\u00122\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001a2\f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001d0\u001cH\u0082@\u00a2\u0006\u0002\u0010\u001eJ4\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010 \u001a\u00020\u00132\u0006\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020\u001a2\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010$J\u001f\u0010%\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010&\u001a\u0004\u0018\u00010'H\u0096\u0002JV\u0010(\u001a\b\u0012\u0004\u0012\u00020)0\u00162\u0006\u0010 \u001a\u00020\u00132\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00130\u00162\f\u0010*\u001a\b\u0012\u0004\u0012\u00020+0\u00162\f\u0010,\u001a\b\u0012\u0004\u0012\u00020-0\u00162\u0006\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u001aH\u0082@\u00a2\u0006\u0002\u0010.R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0010\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00060"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineMetricsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineMetricsDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "fetcher", "fetchMetricsWithErrorHandling", "", "", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "ids", "", "timeWindow", "", "endTimestamp", "", "errors", "", "Lgraphql/GraphQLError;", "(Ljava/util/List;IJLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchPipelineMetrics", "tenantId", "pipeline", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "startTimestamp", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;JJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getEventMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventActivityPipelineDTO;", "sourceTypes", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "destinationTypes", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nTenantPipelineMetricsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 TenantPipelineMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineMetricsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,195:1\n1557#2:196\n1628#2,3:197\n1557#2:200\n1628#2,3:201\n774#2:204\n865#2,2:205\n1557#2:207\n1628#2,3:208\n774#2:211\n865#2,2:212\n1557#2:214\n1628#2,3:215\n1557#2:218\n1628#2,3:219\n1557#2:222\n1628#2,3:223\n1279#2,2:226\n1293#2,4:228\n126#3:232\n153#3,3:233\n*S KotlinDebug\n*F\n+ 1 TenantPipelineMetricsQuery.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineMetricsQuery\n*L\n70#1:196\n70#1:197,3\n71#1:200\n71#1:201,3\n93#1:204\n93#1:205,2\n94#1:207\n94#1:208,3\n101#1:211\n101#1:212,2\n102#1:214\n102#1:215,3\n115#1:218\n115#1:219,3\n116#1:222\n116#1:223,3\n141#1:226,2\n141#1:228,4\n177#1:232\n177#1:233,3\n*E\n"})
public final class TenantPipelineMetricsQuery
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
    public TenantPipelineMetricsQuery(@NotNull CloudBridgeScopes scopes, @NotNull MetricsAggregator metricsAggregator, @NotNull PipelineManager pipelineManager, @NotNull CloudbridgeFlags flags, @NotNull ClusterMetadata clusterMetadata) {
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
            long J$0;
            long J$1;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ TenantPipelineMetricsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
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
                        startTimestamp = Long.parseLong((String)v1);
                        v2 = env.getArgument("endTimestamp");
                        Intrinsics.checkNotNull((Object)v2);
                        endTimestamp = Long.parseLong((String)v2);
                        v3 = TenantPipelineMetricsQuery.access$getPipelineManager$p(this.this$0);
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = tenantId;
                        this.J$0 = startTimestamp;
                        this.J$1 = endTimestamp;
                        this.label = 1;
                        v4 = PipelineManager.getPipeline$default(v3, tenantId, pipelineId, null, null, null, false, (Continuation)this, 60, null);
                        if (v4 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl32
                    }
                    case 1: {
                        endTimestamp = this.J$1;
                        startTimestamp = this.J$0;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl32:
                        // 2 sources

                        pipeline = (PipelineDTO)v4;
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.L$0 = null;
                        this.label = 2;
                        v5 = TenantPipelineMetricsQuery.access$fetchPipelineMetrics(this.this$0, tenantId, pipeline, startTimestamp, endTimestamp, (Continuation)this);
                        if (v5 == var10_2) {
                            return var10_2;
                        }
                        ** GOTO lbl43
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl43:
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

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<PipelineMetricsDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object fetchPipelineMetrics(String var1_1, PipelineDTO var2_2, long var3_3, long var5_4, Continuation<? super DataFetcherResult<PipelineMetricsDTO>> $completion) {
        if (!($completion instanceof fetchPipelineMetrics.1)) ** GOTO lbl-1000
        var38_6 = $completion;
        if ((var38_6.label & -2147483648) != 0) {
            var38_6.label -= -2147483648;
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
                long J$0;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ TenantPipelineMetricsQuery this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return TenantPipelineMetricsQuery.access$fetchPipelineMetrics(this.this$0, null, null, 0L, 0L, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var43_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$map$iv = pipeline.getDataSources();
                $i$f$map = false;
                var11_12 = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    var16_23 = (DataSourceDTO)item$iv$iv;
                    var30_27 = destination$iv$iv /* !! */ ;
                    $i$a$-map-TenantPipelineMetricsQuery$fetchPipelineMetrics$dataSourceIds$1 = false;
                    var30_27.add(it.getId());
                }
                dataSourceIds = (List)destination$iv$iv /* !! */ ;
                $this$map$iv = pipeline.getDataDestinations();
                $i$f$map = false;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (E item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-map-TenantPipelineMetricsQuery$fetchPipelineMetrics$dataSourceIds$1 = (DataDestinationDTO)item$iv$iv;
                    var30_27 = destination$iv$iv;
                    $i$a$-map-TenantPipelineMetricsQuery$fetchPipelineMetrics$dataDestinationIds$1 = false;
                    var30_27.add(it.getId());
                }
                dataDestinationIds = (List)destination$iv$iv;
                ids = CollectionsKt.plus((Collection)dataSourceIds, (Iterable)dataDestinationIds);
                errors = new ArrayList<E>();
                timeWindow = (int)(Math.abs(endTimestamp - startTimestamp) / (long)60);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipeline;
                $continuation.L$3 = dataSourceIds;
                $continuation.L$4 = dataDestinationIds;
                $continuation.L$5 = ids;
                $continuation.L$6 = errors;
                $continuation.J$0 = endTimestamp;
                $continuation.I$0 = timeWindow;
                $continuation.label = 1;
                v0 = this.fetchMetricsWithErrorHandling(ids, timeWindow, endTimestamp, errors, (Continuation<? super Map<String, EventMetricsSnapshot>>)$continuation);
                if (v0 == var43_8) {
                    return var43_8;
                }
                ** GOTO lbl67
            }
            case 1: {
                timeWindow = $continuation.I$0;
                endTimestamp = $continuation.J$0;
                errors = (List)$continuation.L$6;
                ids = (List)$continuation.L$5;
                dataDestinationIds = (List)$continuation.L$4;
                dataSourceIds = (List)$continuation.L$3;
                pipeline = (PipelineDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantPipelineMetricsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl67:
                // 2 sources

                metrics = (Map)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipeline;
                $continuation.L$3 = dataSourceIds;
                $continuation.L$4 = dataDestinationIds;
                $continuation.L$5 = ids;
                $continuation.L$6 = errors;
                $continuation.L$7 = metrics;
                $continuation.J$0 = endTimestamp;
                $continuation.I$0 = timeWindow;
                $continuation.label = 2;
                v1 = this.flags.get("UI_METRICS", (Continuation)$continuation);
                if (v1 == var43_8) {
                    return var43_8;
                }
                ** GOTO lbl96
            }
            case 2: {
                timeWindow = $continuation.I$0;
                endTimestamp = $continuation.J$0;
                metrics = (Map)$continuation.L$7;
                errors = (List)$continuation.L$6;
                ids = (List)$continuation.L$5;
                dataDestinationIds = (List)$continuation.L$4;
                dataSourceIds = (List)$continuation.L$3;
                pipeline = (PipelineDTO)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (TenantPipelineMetricsQuery)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl96:
                // 2 sources

                v2 = ((CloudbridgeFlagSet)v1).getBool("enabled");
                isUiMetricsEnabled = v2 != null ? v2 : true;
                liteMetricsEnabled = this.clusterMetadata.getLiteMetricsEnabled();
                snapshotId = ((Collection)errors).isEmpty() == false != false || isUiMetricsEnabled == false ? "PipelineMetricsSnapshot:global-placeholder" : (liteMetricsEnabled != false ? "PipelineMetricsSnapshot:global-lite" : "PipelineMetricsSnapshot:global");
                $this$filter$iv = metrics.entrySet();
                $i$f$filter = false;
                var20_33 = $this$filter$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Map.Entry)element$iv$iv;
                    $i$a$-filter-TenantPipelineMetricsQuery$fetchPipelineMetrics$dataSourceActivities$1 = false;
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
                    var30_27 = destination$iv$iv /* !! */ ;
                    $i$a$-map-TenantPipelineMetricsQuery$fetchPipelineMetrics$dataSourceActivities$2 = false;
                    sourceId = (String)it.getKey();
                    metrics = (EventMetricsSnapshot)it.getValue();
                    var30_27.add(new DataSourceActivityDTO(sourceId, metrics.getEventsReceived().getCount()));
                }
                dataSourceActivities = (List)destination$iv$iv /* !! */ ;
                $this$filter$iv = metrics.entrySet();
                $i$f$filter = false;
                destination$iv$iv /* !! */  = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (E element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Map.Entry)element$iv$iv;
                    $i$a$-filter-TenantPipelineMetricsQuery$fetchPipelineMetrics$dataDestinationActivities$1 = false;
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
                    var30_27 = destination$iv$iv;
                    $i$a$-map-TenantPipelineMetricsQuery$fetchPipelineMetrics$dataDestinationActivities$2 = false;
                    destinationId = (String)it.getKey();
                    metrics = (EventMetricsSnapshot)it.getValue();
                    var30_27.add(new DataDestinationActivityDTO(destinationId, metrics.getEventsSent().getCount()));
                }
                dataDestinationActivities = (List)destination$iv$iv;
                var31_60 = snapshotId;
                var30_27 = DataFetcherResult.newResult();
                $i$f$map = pipeline.getDataSources();
                var34_61 = ids;
                var33_62 = var1_1;
                var32_63 = this;
                $i$f$map = false;
                destination$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-map-TenantPipelineMetricsQuery$fetchPipelineMetrics$dataDestinationActivities$2 = (DataSourceDTO)item$iv$iv;
                    var35_64 = destination$iv$iv;
                    $i$a$-map-TenantPipelineMetricsQuery$fetchPipelineMetrics$2 = false;
                    var35_64.add(it.getType());
                }
                var35_64 = (List)destination$iv$iv;
                $this$map$iv = pipeline.getDataDestinations();
                $i$f$map = false;
                $this$mapTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    it = (DataDestinationDTO)item$iv$iv;
                    var36_65 = destination$iv$iv;
                    $i$a$-map-TenantPipelineMetricsQuery$fetchPipelineMetrics$3 = false;
                    var36_65.add(it.getType());
                }
                var36_65 = (List)destination$iv$iv;
                $continuation.L$0 = dataSourceActivities;
                $continuation.L$1 = dataDestinationActivities;
                $continuation.L$2 = var30_27;
                $continuation.L$3 = var31_60;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 3;
                v3 = super.getEventMetrics(var33_62, var34_61, (List<? extends DataSourceType>)var35_64, (List<? extends DataDestinationType>)var36_65, timeWindow, endTimestamp, (Continuation<? super List<EventActivityPipelineDTO>>)$continuation);
                if (v3 == var43_8) {
                    return var43_8;
                }
                ** GOTO lbl206
            }
            case 3: {
                var31_60 = (String)$continuation.L$3;
                var30_27 = (DataFetcherResult.Builder)$continuation.L$2;
                dataDestinationActivities = (List)$continuation.L$1;
                dataSourceActivities = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl206:
                // 2 sources

                var32_63 = v3;
                var39_66 = dataDestinationActivities;
                var40_67 = dataSourceActivities;
                var41_68 = (List)var32_63;
                var42_69 = var31_60;
                v4 = var30_27.data((Object)new PipelineMetricsDTO(var42_69, var41_68, var40_67, var39_66)).build();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"build(...)");
                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchMetricsWithErrorHandling(List<String> var1_1, int var2_2, long var3_3, List<GraphQLError> var5_4, Continuation<? super Map<String, EventMetricsSnapshot>> $completion) {
        block13: {
            if (!($completion instanceof fetchMetricsWithErrorHandling.1)) ** GOTO lbl-1000
            var22_6 = $completion;
            if ((var22_6.label & -2147483648) != 0) {
                var22_6.label -= -2147483648;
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
                    final /* synthetic */ TenantPipelineMetricsQuery this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return TenantPipelineMetricsQuery.access$fetchMetricsWithErrorHandling(this.this$0, null, 0, 0L, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var23_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = ids;
                    $continuation.L$2 = errors;
                    $continuation.label = 1;
                    v0 = this.metricsAggregator.fetchEventMetricsPerPixel(ids, (int)timeWindow, (long)endTimestamp, (Continuation)$continuation);
                    ** if (v0 != var23_8) goto lbl21
lbl20:
                    // 1 sources

                    return var23_8;
lbl21:
                    // 1 sources

                    ** GOTO lbl30
                }
                case 1: {
                    errors = (List)$continuation.L$2;
                    ids = (List)$continuation.L$1;
                    this = (TenantPipelineMetricsQuery)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl30:
                        // 2 sources

                        var7_9 = (Map)v0;
                        break block13;
                    }
                    catch (Exception e) {
                        TenantPipelineMetricsQuery.logger.error((Throwable)e, (Function0)fetchMetricsWithErrorHandling.2.INSTANCE);
                        errors.add(new InternalServerSGException("Failed to get latest events numbers.", null, 2, null));
                        $this$associateWith$iv = ids;
                        $i$f$associateWith = false;
                        result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                        $this$associateWithTo$iv$iv = $this$associateWith$iv;
                        $i$f$associateWithTo = false;
                        var14_16 = $this$associateWithTo$iv$iv.iterator();
lbl42:
                        // 2 sources

                        while (var14_16.hasNext()) {
                            element$iv$iv = var14_16.next();
                            var16_18 = (String)element$iv$iv;
                            var19_21 = element$iv$iv;
                            var18_20 = result$iv;
                            $i$a$-associateWith-TenantPipelineMetricsQuery$fetchMetricsWithErrorHandling$3 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = result$iv;
                            $continuation.L$2 = var14_16;
                            $continuation.L$3 = var18_20;
                            $continuation.L$4 = var19_21;
                            $continuation.label = 2;
                            v1 = this.metricsAggregator.fetchEventMetricsPlaceholder(CollectionsKt.listOf((Object)it), (Continuation)$continuation);
                            if (v1 == var23_8) {
                                return var23_8;
                            }
                            ** GOTO lbl70
                        }
                        break;
                    }
                }
                case 2: {
                    $i$f$associateWith = false;
                    $i$f$associateWithTo = false;
                    $i$a$-associateWith-TenantPipelineMetricsQuery$fetchMetricsWithErrorHandling$3 = false;
                    var19_21 = $continuation.L$4;
                    var18_20 = (Map)$continuation.L$3;
                    var14_16 = (Iterator<T>)$continuation.L$2;
                    result$iv = (LinkedHashMap<K, V>)$continuation.L$1;
                    this = (TenantPipelineMetricsQuery)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl70:
                    // 2 sources

                    var20_22 = (EventMetricsSnapshot)v1;
                    var18_20.put(var19_21, var20_22);
                    ** GOTO lbl42
                }
            }
            var7_9 = result$iv;
        }
        return var7_9;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object getEventMetrics(String var1_1, List<String> var2_2, List<? extends DataSourceType> var3_3, List<? extends DataDestinationType> var4_4, int var5_5, long var6_6, Continuation<? super List<EventActivityPipelineDTO>> $completion) {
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

    public static final /* synthetic */ Object access$fetchPipelineMetrics(TenantPipelineMetricsQuery $this, String tenantId, PipelineDTO pipeline, long startTimestamp, long endTimestamp, Continuation $completion) {
        return $this.fetchPipelineMetrics(tenantId, pipeline, startTimestamp, endTimestamp, (Continuation<? super DataFetcherResult<PipelineMetricsDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$fetchMetricsWithErrorHandling(TenantPipelineMetricsQuery $this, List ids, int timeWindow, long endTimestamp, List errors, Continuation $completion) {
        return $this.fetchMetricsWithErrorHandling(ids, timeWindow, endTimestamp, errors, (Continuation<? super Map<String, EventMetricsSnapshot>>)$completion);
    }

    public static final /* synthetic */ Object access$getEventMetrics(TenantPipelineMetricsQuery $this, String tenantId, List ids, List sourceTypes, List destinationTypes, int timeWindow, long endTimestamp, Continuation $completion) {
        return $this.getEventMetrics(tenantId, ids, sourceTypes, destinationTypes, timeWindow, endTimestamp, (Continuation<? super List<EventActivityPipelineDTO>>)$completion);
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(TenantPipelineMetricsQuery $this) {
        return $this.pipelineManager;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineMetricsQuery$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

