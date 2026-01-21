/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  io.micrometer.core.instrument.Timer$Sample
 *  javax.inject.Inject
 *  kotlin.KotlinNothingValueException
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.metrics;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.web.metrics.CloudbridgeMetricsCollector;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import io.micrometer.core.instrument.Timer;
import java.time.Instant;
import java.util.Map;
import javax.inject.Inject;
import kotlin.KotlinNothingValueException;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B'\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u00a2\u0006\u0002\u0010\nJ\"\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0086@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsCollector;", "", "metricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "flags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "tracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "fetchMetrics", "", "", "currentInterval", "Ljava/time/Instant;", "(Ljava/time/Instant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudbridgeMetricsCollector.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudbridgeMetricsCollector.kt\ncom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsCollector\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,32:1\n59#2,2:33\n61#2:38\n62#2,5:41\n55#3,3:35\n59#3:40\n1#4:39\n*S KotlinDebug\n*F\n+ 1 CloudbridgeMetricsCollector.kt\ncom/facebook/business/cloudbridge/hub/web/metrics/CloudbridgeMetricsCollector\n*L\n22#1:33,2\n22#1:38\n22#1:41,5\n22#1:35,3\n22#1:40\n22#1:39\n*E\n"})
public final class CloudbridgeMetricsCollector {
    @NotNull
    private final MetricsAggregator metricsAggregator;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeFlags flags;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final CloudbridgeMetricsTracker tracker;

    @Inject
    public CloudbridgeMetricsCollector(@NotNull MetricsAggregator metricsAggregator, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeFlags flags, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)metricsAggregator, (String)"metricsAggregator");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)flags, (String)"flags");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.metricsAggregator = metricsAggregator;
        this.clusterMetadata = clusterMetadata;
        this.flags = flags;
        this.metrics = metrics;
        this.tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"cloudbridge_metrics_collector", (boolean)false, (int)2, null);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * WARNING - Removed back jump from a try to a catch block - possible behaviour change.
     * Unable to fully structure code
     * Enabled aggressive block sorting
     * Enabled unnecessary exception pruning
     * Enabled aggressive exception aggregation
     */
    @Nullable
    public final Object fetchMetrics(@NotNull Instant var1_1, @NotNull Continuation<? super Map<String, String>> $completion) {
        if (!($completion instanceof fetchMetrics.1)) ** GOTO lbl-1000
        var19_3 = $completion;
        if ((var19_3.label & -2147483648) != 0) {
            var19_3.label -= -2147483648;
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
                final /* synthetic */ CloudbridgeMetricsCollector this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.fetchMetrics(null, (Continuation<? super Map<String, String>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this_$iv = this.tracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) ** GOTO lbl98
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var9_14 /* !! */  = this_$iv;
                try {
                    $this$track_u24lambda_u242_u24lambda_u240$iv /* !! */  = var9_14 /* !! */ ;
                    $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                    UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv /* !! */ );
                    $i$a$-track-CloudbridgeMetricsCollector$fetchMetrics$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = currentInterval;
                    $continuation.L$2 = this_$iv;
                    $continuation.L$3 = this_$iv$iv;
                    $continuation.L$4 = sample$iv$iv;
                    $continuation.label = 1;
                    v0 = this.flags.get("telemetry", (Continuation)$continuation);
                }
                catch (Throwable var11_17) {
                    var9_14 /* !! */  = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_17));
                    if (Result.exceptionOrNull-impl((Object)var9_14 /* !! */ ) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var9_14 /* !! */ );
                    var16_28 /* !! */  = var9_14 /* !! */ ;
                    throw new KotlinNothingValueException();
                }
                v1 = v0;
                if (v0 == var20_5) {
                    return var20_5;
                }
                ** GOTO lbl68
            }
            case 1: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-CloudbridgeMetricsCollector$fetchMetrics$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$4;
                this_$iv$iv = (MetersTimer)$continuation.L$3;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$2;
                currentInterval = (Instant)$continuation.L$1;
                this = (CloudbridgeMetricsCollector)$continuation.L$0;
                {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl68:
                    // 2 sources

                    v2 = ((CloudbridgeFlagSet)v1).getBool("disable_metrics_query");
                    v3 = disableMetricsQuery = v2 != null ? v2 : false;
                    timeWindow = WhenMappings.$EnumSwitchMapping$0[this.clusterMetadata.getClusterType().ordinal()] == 1 ? (disableMetricsQuery ? 1440 : 60) : 15;
                    $continuation.L$0 = this_$iv;
                    $continuation.L$1 = this_$iv$iv;
                    $continuation.L$2 = sample$iv$iv;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.label = 2;
                    v4 = this.metricsAggregator.fetchCloudbridgeMetrics(timeWindow, currentInterval.getEpochSecond(), (Continuation)$continuation);
                }
                v5 = v4;
                if (v4 != var20_5) return v5;
                return var20_5;
            }
            case 2: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-CloudbridgeMetricsCollector$fetchMetrics$2 = false;
                sample$iv$iv = (Timer.Sample)$continuation.L$2;
                this_$iv$iv = (MetersTimer)$continuation.L$1;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$0;
                ** try [egrp 3[TRYBLOCK] [2, 5 : 481->491)] { 
lbl91:
                // 1 sources

                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
                return v5;
lbl95:
                // 1 sources

                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
lbl98:
            // 1 sources

            CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
            $i$a$-track-CloudbridgeMetricsCollector$fetchMetrics$2 = false;
            $continuation.L$0 = this;
            $continuation.L$1 = currentInterval;
            $continuation.label = 3;
            v6 = this.flags.get("telemetry", (Continuation)$continuation);
            if (v6 == var20_5) {
                return var20_5;
            }
            ** GOTO lbl115
            case 3: {
                $i$f$track = false;
                $i$a$-track-CloudbridgeMetricsCollector$fetchMetrics$2 = false;
                currentInterval = (Instant)$continuation.L$1;
                this = (CloudbridgeMetricsCollector)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl115:
                // 2 sources

                v7 = ((CloudbridgeFlagSet)v6).getBool("disable_metrics_query");
                v8 = disableMetricsQuery = v7 != null ? v7 : false;
                timeWindow = WhenMappings.$EnumSwitchMapping$0[this.clusterMetadata.getClusterType().ordinal()] == 1 ? (disableMetricsQuery ? 1440 : 60) : 15;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 4;
                v9 = this.metricsAggregator.fetchCloudbridgeMetrics(timeWindow, currentInterval.getEpochSecond(), (Continuation)$continuation);
                v10 = v9;
                if (v9 != var20_5) return v10;
                return var20_5;
            }
            case 4: {
                $i$f$track = false;
                $i$a$-track-CloudbridgeMetricsCollector$fetchMetrics$2 = false;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
                return v10;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

