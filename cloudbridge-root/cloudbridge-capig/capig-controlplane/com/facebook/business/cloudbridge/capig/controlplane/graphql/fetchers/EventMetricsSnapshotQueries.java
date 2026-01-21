/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.scalars.ID
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  graphql.GraphQLError
 *  graphql.execution.DataFetcherResult
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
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

import com.expediagroup.graphql.generator.scalars.ID;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.ConversionsApiPublishSummaryDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainActivityDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventActivityDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterConnectionDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterStateDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventMetricsSnapshotDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventTrafficSummaryDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventFiltersQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventMetricsSnapshotQueries;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import graphql.GraphQLError;
import graphql.execution.DataFetcherResult;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.time.Instant;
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
import kotlin.TuplesKt;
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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0080\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010!\n\u0002\u0018\u0002\n\u0002\b\b\u0018\u0000 32\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001:\u00013B7\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J<\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00182\u0006\u0010\u0019\u001a\u00020\u00042\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018H\u0082@\u00a2\u0006\u0002\u0010\u001cJ,\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00160\u00182\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00182\f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u001b0\u0018H\u0002JJ\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u001f\u001a\u00020 2\u0006\u0010\u0015\u001a\u00020\u00162\u000e\u0010\u0017\u001a\n\u0012\u0004\u0012\u00020\u0016\u0018\u00010\u00182\b\u0010!\u001a\u0004\u0018\u00010\"2\n\b\u0002\u0010#\u001a\u0004\u0018\u00010\u0016H\u0082@\u00a2\u0006\u0002\u0010$JB\u0010%\u001a\u00020&2\u0006\u0010\u0015\u001a\u00020\u00162\f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00160\u00182\u0006\u0010!\u001a\u00020\"2\u0006\u0010(\u001a\u00020)2\f\u0010*\u001a\b\u0012\u0004\u0012\u00020,0+H\u0082@\u00a2\u0006\u0002\u0010-J\u001f\u0010.\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010/\u001a\u0004\u0018\u00010 H\u0096\u0002J\u0018\u00100\u001a\u00020\u00042\u0006\u00101\u001a\u00020&2\u0006\u00102\u001a\u00020\u0016H\u0002R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u0012\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00064"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventMetricsSnapshotQueries;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "Lgraphql/execution/DataFetcherResult;", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventMetricsSnapshotDTO;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "eventFiltersQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventFiltersQuery;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventFiltersQuery;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "fetcher", "addBlockedEvent", "", "tenantId", "", "pixelIds", "", "eventMetricsSnapshot", "tenantPipelines", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "(Ljava/lang/String;Ljava/util/List;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventMetricsSnapshotDTO;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "determinePixelIds", "fetchMetrics", "env", "Lgraphql/schema/DataFetchingEnvironment;", "timeWindow", "", "queryTimestampEpochSec", "(Lgraphql/schema/DataFetchingEnvironment;Ljava/lang/String;Ljava/util/List;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchMetricsWithErrorHandling", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "finalPixelIds", "queryTimestamp", "", "errors", "", "Lgraphql/GraphQLError;", "(Ljava/lang/String;Ljava/util/List;IJLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "get", "environment", "transformMetricsToDTO", "snapshot", "snapshotId", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nEventMetricsSnapshotQueries.kt\nKotlin\n*S Kotlin\n*F\n+ 1 EventMetricsSnapshotQueries.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventMetricsSnapshotQueries\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,242:1\n1368#2:243\n1454#2,2:244\n1557#2:246\n1628#2,3:247\n1456#2,3:250\n1368#2:253\n1454#2,2:254\n1557#2:256\n1628#2,3:257\n1456#2,3:260\n1187#2,2:263\n1261#2,4:265\n774#2:276\n865#2,2:277\n1557#2:279\n1628#2,3:280\n1557#2:283\n1628#2,3:284\n774#2:287\n865#2,2:288\n1557#2:290\n1628#2,3:291\n535#3:269\n520#3,6:270\n126#4:294\n153#4,3:295\n126#4:298\n153#4,3:299\n*S KotlinDebug\n*F\n+ 1 EventMetricsSnapshotQueries.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventMetricsSnapshotQueries\n*L\n114#1:243\n114#1:244,2\n114#1:246\n114#1:247,3\n114#1:250,3\n116#1:253\n116#1:254,2\n116#1:256\n116#1:257,3\n116#1:260,3\n121#1:263,2\n121#1:265,4\n172#1:276\n172#1:277,2\n172#1:279\n172#1:280,3\n174#1:283\n174#1:284,3\n176#1:287\n176#1:288,2\n179#1:290\n179#1:291,3\n126#1:269\n126#1:270,6\n220#1:294\n220#1:295,3\n231#1:298\n231#1:299,3\n*E\n"})
public final class EventMetricsSnapshotQueries
implements DataFetcher<CompletionStage<DataFetcherResult<EventMetricsSnapshotDTO>>> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final EventFiltersQuery eventFiltersQuery;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final DataFetcher<CompletionStage<DataFetcherResult<EventMetricsSnapshotDTO>>> fetcher;
    public static final int DEFAULT_TIME_WINDOW_MIN = 60;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public EventMetricsSnapshotQueries(@NotNull CloudBridgeScopes scopes, @NotNull MetricsAggregator metricsAggregator, @NotNull PipelineManager pipelineManager, @NotNull EventFiltersQuery eventFiltersQuery, @NotNull CloudbridgeFlags flags, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)eventFiltersQuery, (String)"eventFiltersQuery");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.metricsAggregator = metricsAggregator;
        this.pipelineManager = pipelineManager;
        this.eventFiltersQuery = eventFiltersQuery;
        this.flags = flags;
        this.clusterMetadata = clusterMetadata;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataFetcherResult<EventMetricsSnapshotDTO>>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ EventMetricsSnapshotQueries this$0;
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
                        List pixelIds = (List)env.getArgument("pixelIds");
                        Integer timeWindow = (Integer)env.getArgument("timeWindowMin");
                        String queryTimestampEpochSec = (String)env.getArgument("queryTimestampEpochSec");
                        Intrinsics.checkNotNull((Object)tenantId);
                        this.label = 1;
                        Object object3 = EventMetricsSnapshotQueries.access$fetchMetrics(this.this$0, env, tenantId, pixelIds, timeWindow, queryTimestampEpochSec, (Continuation)this);
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataFetcherResult<EventMetricsSnapshotDTO>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchMetrics(DataFetchingEnvironment var1_1, String var2_2, List<String> var3_3, Integer var4_4, String var5_5, Continuation<? super DataFetcherResult<EventMetricsSnapshotDTO>> $completion) {
        if (!($completion instanceof fetchMetrics.1)) ** GOTO lbl-1000
        var18_7 = $completion;
        if ((var18_7.label & -2147483648) != 0) {
            var18_7.label -= -2147483648;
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
                long J$0;
                /* synthetic */ Object result;
                final /* synthetic */ EventMetricsSnapshotQueries this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EventMetricsSnapshotQueries.access$fetchMetrics(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var19_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                errors = new ArrayList<E>();
                v0 = (Long)env.getGraphQlContext().get((Object)"queryTimestamp");
                queryTimestamp = v0 == null ? Instant.now().getEpochSecond() : v0.longValue();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelIds;
                $continuation.L$3 = timeWindow;
                $continuation.L$4 = queryTimestampEpochSec;
                $continuation.L$5 = errors;
                $continuation.J$0 = queryTimestamp;
                $continuation.label = 1;
                v1 = this.pipelineManager.getPipelineConfigs(tenantId, (Continuation<? super List<PipelineConfig>>)$continuation);
                if (v1 == var19_9) {
                    return var19_9;
                }
                ** GOTO lbl37
            }
            case 1: {
                queryTimestamp = $continuation.J$0;
                errors = (List)$continuation.L$5;
                queryTimestampEpochSec = (String)$continuation.L$4;
                timeWindow = (Integer)$continuation.L$3;
                pixelIds = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (EventMetricsSnapshotQueries)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl37:
                // 2 sources

                tenantPipelines = (List)v1;
                finalPixelIds = this.determinePixelIds(pixelIds, tenantPipelines);
                v2 = timeWindow;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelIds;
                $continuation.L$3 = errors;
                $continuation.L$4 = tenantPipelines;
                $continuation.L$5 = null;
                $continuation.label = 2;
                v3 = this.fetchMetricsWithErrorHandling(tenantId, finalPixelIds, v2 != null ? v2 : 60, queryTimestampEpochSec != null ? Long.parseLong(queryTimestampEpochSec) : queryTimestamp, errors, (Continuation<? super EventMetricsSnapshot>)$continuation);
                if (v3 == var19_9) {
                    return var19_9;
                }
                ** GOTO lbl59
            }
            case 2: {
                tenantPipelines = (List)$continuation.L$4;
                errors = (List)$continuation.L$3;
                pixelIds = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (EventMetricsSnapshotQueries)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl59:
                // 2 sources

                metrics = (EventMetricsSnapshot)v3;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelIds;
                $continuation.L$3 = errors;
                $continuation.L$4 = tenantPipelines;
                $continuation.L$5 = metrics;
                $continuation.label = 3;
                v4 = this.flags.get("UI_METRICS", (Continuation)$continuation);
                if (v4 == var19_9) {
                    return var19_9;
                }
                ** GOTO lbl80
            }
            case 3: {
                metrics = (EventMetricsSnapshot)$continuation.L$5;
                tenantPipelines = (List)$continuation.L$4;
                errors = (List)$continuation.L$3;
                pixelIds = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (EventMetricsSnapshotQueries)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl80:
                // 2 sources

                v5 = ((CloudbridgeFlagSet)v4).getBool("enabled");
                isUiMetricsEnabled = v5 != null ? v5 : true;
                liteMetricsEnabled = this.clusterMetadata.getLiteMetricsEnabled();
                snapshotId = ((Collection)errors).isEmpty() == false != false || isUiMetricsEnabled == false ? "EventMetricsSnapshot:global-placeholder" : (liteMetricsEnabled != false ? "EventMetricsSnapshot:global-lite" : "EventMetricsSnapshot:global");
                eventMetricsSnapshot = this.transformMetricsToDTO(metrics, snapshotId);
                $continuation.L$0 = errors;
                $continuation.L$1 = eventMetricsSnapshot;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 4;
                v6 = this.addBlockedEvent(tenantId, pixelIds, eventMetricsSnapshot, tenantPipelines, (Continuation<? super Unit>)$continuation);
                if (v6 == var19_9) {
                    return var19_9;
                }
                ** GOTO lbl102
            }
            case 4: {
                eventMetricsSnapshot = (EventMetricsSnapshotDTO)$continuation.L$1;
                errors = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl102:
                // 2 sources

                v7 = DataFetcherResult.newResult().data((Object)eventMetricsSnapshot).errors(errors).build();
                Intrinsics.checkNotNullExpressionValue((Object)v7, (String)"build(...)");
                return v7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object fetchMetrics$default(EventMetricsSnapshotQueries eventMetricsSnapshotQueries, DataFetchingEnvironment dataFetchingEnvironment, String string, List list, Integer n, String string2, Continuation continuation, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            string2 = null;
        }
        return eventMetricsSnapshotQueries.fetchMetrics(dataFetchingEnvironment, string, list, n, string2, (Continuation<? super DataFetcherResult<EventMetricsSnapshotDTO>>)continuation);
    }

    /*
     * WARNING - void declaration
     */
    private final List<String> determinePixelIds(List<String> pixelIds, List<PipelineConfig> tenantPipelines) {
        List list;
        Collection collection = pixelIds;
        if (collection == null || collection.isEmpty()) {
            void $this$flatMapTo$iv$iv;
            Collection collection2;
            Iterable destination$iv$iv;
            void $this$flatMapTo$iv$iv2;
            Iterable $this$flatMap$iv = tenantPipelines;
            boolean $i$f$flatMap = false;
            Iterable iterable = $this$flatMap$iv;
            Iterable destination$iv$iv2 = new ArrayList();
            boolean $i$f$flatMapTo = false;
            for (Object element$iv$iv : $this$flatMapTo$iv$iv2) {
                void $this$mapTo$iv$iv;
                PipelineConfig pipeline = (PipelineConfig)element$iv$iv;
                boolean bl = false;
                Iterable $this$map$iv = pipeline.getSourceConfig();
                boolean $i$f$map = false;
                Iterable iterable2 = $this$map$iv;
                destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    SourceConfig sourceConfig = (SourceConfig)item$iv$iv;
                    collection2 = destination$iv$iv;
                    boolean bl2 = false;
                    collection2.add(it.getId());
                }
                Iterable list$iv$iv = (List)destination$iv$iv;
                CollectionsKt.addAll((Collection)destination$iv$iv2, (Iterable)list$iv$iv);
            }
            List dataSourceIds = (List)destination$iv$iv2;
            Iterable $this$flatMap$iv2 = tenantPipelines;
            boolean $i$f$flatMap2 = false;
            destination$iv$iv2 = $this$flatMap$iv2;
            Collection destination$iv$iv3 = new ArrayList();
            boolean $i$f$flatMapTo2 = false;
            for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                void $this$mapTo$iv$iv;
                PipelineConfig pipeline = (PipelineConfig)element$iv$iv;
                boolean bl = false;
                Iterable $this$map$iv = pipeline.getDestinationConfig();
                boolean $i$f$map = false;
                destination$iv$iv = $this$map$iv;
                Collection destination$iv$iv4 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void it;
                    collection2 = (DestinationConfig)item$iv$iv;
                    Collection collection3 = destination$iv$iv4;
                    boolean bl3 = false;
                    collection3.add(it.getId());
                }
                Iterable list$iv$iv = (List)destination$iv$iv4;
                CollectionsKt.addAll((Collection)destination$iv$iv3, (Iterable)list$iv$iv);
            }
            List dataDestinationIds = (List)destination$iv$iv3;
            list = CollectionsKt.plus((Collection)dataSourceIds, (Iterable)dataDestinationIds);
        } else {
            void $this$filterTo$iv$iv;
            void $this$filter$iv;
            void $this$associateTo$iv$iv;
            Object $this$associate$iv = tenantPipelines;
            boolean $i$f$associate = false;
            int capacity$iv22 = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associate$iv, (int)10)), (int)16);
            Iterable $this$flatMapTo$iv$iv = $this$associate$iv;
            Map destination$iv$iv = new LinkedHashMap(capacity$iv22);
            boolean $i$f$associateTo = false;
            Object element$iv$iv = $this$associateTo$iv$iv.iterator();
            while (element$iv$iv.hasNext()) {
                Object element$iv$iv2 = element$iv$iv.next();
                Map list$iv$iv = destination$iv$iv;
                PipelineConfig it = (PipelineConfig)element$iv$iv2;
                boolean bl = false;
                it = TuplesKt.to((Object)((SourceConfig)CollectionsKt.first((List)it.getSourceConfig())).getId(), (Object)((DestinationConfig)CollectionsKt.first((List)it.getDestinationConfig())).getId());
                list$iv$iv.put(it.getFirst(), it.getSecond());
            }
            Map dataSourceToDataDestinationMap = destination$iv$iv;
            $this$associate$iv = dataSourceToDataDestinationMap;
            Collection collection4 = pixelIds;
            boolean $i$f$filter = false;
            void capacity$iv22 = $this$filter$iv;
            Map destination$iv$iv5 = new LinkedHashMap();
            boolean $i$f$filterTo = false;
            Iterator iterator = $this$filterTo$iv$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Object object = element$iv$iv = iterator.next();
                boolean bl = false;
                String dataSourceId = (String)object.getKey();
                if (!pixelIds.contains(dataSourceId)) continue;
                destination$iv$iv5.put(element$iv$iv.getKey(), element$iv$iv.getValue());
            }
            list = CollectionsKt.plus((Collection)collection4, (Iterable)destination$iv$iv5.values());
        }
        return list;
    }

    /*
     * Exception decompiling
     */
    private final Object fetchMetricsWithErrorHandling(String var1_1, List<String> var2_2, int var3_3, long var4_4, List<GraphQLError> var6_5, Continuation<? super EventMetricsSnapshot> $completion) {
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

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object addBlockedEvent(String var1_1, List<String> var2_2, EventMetricsSnapshotDTO var3_3, List<PipelineConfig> var4_4, Continuation<? super Unit> $completion) {
        if (!($completion instanceof addBlockedEvent.1)) ** GOTO lbl-1000
        var23_6 = $completion;
        if ((var23_6.label & -2147483648) != 0) {
            var23_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ EventMetricsSnapshotQueries this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return EventMetricsSnapshotQueries.access$addBlockedEvent(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var24_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = eventMetricsSnapshot;
                $continuation.label = 1;
                v0 = this.eventFiltersQuery.getEventFilterConnectionDTO((String)tenantId, var2_2, CollectionsKt.emptyList(), (List<PipelineConfig>)tenantPipelines, (Continuation<? super EventFilterConnectionDTO>)$continuation);
                if (v0 == var24_8) {
                    return var24_8;
                }
                ** GOTO lbl22
            }
            case 1: {
                eventMetricsSnapshot = (EventMetricsSnapshotDTO)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                filters = (EventFilterConnectionDTO)v0;
                $this$filter$iv = filters.getNodes();
                $i$f$filter = false;
                var10_13 = $this$filter$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (EventFilterDTO)element$iv$iv;
                    $i$a$-filter-EventMetricsSnapshotQueries$addBlockedEvent$blockedEvents$1 = false;
                    if (!(it.getFilterState() == EventFilterStateDTO.DROP)) continue;
                    destination$iv$iv /* !! */ .add(element$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv /* !! */ ;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    it = (EventFilterDTO)item$iv$iv;
                    var19_30 = destination$iv$iv /* !! */ ;
                    $i$a$-map-EventMetricsSnapshotQueries$addBlockedEvent$blockedEvents$2 = false;
                    var19_30.add(it.getEventName());
                }
                blockedEvents = (List)destination$iv$iv /* !! */ ;
                $this$map$iv = eventMetricsSnapshot.getActivity();
                $i$f$map = false;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (E item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-map-EventMetricsSnapshotQueries$addBlockedEvent$blockedEvents$2 = (EventActivityDTO)item$iv$iv;
                    var19_30 = destination$iv$iv /* !! */ ;
                    $i$a$-map-EventMetricsSnapshotQueries$addBlockedEvent$eventList$1 = false;
                    var19_30.add(it.getName());
                }
                eventList = (List)destination$iv$iv /* !! */ ;
                $this$filter$iv = blockedEvents;
                $i$f$filter = false;
                destination$iv$iv /* !! */  = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (String)element$iv$iv;
                    $i$a$-filter-EventMetricsSnapshotQueries$addBlockedEvent$noActivityBlockedEvents$1 = false;
                    if (!(eventList.contains(it) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                noActivityBlockedEvents = (List)destination$iv$iv;
                $this$filter$iv = noActivityBlockedEvents;
                var20_36 = eventMetricsSnapshot.getActivity();
                var19_30 = eventMetricsSnapshot;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    it = (String)item$iv$iv;
                    var21_37 = destination$iv$iv;
                    $i$a$-map-EventMetricsSnapshotQueries$addBlockedEvent$2 = false;
                    var21_37.add(new EventActivityDTO(ID.constructor-impl((String)("EventActivity:" + it)), it, 0, 0, "0", null));
                }
                var21_37 = (List)destination$iv$iv;
                var19_30.setActivity(CollectionsKt.plus((Collection)var20_36, (Iterable)var21_37));
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public CompletionStage<DataFetcherResult<EventMetricsSnapshotDTO>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    private final EventMetricsSnapshotDTO transformMetricsToDTO(EventMetricsSnapshot snapshot, String snapshotId) {
        Collection<DomainActivityDTO> collection;
        Map.Entry it;
        Collection<EventActivityDTO> collection2;
        Map.Entry item$iv$iv;
        Map $this$mapTo$iv$iv;
        Map $this$map$iv;
        Map map = snapshot.getEventsReceivedBreakdown();
        ConversionsApiPublishSummaryDTO conversionsApiPublishSummaryDTO = new ConversionsApiPublishSummaryDTO("ConversionsApiPublishSummary:global", snapshot.getEventsSentBreakdown().size(), (int)snapshot.getEventsSent().getCount(), snapshot.getCapiPublishAttempts().getCount() > 0L ? (float)snapshot.getCapiPublishSuccess().getCount() / (float)snapshot.getCapiPublishAttempts().getCount() : 0.0f);
        EventTrafficSummaryDTO eventTrafficSummaryDTO = new EventTrafficSummaryDTO("EventTrafficSummary:incoming", snapshot.getEventsReceivedBreakdown().size(), (int)snapshot.getEventsReceived().getCount());
        String string = snapshotId;
        boolean $i$f$map = false;
        void var5_8 = $this$map$iv;
        Collection destination$iv$iv = new ArrayList($this$map$iv.size());
        boolean $i$f$mapTo = false;
        Iterator iterator = $this$mapTo$iv$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            Map.Entry entry = item$iv$iv = iterator.next();
            collection2 = destination$iv$iv;
            boolean bl = false;
            EventCounter eventCounter = (EventCounter)snapshot.getEventsSentBreakdown().get(it.getKey());
            collection2.add(new EventActivityDTO(ID.constructor-impl((String)("EventActivity:" + it.getKey())), (String)it.getKey(), (int)((EventCounter)it.getValue()).getCount(), eventCounter != null ? (int)eventCounter.getCount() : 0, String.valueOf(((EventCounter)it.getValue()).getTimestamp() * (long)1000), null));
        }
        collection2 = (List)destination$iv$iv;
        $this$map$iv = snapshot.getDomainsReceivedBreakdown();
        $i$f$map = false;
        $this$mapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList($this$map$iv.size());
        $i$f$mapTo = false;
        iterator = $this$mapTo$iv$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            it = item$iv$iv = iterator.next();
            collection = destination$iv$iv;
            boolean bl = false;
            Long l = (Long)snapshot.getDomainsSentBreakdown().get(it.getKey());
            collection.add(new DomainActivityDTO("DomainActivity:" + it.getKey(), (String)it.getKey(), (int)((Number)it.getValue()).longValue(), l != null ? (int)l.longValue() : 0));
        }
        Collection<DomainActivityDTO> collection3 = collection = (List)destination$iv$iv;
        Collection<EventActivityDTO> collection4 = collection2;
        ConversionsApiPublishSummaryDTO conversionsApiPublishSummaryDTO2 = conversionsApiPublishSummaryDTO;
        EventTrafficSummaryDTO eventTrafficSummaryDTO2 = eventTrafficSummaryDTO;
        String string2 = string;
        return new EventMetricsSnapshotDTO(string2, eventTrafficSummaryDTO2, conversionsApiPublishSummaryDTO2, (List<EventActivityDTO>)collection4, (List<DomainActivityDTO>)collection3);
    }

    public static final /* synthetic */ Object access$fetchMetrics(EventMetricsSnapshotQueries $this, DataFetchingEnvironment env, String tenantId, List pixelIds, Integer timeWindow, String queryTimestampEpochSec, Continuation $completion) {
        return $this.fetchMetrics(env, tenantId, pixelIds, timeWindow, queryTimestampEpochSec, (Continuation<? super DataFetcherResult<EventMetricsSnapshotDTO>>)$completion);
    }

    public static final /* synthetic */ Object access$fetchMetricsWithErrorHandling(EventMetricsSnapshotQueries $this, String tenantId, List finalPixelIds, int timeWindow, long queryTimestamp, List errors, Continuation $completion) {
        return $this.fetchMetricsWithErrorHandling(tenantId, finalPixelIds, timeWindow, queryTimestamp, errors, (Continuation<? super EventMetricsSnapshot>)$completion);
    }

    public static final /* synthetic */ Object access$addBlockedEvent(EventMetricsSnapshotQueries $this, String tenantId, List pixelIds, EventMetricsSnapshotDTO eventMetricsSnapshot, List tenantPipelines, Continuation $completion) {
        return $this.addBlockedEvent(tenantId, pixelIds, eventMetricsSnapshot, tenantPipelines, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventMetricsSnapshotQueries$Companion;", "", "()V", "DEFAULT_TIME_WINDOW_MIN", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

