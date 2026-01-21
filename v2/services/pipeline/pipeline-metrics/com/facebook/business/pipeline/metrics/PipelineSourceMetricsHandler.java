/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  io.micrometer.core.instrument.Timer$Sample
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.core.Handler
 *  io.vertx.ext.web.RoutingContext
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.pipeline.metrics;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.pipeline.metrics.PipelineSourceMetricsHandler;
import io.micrometer.core.instrument.Timer;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.core.Handler;
import io.vertx.ext.web.RoutingContext;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u0000 \u00122\b\u0012\u0004\u0012\u00020\u00020\u0001:\u0001\u0012B\u0015\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0002H\u0016R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u000e\u0010\u000e\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/pipeline/metrics/PipelineSourceMetricsHandler;", "Lio/vertx/core/Handler;", "Lio/vertx/ext/web/RoutingContext;", "name", "", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;)V", "clientErrorTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "logger", "Lmu/KLogger;", "getMetrics", "()Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "tracker", "handle", "", "ctx", "Companion", "signals.cloudbridge.v2.services.pipeline.pipeline-metrics.jar-java17"})
@SourceDebugExtension(value={"SMAP\nPipelineSourceMetricsHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 PipelineSourceMetricsHandler.kt\ncom/facebook/business/pipeline/metrics/PipelineSourceMetricsHandler\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,50:1\n59#2,2:51\n61#2:56\n62#2,2:58\n66#2:61\n55#3,3:53\n59#3:60\n1#4:57\n*S KotlinDebug\n*F\n+ 1 PipelineSourceMetricsHandler.kt\ncom/facebook/business/pipeline/metrics/PipelineSourceMetricsHandler\n*L\n39#1:51,2\n39#1:56\n39#1:58,2\n39#1:61\n39#1:53,3\n39#1:60\n39#1:57\n*E\n"})
public final class PipelineSourceMetricsHandler
implements Handler<RoutingContext> {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final CloudbridgeMetricsTracker tracker;
    @NotNull
    private final CloudbridgeMetricsTracker clientErrorTracker;
    @NotNull
    private final KLogger logger;
    @NotNull
    private static final String EVENTS_EMITTED = "pipeline_events_emitted";

    public PipelineSourceMetricsHandler(@NotNull String name, @NotNull CloudbridgeMetrics metrics) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        this.metrics = metrics;
        this.tracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("pipeline_source_" + name), (boolean)false, (int)2, null);
        this.clientErrorTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)("pipeline_source_" + name + "_client"), (boolean)false, (int)2, null);
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    @NotNull
    public final CloudbridgeMetrics getMetrics() {
        return this.metrics;
    }

    public void handle(@NotNull RoutingContext ctx) {
        Intrinsics.checkNotNullParameter((Object)ctx, (String)"ctx");
        CloudbridgeMetricsTime cloudbridgeMetricsTime = this.metrics.start();
        ctx.put("eventProcessingStartTime", (Object)cloudbridgeMetricsTime);
        if (((Boolean)this.tracker.isEnabled().invoke()).booleanValue()) {
            ctx.addBodyEndHandler(arg_0 -> PipelineSourceMetricsHandler.handle$lambda$1(this, cloudbridgeMetricsTime, ctx, arg_0));
        }
        ctx.next();
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    private static final void handle$lambda$1(PipelineSourceMetricsHandler this$0, CloudbridgeMetricsTime $cloudbridgeMetricsTime, RoutingContext $ctx, Void it) {
        this$0.tracker.stop($cloudbridgeMetricsTime);
        int statusCode = $ctx.response().getStatusCode();
        if (HttpStatusClass.SERVER_ERROR.contains(statusCode)) {
            this$0.tracker.getMeters().errorCounter().increment();
            Throwable failure = $ctx.failure();
            this$0.logger.error(failure, (Function0)handle.1.1.INSTANCE);
        } else if (HttpStatusClass.CLIENT_ERROR.contains(statusCode)) {
            CloudbridgeMetricsTracker this_$iv = this$0.clientErrorTracker;
            boolean $i$f$track = false;
            if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
                MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
                boolean $i$f$record = false;
                Timer.Sample sample$iv$iv = this_$iv$iv.start();
                try {
                    Object object;
                    boolean bl = false;
                    Object object2 = this_$iv;
                    try {
                        CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object2;
                        boolean bl2 = false;
                        CloudbridgeMetricsTracker it2 = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                        boolean bl3 = false;
                        object = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable bl2) {
                        object = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                    }
                    object2 = object;
                    Throwable throwable = Result.exceptionOrNull-impl((Object)object2);
                    if (throwable != null) {
                        Throwable it$iv = throwable;
                        boolean bl4 = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)object2);
                    Object object3 = object2;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
            CloudbridgeMetricsTracker it3 = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
            boolean bl = false;
        }
        int emitted = Companion.getEventsEmitted($ctx);
        if (emitted > 0) {
            this$0.tracker.getMeters().usageCounter().increment((double)emitted);
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R(\u0010\u0007\u001a\u00020\u0006*\u00020\b2\u0006\u0010\u0005\u001a\u00020\u00068F@FX\u0086\u000e\u00a2\u0006\f\u001a\u0004\b\t\u0010\n\"\u0004\b\u000b\u0010\f\u00a8\u0006\r"}, d2={"Lcom/facebook/business/pipeline/metrics/PipelineSourceMetricsHandler$Companion;", "", "()V", "EVENTS_EMITTED", "", "v", "", "eventsEmitted", "Lio/vertx/ext/web/RoutingContext;", "getEventsEmitted", "(Lio/vertx/ext/web/RoutingContext;)I", "setEventsEmitted", "(Lio/vertx/ext/web/RoutingContext;I)V", "signals.cloudbridge.v2.services.pipeline.pipeline-metrics.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public final int getEventsEmitted(@NotNull RoutingContext $this$eventsEmitted) {
            Intrinsics.checkNotNullParameter((Object)$this$eventsEmitted, (String)"<this>");
            Integer n = (Integer)$this$eventsEmitted.get(PipelineSourceMetricsHandler.EVENTS_EMITTED);
            return n == null ? 0 : n;
        }

        public final void setEventsEmitted(@NotNull RoutingContext $this$eventsEmitted, int v) {
            Intrinsics.checkNotNullParameter((Object)$this$eventsEmitted, (String)"<this>");
            if (!(!$this$eventsEmitted.response().ended())) {
                String string = "Check failed.";
                throw new IllegalStateException(string.toString());
            }
            $this$eventsEmitted.put(PipelineSourceMetricsHandler.EVENTS_EMITTED, (Object)v);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

