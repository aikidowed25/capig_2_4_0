/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageConfig
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
 *  com.facebook.business.cloudbridge.metricsAggregators.data.MetricsResponse
 *  com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData$DataDestUsageData
 *  com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData$DataSourceUsageData
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  io.vertx.kotlin.coroutines.CoroutineVerticle
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$IntRef
 *  kotlin.jvm.internal.Ref$LongRef
 *  kotlin.jvm.internal.Reflection
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.CoroutineScopeKt
 *  kotlinx.coroutines.Dispatchers
 *  kotlinx.coroutines.Job
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.datausage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageConfig;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.partner.PartnerUsage;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.web.datausage.PipelineUsageService;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.MetricsResponse;
import com.facebook.business.cloudbridge.metricsAggregators.data.PipelineUsageData;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import io.vertx.kotlin.coroutines.CoroutineVerticle;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.CoroutineScopeKt;
import kotlinx.coroutines.Dispatchers;
import kotlinx.coroutines.Job;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u00132\u00020\u0001:\u0001\u0013B7\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u00a2\u0006\u0002\u0010\u000eJ\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u00102\u0006\u0010\u0011\u001a\u00020\u0012R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/datausage/PipelineUsageService;", "Lio/vertx/kotlin/coroutines/CoroutineVerticle;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "partnerUsageDbDao", "Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/partner/PartnerUsageDbDao;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;)V", "runDataUsage", "Lkotlinx/coroutines/Job;", "currentInterval", "Ljava/time/Instant;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PipelineUsageService
extends CoroutineVerticle {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final PartnerUsageDbDao partnerUsageDbDao;
    @NotNull
    private final TenantAwareConfigDao configDao;
    public static final int QUERY_TIME_INTERVAL_MIN = 1440;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public PipelineUsageService(@NotNull MetricsAggregator metricsAggregator, @NotNull CloudBridgeScopes scopes, @NotNull TenantDbDao tenantDbDao, @NotNull PipelineDbDao pipelineDbDao, @NotNull PartnerUsageDbDao partnerUsageDbDao, @NotNull TenantAwareConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)partnerUsageDbDao, (String)"partnerUsageDbDao");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.metricsAggregator = metricsAggregator;
        this.scopes = scopes;
        this.tenantDbDao = tenantDbDao;
        this.pipelineDbDao = pipelineDbDao;
        this.partnerUsageDbDao = partnerUsageDbDao;
        this.configDao = configDao;
    }

    @Nullable
    public final Job runDataUsage(@NotNull Instant currentInterval) {
        Intrinsics.checkNotNullParameter((Object)currentInterval, (String)"currentInterval");
        try {
            return BuildersKt.launch$default((CoroutineScope)CoroutineScopeKt.CoroutineScope((CoroutineContext)((CoroutineContext)Dispatchers.getIO())), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, currentInterval, null){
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
                Object L$12;
                Object L$13;
                Object L$14;
                Object L$15;
                Object L$16;
                Object L$17;
                Object L$18;
                Object L$19;
                int I$0;
                int label;
                final /* synthetic */ PipelineUsageService this$0;
                final /* synthetic */ Instant $currentInterval;
                {
                    this.this$0 = $receiver;
                    this.$currentInterval = $currentInterval;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public final Object invokeSuspend(Object var1_1) {
                    block44: {
                        block43: {
                            var42_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                            switch (this.label) {
                                case 0: {
                                    ResultKt.throwOnFailure((Object)var1_1);
                                    PipelineUsageService.access$getLogger$cp().info((Function0)runDataUsage.1.INSTANCE);
                                    this.label = 1;
                                    v0 = MetricsAggregator.DefaultImpls.fetchDataUsage$default((MetricsAggregator)PipelineUsageService.access$getMetricsAggregator$p(this.this$0), (int)1440, (long)this.$currentInterval.getEpochSecond(), null, (Continuation)((Continuation)this), (int)4, null);
                                    ** if (v0 != var42_2) goto lbl12
lbl11:
                                    // 1 sources

                                    return var42_2;
lbl12:
                                    // 1 sources

                                    ** GOTO lbl18
                                }
                                case 1: {
                                    try {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl18:
                                        // 2 sources

                                        var3_3 = (MetricsResponse)v0;
                                    }
                                    catch (Exception e) {
                                        PipelineUsageService.access$getLogger$cp().error((Throwable)e, (Function0)runDataUsage.data.1.INSTANCE);
                                        var3_3 = null;
                                    }
                                    data = var3_3;
                                    this.L$0 = data;
                                    this.label = 2;
                                    v1 = PipelineUsageService.access$getMetricsAggregator$p(this.this$0).fetchRawLatestTimestampDataExternal(this.$currentInterval.getEpochSecond(), (Continuation)this);
                                    ** if (v1 != var42_2) goto lbl31
lbl30:
                                    // 1 sources

                                    return var42_2;
lbl31:
                                    // 1 sources

                                    ** GOTO lbl38
                                }
                                case 2: {
                                    data = (MetricsResponse)this.L$0;
                                    try {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v1 = $result;
lbl38:
                                        // 2 sources

                                        e = (MetricsResponse)v1;
                                    }
                                    catch (Exception e) {
                                        PipelineUsageService.access$getLogger$cp().error((Throwable)e, (Function0)runDataUsage.timeStampData.1.INSTANCE);
                                        e = null;
                                    }
                                    timeStampData = e;
                                    totalInactiveSource = new Ref.IntRef();
                                    totalInactiveDest = new Ref.IntRef();
                                    totalPipeline = new Ref.IntRef();
                                    totalInstanceEvents = new Ref.LongRef();
                                    this.L$0 = data;
                                    this.L$1 = timeStampData;
                                    this.L$2 = totalInactiveSource;
                                    this.L$3 = totalInactiveDest;
                                    this.L$4 = totalPipeline;
                                    this.L$5 = totalInstanceEvents;
                                    this.label = 3;
                                    v2 = PipelineUsageService.access$getTenantDbDao$p(this.this$0).getAll((Continuation)this);
                                    if (v2 == var42_2) {
                                        return var42_2;
                                    }
                                    ** GOTO lbl68
                                }
                                case 3: {
                                    totalInstanceEvents = (Ref.LongRef)this.L$5;
                                    totalPipeline = (Ref.IntRef)this.L$4;
                                    totalInactiveDest = (Ref.IntRef)this.L$3;
                                    totalInactiveSource = (Ref.IntRef)this.L$2;
                                    timeStampData = (MetricsResponse)this.L$1;
                                    data = (MetricsResponse)this.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v2 = $result;
lbl68:
                                    // 2 sources

                                    var8_11 = (Iterable)v2;
                                    var9_12 = this.this$0;
                                    $i$f$forEach = false;
                                    var11_14 = $this$forEach$iv.iterator();
                                    break block43;
                                }
                                case 4: {
                                    $i$f$forEach = false;
                                    $i$a$-forEach-PipelineUsageService$runDataUsage$1$2 = false;
                                    tenantEventReceived = (Ref.LongRef)this.L$13;
                                    tenantTotalActiveSources = (Ref.IntRef)this.L$12;
                                    tenantInactiveDestination = (Ref.IntRef)this.L$11;
                                    tenantActivePipelines = (Ref.IntRef)this.L$10;
                                    tenantSourceIds = (List)this.L$9;
                                    t = (Tenant)this.L$8;
                                    var11_14 = (Iterator)this.L$7;
                                    var9_12 = (PipelineUsageService)this.L$6;
                                    totalInstanceEvents = (Ref.LongRef)this.L$5;
                                    totalPipeline = (Ref.IntRef)this.L$4;
                                    totalInactiveDest = (Ref.IntRef)this.L$3;
                                    totalInactiveSource = (Ref.IntRef)this.L$2;
                                    timeStampData = (MetricsResponse)this.L$1;
                                    data = (MetricsResponse)this.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v3 = $result;
                                    while (true) {
                                        pipeLinePerTenant = (List)v3;
                                        totalPipeline.element += pipeLinePerTenant.size();
                                        if (data == null || timeStampData == null) break block43;
                                        $this$forEach$iv = pipeLinePerTenant;
                                        $i$f$forEach = false;
                                        var23_27 = $this$forEach$iv.iterator();
                                        break block44;
                                        break;
                                    }
                                }
                                case 5: {
                                    $i$f$forEach = false;
                                    $i$a$-forEach-PipelineUsageService$runDataUsage$1$2 = false;
                                    $i$f$forEach = false;
                                    $i$a$-forEach-PipelineUsageService$runDataUsage$1$2$1 = false;
                                    $i$f$forEach = false;
                                    $i$a$-forEach-PipelineUsageService$runDataUsage$1$2$1$2 = false;
                                    $this$mapTo$iv$iv = (Iterator<T>)this.L$19;
                                    totalReceived = (Ref.LongRef)this.L$18;
                                    activeSources = (Ref.IntRef)this.L$17;
                                    p = (PipelineConfig)this.L$16;
                                    var23_27 = (Iterator<T>)this.L$15;
                                    pipeLinePerTenant = (List)this.L$14;
                                    tenantEventReceived = (Ref.LongRef)this.L$13;
                                    tenantTotalActiveSources = (Ref.IntRef)this.L$12;
                                    tenantInactiveDestination = (Ref.IntRef)this.L$11;
                                    tenantActivePipelines = (Ref.IntRef)this.L$10;
                                    tenantSourceIds = (List)this.L$9;
                                    t = (Tenant)this.L$8;
                                    var11_14 = (Iterator)this.L$7;
                                    var9_12 = (PipelineUsageService)this.L$6;
                                    totalInstanceEvents = (Ref.LongRef)this.L$5;
                                    totalPipeline = (Ref.IntRef)this.L$4;
                                    totalInactiveDest = (Ref.IntRef)this.L$3;
                                    totalInactiveSource = (Ref.IntRef)this.L$2;
                                    timeStampData = (MetricsResponse)this.L$1;
                                    data = (MetricsResponse)this.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v4 = $result;
                                    while (true) {
                                        totalReceivedCount = ((PipelineUsageData.DataSourceUsageData)v4).getEventsReceived().getCount();
                                        totalReceived.element += totalReceivedCount;
                                        if (totalReceivedCount > 0L) {
                                            $i$a$-map-PipelineUsageService$runDataUsage$1$2$1$1 = activeSources.element;
                                            activeSources.element = $i$a$-map-PipelineUsageService$runDataUsage$1$2$1$1 + 1;
                                        }
                                        ** GOTO lbl301
                                        break;
                                    }
                                }
                                case 6: {
                                    $i$f$forEach = false;
                                    $i$a$-forEach-PipelineUsageService$runDataUsage$1$2 = false;
                                    $i$f$forEach = false;
                                    $i$a$-forEach-PipelineUsageService$runDataUsage$1$2$1 = false;
                                    $i$f$count = false;
                                    $i$a$-count-PipelineUsageService$runDataUsage$1$2$1$activeDests$2 = false;
                                    count$iv = this.I$0;
                                    var33_41 = (Iterator<T>)this.L$19;
                                    totalReceived = (Ref.LongRef)this.L$18;
                                    activeSources = (Ref.IntRef)this.L$17;
                                    p = (PipelineConfig)this.L$16;
                                    var23_27 = (Iterator)this.L$15;
                                    pipeLinePerTenant = (List)this.L$14;
                                    tenantEventReceived = (Ref.LongRef)this.L$13;
                                    tenantTotalActiveSources = (Ref.IntRef)this.L$12;
                                    tenantInactiveDestination = (Ref.IntRef)this.L$11;
                                    tenantActivePipelines = (Ref.IntRef)this.L$10;
                                    tenantSourceIds = (List)this.L$9;
                                    t = (Tenant)this.L$8;
                                    var11_14 = (Iterator)this.L$7;
                                    var9_12 = (PipelineUsageService)this.L$6;
                                    totalInstanceEvents = (Ref.LongRef)this.L$5;
                                    totalPipeline = (Ref.IntRef)this.L$4;
                                    totalInactiveDest = (Ref.IntRef)this.L$3;
                                    totalInactiveSource = (Ref.IntRef)this.L$2;
                                    timeStampData = (MetricsResponse)this.L$1;
                                    data = (MetricsResponse)this.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v5 = $result;
                                    while (true) {
                                        v6 = ((PipelineUsageData.DataDestUsageData)v5).getEventsSent().getCount() > 0L;
                                        if (v6 && ++count$iv < 0) {
                                            CollectionsKt.throwCountOverflow();
                                        }
                                        ** GOTO lbl349
                                        break;
                                    }
                                }
                                case 7: {
                                    $i$f$forEach = false;
                                    $i$a$-forEach-PipelineUsageService$runDataUsage$1$2 = false;
                                    t = (Tenant)this.L$8;
                                    var11_14 = (Iterator)this.L$7;
                                    var9_12 = (PipelineUsageService)this.L$6;
                                    totalInstanceEvents = (Ref.LongRef)this.L$5;
                                    totalPipeline = (Ref.IntRef)this.L$4;
                                    totalInactiveDest = (Ref.IntRef)this.L$3;
                                    totalInactiveSource = (Ref.IntRef)this.L$2;
                                    timeStampData = (MetricsResponse)this.L$1;
                                    data = (MetricsResponse)this.L$0;
                                    ResultKt.throwOnFailure((Object)$result);
                                    v7 = $result;
                                }
                                case 8: {
                                    ResultKt.throwOnFailure((Object)$result);
                                    v8 = $result;
                                    while (true) {
                                        PipelineUsageService.access$getLogger$cp().info((Function0)runDataUsage.3.INSTANCE);
                                        return Unit.INSTANCE;
                                    }
                                }
                            }
                            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                        }
lbl203:
                        // 2 sources

                        while (true) {
                            block45: {
                                if (var11_14.hasNext()) {
                                    element$iv = var11_14.next();
                                    t = (Tenant)element$iv;
                                    $i$a$-forEach-PipelineUsageService$runDataUsage$1$2 = false;
                                    tenantSourceIds = new ArrayList<E>();
                                    tenantActivePipelines = new Ref.IntRef();
                                    tenantInactiveDestination = new Ref.IntRef();
                                    tenantTotalActiveSources = new Ref.IntRef();
                                    tenantEventReceived = new Ref.LongRef();
                                    v9 = PipelineUsageService.access$getPipelineDbDao$p(var9_12);
                                    v10 = t.getId();
                                    Intrinsics.checkNotNullExpressionValue((Object)v10, (String)"getId(...)");
                                    this.L$0 = data;
                                    this.L$1 = timeStampData;
                                    this.L$2 = totalInactiveSource;
                                    this.L$3 = totalInactiveDest;
                                    this.L$4 = totalPipeline;
                                    this.L$5 = totalInstanceEvents;
                                    this.L$6 = var9_12;
                                    this.L$7 = var11_14;
                                    this.L$8 = t;
                                    this.L$9 = tenantSourceIds;
                                    this.L$10 = tenantActivePipelines;
                                    this.L$11 = tenantInactiveDestination;
                                    this.L$12 = tenantTotalActiveSources;
                                    this.L$13 = tenantEventReceived;
                                    this.L$14 = null;
                                    this.L$15 = null;
                                    this.L$16 = null;
                                    this.L$17 = null;
                                    this.L$18 = null;
                                    this.L$19 = null;
                                    this.label = 4;
                                    if ((v3 = v9.getAllForTenant(v10, (Continuation)this)) != var42_2) ** continue;
                                    return var42_2;
                                }
                                break block45;
                                catch (Throwable e) {
                                    PipelineUsageService.access$getLogger$cp().debug((Function0)new Function0<Object>(t, e){
                                        final /* synthetic */ Tenant $t;
                                        final /* synthetic */ Throwable $e;
                                        {
                                            this.$t = $t;
                                            this.$e = $e;
                                            super(0);
                                        }

                                        public final Object invoke() {
                                            return "Error while updating pipeline usage for tenant " + this.$t.getId() + ": " + this.$e.getMessage();
                                        }
                                    });
                                }
                                continue;
                            }
                            partnerConfig = new PartnerUsage();
                            partnerConfig.setPartnerId("capig-partner-id");
                            if (data != null && timeStampData != null) {
                                partnerConfig.setDataSetsNotPublishingToMeta(Boxing.boxInt((int)totalInactiveDest.element));
                                partnerConfig.setDataSetsNotPublishingToCloudBridge(Boxing.boxInt((int)totalInactiveSource.element));
                            }
                            partnerConfig.setTotalPipelineCount(Boxing.boxInt((int)totalPipeline.element));
                            partnerConfig.setTotalReceivedCount(Boxing.boxLong((long)totalInstanceEvents.element));
                            this.L$0 = null;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.L$6 = null;
                            this.L$7 = null;
                            this.L$8 = null;
                            this.L$9 = null;
                            this.L$10 = null;
                            this.L$11 = null;
                            this.L$12 = null;
                            this.L$13 = null;
                            this.L$14 = null;
                            this.L$15 = null;
                            this.L$16 = null;
                            this.L$17 = null;
                            this.L$18 = null;
                            this.L$19 = null;
                            this.label = 8;
                            if ((v8 = PipelineUsageService.access$getPartnerUsageDbDao$p(this.this$0).saveOrUpdate(partnerConfig, (Continuation)this)) != var42_2) ** continue;
                            return var42_2;
                        }
                    }
                    while (var23_27.hasNext()) {
                        element$iv = var23_27.next();
                        p = (PipelineConfig)element$iv;
                        $i$a$-forEach-PipelineUsageService$runDataUsage$1$2$1 = false;
                        activeSources = new Ref.IntRef();
                        totalReceived = new Ref.LongRef();
                        $this$map$iv = p.getSourceConfig();
                        $i$f$map = false;
                        var31_37 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        var34_44 = $this$mapTo$iv$iv.iterator();
                        while (var34_44.hasNext()) {
                            item$iv$iv = var34_44.next();
                            var36_49 = (SourceConfig)item$iv$iv;
                            var37_51 = destination$iv$iv;
                            $i$a$-map-PipelineUsageService$runDataUsage$1$2$1$1 = 0;
                            var37_51.add(s.getId());
                        }
                        $this$forEach$iv = (List)destination$iv$iv;
                        $i$f$forEach = false;
                        $this$mapTo$iv$iv = $this$forEach$iv.iterator();
lbl301:
                        // 2 sources

                        if ($this$mapTo$iv$iv.hasNext()) {
                            element$iv /* !! */  = $this$mapTo$iv$iv.next();
                            id = (String)element$iv /* !! */ ;
                            $i$a$-forEach-PipelineUsageService$runDataUsage$1$2$1$2 = false;
                            tenantSourceIds.add(id);
                            this.L$0 = data;
                            this.L$1 = timeStampData;
                            this.L$2 = totalInactiveSource;
                            this.L$3 = totalInactiveDest;
                            this.L$4 = totalPipeline;
                            this.L$5 = totalInstanceEvents;
                            this.L$6 = var9_12;
                            this.L$7 = var11_14;
                            this.L$8 = t;
                            this.L$9 = tenantSourceIds;
                            this.L$10 = tenantActivePipelines;
                            this.L$11 = tenantInactiveDestination;
                            this.L$12 = tenantTotalActiveSources;
                            this.L$13 = tenantEventReceived;
                            this.L$14 = pipeLinePerTenant;
                            this.L$15 = var23_27;
                            this.L$16 = p;
                            this.L$17 = activeSources;
                            this.L$18 = totalReceived;
                            this.L$19 = $this$mapTo$iv$iv;
                            this.label = 5;
                            if ((v4 = PipelineUsageService.access$getMetricsAggregator$p(var9_12).fetchDataSourceUsage(data, timeStampData, CollectionsKt.listOf((Object)id), (Continuation)this)) != var42_2) ** continue;
                            return var42_2;
                        }
                        $this$map$iv = p.getDestinationConfig();
                        $i$f$map = false;
                        element$iv /* !! */  = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        for (E item$iv$iv : $this$mapTo$iv$iv) {
                            $i$a$-map-PipelineUsageService$runDataUsage$1$2$1$1 = (DestinationConfig)item$iv$iv;
                            var37_51 = destination$iv$iv;
                            $i$a$-map-PipelineUsageService$runDataUsage$1$2$1$activeDests$1 = false;
                            var37_51.add(d.getId());
                        }
                        $this$count$iv = (List)destination$iv$iv;
                        $i$f$count = false;
                        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                            v11 = 0;
                        } else {
                            count$iv = 0;
                            var33_41 = $this$count$iv.iterator();
lbl349:
                            // 2 sources

                            if (var33_41.hasNext()) {
                                element$iv = var33_41.next();
                                it = (String)element$iv;
                                $i$a$-count-PipelineUsageService$runDataUsage$1$2$1$activeDests$2 = false;
                                this.L$0 = data;
                                this.L$1 = timeStampData;
                                this.L$2 = totalInactiveSource;
                                this.L$3 = totalInactiveDest;
                                this.L$4 = totalPipeline;
                                this.L$5 = totalInstanceEvents;
                                this.L$6 = var9_12;
                                this.L$7 = var11_14;
                                this.L$8 = t;
                                this.L$9 = tenantSourceIds;
                                this.L$10 = tenantActivePipelines;
                                this.L$11 = tenantInactiveDestination;
                                this.L$12 = tenantTotalActiveSources;
                                this.L$13 = tenantEventReceived;
                                this.L$14 = pipeLinePerTenant;
                                this.L$15 = var23_27;
                                this.L$16 = p;
                                this.L$17 = activeSources;
                                this.L$18 = totalReceived;
                                this.L$19 = var33_41;
                                this.I$0 = count$iv;
                                this.label = 6;
                                if ((v5 = PipelineUsageService.access$getMetricsAggregator$p(var9_12).fetchDataDestUsage(data, timeStampData, CollectionsKt.listOf((Object)it), (Continuation)this)) != var42_2) ** continue;
                                return var42_2;
                            }
                            v11 = count$iv;
                        }
                        activeDests = v11;
                        totalInstanceEvents.element += totalReceived.element;
                        tenantInactiveDestination.element += ((Collection)p.getDestinationConfig()).size() - activeDests;
                        totalInactiveSource.element += ((Collection)p.getSourceConfig()).size() - activeSources.element;
                        if (activeSources.element == p.getSourceConfig().size() && activeDests == p.getDestinationConfig().size()) {
                            ++tenantActivePipelines.element;
                            tenantActivePipelines.element;
                        }
                        tenantEventReceived.element += totalReceived.element;
                        tenantTotalActiveSources.element += activeSources.element;
                    }
                    totalInactiveDest.element += tenantInactiveDestination.element;
                    v12 = PipelineUsageService.access$getConfigDao$p(var9_12);
                    v13 = t.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v13, (String)"getId(...)");
                    this.L$0 = data;
                    this.L$1 = timeStampData;
                    this.L$2 = totalInactiveSource;
                    this.L$3 = totalInactiveDest;
                    this.L$4 = totalPipeline;
                    this.L$5 = totalInstanceEvents;
                    this.L$6 = var9_12;
                    this.L$7 = var11_14;
                    this.L$8 = t;
                    this.L$9 = null;
                    this.L$10 = null;
                    this.L$11 = null;
                    this.L$12 = null;
                    this.L$13 = null;
                    this.L$14 = null;
                    this.L$15 = null;
                    this.L$16 = null;
                    this.L$17 = null;
                    this.L$18 = null;
                    this.L$19 = null;
                    this.label = 7;
                    v7 = v12.forTenant(v13).mutateConfig(Reflection.getOrCreateKotlinClass(TenantUsageConfig.class), (Function1)new Function1<TenantUsageConfig, TenantUsageConfig>(tenantEventReceived, (List<String>)tenantSourceIds, tenantTotalActiveSources, (List<PipelineConfig>)pipeLinePerTenant, tenantActivePipelines, tenantInactiveDestination){
                        final /* synthetic */ Ref.LongRef $tenantEventReceived;
                        final /* synthetic */ List<String> $tenantSourceIds;
                        final /* synthetic */ Ref.IntRef $tenantTotalActiveSources;
                        final /* synthetic */ List<PipelineConfig> $pipeLinePerTenant;
                        final /* synthetic */ Ref.IntRef $tenantActivePipelines;
                        final /* synthetic */ Ref.IntRef $tenantInactiveDestination;
                        {
                            this.$tenantEventReceived = $tenantEventReceived;
                            this.$tenantSourceIds = $tenantSourceIds;
                            this.$tenantTotalActiveSources = $tenantTotalActiveSources;
                            this.$pipeLinePerTenant = $pipeLinePerTenant;
                            this.$tenantActivePipelines = $tenantActivePipelines;
                            this.$tenantInactiveDestination = $tenantInactiveDestination;
                            super(1);
                        }

                        public final TenantUsageConfig invoke(TenantUsageConfig it) {
                            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                            return new TenantUsageConfig(this.$tenantEventReceived.element, this.$tenantSourceIds.size(), this.$tenantTotalActiveSources.element, this.$pipeLinePerTenant.size(), this.$tenantActivePipelines.element, this.$tenantSourceIds, this.$tenantInactiveDestination.element);
                        }
                    }, (Continuation)this);
                    if (v7 == var42_2) ** break;
                    ** while (true)
                    return var42_2;
                }

                public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                    return (Continuation)new /* invalid duplicate definition of identical inner class */;
                }

                public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                    return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                }
            }), (int)3, null);
        }
        catch (Throwable e) {
            logger.error(e, (Function0)runDataUsage.2.INSTANCE);
            return null;
        }
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ MetricsAggregator access$getMetricsAggregator$p(PipelineUsageService $this) {
        return $this.metricsAggregator;
    }

    public static final /* synthetic */ TenantDbDao access$getTenantDbDao$p(PipelineUsageService $this) {
        return $this.tenantDbDao;
    }

    public static final /* synthetic */ PartnerUsageDbDao access$getPartnerUsageDbDao$p(PipelineUsageService $this) {
        return $this.partnerUsageDbDao;
    }

    public static final /* synthetic */ PipelineDbDao access$getPipelineDbDao$p(PipelineUsageService $this) {
        return $this.pipelineDbDao;
    }

    public static final /* synthetic */ TenantAwareConfigDao access$getConfigDao$p(PipelineUsageService $this) {
        return $this.configDao;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/datausage/PipelineUsageService$Companion;", "", "()V", "QUERY_TIME_INTERVAL_MIN", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

