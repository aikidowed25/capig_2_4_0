/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator$DefaultImpls
 *  com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot
 *  com.facebook.business.cloudbridge.metricsAggregators.data.MetricsResponse
 *  com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineHealthMetricsConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  io.vertx.kotlin.coroutines.CoroutineVerticle
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.functions.Function3
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Job
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.pipeline.health;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.data.EventDataSnapshot;
import com.facebook.business.cloudbridge.metricsAggregators.data.MetricsResponse;
import com.facebook.business.cloudbridge.metricsAggregators.data.RangeVectorResponse;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineHealthMetricsConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import io.vertx.kotlin.coroutines.CoroutineVerticle;
import java.time.Clock;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000n\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u0000 +2\u00020\u0001:\u0001+BA\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\u0002\u0010\u0010J$\u0010\u0011\u001a\u00020\u00122\f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0002\u0010\u0017J\u000e\u0010\u0018\u001a\u00020\u0019H\u0082@\u00a2\u0006\u0002\u0010\u001aJ\u001c\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\u001c0\u00142\u0006\u0010\u001d\u001a\u00020\u0015H\u0086@\u00a2\u0006\u0002\u0010\u001eJ\u0016\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020\"H\u0082@\u00a2\u0006\u0002\u0010#J\u0018\u0010$\u001a\u0004\u0018\u00010%2\u0006\u0010&\u001a\u00020\u00152\u0006\u0010\u001d\u001a\u00020\u0015J\b\u0010'\u001a\u0004\u0018\u00010%J \u0010(\u001a\u00020 2\u0006\u0010!\u001a\u00020\"2\b\u0010)\u001a\u0004\u0018\u00010\u0019H\u0082@\u00a2\u0006\u0002\u0010*R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006,"}, d2={"Lcom/facebook/business/pipeline/health/PipelineHealthMetricsService;", "Lio/vertx/kotlin/coroutines/CoroutineVerticle;", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "clock", "Ljava/time/Clock;", "features", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "pipelineHealthMetricsDbDao", "Lcom/facebook/business/cloudbridge/dao/pipelinehealth/PipelineHealthMetricsDbDao;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Ljava/time/Clock;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/pipelinehealth/PipelineHealthMetricsDbDao;)V", "fetchEventCounts", "", "pixelIDs", "", "", "category", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchMetricsData", "Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPipelineMetricsLookback", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineHealthMetricsConfig;", "pipelineId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "prunePipelineMetrics", "", "pipeline", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "runPipelineHealthMetrics", "Lkotlinx/coroutines/Job;", "tenantId", "runPipelineHealthMetricsForAll", "upsertPipelineMetrics", "data", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Lcom/facebook/business/cloudbridge/metricsAggregators/data/RangeVectorResponse;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.services.pipeline.pipeline-health-metrics.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineHealthMetricsService.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineHealthMetricsService.kt\ncom/facebook/business/pipeline/health/PipelineHealthMetricsService\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,219:1\n1557#2:220\n1628#2,3:221\n1557#2:224\n1628#2,3:225\n1797#2,3:228\n*S KotlinDebug\n*F\n+ 1 PipelineHealthMetricsService.kt\ncom/facebook/business/pipeline/health/PipelineHealthMetricsService\n*L\n158#1:220\n158#1:221,3\n159#1:224\n159#1:225,3\n203#1:228,3\n*E\n"})
public final class PipelineHealthMetricsService
extends CoroutineVerticle {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final Clock clock;
    @NotNull
    private final AHPConfigFeatures features;
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final PipelineHealthMetricsDbDao pipelineHealthMetricsDbDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    public static final int METRICS_LOOKBACK_DAYS = 7;
    public static final int METRICS_RETENTION_DAYS = 8;
    public static final int METRICS_FETCH_MIN = 1440;
    @NotNull
    private static final Set<String> categories;

    @Inject
    public PipelineHealthMetricsService(@NotNull CloudBridgeScopes scopes, @NotNull Clock clock, @NotNull AHPConfigFeatures features, @NotNull MetricsAggregator metricsAggregator, @NotNull TenantDbDao tenantDbDao, @NotNull PipelineDbDao pipelineDbDao, @NotNull PipelineHealthMetricsDbDao pipelineHealthMetricsDbDao) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        Intrinsics.checkNotNullParameter((Object)features, (String)"features");
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineHealthMetricsDbDao, (String)"pipelineHealthMetricsDbDao");
        this.scopes = scopes;
        this.clock = clock;
        this.features = features;
        this.metricsAggregator = metricsAggregator;
        this.tenantDbDao = tenantDbDao;
        this.pipelineDbDao = pipelineDbDao;
        this.pipelineHealthMetricsDbDao = pipelineHealthMetricsDbDao;
    }

    public /* synthetic */ PipelineHealthMetricsService(CloudBridgeScopes cloudBridgeScopes, Clock clock, AHPConfigFeatures aHPConfigFeatures, MetricsAggregator metricsAggregator, TenantDbDao tenantDbDao, PipelineDbDao pipelineDbDao, PipelineHealthMetricsDbDao pipelineHealthMetricsDbDao, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            Clock clock2 = Clock.systemUTC();
            Intrinsics.checkNotNullExpressionValue((Object)clock2, (String)"systemUTC(...)");
            clock = clock2;
        }
        this(cloudBridgeScopes, clock, aHPConfigFeatures, metricsAggregator, tenantDbDao, pipelineDbDao, pipelineHealthMetricsDbDao);
    }

    @Nullable
    public final Job runPipelineHealthMetricsForAll() {
        try {
            String string = ((Object)((Object)this)).getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
            return BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                int label;
                final /* synthetic */ PipelineHealthMetricsService this$0;
                {
                    this.this$0 = $receiver;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 * Enabled aggressive block sorting
                 * Enabled unnecessary exception pruning
                 * Enabled aggressive exception aggregation
                 */
                public final Object invokeSuspend(Object var1_1) {
                    block27: {
                        block26: {
                            block28: {
                                var19_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                                switch (this.label) {
                                    case 0: {
                                        ResultKt.throwOnFailure((Object)var1_1);
                                        this.label = 1;
                                        v0 = PipelineHealthMetricsService.access$getFeatures$p(this.this$0).isPipelineHealthMetricsEnabled((Continuation)this);
                                        if (v0 == var19_2) {
                                            return var19_2;
                                        }
                                        ** GOTO lbl13
                                    }
                                    case 1: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v0 = $result;
lbl13:
                                        // 2 sources

                                        if (!((Boolean)v0).booleanValue()) {
                                            PipelineHealthMetricsService.access$getLogger$cp().info((Function0)runPipelineHealthMetricsForAll.1.INSTANCE);
                                            return Unit.INSTANCE;
                                        }
                                        PipelineHealthMetricsService.access$getLogger$cp().info((Function0)runPipelineHealthMetricsForAll.2.INSTANCE);
                                        this.label = 2;
                                        v1 = PipelineHealthMetricsService.access$fetchMetricsData(this.this$0, (Continuation)this);
                                        if (v1 == var19_2) {
                                            return var19_2;
                                        }
                                        ** GOTO lbl25
                                    }
                                    case 2: {
                                        ResultKt.throwOnFailure((Object)$result);
                                        v1 = $result;
lbl25:
                                        // 2 sources

                                        data = (RangeVectorResponse)v1;
                                        this.L$0 = data;
                                        this.label = 3;
                                        v2 = PipelineHealthMetricsService.access$getTenantDbDao$p(this.this$0).getAll((Continuation)this);
                                        if (v2 == var19_2) {
                                            return var19_2;
                                        }
                                        ** GOTO lbl36
                                    }
                                    case 3: {
                                        data = (RangeVectorResponse)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v2 = $result;
lbl36:
                                        // 2 sources

                                        var3_4 = (Iterable)v2;
                                        var4_5 = this.this$0;
                                        $i$f$forEach = false;
                                        var6_7 = $this$forEach$iv.iterator();
                                        break block28;
                                    }
                                    case 4: {
                                        $i$f$forEach = false;
                                        $i$a$-forEach-PipelineHealthMetricsService$runPipelineHealthMetricsForAll$1$3 = false;
                                        tenantId = (String)this.L$3;
                                        var6_7 = (Iterator)this.L$2;
                                        var4_5 = (PipelineHealthMetricsService)this.L$1;
                                        data = (RangeVectorResponse)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v3 = $result;
                                        while (true) {
                                            pipelines = (List)v3;
                                            $this$forEach$iv = pipelines;
                                            $i$f$forEach = false;
                                            var14_16 = $this$forEach$iv.iterator();
                                            break block26;
                                            break;
                                        }
                                    }
                                    case 5: {
                                        $i$f$forEach = false;
                                        $i$a$-forEach-PipelineHealthMetricsService$runPipelineHealthMetricsForAll$1$3 = false;
                                        $i$f$forEach = false;
                                        $i$a$-forEach-PipelineHealthMetricsService$runPipelineHealthMetricsForAll$1$3$1 = false;
                                        pipeline = (PipelineConfig)this.L$6;
                                        var14_16 = (Iterator)this.L$5;
                                        pipelines = (List)this.L$4;
                                        tenantId = (String)this.L$3;
                                        var6_7 = (Iterator)this.L$2;
                                        var4_5 = (PipelineHealthMetricsService)this.L$1;
                                        data = (RangeVectorResponse)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v4 = $result;
                                    }
                                    case 6: {
                                        $i$f$forEach = false;
                                        $i$a$-forEach-PipelineHealthMetricsService$runPipelineHealthMetricsForAll$1$3 = false;
                                        $i$f$forEach = false;
                                        $i$a$-forEach-PipelineHealthMetricsService$runPipelineHealthMetricsForAll$1$3$2 = false;
                                        var14_16 = (Iterator<T>)this.L$4;
                                        tenantId = (String)this.L$3;
                                        var6_7 = (Iterator)this.L$2;
                                        var4_5 = (PipelineHealthMetricsService)this.L$1;
                                        data = (RangeVectorResponse)this.L$0;
                                        ResultKt.throwOnFailure((Object)$result);
                                        v5 = $result;
                                        break block27;
                                    }
                                }
                                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                            }
lbl93:
                            // 2 sources

                            while (true) {
                                block29: {
                                    if (var6_7.hasNext()) {
                                        element$iv = var6_7.next();
                                        tenant = (Tenant)element$iv;
                                        $i$a$-forEach-PipelineHealthMetricsService$runPipelineHealthMetricsForAll$1$3 = false;
                                        tenantId = tenant.getId();
                                        v6 = PipelineHealthMetricsService.access$getPipelineDbDao$p(var4_5);
                                        Intrinsics.checkNotNull((Object)tenantId);
                                        this.L$0 = data;
                                        this.L$1 = var4_5;
                                        this.L$2 = var6_7;
                                        this.L$3 = tenantId;
                                        this.L$4 = null;
                                        this.L$5 = null;
                                        this.L$6 = null;
                                        this.label = 4;
                                        if ((v3 = v6.getAllForTenant(tenantId, (Continuation)this)) != var19_2) ** continue;
                                        return var19_2;
                                    }
                                    break block29;
                                    catch (Exception e) {
                                        PipelineHealthMetricsService.access$getLogger$cp().error((Throwable)e, (Function0)new Function0<Object>(tenantId){
                                            final /* synthetic */ String $tenantId;
                                            {
                                                this.$tenantId = $tenantId;
                                                super(0);
                                            }

                                            public final Object invoke() {
                                                return "[PipelineHealthMetrics][CAPIG][Cron Job][Error] Failed to process tenant " + this.$tenantId;
                                            }
                                        });
                                    }
                                    continue;
                                }
                                PipelineHealthMetricsService.access$getLogger$cp().info((Function0)runPipelineHealthMetricsForAll.4.INSTANCE);
                                return Unit.INSTANCE;
                            }
                        }
                        while (var14_16.hasNext()) {
                            element$iv = var14_16.next();
                            pipeline = (PipelineConfig)element$iv;
                            $i$a$-forEach-PipelineHealthMetricsService$runPipelineHealthMetricsForAll$1$3$1 = false;
                            try {
                                this.L$0 = data;
                                this.L$1 = var4_5;
                                this.L$2 = var6_7;
                                this.L$3 = tenantId;
                                this.L$4 = pipelines;
                                this.L$5 = var14_16;
                                this.L$6 = pipeline;
                                this.label = 5;
                                v4 = PipelineHealthMetricsService.access$upsertPipelineMetrics(var4_5, pipeline, data, (Continuation)this);
                                if (v4 != var19_2) continue;
                            }
                            catch (Exception e) {
                                PipelineHealthMetricsService.access$getLogger$cp().error((Throwable)e, (Function0)new Function0<Object>(pipeline){
                                    final /* synthetic */ PipelineConfig $pipeline;
                                    {
                                        this.$pipeline = $pipeline;
                                        super(0);
                                    }

                                    public final Object invoke() {
                                        return "[PipelineHealthMetrics][CAPIG][Cron Job][Error] Failed to process pipeline " + this.$pipeline.getId();
                                    }
                                });
                            }
                            return var19_2;
                        }
                        $this$forEach$iv = pipelines;
                        $i$f$forEach = false;
                        var14_16 = $this$forEach$iv.iterator();
                    }
                    do {
                        if (var14_16.hasNext()) ** break;
                        ** continue;
                        element$iv = var14_16.next();
                        pipeline = (PipelineConfig)element$iv;
                        $i$a$-forEach-PipelineHealthMetricsService$runPipelineHealthMetricsForAll$1$3$2 = false;
                        this.L$0 = data;
                        this.L$1 = var4_5;
                        this.L$2 = var6_7;
                        this.L$3 = tenantId;
                        this.L$4 = var14_16;
                        this.L$5 = null;
                        this.L$6 = null;
                        this.label = 6;
                    } while ((v5 = PipelineHealthMetricsService.access$prunePipelineMetrics(var4_5, pipeline, (Continuation)this)) != var19_2);
                    return var19_2;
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
            logger.error(e, (Function0)runPipelineHealthMetricsForAll.2.INSTANCE);
            return null;
        }
    }

    @Nullable
    public final Job runPipelineHealthMetrics(@NotNull String tenantId, @NotNull String pipelineId) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)pipelineId, (String)"pipelineId");
        try {
            String string = ((Object)((Object)this)).getClass().getSimpleName();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
            return BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, tenantId, pipelineId, null){
                Object L$0;
                int label;
                final /* synthetic */ PipelineHealthMetricsService this$0;
                final /* synthetic */ String $tenantId;
                final /* synthetic */ String $pipelineId;
                {
                    this.this$0 = $receiver;
                    this.$tenantId = $tenantId;
                    this.$pipelineId = $pipelineId;
                    super(2, $completion);
                }

                /*
                 * Unable to fully structure code
                 */
                public final Object invokeSuspend(Object var1_1) {
                    var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                    switch (this.label) {
                        case 0: {
                            ResultKt.throwOnFailure((Object)var1_1);
                            this.label = 1;
                            v0 = PipelineHealthMetricsService.access$getPipelineDbDao$p(this.this$0).getById(this.$tenantId, this.$pipelineId, (Continuation)this);
                            if (v0 == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl13
                        }
                        case 1: {
                            ResultKt.throwOnFailure((Object)$result);
                            v0 = $result;
lbl13:
                            // 2 sources

                            if ((pipeline = (PipelineConfig)v0) == null) {
                                throw new IllegalArgumentException("Pipeline " + this.$pipelineId + " not found for tenant " + this.$tenantId);
                            }
                            this.L$0 = pipeline;
                            this.label = 2;
                            v1 = PipelineHealthMetricsService.access$getFeatures$p(this.this$0).isPipelineHealthMetricsEnabled((Continuation)this);
                            if (v1 == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl25
                        }
                        case 2: {
                            pipeline = (PipelineConfig)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v1 = $result;
lbl25:
                            // 2 sources

                            if (!((Boolean)v1).booleanValue()) {
                                PipelineHealthMetricsService.access$getLogger$cp().info((Function0)runPipelineHealthMetrics.1.INSTANCE);
                                return Unit.INSTANCE;
                            }
                            PipelineHealthMetricsService.access$getLogger$cp().info((Function0)new Function0<Object>(this.$pipelineId){
                                final /* synthetic */ String $pipelineId;
                                {
                                    this.$pipelineId = $pipelineId;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "[PipelineHealthMetrics][CAPIG][Cron Job][Start] For pipeline " + this.$pipelineId + "!";
                                }
                            });
                            this.L$0 = pipeline;
                            this.label = 3;
                            v2 = PipelineHealthMetricsService.access$upsertPipelineMetrics(this.this$0, pipeline, null, (Continuation)this);
                            if (v2 == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl39
                        }
                        case 3: {
                            pipeline = (PipelineConfig)this.L$0;
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl39:
                            // 2 sources

                            this.L$0 = null;
                            this.label = 4;
                            v3 = PipelineHealthMetricsService.access$prunePipelineMetrics(this.this$0, pipeline, (Continuation)this);
                            if (v3 == var3_2) {
                                return var3_2;
                            }
                            ** GOTO lbl48
                        }
                        case 4: {
                            ResultKt.throwOnFailure((Object)$result);
                            v3 = $result;
lbl48:
                            // 2 sources

                            PipelineHealthMetricsService.access$getLogger$cp().info((Function0)new Function0<Object>(this.$pipelineId){
                                final /* synthetic */ String $pipelineId;
                                {
                                    this.$pipelineId = $pipelineId;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "[PipelineHealthMetrics][CAPIG][Cron Job][End] For pipeline " + this.$pipelineId + "!";
                                }
                            });
                            return Unit.INSTANCE;
                        }
                    }
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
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
            logger.error(e, (Function0)new Function0<Object>(pipelineId){
                final /* synthetic */ String $pipelineId;
                {
                    this.$pipelineId = $pipelineId;
                    super(0);
                }

                public final Object invoke() {
                    return "[PipelineHealthMetrics][CAPIG][Cron Job][Error] Failed to run job for pipeline " + this.$pipelineId;
                }
            });
            return null;
        }
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getPipelineMetricsLookback(@NotNull String var1_1, @NotNull Continuation<? super List<PipelineHealthMetricsConfig>> $completion) {
        if (!($completion instanceof getPipelineMetricsLookback.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthMetricsService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getPipelineMetricsLookback(null, (Continuation<? super List<PipelineHealthMetricsConfig>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = pipelineId;
                $continuation.label = 1;
                v0 = this.pipelineHealthMetricsDbDao.queryMetricsLookback(pipelineId, 7, (Continuation)$continuation);
                ** if (v0 != var7_5) goto lbl19
lbl18:
                // 1 sources

                return var7_5;
lbl19:
                // 1 sources

                ** GOTO lbl26
            }
            case 1: {
                pipelineId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl26:
                    // 2 sources

                    var3_6 = (List)v0;
                }
                catch (Exception e) {
                    PipelineHealthMetricsService.logger.error((Throwable)e, (Function0)new Function0<Object>(pipelineId){
                        final /* synthetic */ String $pipelineId;
                        {
                            this.$pipelineId = $pipelineId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[PipelineHealthMetrics][CAPIG][Cron Job][Error] Failed to get metrics for pipeline " + this.$pipelineId;
                        }
                    });
                    var3_6 = CollectionsKt.emptyList();
                }
                return var3_6;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object upsertPipelineMetrics(PipelineConfig var1_1, RangeVectorResponse var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof upsertPipelineMetrics.1)) ** GOTO lbl-1000
        var19_4 = $completion;
        if ((var19_4.label & -2147483648) != 0) {
            var19_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                long J$0;
                long J$1;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthMetricsService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthMetricsService.access$upsertPipelineMetrics(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$map$iv = pipeline.getSourceConfig();
                $i$f$map = false;
                var7_10 = $this$map$iv;
                destination$iv$iv /* !! */  = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    var12_21 = (SourceConfig)item$iv$iv;
                    var17_25 = destination$iv$iv /* !! */ ;
                    $i$a$-map-PipelineHealthMetricsService$upsertPipelineMetrics$sourceIds$1 = false;
                    var17_25.add(it.getId());
                }
                sourceIds = CollectionsKt.toSet((Iterable)((List)destination$iv$iv /* !! */ ));
                $this$map$iv = pipeline.getDestinationConfig();
                $i$f$map = false;
                destination$iv$iv /* !! */  = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (E item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-map-PipelineHealthMetricsService$upsertPipelineMetrics$sourceIds$1 = (DestinationConfig)item$iv$iv;
                    var17_25 = destination$iv$iv;
                    $i$a$-map-PipelineHealthMetricsService$upsertPipelineMetrics$destinationIds$1 = false;
                    var17_25.add(it.getId());
                }
                destinationIds = CollectionsKt.toSet((Iterable)((List)destination$iv$iv));
                computeOrFetch = (Function3)new Function3<Set<? extends String>, String, Continuation<? super Long>, Object>((RangeVectorResponse)data, this, null){
                    int label;
                    /* synthetic */ Object L$0;
                    /* synthetic */ Object L$1;
                    final /* synthetic */ RangeVectorResponse $data;
                    final /* synthetic */ PipelineHealthMetricsService this$0;
                    {
                        this.$data = $data;
                        this.this$0 = $receiver;
                        super(3, $completion);
                    }

                    /*
                     * Unable to fully structure code
                     */
                    public final Object invokeSuspend(Object var1_1) {
                        var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                ResultKt.throwOnFailure((Object)var1_1);
                                pixelIDs = (Set)this.L$0;
                                category = (String)this.L$1;
                                if (this.$data == null) ** GOTO lbl10
                                v0 = MetricsAggregator.DefaultImpls.fetchEventCount$default((MetricsAggregator)PipelineHealthMetricsService.access$getMetricsAggregator$p(this.this$0), (RangeVectorResponse)this.$data, (Set)SetsKt.setOf((Object)category), (Set)pixelIDs, null, (int)8, null).getCount();
                                ** GOTO lbl20
lbl10:
                                // 1 sources

                                this.L$0 = null;
                                this.label = 1;
                                v1 = PipelineHealthMetricsService.access$fetchEventCounts(this.this$0, CollectionsKt.toList((Iterable)pixelIDs), category, (Continuation)this);
                                if (v1 == var4_2) {
                                    return var4_2;
                                }
                                ** GOTO lbl19
                            }
                            case 1: {
                                ResultKt.throwOnFailure((Object)$result);
                                v1 = $result;
lbl19:
                                // 2 sources

                                v0 = ((Number)v1).longValue();
lbl20:
                                // 2 sources

                                return Boxing.boxLong((long)v0);
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Object invoke(Set<String> p1, String p2, Continuation<? super Long> p3) {
                        var var4_4 = new /* invalid duplicate definition of identical inner class */;
                        var4_4.L$0 = p1;
                        var4_4.L$1 = p2;
                        return var4_4.invokeSuspend(Unit.INSTANCE);
                    }
                };
                $continuation.L$0 = this;
                $continuation.L$1 = pipeline;
                $continuation.L$2 = destinationIds;
                $continuation.L$3 = computeOrFetch;
                $continuation.label = 1;
                v0 = computeOrFetch.invoke((Object)sourceIds, (Object)"received", (Object)$continuation);
                if (v0 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl55
            }
            case 1: {
                computeOrFetch = (Function3)$continuation.L$3;
                destinationIds = (Set)$continuation.L$2;
                pipeline = (PipelineConfig)$continuation.L$1;
                this = (PipelineHealthMetricsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl55:
                // 2 sources

                eventsReceived = ((Number)v0).longValue();
                $continuation.L$0 = this;
                $continuation.L$1 = pipeline;
                $continuation.L$2 = destinationIds;
                $continuation.L$3 = computeOrFetch;
                $continuation.J$0 = eventsReceived;
                $continuation.label = 2;
                v1 = computeOrFetch.invoke((Object)destinationIds, (Object)"sent", (Object)$continuation);
                if (v1 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl74
            }
            case 2: {
                eventsReceived = $continuation.J$0;
                computeOrFetch = (Function3)$continuation.L$3;
                destinationIds = (Set)$continuation.L$2;
                pipeline = (PipelineConfig)$continuation.L$1;
                this = (PipelineHealthMetricsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl74:
                // 2 sources

                eventsSent = ((Number)v1).longValue();
                $continuation.L$0 = this;
                $continuation.L$1 = pipeline;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.J$0 = eventsReceived;
                $continuation.J$1 = eventsSent;
                $continuation.label = 3;
                v2 = computeOrFetch.invoke((Object)destinationIds, (Object)"publish_failed", (Object)$continuation);
                if (v2 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl93
            }
            case 3: {
                eventsSent = $continuation.J$1;
                eventsReceived = $continuation.J$0;
                pipeline = (PipelineConfig)$continuation.L$1;
                this = (PipelineHealthMetricsService)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl93:
                // 2 sources

                eventsError = ((Number)v2).longValue();
                var14_28 = pipeline.getId();
                var15_29 = Instant.now(this.clock).getEpochSecond();
                metricsConfig = new PipelineHealthMetricsConfig(var14_28, var15_29, eventsSent, eventsReceived, eventsError);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v3 = this.pipelineHealthMetricsDbDao.upsertMetrics(pipeline.getId(), metricsConfig, (Continuation)$continuation);
                if (v3 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl107
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl107:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object prunePipelineMetrics(PipelineConfig var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof prunePipelineMetrics.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthMetricsService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthMetricsService.access$prunePipelineMetrics(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = pipeline;
                $continuation.label = 1;
                v0 = this.pipelineHealthMetricsDbDao.deleteOldMetrics(pipeline.getId(), 8, (Continuation)$continuation);
                ** if (v0 != var6_5) goto lbl19
lbl18:
                // 1 sources

                return var6_5;
lbl19:
                // 1 sources

                ** GOTO lbl29
            }
            case 1: {
                pipeline = (PipelineConfig)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
                }
                catch (Exception e) {
                    PipelineHealthMetricsService.logger.error((Throwable)e, (Function0)new Function0<Object>(pipeline){
                        final /* synthetic */ PipelineConfig $pipeline;
                        {
                            this.$pipeline = $pipeline;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[PipelineHealthMetrics][CAPIG][Cron Job][Error] Failed to prune old metrics for pipeline " + this.$pipeline.getId();
                        }
                    });
                }
lbl29:
                // 3 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchMetricsData(Continuation<? super RangeVectorResponse> $completion) {
        if (!($completion instanceof fetchMetricsData.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthMetricsService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthMetricsService.access$fetchMetricsData(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.metricsAggregator.fetchDataUsage(1440, Instant.now(this.clock).getEpochSecond(), PipelineHealthMetricsService.categories, (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                v1 = ((MetricsResponse)v0).getPromRangeVectorResponse();
                if (v1 == null) {
                    throw new Exception("Failed to fetch metrics");
                }
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchEventCounts(List<String> var1_1, String var2_2, Continuation<? super Long> $completion) {
        if (!($completion instanceof fetchEventCounts.1)) ** GOTO lbl-1000
        var23_4 = $completion;
        if ((var23_4.label & -2147483648) != 0) {
            var23_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                long J$0;
                long J$1;
                /* synthetic */ Object result;
                final /* synthetic */ PipelineHealthMetricsService this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineHealthMetricsService.access$fetchEventCounts(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var24_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = (Iterable)pixelIDs;
                initial$iv = Boxing.boxLong((long)0L);
                $i$f$fold = false;
                accumulator$iv = initial$iv;
                var8_11 = $this$fold$iv.iterator();
lbl17:
                // 2 sources

                while (var8_11.hasNext()) {
                    element$iv = var8_11.next();
                    var10_13 = (String)element$iv;
                    acc = ((Number)accumulator$iv).longValue();
                    $i$a$-fold-PipelineHealthMetricsService$fetchEventCounts$2 = false;
                    var14_16 = acc;
                    var16_17 = var14_16;
                    $continuation.L$0 = this;
                    $continuation.L$1 = category;
                    $continuation.L$2 = var8_11;
                    $continuation.L$3 = id;
                    $continuation.J$0 = var14_16;
                    $continuation.J$1 = var16_17;
                    $continuation.label = 1;
                    v0 = MetricsAggregator.DefaultImpls.fetchEventDataFromKey$default((MetricsAggregator)this.metricsAggregator, (String)id, (String)category, (int)1440, (long)0L, (Continuation)$continuation, (int)8, null);
                    ** if (v0 != var24_6) goto lbl36
lbl35:
                    // 1 sources

                    return var24_6;
lbl36:
                    // 1 sources

                    ** GOTO lbl51
                }
                break;
            }
            case 1: {
                $i$f$fold = false;
                $i$a$-fold-PipelineHealthMetricsService$fetchEventCounts$2 = false;
                var16_17 = $continuation.J$1;
                var14_16 = $continuation.J$0;
                id = (String)$continuation.L$3;
                var8_11 = (Iterator)$continuation.L$2;
                category = (String)$continuation.L$1;
                this = (PipelineHealthMetricsService)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl51:
                    // 2 sources

                    var18_18 = v0;
                    v1 = var16_17;
                    var19_19 = ((EventDataSnapshot)var18_18).getEventsCount().getCount();
                }
                catch (Exception var21_20) {
                    v1 = var14_16;
                    PipelineHealthMetricsService.logger.error((Throwable)e, (Function0)new Function0<Object>(id, category){
                        final /* synthetic */ String $id;
                        final /* synthetic */ String $category;
                        {
                            this.$id = $id;
                            this.$category = $category;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[PipelineHealthMetrics][CAPIG][Cron Job][Error] Failed to fetch event data for PixelID " + this.$id + " and category " + this.$category;
                        }
                    });
                    var19_19 = 0L;
                }
                accumulator$iv = Boxing.boxLong((long)(v1 + var19_19));
                ** GOTO lbl17
            }
        }
        return accumulator$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ AHPConfigFeatures access$getFeatures$p(PipelineHealthMetricsService $this) {
        return $this.features;
    }

    public static final /* synthetic */ KLogger access$getLogger$cp() {
        return logger;
    }

    public static final /* synthetic */ Object access$fetchMetricsData(PipelineHealthMetricsService $this, Continuation $completion) {
        return $this.fetchMetricsData((Continuation<? super RangeVectorResponse>)$completion);
    }

    public static final /* synthetic */ TenantDbDao access$getTenantDbDao$p(PipelineHealthMetricsService $this) {
        return $this.tenantDbDao;
    }

    public static final /* synthetic */ Object access$upsertPipelineMetrics(PipelineHealthMetricsService $this, PipelineConfig pipeline, RangeVectorResponse data, Continuation $completion) {
        return $this.upsertPipelineMetrics(pipeline, data, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$prunePipelineMetrics(PipelineHealthMetricsService $this, PipelineConfig pipeline, Continuation $completion) {
        return $this.prunePipelineMetrics(pipeline, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ PipelineDbDao access$getPipelineDbDao$p(PipelineHealthMetricsService $this) {
        return $this.pipelineDbDao;
    }

    public static final /* synthetic */ MetricsAggregator access$getMetricsAggregator$p(PipelineHealthMetricsService $this) {
        return $this.metricsAggregator;
    }

    public static final /* synthetic */ Object access$fetchEventCounts(PipelineHealthMetricsService $this, List pixelIDs, String category, Continuation $completion) {
        return $this.fetchEventCounts(pixelIDs, category, (Continuation<? super Long>)$completion);
    }

    static {
        Object[] objectArray = new String[]{"received", "sent", "publish_failed"};
        categories = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/pipeline/health/PipelineHealthMetricsService$Companion;", "", "()V", "METRICS_FETCH_MIN", "", "METRICS_LOOKBACK_DAYS", "METRICS_RETENTION_DAYS", "categories", "", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.services.pipeline.pipeline-health-metrics.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

