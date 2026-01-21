/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.TelemetryCostMetrics
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.TelemetryCostMetrics;
import com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.CostMetricProvider;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import io.vertx.core.json.JsonObject;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \f2\u00020\u0001:\u0001\fB\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\b\u0010\n\u001a\u00020\u000bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/CostMetricProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "costInsightDriver", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CostInsightDriver;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "(Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CostInsightDriver;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCostMetricProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CostMetricProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/CostMetricProvider\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,55:1\n1#2:56\n*E\n"})
public final class CostMetricProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CostInsightDriver costInsightDriver;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    public static final String COST_TELEMETRY_FLAGSET = "cost_telemetry";
    @NotNull
    public static final String GET_GRANULAR_COST_TELEMETRY_FLAG = "get_granular_cost_telemetry";
    public static final boolean GET_GRANULAR_COST_TELEMETRY_DEFAULT = false;

    @Inject
    public CostMetricProvider(@NotNull CostInsightDriver costInsightDriver, @NotNull CloudbridgeFlags flags) {
        Intrinsics.checkNotNullParameter((Object)costInsightDriver, (String)"costInsightDriver");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        this.costInsightDriver = costInsightDriver;
        this.flags = flags;
    }

    @NotNull
    public String getName() {
        return "cost_metric_provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        block17: {
            if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
            var9_2 = $completion;
            if ((var9_2.label & -2147483648) != 0) {
                var9_2.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    double D$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ CostMetricProvider this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getMetrics((Continuation<? super JsonObject>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var10_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    var4_5 = this;
                    $this$getMetrics_u24lambda_u240 = var4_5;
                    $i$a$-runCatching-CostMetricProvider$getMetrics$totalCostMetric$1 = false;
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = $this$getMetrics_u24lambda_u240.costInsightDriver.getTotalCost((Continuation)$continuation);
                    ** if (v0 != var10_4) goto lbl23
lbl22:
                    // 1 sources

                    return var10_4;
lbl23:
                    // 1 sources

                    ** GOTO lbl31
                }
                case 1: {
                    $i$a$-runCatching-CostMetricProvider$getMetrics$totalCostMetric$1 = false;
                    this = (CostMetricProvider)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl31:
                        // 2 sources

                        var5_6 = Result.constructor-impl((Object)Boxing.boxDouble((double)((Number)v0).doubleValue()));
                    }
                    catch (Throwable $i$a$-runCatching-CostMetricProvider$getMetrics$totalCostMetric$1) {
                        var5_6 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-CostMetricProvider$getMetrics$totalCostMetric$1));
                    }
                    var4_5 = var5_6;
                    var5_6 = Boxing.boxDouble((double)-1.0);
                    totalCostMetric = ((Number)(Result.isFailure-impl((Object)var4_5) != false ? var5_6 : var4_5)).doubleValue();
                    $continuation.L$0 = this;
                    $continuation.D$0 = totalCostMetric;
                    $continuation.label = 2;
                    v1 = this.flags.get("cost_telemetry", (Continuation)$continuation);
                    if (v1 == var10_4) {
                        return var10_4;
                    }
                    ** GOTO lbl51
                }
                case 2: {
                    totalCostMetric = $continuation.D$0;
                    this = (CostMetricProvider)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl51:
                    // 2 sources

                    v2 = ((CloudbridgeFlagSet)v1).getBool("get_granular_cost_telemetry");
                    if (!(v2 != null ? v2 : false)) break;
                    var5_6 = this;
                    $this$getMetrics_u24lambda_u241 = (CostMetricProvider)var5_6;
                    $i$a$-runCatching-CostMetricProvider$getMetrics$costByResourceMetrics$1 = false;
                    $continuation.L$0 = null;
                    $continuation.D$0 = totalCostMetric;
                    $continuation.label = 3;
                    v3 = $this$getMetrics_u24lambda_u241.costInsightDriver.getCostForEachResource((Continuation)$continuation);
                    ** if (v3 != var10_4) goto lbl65
lbl64:
                    // 1 sources

                    return var10_4;
lbl65:
                    // 1 sources

                    ** GOTO lbl73
                }
                case 3: {
                    $i$a$-runCatching-CostMetricProvider$getMetrics$costByResourceMetrics$1 = false;
                    totalCostMetric = $continuation.D$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl73:
                        // 2 sources

                        var6_9 = Result.constructor-impl((Object)((List)v3));
                    }
                    catch (Throwable var7_13) {
                        var6_9 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var7_13));
                    }
                    var5_6 = var6_9;
                    var6_9 = CollectionsKt.emptyList();
                    v4 = (List)(Result.isFailure-impl((Object)var5_6) != false ? var6_9 : var5_6);
                    break block17;
                }
            }
            v4 = null;
        }
        costByResourceMetrics = v4;
        return new JsonObject(MapsKt.mapOf((Pair)TuplesKt.to((Object)"instance_cost_metric", (Object)new TelemetryCostMetrics(totalCostMetric, costByResourceMetrics))));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/common/CostMetricProvider$Companion;", "", "()V", "COST_TELEMETRY_FLAGSET", "", "GET_GRANULAR_COST_TELEMETRY_DEFAULT", "", "GET_GRANULAR_COST_TELEMETRY_FLAG", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

