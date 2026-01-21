/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSetType
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName
 *  com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.ranges.RangesKt
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Deferred
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.ConnectionStatusDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PixelConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PixelMetricDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.SignalConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.SignalStatusManager;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSetType;
import com.facebook.business.cloudbridge.datamodels.healthcheck.DataSetHealthCheck;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckRuleName;
import com.facebook.business.cloudbridge.datamodels.healthcheck.HealthCheckStatus;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventCounter;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventMetricsSnapshot;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.ranges.RangesKt;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Deferred;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00ac\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 D2\u00020\u0001:\u0001DB?\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J,\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\u00130\u00122\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010\u001aJ>\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u00130\u001c2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001d\u001a\u00020\u00172\b\u0010\u001e\u001a\u0004\u0018\u00010\u0015H\u0086@\u00a2\u0006\u0002\u0010\u001fJ.\u0010 \u001a\u00020!2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0086@\u00a2\u0006\u0002\u0010#J\"\u0010$\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020&0%2\f\u0010'\u001a\b\u0012\u0004\u0012\u00020&0\u0012H\u0002JD\u0010(\u001a\u001a\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020*0%\u0012\u0004\u0012\u00020+0)2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020\u00150\u00122\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010-J.\u0010.\u001a\u00020*2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010#J(\u0010/\u001a\u000e\u0012\u0004\u0012\u00020\u0019\u0012\u0004\u0012\u00020\u00150)2\u0012\u00100\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002010%H\u0002J`\u00102\u001a\u00020!2\u0012\u00103\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002040%2\u0006\u00105\u001a\u0002062\u0012\u00107\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002080%2\u0012\u00109\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020&0%2\u0012\u0010:\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u00020*0%H\u0002J$\u0010;\u001a\u0002082\u0006\u0010<\u001a\u00020&2\u0012\u0010=\u001a\u000e\u0012\u0004\u0012\u00020\u0015\u0012\u0004\u0012\u0002080%H\u0002J\u001e\u0010>\u001a\u00020?2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\"\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0002\u0010@J\u0010\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020*H\u0002R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006E"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager;", "", "dataSetHealthCheckDbDao", "Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "dataSourceManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "(Lcom/facebook/business/cloudbridge/dao/dataset/DataSetHealthCheckDbDao;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataSourceManager;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;)V", "computeSignalStatusOfPipelineList", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/SignalConfigDTO;", "tenantId", "", "timeWindowMin", "", "queryTimestamp", "", "(Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeSignalStatusOfPipelineListByPage", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "limit", "lastEvaluatedKey", "(Ljava/lang/String;IJILjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "computeStatusForPixelID", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConnectionStatusDTO;", "pixelID", "(Ljava/lang/String;Ljava/lang/String;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createPipelineDataSourceMap", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "pipelineConfigs", "fetchMetricsPerPixel", "Lkotlin/Pair;", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventMetricsSnapshot;", "", "ids", "(Ljava/util/List;IJLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchMetricsWithFallback", "findLatestError", "errorBreakdown", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/EventCounter;", "getConnectionStatusDTO", "dataSetHealthMap", "Lcom/facebook/business/cloudbridge/datamodels/healthcheck/DataSetHealthCheck;", "dataSource", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "destinations", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "pipelineDataSourceMap", "eventMetricPerId", "getDataDestinationConfig", "pipeline", "dataDestinations", "getPixelConfigsFromPipelineSchema", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PixelConfigDTO;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPixelMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PixelMetricDTO;", "metrics", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSignalStatusManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SignalStatusManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 Maps.kt\nkotlin/collections/MapsKt__MapsKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 5 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,480:1\n1863#2:481\n2632#2,3:482\n1864#2:485\n1202#2,2:496\n1230#2,4:498\n1202#2,2:503\n1230#2,4:505\n774#2:509\n865#2,2:510\n1557#2:512\n1628#2,3:513\n1368#2:516\n1454#2,5:517\n1557#2:522\n1628#2,3:523\n1202#2,2:526\n1230#2,4:528\n774#2:538\n865#2,2:539\n1202#2,2:541\n1230#2,4:543\n1279#2,2:547\n1293#2,4:549\n1279#2,2:553\n1293#2,4:555\n535#3:486\n520#3,6:487\n126#4:493\n153#4,2:494\n155#4:502\n216#4,2:532\n126#4:534\n153#4,3:535\n1#5:559\n*S KotlinDebug\n*F\n+ 1 SignalStatusManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager\n*L\n179#1:481\n183#1:482,3\n179#1:485\n238#1:496,2\n238#1:498,4\n279#1:503,2\n279#1:505,4\n297#1:509\n297#1:510,2\n297#1:512\n297#1:513,3\n323#1:516\n323#1:517,5\n323#1:522\n323#1:523,3\n342#1:526,2\n342#1:528,4\n382#1:538\n382#1:539,2\n383#1:541,2\n383#1:543,4\n408#1:547,2\n408#1:549,4\n414#1:553,2\n414#1:555,4\n234#1:486\n234#1:487,6\n235#1:493\n235#1:494,2\n235#1:502\n347#1:532,2\n353#1:534\n353#1:535,3\n*E\n"})
public final class SignalStatusManager {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final DataSetHealthCheckDbDao dataSetHealthCheckDbDao;
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final DataDestinationManager dataDestinationManager;
    @NotNull
    private final DataSourceManager dataSourceManager;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private static final Set<String> EXCLUDED_ERROR_PREFIX;
    @NotNull
    private static final KLogger logger;

    @Inject
    public SignalStatusManager(@NotNull DataSetHealthCheckDbDao dataSetHealthCheckDbDao, @NotNull MetricsAggregator metricsAggregator, @NotNull PipelineManager pipelineManager, @NotNull DataDestinationManager dataDestinationManager, @NotNull DataSourceManager dataSourceManager, @NotNull CloudbridgeFlags flags, @NotNull CloudBridgeScopes scopes) {
        Intrinsics.checkNotNullParameter((Object)dataSetHealthCheckDbDao, (String)"dataSetHealthCheckDbDao");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        Intrinsics.checkNotNullParameter((Object)dataSourceManager, (String)"dataSourceManager");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        this.dataSetHealthCheckDbDao = dataSetHealthCheckDbDao;
        this.metricsAggregator = metricsAggregator;
        this.pipelineManager = pipelineManager;
        this.dataDestinationManager = dataDestinationManager;
        this.dataSourceManager = dataSourceManager;
        this.flags = flags;
        this.scopes = scopes;
    }

    /*
     * Unable to fully structure code
     */
    private final Object getPixelConfigsFromPipelineSchema(String var1_1, String var2_2, Continuation<? super PixelConfigDTO> $completion) {
        if (!($completion instanceof getPixelConfigsFromPipelineSchema.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ SignalStatusManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return SignalStatusManager.access$getPixelConfigsFromPipelineSchema(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelID;
                $continuation.label = 1;
                v0 = this.dataSourceManager.getDataSource(tenantId, pixelID, (Continuation<? super DataSourceDTO>)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                pixelID = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                dataSource = (DataSourceDTO)v0;
                pipelineId = dataSource.getAssociatedPipelines().get(0).getId();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelID;
                $continuation.L$3 = dataSource;
                $continuation.label = 2;
                v1 = PipelineManager.getPipeline$default(this.pipelineManager, tenantId, pipelineId, null, null, null, false, (Continuation)$continuation, 60, null);
                if (v1 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl44
            }
            case 2: {
                dataSource = (DataSourceDTO)$continuation.L$3;
                pixelID = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                pipeline = (PipelineDTO)v1;
                $continuation.L$0 = pixelID;
                $continuation.L$1 = dataSource;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v2 = DataDestinationManager.getDataDestination$default(this.dataDestinationManager, tenantId, pipeline.getDataDestinations().get(0).getId(), false, null, (Continuation)$continuation, 12, null);
                if (v2 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl59
            }
            case 3: {
                dataSource = (DataSourceDTO)$continuation.L$1;
                pixelID = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl59:
                // 2 sources

                dataDestination = (DataDestinationDTO)v2;
                return new PixelConfigDTO("ConnectionStatus:" + pixelID, true, dataSource.getActive() != false && dataDestination.getActive() != false, dataSource.getActive(), dataDestination.getActive(), pixelID, "", true, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object computeStatusForPixelID(@NotNull String var1_1, @NotNull String var2_2, int var3_3, long var4_4, @NotNull Continuation<? super ConnectionStatusDTO> $completion) {
        if (!($completion instanceof computeStatusForPixelID.1)) ** GOTO lbl-1000
        var11_6 = $completion;
        if ((var11_6.label & -2147483648) != 0) {
            var11_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                long J$0;
                /* synthetic */ Object result;
                final /* synthetic */ SignalStatusManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.computeStatusForPixelID(null, null, 0, 0L, (Continuation<? super ConnectionStatusDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pixelID;
                $continuation.I$0 = timeWindowMin;
                $continuation.J$0 = queryTimestamp;
                $continuation.label = 1;
                v0 = this.getPixelConfigsFromPipelineSchema(tenantId, pixelID, (Continuation<? super PixelConfigDTO>)$continuation);
                if (v0 == var12_8) {
                    return var12_8;
                }
                ** GOTO lbl30
            }
            case 1: {
                queryTimestamp = $continuation.J$0;
                timeWindowMin = $continuation.I$0;
                pixelID = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                pixelConfigs = (PixelConfigDTO)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = pixelConfigs;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.fetchMetricsWithFallback(tenantId, pixelID, timeWindowMin, queryTimestamp, (Continuation<? super EventMetricsSnapshot>)$continuation);
                if (v1 == var12_8) {
                    return var12_8;
                }
                ** GOTO lbl44
            }
            case 2: {
                pixelConfigs = (PixelConfigDTO)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                metrics = (EventMetricsSnapshot)v1;
                pixelMetrics = this.getPixelMetrics(metrics);
                return new ConnectionStatusDTO(pixelConfigs.getId(), pixelConfigs.getConnected(), pixelConfigs.getActive(), pixelConfigs.getEventBridgeActive(), pixelConfigs.getPublishingEnabled(), pixelMetrics.getApiErrorCode(), false, pixelConfigs.getPixelID(), pixelConfigs.getPixelName(), pixelConfigs.getAccessTokenAvailable(), pixelConfigs.getTargetId(), pixelMetrics.getTotalEventsPublished(), pixelMetrics.getLastPublished(), pixelMetrics.getTotalEventsReceived(), pixelMetrics.getLastReceived());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    private final Object fetchMetricsWithFallback(String var1_1, String var2_2, int var3_3, long var4_4, Continuation<? super EventMetricsSnapshot> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[SWITCH], 7[CASE]], but top level block is 2[TRYBLOCK]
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

    private final PixelMetricDTO getPixelMetrics(EventMetricsSnapshot metrics2) {
        Pair<Long, String> pair = this.findLatestError(metrics2.getCapiPublishErrorBreakdown());
        long latestErrorTime = ((Number)pair.component1()).longValue();
        String latestErrorCode = (String)pair.component2();
        long totalEventsPublished = metrics2.getEventsSent().getCount();
        long lastPublished = metrics2.getEventsSent().getTimestamp();
        long totalEventsReceived = metrics2.getEventsReceived().getCount();
        long lastReceived = metrics2.getEventsReceived().getTimestamp();
        String apiErrorCode = latestErrorTime > lastPublished ? latestErrorCode : null;
        return new PixelMetricDTO(apiErrorCode, totalEventsPublished, lastPublished, totalEventsReceived, lastReceived);
    }

    private final Pair<Long, String> findLatestError(Map<String, EventCounter> errorBreakdown) {
        long latestErrorTime = 0L;
        String latestErrorCode = null;
        latestErrorCode = "";
        Iterable $this$forEach$iv = errorBreakdown.entrySet();
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            boolean bl;
            Map.Entry it;
            block4: {
                it = (Map.Entry)element$iv;
                boolean bl2 = false;
                if (((EventCounter)it.getValue()).getCount() <= 0L || ((EventCounter)it.getValue()).getTimestamp() <= latestErrorTime) continue;
                Iterable $this$none$iv = EXCLUDED_ERROR_PREFIX;
                boolean $i$f$none = false;
                if ($this$none$iv instanceof Collection && ((Collection)$this$none$iv).isEmpty()) {
                    bl = true;
                } else {
                    for (Object element$iv2 : $this$none$iv) {
                        String prefix = (String)element$iv2;
                        boolean bl3 = false;
                        if (!StringsKt.startsWith$default((String)((String)it.getKey()), (String)prefix, (boolean)false, (int)2, null)) continue;
                        bl = false;
                        break block4;
                    }
                    bl = true;
                }
            }
            if (!bl) continue;
            latestErrorTime = ((EventCounter)it.getValue()).getTimestamp();
            latestErrorCode = it.getKey();
        }
        return TuplesKt.to((Object)latestErrorTime, (Object)latestErrorCode);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object computeSignalStatusOfPipelineList(@NotNull String var1_1, int var2_2, long var3_3, @NotNull Continuation<? super List<SignalConfigDTO>> $completion) {
        if (!($completion instanceof computeSignalStatusOfPipelineList.1)) ** GOTO lbl-1000
        var45_5 = $completion;
        if ((var45_5.label & -2147483648) != 0) {
            var45_5.label -= -2147483648;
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
                Object L$9;
                Object L$10;
                Object L$11;
                int I$0;
                long J$0;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ SignalStatusManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.computeSignalStatusOfPipelineList(null, 0, 0L, (Continuation<? super List<SignalConfigDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var46_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                scope = this.scopes.newScope("computeSignalStatusOfPipelineList");
                dataSourceConfigs = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends DataSourceConfig>>, Object>(this, tenantId, null){
                    int label;
                    final /* synthetic */ SignalStatusManager this$0;
                    final /* synthetic */ String $tenantId;
                    {
                        this.this$0 = $receiver;
                        this.$tenantId = $tenantId;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                this.label = 1;
                                v0 = SignalStatusManager.access$getDataSourceManager$p(this.this$0).getDataSourceConfigsForTenant(this.$tenantId, (Continuation<? super List<DataSourceConfig>>)((Continuation)this));
                                if (v0 == var13_2) {
                                    return var13_2;
                                }
                                ** GOTO lbl13
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl13:
                                // 2 sources

                                $this$associateBy$iv = (Iterable)v0;
                                $i$f$associateBy = false;
                                capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
                                var5_6 = $this$associateBy$iv;
                                destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                                $i$f$associateByTo = false;
                                for (T element$iv$iv : $this$associateByTo$iv$iv) {
                                    var10_11 = (DataSourceConfig)element$iv$iv;
                                    var12_13 = destination$iv$iv;
                                    $i$a$-associateBy-SignalStatusManager$computeSignalStatusOfPipelineList$dataSourceConfigs$1$1 = false;
                                    var12_13.put(it.getId(), element$iv$iv);
                                }
                                return destination$iv$iv;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, DataSourceConfig>> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null);
                pipelineConfigs = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends PipelineConfig>>, Object>(this, tenantId, null){
                    int label;
                    final /* synthetic */ SignalStatusManager this$0;
                    final /* synthetic */ String $tenantId;
                    {
                        this.this$0 = $receiver;
                        this.$tenantId = $tenantId;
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
                                this.label = 1;
                                Object object3 = SignalStatusManager.access$getPipelineManager$p(this.this$0).getPipelineConfigs(this.$tenantId, (Continuation<? super List<PipelineConfig>>)((Continuation)this));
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
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super List<PipelineConfig>> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null);
                dataDestinationConfigs = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends DataDestinationConfig>>, Object>(this, tenantId, null){
                    int label;
                    final /* synthetic */ SignalStatusManager this$0;
                    final /* synthetic */ String $tenantId;
                    {
                        this.this$0 = $receiver;
                        this.$tenantId = $tenantId;
                        super(2, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                this.label = 1;
                                v0 = SignalStatusManager.access$getDataDestinationManager$p(this.this$0).getDataDestinationConfigsForTenant(this.$tenantId, (Continuation<? super List<DataDestinationConfig>>)((Continuation)this));
                                if (v0 == var13_2) {
                                    return var13_2;
                                }
                                ** GOTO lbl13
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v0 = $result;
lbl13:
                                // 2 sources

                                $this$associateBy$iv = (Iterable)v0;
                                $i$f$associateBy = false;
                                capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
                                var5_6 = $this$associateBy$iv;
                                destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                                $i$f$associateByTo = false;
                                for (T element$iv$iv : $this$associateByTo$iv$iv) {
                                    var10_11 = (DataDestinationConfig)element$iv$iv;
                                    var12_13 = destination$iv$iv;
                                    $i$a$-associateBy-SignalStatusManager$computeSignalStatusOfPipelineList$dataDestinationConfigs$1$1 = false;
                                    var12_13.put(it.getId(), element$iv$iv);
                                }
                                return destination$iv$iv;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        return (Continuation)new /* invalid duplicate definition of identical inner class */;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, DataDestinationConfig>> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (int)3, null);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceConfigs;
                $continuation.L$3 = pipelineConfigs;
                $continuation.L$4 = dataDestinationConfigs;
                $continuation.I$0 = timeWindowMin;
                $continuation.J$0 = queryTimestamp;
                $continuation.label = 1;
                v0 = dataSourceConfigs.await((Continuation)$continuation);
                if (v0 == var46_7) {
                    return var46_7;
                }
                ** GOTO lbl38
            }
            case 1: {
                queryTimestamp = $continuation.J$0;
                timeWindowMin = $continuation.I$0;
                dataDestinationConfigs = (Deferred)$continuation.L$4;
                pipelineConfigs = (Deferred)$continuation.L$3;
                dataSourceConfigs = (Deferred)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl38:
                // 2 sources

                dataSourcesIds = CollectionsKt.toList((Iterable)((Map)v0).keySet());
                var43_13 = dataSourcesIds;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceConfigs;
                $continuation.L$3 = pipelineConfigs;
                $continuation.L$4 = dataDestinationConfigs;
                $continuation.L$5 = var43_13;
                $continuation.I$0 = timeWindowMin;
                $continuation.J$0 = queryTimestamp;
                $continuation.label = 2;
                v1 = dataDestinationConfigs.await((Continuation)$continuation);
                if (v1 == var46_7) {
                    return var46_7;
                }
                ** GOTO lbl64
            }
            case 2: {
                queryTimestamp = $continuation.J$0;
                timeWindowMin = $continuation.I$0;
                var43_13 = (Collection)$continuation.L$5;
                dataDestinationConfigs = (Deferred)$continuation.L$4;
                pipelineConfigs = (Deferred)$continuation.L$3;
                dataSourceConfigs = (Deferred)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl64:
                // 2 sources

                ids = CollectionsKt.plus((Collection)var43_13, (Iterable)((Map)v1).keySet());
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = dataSourceConfigs;
                $continuation.L$3 = pipelineConfigs;
                $continuation.L$4 = dataDestinationConfigs;
                $continuation.L$5 = null;
                $continuation.label = 3;
                v2 = this.fetchMetricsPerPixel(ids, timeWindowMin, queryTimestamp, (Continuation<? super Pair<? extends Map<String, EventMetricsSnapshot>, Boolean>>)$continuation);
                if (v2 == var46_7) {
                    return var46_7;
                }
                ** GOTO lbl84
            }
            case 3: {
                dataDestinationConfigs = (Deferred)$continuation.L$4;
                pipelineConfigs = (Deferred)$continuation.L$3;
                dataSourceConfigs = (Deferred)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl84:
                // 2 sources

                var12_15 = (Pair)v2;
                eventMetricPerPixel = (Map)var12_15.component1();
                isMetricsFromPlaceholder = (Boolean)var12_15.component2();
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceConfigs;
                $continuation.L$2 = pipelineConfigs;
                $continuation.L$3 = dataDestinationConfigs;
                $continuation.L$4 = eventMetricPerPixel;
                $continuation.Z$0 = isMetricsFromPlaceholder;
                $continuation.label = 4;
                v3 = this.dataSetHealthCheckDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v3 == var46_7) {
                    return var46_7;
                }
                ** GOTO lbl107
            }
            case 4: {
                isMetricsFromPlaceholder = $continuation.Z$0;
                eventMetricPerPixel = (Map)$continuation.L$4;
                dataDestinationConfigs = (Deferred)$continuation.L$3;
                pipelineConfigs = (Deferred)$continuation.L$2;
                dataSourceConfigs = (Deferred)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl107:
                // 2 sources

                dataSourceHealthMap = (List)v3;
                var43_13 = this;
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceConfigs;
                $continuation.L$2 = dataDestinationConfigs;
                $continuation.L$3 = eventMetricPerPixel;
                $continuation.L$4 = dataSourceHealthMap;
                $continuation.L$5 = var43_13;
                $continuation.Z$0 = isMetricsFromPlaceholder;
                $continuation.label = 5;
                v4 = pipelineConfigs.await((Continuation)$continuation);
                if (v4 == var46_7) {
                    return var46_7;
                }
                ** GOTO lbl131
            }
            case 5: {
                isMetricsFromPlaceholder = $continuation.Z$0;
                var43_13 = (SignalStatusManager)$continuation.L$5;
                dataSourceHealthMap = (List)$continuation.L$4;
                eventMetricPerPixel = (Map)$continuation.L$3;
                dataDestinationConfigs = (Deferred)$continuation.L$2;
                dataSourceConfigs = (Deferred)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl131:
                // 2 sources

                pipelineDataSourceMap = super.createPipelineDataSourceMap((List)v4);
                $continuation.L$0 = this;
                $continuation.L$1 = dataDestinationConfigs;
                $continuation.L$2 = eventMetricPerPixel;
                $continuation.L$3 = dataSourceHealthMap;
                $continuation.L$4 = pipelineDataSourceMap;
                $continuation.L$5 = null;
                $continuation.Z$0 = isMetricsFromPlaceholder;
                $continuation.label = 6;
                v5 = dataSourceConfigs.await((Continuation)$continuation);
                if (v5 == var46_7) {
                    return var46_7;
                }
                ** GOTO lbl153
            }
            case 6: {
                isMetricsFromPlaceholder = $continuation.Z$0;
                pipelineDataSourceMap = (Map)$continuation.L$4;
                dataSourceHealthMap = (List)$continuation.L$3;
                eventMetricPerPixel = (Map)$continuation.L$2;
                dataDestinationConfigs = (Deferred)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl153:
                // 2 sources

                $this$filter$iv = (Map)v5;
                $i$f$filter = false;
                var19_22 = $this$filter$iv;
                destination$iv$iv = new LinkedHashMap<K, V>();
                $i$f$filterTo = false;
                var22_25 = $this$filterTo$iv$iv.entrySet().iterator();
                while (var22_25.hasNext()) {
                    it = element$iv$iv = var22_25.next();
                    $i$a$-filter-SignalStatusManager$computeSignalStatusOfPipelineList$2 = false;
                    if (!pipelineDataSourceMap.containsKey(it.getKey())) continue;
                    destination$iv$iv.put(element$iv$iv.getKey(), element$iv$iv.getValue());
                }
                $this$map$iv = destination$iv$iv;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                $i$f$mapTo = false;
                var22_25 = $this$mapTo$iv$iv.entrySet().iterator();
lbl172:
                // 2 sources

                while (var22_25.hasNext()) {
                    var24_27 = item$iv$iv = var22_25.next();
                    var43_13 = destination$iv$iv;
                    $i$a$-map-SignalStatusManager$computeSignalStatusOfPipelineList$3 = false;
                    dataSourceId = (String)var24_27.getKey();
                    dataSourceConfig = (DataSourceConfig)var24_27.getValue();
                    var28_31 = dataSourceHealthMap;
                    var29_32 = this;
                    $i$f$associateBy = false;
                    capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
                    var32_35 = $this$associateBy$iv;
                    destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                    $i$f$associateByTo = false;
                    for (T element$iv$iv : $this$associateByTo$iv$iv) {
                        var37_40 = (DataSetHealthCheck)element$iv$iv;
                        var38_41 = destination$iv$iv;
                        $i$a$-associateBy-SignalStatusManager$computeSignalStatusOfPipelineList$3$connectionStatus$1 = false;
                        v6 = it.getDataSetId();
                        Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getDataSetId(...)");
                        var38_41.put(v6, element$iv$iv);
                    }
                    var40_43 = dataSourceConfig;
                    var38_41 = destination$iv$iv;
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataDestinationConfigs;
                    $continuation.L$2 = eventMetricPerPixel;
                    $continuation.L$3 = dataSourceHealthMap;
                    $continuation.L$4 = pipelineDataSourceMap;
                    $continuation.L$5 = destination$iv$iv;
                    $continuation.L$6 = var22_25;
                    $continuation.L$7 = dataSourceId;
                    $continuation.L$8 = var29_32;
                    $continuation.L$9 = var38_41;
                    $continuation.L$10 = var40_43;
                    $continuation.L$11 = var43_13;
                    $continuation.Z$0 = isMetricsFromPlaceholder;
                    $continuation.label = 7;
                    v7 = dataDestinationConfigs.await((Continuation)$continuation);
                    if (v7 == var46_7) {
                        return var46_7;
                    }
                    ** GOTO lbl234
                }
                break;
            }
            case 7: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-SignalStatusManager$computeSignalStatusOfPipelineList$3 = false;
                isMetricsFromPlaceholder = $continuation.Z$0;
                var43_13 = (Collection)$continuation.L$11;
                var40_43 = (DataSourceConfig)$continuation.L$10;
                var38_41 = (Map)$continuation.L$9;
                var29_32 = (SignalStatusManager)$continuation.L$8;
                dataSourceId = (String)$continuation.L$7;
                var22_25 = (Iterator<Map.Entry<K, V>>)$continuation.L$6;
                destination$iv$iv = (Collection)$continuation.L$5;
                pipelineDataSourceMap = (Map)$continuation.L$4;
                dataSourceHealthMap = (List)$continuation.L$3;
                eventMetricPerPixel = (Map)$continuation.L$2;
                dataDestinationConfigs = (Deferred)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl234:
                // 2 sources

                var41_44 = v7;
                connectionStatus = var29_32.getConnectionStatusDTO(var38_41, var40_43, (Map)var41_44, pipelineDataSourceMap, eventMetricPerPixel);
                id = isMetricsFromPlaceholder != false ? "SignalConfig-placeholder:" + dataSourceId : "SignalConfig:" + dataSourceId;
                var43_13.add(new SignalConfigDTO(id, dataSourceId, CollectionsKt.emptyList(), connectionStatus, DataSetType.PIXEL.toString()));
                ** GOTO lbl172
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Could not resolve type clashes
     * Unable to fully structure code
     */
    @Nullable
    public final Object computeSignalStatusOfPipelineListByPage(@NotNull String var1_1, int var2_2, long var3_3, int var5_4, @Nullable String var6_5, @NotNull Continuation<? super EntityPage<SignalConfigDTO>> $completion) {
        block30: {
            if (!($completion instanceof computeSignalStatusOfPipelineListByPage.1)) ** GOTO lbl-1000
            var45_7 = $completion;
            if ((var45_7.label & -2147483648) != 0) {
                var45_7.label -= -2147483648;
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
                    Object L$9;
                    Object L$10;
                    int I$0;
                    long J$0;
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ SignalStatusManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.computeSignalStatusOfPipelineListByPage(null, 0, 0L, 0, null, (Continuation<? super EntityPage<SignalConfigDTO>>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var46_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            block0 : switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    scope = this.scopes.newScope("computeSignalStatusOfPipelineListByPage");
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = scope;
                    $continuation.I$0 = timeWindowMin;
                    $continuation.J$0 = queryTimestamp;
                    $continuation.label = 1;
                    v0 = this.dataSourceManager.getDataSourceByPage(tenantId, (int)limit, (String)lastEvaluatedKey, null, (Continuation<? super EntityPage<DataSourceConfig>>)$continuation);
                    if (v0 == var46_9) {
                        return var46_9;
                    }
                    ** GOTO lbl31
                }
                case 1: {
                    queryTimestamp = $continuation.J$0;
                    timeWindowMin = $continuation.I$0;
                    scope = (CoroutineScope)$continuation.L$2;
                    tenantId = (String)$continuation.L$1;
                    this = (SignalStatusManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl31:
                    // 2 sources

                    dataSourceConfigsResult = (EntityPage)v0;
                    $this$associateBy$iv = dataSourceConfigsResult.getItems();
                    $i$f$associateBy = false;
                    capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
                    var14_17 = $this$associateBy$iv;
                    destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                    $i$f$associateByTo = false;
                    for (Iterable element$iv$iv : $this$associateByTo$iv$iv) {
                        var19_26 = (DataSourceConfig)element$iv$iv /* !! */ ;
                        var43_24 = destination$iv$iv;
                        $i$a$-associateBy-SignalStatusManager$computeSignalStatusOfPipelineListByPage$dataSourceConfigs$1 = false;
                        var43_24.put(it.getId(), element$iv$iv /* !! */ );
                    }
                    dataSourceConfigs = destination$iv$iv;
                    dataSourceIds = CollectionsKt.toList((Iterable)dataSourceConfigs.keySet());
                    healthChecksDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super List<? extends DataSetHealthCheck>>, Object>(this, tenantId, null){
                        int label;
                        final /* synthetic */ SignalStatusManager this$0;
                        final /* synthetic */ String $tenantId;
                        {
                            this.this$0 = $receiver;
                            this.$tenantId = $tenantId;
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
                                    this.label = 1;
                                    Object object3 = SignalStatusManager.access$getDataSetHealthCheckDbDao$p(this.this$0).getAllForTenant(this.$tenantId, (Continuation)this);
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
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super List<? extends DataSetHealthCheck>> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null);
                    pipelineIdsDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends List<? extends String>>>, Object>((List<String>)dataSourceIds, this, tenantId, null){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        Object L$4;
                        Object L$5;
                        int label;
                        final /* synthetic */ List<String> $dataSourceIds;
                        final /* synthetic */ SignalStatusManager this$0;
                        final /* synthetic */ String $tenantId;
                        {
                            this.$dataSourceIds = $dataSourceIds;
                            this.this$0 = $receiver;
                            this.$tenantId = $tenantId;
                            super(2, $completion);
                        }

                        /*
                         * Unable to fully structure code
                         */
                        public final Object invokeSuspend(Object var1_1) {
                            var16_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    var2_3 = this.$dataSourceIds;
                                    var3_4 = this.this$0;
                                    var4_5 = this.$tenantId;
                                    $i$f$associateWith = false;
                                    result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                                    $this$associateWithTo$iv$iv = $this$associateWith$iv;
                                    $i$f$associateWithTo = false;
                                    var9_10 = $this$associateWithTo$iv$iv.iterator();
lbl13:
                                    // 2 sources

                                    while (var9_10.hasNext()) {
                                        element$iv$iv = var9_10.next();
                                        var11_12 = (String)element$iv$iv;
                                        var14_15 = element$iv$iv;
                                        var13_14 = result$iv;
                                        $i$a$-associateWith-SignalStatusManager$computeSignalStatusOfPipelineListByPage$pipelineIdsDeferred$1$1 = false;
                                        this.L$0 = var3_4;
                                        this.L$1 = var4_5;
                                        this.L$2 = result$iv;
                                        this.L$3 = var9_10;
                                        this.L$4 = var13_14;
                                        this.L$5 = var14_15;
                                        this.label = 1;
                                        v0 = SignalStatusManager.access$getPipelineManager$p(var3_4).getPipelineIdsFromDataSource(var4_5, (String)dataSourceId, (Continuation<? super List<String>>)this);
                                        if (v0 == var16_2) {
                                            return var16_2;
                                        }
                                        ** GOTO lbl43
                                    }
                                    break;
                                }
                                case 1: {
                                    $i$f$associateWith = false;
                                    $i$f$associateWithTo = false;
                                    $i$a$-associateWith-SignalStatusManager$computeSignalStatusOfPipelineListByPage$pipelineIdsDeferred$1$1 = false;
                                    var14_15 = this.L$5;
                                    var13_14 = (Map)this.L$4;
                                    var9_10 = (Iterator<T>)this.L$3;
                                    result$iv = (LinkedHashMap<K, V>)this.L$2;
                                    var4_5 = (String)this.L$1;
                                    var3_4 = (SignalStatusManager)this.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v0 = $result;
lbl43:
                                    // 2 sources

                                    var15_16 = (List)v0;
                                    var13_14.put(var14_15, var15_16);
                                    ** GOTO lbl13
                                }
                            }
                            return result$iv;
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, ? extends List<String>>> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null);
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = scope;
                    $continuation.L$3 = dataSourceConfigsResult;
                    $continuation.L$4 = dataSourceConfigs;
                    $continuation.L$5 = dataSourceIds;
                    $continuation.L$6 = healthChecksDeferred;
                    $continuation.I$0 = timeWindowMin;
                    $continuation.J$0 = queryTimestamp;
                    $continuation.label = 2;
                    v1 = pipelineIdsDeferred.await((Continuation)$continuation);
                    if (v1 == var46_9) {
                        return var46_9;
                    }
                    ** GOTO lbl75
                }
                case 2: {
                    queryTimestamp = $continuation.J$0;
                    timeWindowMin = $continuation.I$0;
                    healthChecksDeferred = (Deferred)$continuation.L$6;
                    dataSourceIds = (List)$continuation.L$5;
                    dataSourceConfigs = (Map)$continuation.L$4;
                    dataSourceConfigsResult = (EntityPage)$continuation.L$3;
                    scope = (CoroutineScope)$continuation.L$2;
                    tenantId = (String)$continuation.L$1;
                    this = (SignalStatusManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl75:
                    // 2 sources

                    pipelineIdsMap = (Map)v1;
                    $this$filter$iv = pipelineIdsMap.values();
                    $i$f$filter = false;
                    element$iv$iv /* !! */  = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (List)element$iv$iv;
                        $i$a$-filter-SignalStatusManager$computeSignalStatusOfPipelineListByPage$pipelineIdsToFetch$1 = false;
                        v2 = !((Collection)it).isEmpty();
                        if (!v2) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$map$iv = (List)destination$iv$iv;
                    $i$f$map = false;
                    $this$filterTo$iv$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        it = (List)item$iv$iv;
                        var43_24 = destination$iv$iv;
                        $i$a$-map-SignalStatusManager$computeSignalStatusOfPipelineListByPage$pipelineIdsToFetch$2 = false;
                        var43_24.add((String)CollectionsKt.first((List)it));
                    }
                    pipelineIdsToFetch = (List)destination$iv$iv;
                    pipelineConfigsDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends Deferred<? extends PipelineConfig>>>, Object>((List<String>)pipelineIdsToFetch, scope, this, tenantId, null){
                        int label;
                        final /* synthetic */ List<String> $pipelineIdsToFetch;
                        final /* synthetic */ CoroutineScope $scope;
                        final /* synthetic */ SignalStatusManager this$0;
                        final /* synthetic */ String $tenantId;
                        {
                            this.$pipelineIdsToFetch = $pipelineIdsToFetch;
                            this.$scope = $scope;
                            this.this$0 = $receiver;
                            this.$tenantId = $tenantId;
                            super(2, $completion);
                        }

                        /*
                         * WARNING - void declaration
                         */
                        public final Object invokeSuspend(Object object) {
                            IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    void $this$associateWith$iv;
                                    ResultKt.throwOnFailure((Object)object);
                                    Iterable iterable = this.$pipelineIdsToFetch;
                                    CoroutineScope coroutineScope = this.$scope;
                                    SignalStatusManager signalStatusManager = this.this$0;
                                    String string = this.$tenantId;
                                    boolean $i$f$associateWith = false;
                                    LinkedHashMap<K, V> result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                                    void $this$associateWithTo$iv$iv = $this$associateWith$iv;
                                    boolean $i$f$associateWithTo = false;
                                    for (T element$iv$iv : $this$associateWithTo$iv$iv) {
                                        void pipelineId;
                                        String string2 = (String)element$iv$iv;
                                        T t = element$iv$iv;
                                        Map map = result$iv;
                                        boolean bl = false;
                                        Deferred deferred = BuildersKt.async$default((CoroutineScope)coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super PipelineConfig>, Object>(signalStatusManager, string, (String)pipelineId, null){
                                            int label;
                                            final /* synthetic */ SignalStatusManager this$0;
                                            final /* synthetic */ String $tenantId;
                                            final /* synthetic */ String $pipelineId;
                                            {
                                                this.this$0 = $receiver;
                                                this.$tenantId = $tenantId;
                                                this.$pipelineId = $pipelineId;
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
                                                        this.label = 1;
                                                        Object object3 = SignalStatusManager.access$getPipelineManager$p(this.this$0).getPipelineConfig(this.$tenantId, this.$pipelineId, (Continuation<? super PipelineConfig>)((Continuation)this));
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
                                                return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                            }

                                            public final Object invoke(CoroutineScope p1, Continuation<? super PipelineConfig> p2) {
                                                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                            }
                                        }), (int)3, null);
                                        map.put(t, deferred);
                                    }
                                    return result$iv;
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }

                        public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                            return (Continuation)new /* invalid duplicate definition of identical inner class */;
                        }

                        public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, ? extends Deferred<PipelineConfig>>> p2) {
                            return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                        }
                    }), (int)3, null);
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = scope;
                    $continuation.L$3 = dataSourceConfigsResult;
                    $continuation.L$4 = dataSourceConfigs;
                    $continuation.L$5 = dataSourceIds;
                    $continuation.L$6 = healthChecksDeferred;
                    $continuation.L$7 = pipelineIdsMap;
                    $continuation.I$0 = timeWindowMin;
                    $continuation.J$0 = queryTimestamp;
                    $continuation.label = 3;
                    v3 = pipelineConfigsDeferred.await((Continuation)$continuation);
                    if (v3 == var46_9) {
                        return var46_9;
                    }
                    ** GOTO lbl131
                }
                case 3: {
                    queryTimestamp = $continuation.J$0;
                    timeWindowMin = $continuation.I$0;
                    pipelineIdsMap = (Map)$continuation.L$7;
                    healthChecksDeferred = (Deferred)$continuation.L$6;
                    dataSourceIds = (List)$continuation.L$5;
                    dataSourceConfigs = (Map)$continuation.L$4;
                    dataSourceConfigsResult = (EntityPage)$continuation.L$3;
                    scope = (CoroutineScope)$continuation.L$2;
                    tenantId = (String)$continuation.L$1;
                    this = (SignalStatusManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl131:
                    // 2 sources

                    pipelineConfigsMap = (Map)v3;
                    pipelineDataSourceMap = new LinkedHashMap<K, V>();
                    destination$iv$iv = pipelineIdsMap.entrySet().iterator();
lbl134:
                    // 4 sources

                    while (destination$iv$iv.hasNext()) {
                        $i$f$mapTo = destination$iv$iv.next();
                        dataSourceId = (String)$i$f$mapTo.getKey();
                        pipelineIds = (List)$i$f$mapTo.getValue();
                        if (!(((Collection)pipelineIds).isEmpty() == false)) continue;
                        pipelineId = (String)CollectionsKt.first((List)pipelineIds);
                        if ((Deferred)pipelineConfigsMap.get(pipelineId) == null) break block0;
                        $i$a$-let-SignalStatusManager$computeSignalStatusOfPipelineListByPage$2 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = scope;
                        $continuation.L$3 = dataSourceConfigsResult;
                        $continuation.L$4 = dataSourceConfigs;
                        $continuation.L$5 = dataSourceIds;
                        $continuation.L$6 = healthChecksDeferred;
                        $continuation.L$7 = pipelineConfigsMap;
                        $continuation.L$8 = pipelineDataSourceMap;
                        $continuation.L$9 = destination$iv$iv;
                        $continuation.L$10 = dataSourceId;
                        $continuation.I$0 = timeWindowMin;
                        $continuation.J$0 = queryTimestamp;
                        $continuation.label = 4;
                        v4 = it.await((Continuation)$continuation);
                        if (v4 == var46_9) {
                            return var46_9;
                        }
                        ** GOTO lbl178
                    }
                    break block30;
                }
                case 4: {
                    $i$a$-let-SignalStatusManager$computeSignalStatusOfPipelineListByPage$2 = false;
                    queryTimestamp = $continuation.J$0;
                    timeWindowMin = $continuation.I$0;
                    dataSourceId = (String)$continuation.L$10;
                    destination$iv$iv = (Iterator)$continuation.L$9;
                    pipelineDataSourceMap = (Map)$continuation.L$8;
                    pipelineConfigsMap = (Map)$continuation.L$7;
                    healthChecksDeferred = (Deferred)$continuation.L$6;
                    dataSourceIds = (List)$continuation.L$5;
                    dataSourceConfigs = (Map)$continuation.L$4;
                    dataSourceConfigsResult = (EntityPage)$continuation.L$3;
                    scope = (CoroutineScope)$continuation.L$2;
                    tenantId = (String)$continuation.L$1;
                    this = (SignalStatusManager)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
lbl178:
                    // 2 sources

                    pipelineConfig = (PipelineConfig)v4;
                    pipelineDataSourceMap.put(dataSourceId, pipelineConfig);
                    v5 = Unit.INSTANCE;
                    ** GOTO lbl134
                }
            }
            v5 = null;
            ** GOTO lbl134
        }
        $this$flatMap$iv = pipelineDataSourceMap.values();
        $i$f$flatMap = false;
        pipelineIds = $this$flatMap$iv;
        destination$iv$iv = new ArrayList<E>();
        $i$f$flatMapTo = false;
        for (T element$iv$iv : $this$flatMapTo$iv$iv) {
            it = (PipelineConfig)element$iv$iv;
            $i$a$-flatMap-SignalStatusManager$computeSignalStatusOfPipelineListByPage$destinationIdsToFetch$1 = false;
            list$iv$iv = it.getDestinationConfig();
            CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
        }
        $this$map$iv = (List)destination$iv$iv;
        $i$f$map = false;
        $this$flatMapTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        $i$f$mapTo = false;
        for (T item$iv$iv : $this$mapTo$iv$iv) {
            list$iv$iv = (DestinationConfig)item$iv$iv;
            var43_24 = destination$iv$iv;
            $i$a$-map-SignalStatusManager$computeSignalStatusOfPipelineListByPage$destinationIdsToFetch$2 = false;
            var43_24.add(it.getId());
        }
        destinationIdsToFetch = CollectionsKt.distinct((Iterable)((List)destination$iv$iv));
        dataDestinationConfigsDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Map<String, ? extends Deferred<? extends DataDestinationConfig>>>, Object>((List<String>)destinationIdsToFetch, scope, this, tenantId, null){
            int label;
            final /* synthetic */ List<String> $destinationIdsToFetch;
            final /* synthetic */ CoroutineScope $scope;
            final /* synthetic */ SignalStatusManager this$0;
            final /* synthetic */ String $tenantId;
            {
                this.$destinationIdsToFetch = $destinationIdsToFetch;
                this.$scope = $scope;
                this.this$0 = $receiver;
                this.$tenantId = $tenantId;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             */
            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void $this$associateWith$iv;
                        ResultKt.throwOnFailure((Object)object);
                        Iterable iterable = this.$destinationIdsToFetch;
                        CoroutineScope coroutineScope = this.$scope;
                        SignalStatusManager signalStatusManager = this.this$0;
                        String string = this.$tenantId;
                        boolean $i$f$associateWith = false;
                        LinkedHashMap<K, V> result$iv = new LinkedHashMap<K, V>(RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateWith$iv, (int)10)), (int)16));
                        void $this$associateWithTo$iv$iv = $this$associateWith$iv;
                        boolean $i$f$associateWithTo = false;
                        for (T element$iv$iv : $this$associateWithTo$iv$iv) {
                            void destId;
                            String string2 = (String)element$iv$iv;
                            T t = element$iv$iv;
                            Map map = result$iv;
                            boolean bl = false;
                            Deferred deferred = BuildersKt.async$default((CoroutineScope)coroutineScope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super DataDestinationConfig>, Object>(signalStatusManager, string, (String)destId, null){
                                int label;
                                final /* synthetic */ SignalStatusManager this$0;
                                final /* synthetic */ String $tenantId;
                                final /* synthetic */ String $destId;
                                {
                                    this.this$0 = $receiver;
                                    this.$tenantId = $tenantId;
                                    this.$destId = $destId;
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
                                            this.label = 1;
                                            Object object3 = SignalStatusManager.access$getDataDestinationManager$p(this.this$0).getDataDestinationConfig(this.$tenantId, this.$destId, (Continuation<? super DataDestinationConfig>)((Continuation)this));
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
                                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                                }

                                public final Object invoke(CoroutineScope p1, Continuation<? super DataDestinationConfig> p2) {
                                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                                }
                            }), (int)3, null);
                            map.put(t, deferred);
                        }
                        return result$iv;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Map<String, ? extends Deferred<DataDestinationConfig>>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        allIds = CollectionsKt.plus((Collection)dataSourceIds, (Iterable)destinationIdsToFetch);
        metricsDeferred = BuildersKt.async$default((CoroutineScope)scope, null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Pair<? extends Map<String, ? extends EventMetricsSnapshot>, ? extends Boolean>>, Object>(this, (List<String>)allIds, timeWindowMin, queryTimestamp, null){
            int label;
            final /* synthetic */ SignalStatusManager this$0;
            final /* synthetic */ List<String> $allIds;
            final /* synthetic */ int $timeWindowMin;
            final /* synthetic */ long $queryTimestamp;
            {
                this.this$0 = $receiver;
                this.$allIds = $allIds;
                this.$timeWindowMin = $timeWindowMin;
                this.$queryTimestamp = $queryTimestamp;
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
                        this.label = 1;
                        Object object3 = SignalStatusManager.access$fetchMetricsPerPixel(this.this$0, this.$allIds, this.$timeWindowMin, this.$queryTimestamp, (Continuation)this);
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
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Pair<? extends Map<String, EventMetricsSnapshot>, Boolean>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
        $continuation.L$0 = this;
        $continuation.L$1 = dataSourceConfigsResult;
        $continuation.L$2 = dataSourceConfigs;
        $continuation.L$3 = healthChecksDeferred;
        $continuation.L$4 = pipelineDataSourceMap;
        $continuation.L$5 = dataDestinationConfigsDeferred;
        $continuation.L$6 = null;
        $continuation.L$7 = null;
        $continuation.L$8 = null;
        $continuation.L$9 = null;
        $continuation.L$10 = null;
        $continuation.label = 5;
        v6 = metricsDeferred.await((Continuation)$continuation);
        if (v6 == var46_9) {
            return var46_9;
        }
        ** GOTO lbl241
        {
            case 5: {
                dataDestinationConfigsDeferred = (Deferred)$continuation.L$5;
                pipelineDataSourceMap = (Map)$continuation.L$4;
                healthChecksDeferred = (Deferred)$continuation.L$3;
                dataSourceConfigs = (Map)$continuation.L$2;
                dataSourceConfigsResult = (EntityPage)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl241:
                // 2 sources

                var23_35 = (Pair)v6;
                eventMetricPerPixel = (Map)var23_35.component1();
                isMetricsFromPlaceholder = (Boolean)var23_35.component2();
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceConfigsResult;
                $continuation.L$2 = dataSourceConfigs;
                $continuation.L$3 = pipelineDataSourceMap;
                $continuation.L$4 = dataDestinationConfigsDeferred;
                $continuation.L$5 = eventMetricPerPixel;
                $continuation.Z$0 = isMetricsFromPlaceholder;
                $continuation.label = 6;
                v7 = healthChecksDeferred.await((Continuation)$continuation);
                if (v7 == var46_9) {
                    return var46_9;
                }
                ** GOTO lbl266
            }
            case 6: {
                isMetricsFromPlaceholder = $continuation.Z$0;
                eventMetricPerPixel = (Map)$continuation.L$5;
                dataDestinationConfigsDeferred = (Deferred)$continuation.L$4;
                pipelineDataSourceMap = (Map)$continuation.L$3;
                dataSourceConfigs = (Map)$continuation.L$2;
                dataSourceConfigsResult = (EntityPage)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl266:
                // 2 sources

                $this$associateBy$iv = (Iterable)v7;
                $i$f$associateBy = false;
                capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
                var30_53 = $this$associateBy$iv;
                destination$iv$iv = new LinkedHashMap<K, V>(capacity$iv);
                $i$f$associateByTo = false;
                for (E element$iv$iv : $this$associateByTo$iv$iv) {
                    var35_65 = (DataSetHealthCheck)element$iv$iv;
                    var43_24 = destination$iv$iv;
                    $i$a$-associateBy-SignalStatusManager$computeSignalStatusOfPipelineListByPage$dataSourceHealthMap$1 = false;
                    var43_24.put(it.getDataSetId(), element$iv$iv);
                }
                dataSourceHealthMap = destination$iv$iv;
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceConfigsResult;
                $continuation.L$2 = dataSourceConfigs;
                $continuation.L$3 = pipelineDataSourceMap;
                $continuation.L$4 = eventMetricPerPixel;
                $continuation.L$5 = dataSourceHealthMap;
                $continuation.Z$0 = isMetricsFromPlaceholder;
                $continuation.label = 7;
                v8 = dataDestinationConfigsDeferred.await((Continuation)$continuation);
                if (v8 == var46_9) {
                    return var46_9;
                }
                ** GOTO lbl302
            }
            case 7: {
                isMetricsFromPlaceholder = $continuation.Z$0;
                dataSourceHealthMap = (Map)$continuation.L$5;
                eventMetricPerPixel = (Map)$continuation.L$4;
                pipelineDataSourceMap = (Map)$continuation.L$3;
                dataSourceConfigs = (Map)$continuation.L$2;
                dataSourceConfigsResult = (EntityPage)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl302:
                // 2 sources

                dataDestinationConfigsMap = (Map)v8;
                dataDestinationConfigs = new LinkedHashMap<K, V>();
                $this$forEach$iv = dataDestinationConfigsMap;
                $i$f$forEach = false;
                destination$iv$iv = $this$forEach$iv.entrySet().iterator();
lbl307:
                // 2 sources

                while (destination$iv$iv.hasNext()) {
                    element$iv = (Map.Entry)destination$iv$iv.next();
                    var33_61 = element$iv;
                    $i$a$-forEach-SignalStatusManager$computeSignalStatusOfPipelineListByPage$3 = false;
                    destId = (String)var33_61.getKey();
                    deferredConfig = (Deferred)var33_61.getValue();
                    var37_69 = destId;
                    var38_70 = dataDestinationConfigs;
                    $continuation.L$0 = this;
                    $continuation.L$1 = dataSourceConfigsResult;
                    $continuation.L$2 = dataSourceConfigs;
                    $continuation.L$3 = pipelineDataSourceMap;
                    $continuation.L$4 = eventMetricPerPixel;
                    $continuation.L$5 = dataSourceHealthMap;
                    $continuation.L$6 = dataDestinationConfigs;
                    $continuation.L$7 = destination$iv$iv;
                    $continuation.L$8 = var37_69;
                    $continuation.L$9 = var38_70;
                    $continuation.Z$0 = isMetricsFromPlaceholder;
                    $continuation.label = 8;
                    v9 = deferredConfig.await((Continuation)$continuation);
                    if (v9 == var46_9) {
                        return var46_9;
                    }
                    ** GOTO lbl348
                }
                break;
            }
            case 8: {
                $i$f$forEach = false;
                $i$a$-forEach-SignalStatusManager$computeSignalStatusOfPipelineListByPage$3 = false;
                isMetricsFromPlaceholder = $continuation.Z$0;
                var38_70 = (Map)$continuation.L$9;
                var37_69 = (String)$continuation.L$8;
                destination$iv$iv = (Iterator<Map.Entry<K, V>>)$continuation.L$7;
                dataDestinationConfigs = (Map)$continuation.L$6;
                dataSourceHealthMap = (Map)$continuation.L$5;
                eventMetricPerPixel = (Map)$continuation.L$4;
                pipelineDataSourceMap = (Map)$continuation.L$3;
                dataSourceConfigs = (Map)$continuation.L$2;
                dataSourceConfigsResult = (EntityPage)$continuation.L$1;
                this = (SignalStatusManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl348:
                // 2 sources

                var39_73 = v9;
                var38_70.put(var37_69, var39_73);
                ** GOTO lbl307
            }
        }
        $this$map$iv = dataSourceConfigs;
        $i$f$map = false;
        element$iv = $this$map$iv;
        destination$iv$iv = new ArrayList<E>($this$map$iv.size());
        $i$f$mapTo = false;
        for (Map.Entry item$iv$iv : $this$mapTo$iv$iv.entrySet()) {
            var37_69 = item$iv$iv;
            var43_24 = destination$iv$iv;
            $i$a$-map-SignalStatusManager$computeSignalStatusOfPipelineListByPage$signalConfigs$1 = false;
            dataSourceId = (String)var37_69.getKey();
            dataSourceConfig = (DataSourceConfig)var37_69.getValue();
            connectionStatus = this.getConnectionStatusDTO((Map<String, ? extends DataSetHealthCheck>)dataSourceHealthMap, dataSourceConfig, dataDestinationConfigs, pipelineDataSourceMap, eventMetricPerPixel);
            id = isMetricsFromPlaceholder != false ? "SignalConfig-placeholder:" + dataSourceId : "SignalConfig:" + dataSourceId;
            var43_24.add(new SignalConfigDTO(id, dataSourceId, CollectionsKt.emptyList(), connectionStatus, DataSetType.PIXEL.toString()));
        }
        signalConfigs = (List)destination$iv$iv;
        return new EntityPage(signalConfigs, dataSourceConfigsResult.getLastEvaluatedKey());
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, PipelineConfig> createPipelineDataSourceMap(List<PipelineConfig> pipelineConfigs2) {
        void $this$associateByTo$iv$iv;
        void $this$filterTo$iv$iv;
        Iterable $this$filter$iv = pipelineConfigs2;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Iterable destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            PipelineConfig it = (PipelineConfig)element$iv$iv;
            boolean bl = false;
            boolean bl2 = !((Collection)it.getSourceConfig()).isEmpty();
            if (!bl2) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$associateBy$iv = (List)destination$iv$iv;
        boolean $i$f$associateBy = false;
        int capacity$iv = RangesKt.coerceAtLeast((int)MapsKt.mapCapacity((int)CollectionsKt.collectionSizeOrDefault((Iterable)$this$associateBy$iv, (int)10)), (int)16);
        destination$iv$iv = $this$associateBy$iv;
        Map destination$iv$iv2 = new LinkedHashMap(capacity$iv);
        boolean $i$f$associateByTo = false;
        for (Object element$iv$iv : $this$associateByTo$iv$iv) {
            void it;
            PipelineConfig bl = (PipelineConfig)element$iv$iv;
            Map map = destination$iv$iv2;
            boolean bl3 = false;
            map.put(((SourceConfig)CollectionsKt.first((List)it.getSourceConfig())).getId(), element$iv$iv);
        }
        return destination$iv$iv2;
    }

    /*
     * Exception decompiling
     */
    private final Object fetchMetricsPerPixel(List<String> var1_1, int var2_2, long var3_3, Continuation<? super Pair<? extends Map<String, EventMetricsSnapshot>, Boolean>> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [4[SWITCH], 7[CASE]], but top level block is 2[TRYBLOCK]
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

    private final ConnectionStatusDTO getConnectionStatusDTO(Map<String, ? extends DataSetHealthCheck> dataSetHealthMap, DataSourceConfig dataSource, Map<String, DataDestinationConfig> destinations, Map<String, PipelineConfig> pipelineDataSourceMap, Map<String, EventMetricsSnapshot> eventMetricPerId) {
        Object object;
        Object object2;
        PixelMetricDTO pixelMetricDTO;
        DataSetHealthCheck dataSetHealth;
        String dataSourceId = dataSource.getId();
        EventMetricsSnapshot eventMetricsSnapshot = eventMetricPerId.get(dataSourceId);
        Intrinsics.checkNotNull((Object)eventMetricsSnapshot);
        PixelMetricDTO sourceMetrics = this.getPixelMetrics(eventMetricsSnapshot);
        DataSetHealthCheck dataSetHealthCheck = dataSetHealth = dataSetHealthMap.get(dataSourceId);
        boolean isTokenBad = (dataSetHealthCheck != null ? dataSetHealthCheck.getRuleName() : null) == HealthCheckRuleName.ACCESS_TOKEN_RULE && dataSetHealth.getStatus() == HealthCheckStatus.FAIL;
        PipelineConfig pipelineConfig = pipelineDataSourceMap.get(dataSourceId);
        Intrinsics.checkNotNull((Object)pipelineConfig);
        PipelineConfig pipeline = pipelineConfig;
        DataDestinationConfig dataDestination = this.getDataDestinationConfig(pipeline, destinations);
        EventMetricsSnapshot eventMetricsSnapshot2 = eventMetricPerId.get(dataDestination.getId());
        if (eventMetricsSnapshot2 != null) {
            EventMetricsSnapshot it = eventMetricsSnapshot2;
            boolean bl = false;
            pixelMetricDTO = this.getPixelMetrics(it);
        } else {
            pixelMetricDTO = null;
        }
        PixelMetricDTO dataDestinationMetrics = pixelMetricDTO;
        return new ConnectionStatusDTO("ConnectionStatus:" + dataSourceId, true, dataSource.getEnabled() && dataDestination.getEnabled(), dataSource.getEnabled(), dataDestination.getEnabled(), sourceMetrics.getApiErrorCode(), isTokenBad, dataSourceId, "", true, "", (object2 = dataDestinationMetrics) != null && (object2 = ((PixelMetricDTO)object2).getTotalEventsPublished()) != null ? (Long)object2 : 0L, (object = dataDestinationMetrics) != null && (object = ((PixelMetricDTO)object).getLastPublished()) != null ? (Long)object : 0L, sourceMetrics.getTotalEventsReceived(), sourceMetrics.getLastReceived());
    }

    private final DataDestinationConfig getDataDestinationConfig(PipelineConfig pipeline, Map<String, DataDestinationConfig> dataDestinations) {
        DestinationConfig destinationConfig = (DestinationConfig)CollectionsKt.firstOrNull((List)pipeline.getDestinationConfig());
        String destId = destinationConfig != null ? destinationConfig.getId() : null;
        CharSequence charSequence = destId;
        if (charSequence == null || StringsKt.isBlank((CharSequence)charSequence) || !dataDestinations.containsKey(destId)) {
            return new DataDestinationConfig("", "DESTINATION_NOT_EXIST", DataDestinationType.META_CONVERSIONS_API.toString(), false, null, 16, null);
        }
        DataDestinationConfig dataDestinationConfig = dataDestinations.get(destId);
        Intrinsics.checkNotNull((Object)dataDestinationConfig);
        return dataDestinationConfig;
    }

    public static final /* synthetic */ Object access$getPixelConfigsFromPipelineSchema(SignalStatusManager $this, String tenantId, String pixelID, Continuation $completion) {
        return $this.getPixelConfigsFromPipelineSchema(tenantId, pixelID, (Continuation<? super PixelConfigDTO>)$completion);
    }

    public static final /* synthetic */ Object access$fetchMetricsWithFallback(SignalStatusManager $this, String tenantId, String pixelID, int timeWindowMin, long queryTimestamp, Continuation $completion) {
        return $this.fetchMetricsWithFallback(tenantId, pixelID, timeWindowMin, queryTimestamp, (Continuation<? super EventMetricsSnapshot>)$completion);
    }

    public static final /* synthetic */ DataSourceManager access$getDataSourceManager$p(SignalStatusManager $this) {
        return $this.dataSourceManager;
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(SignalStatusManager $this) {
        return $this.pipelineManager;
    }

    public static final /* synthetic */ DataDestinationManager access$getDataDestinationManager$p(SignalStatusManager $this) {
        return $this.dataDestinationManager;
    }

    public static final /* synthetic */ DataSetHealthCheckDbDao access$getDataSetHealthCheckDbDao$p(SignalStatusManager $this) {
        return $this.dataSetHealthCheckDbDao;
    }

    public static final /* synthetic */ Object access$fetchMetricsPerPixel(SignalStatusManager $this, List ids, int timeWindowMin, long queryTimestamp, Continuation $completion) {
        return $this.fetchMetricsPerPixel(ids, timeWindowMin, queryTimestamp, (Continuation<? super Pair<? extends Map<String, EventMetricsSnapshot>, Boolean>>)$completion);
    }

    static {
        Object[] objectArray = new String[]{"http", "exception"};
        EXCLUDED_ERROR_PREFIX = SetsKt.setOf((Object[])objectArray);
        logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/SignalStatusManager$Companion;", "", "()V", "EXCLUDED_ERROR_PREFIX", "", "", "getEXCLUDED_ERROR_PREFIX", "()Ljava/util/Set;", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Set<String> getEXCLUDED_ERROR_PREFIX() {
            return EXCLUDED_ERROR_PREFIX;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

