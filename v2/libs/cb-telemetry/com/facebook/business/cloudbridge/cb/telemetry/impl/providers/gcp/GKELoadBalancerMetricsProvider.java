/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.QPSService
 *  com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider
 *  com.facebook.business.cloudbridge.cb.telemetry.TelemetryLoadBalancerMetrics
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp;

import com.facebook.business.cloudbridge.autoscale.QPSService;
import com.facebook.business.cloudbridge.cb.telemetry.MetricsProvider;
import com.facebook.business.cloudbridge.cb.telemetry.TelemetryLoadBalancerMetrics;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.gcp.GKELoadBalancerMetricsProvider;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\u0018\u0000 \n2\u00020\u0001:\u0001\nB\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\b\u0010\b\u001a\u00020\tH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/gcp/GKELoadBalancerMetricsProvider;", "Lcom/facebook/business/cloudbridge/cb/telemetry/MetricsProvider;", "qpsService", "Lcom/facebook/business/cloudbridge/autoscale/QPSService;", "(Lcom/facebook/business/cloudbridge/autoscale/QPSService;)V", "getMetrics", "Lio/vertx/core/json/JsonObject;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getName", "", "Companion", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
@SourceDebugExtension(value={"SMAP\nGKELoadBalancerMetricsProvider.kt\nKotlin\n*S Kotlin\n*F\n+ 1 GKELoadBalancerMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/gcp/GKELoadBalancerMetricsProvider\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,39:1\n126#2:40\n153#2,3:41\n*S KotlinDebug\n*F\n+ 1 GKELoadBalancerMetricsProvider.kt\ncom/facebook/business/cloudbridge/cb/telemetry/impl/providers/gcp/GKELoadBalancerMetricsProvider\n*L\n34#1:40\n34#1:41,3\n*E\n"})
public final class GKELoadBalancerMetricsProvider
implements MetricsProvider {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final QPSService qpsService;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public GKELoadBalancerMetricsProvider(@NotNull QPSService qpsService) {
        Intrinsics.checkNotNullParameter((Object)qpsService, (String)"qpsService");
        this.qpsService = qpsService;
    }

    @NotNull
    public String getName() {
        return "gke_load_balancer_metrics_provider";
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public Object getMetrics(@NotNull Continuation<? super JsonObject> $completion) {
        if (!($completion instanceof getMetrics.1)) ** GOTO lbl-1000
        var15_2 = $completion;
        if ((var15_2.label & -2147483648) != 0) {
            var15_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ GKELoadBalancerMetricsProvider this$0;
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
        var16_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.qpsService.getQPSandStatusCodePerEndpoint((Continuation)$continuation);
                ** if (v0 != var16_4) goto lbl18
lbl17:
                // 1 sources

                return var16_4;
lbl18:
                // 1 sources

                ** GOTO lbl24
            }
            case 1: {
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    var3_5 = (Map)v0;
                }
                catch (Exception e) {
                    GKELoadBalancerMetricsProvider.logger.error((Throwable)e, (Function0)getMetrics.statusCodePerEndpoint.1.INSTANCE);
                    var3_5 = MapsKt.emptyMap();
                }
                $this$map$iv = statusCodePerEndpoint = var3_5;
                $i$f$map = false;
                var6_10 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                $i$f$mapTo = false;
                var9_13 = $this$mapTo$iv$iv.entrySet().iterator();
                while (var9_13.hasNext()) {
                    var11_15 = item$iv$iv = var9_13.next();
                    var13_17 = destination$iv$iv;
                    $i$a$-map-GKELoadBalancerMetricsProvider$getMetrics$endpointMetrics$1 = false;
                    var13_17.add(TuplesKt.to(it.getKey(), (Object)new TelemetryLoadBalancerMetrics((Map)it.getValue())));
                }
                endpointMetrics = MapsKt.toMap((Iterable)((List)destination$iv$iv));
                v1 = JsonObject.of((String)"gke_lb_metrics", (Object)endpointMetrics);
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"of(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/gcp/GKELoadBalancerMetricsProvider$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

