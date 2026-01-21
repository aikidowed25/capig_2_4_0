/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Timer$Sample
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.InlineMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.ContextualCloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import io.micrometer.core.instrument.Timer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J3\u0010\u000b\u001a\u0002H\f\"\u0004\b\u0000\u0010\f2\u0006\u0010\r\u001a\u00020\u000e2\u0012\u0010\u000f\u001a\u000e\u0012\u0004\u0012\u00020\u0011\u0012\u0004\u0012\u0002H\f0\u0010H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsTracker;", "", "contextualMeters", "Lcom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsMeters;", "isEnabled", "Lkotlin/Function0;", "", "(Lcom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsMeters;Lkotlin/jvm/functions/Function0;)V", "getContextualMeters", "()Lcom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsMeters;", "()Lkotlin/jvm/functions/Function0;", "track", "T", "context", "", "block", "Lkotlin/Function1;", "Lcom/facebook/business/cloudbridge/metrics/UsageTracker;", "(Ljava/lang/String;Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nContextualCloudbridgeMetricsTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ContextualCloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsTracker\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,45:1\n59#2,2:46\n61#2:51\n62#2,2:53\n66#2:56\n55#3,3:48\n59#3:55\n1#4:52\n*S KotlinDebug\n*F\n+ 1 ContextualCloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsTracker\n*L\n42#1:46,2\n42#1:51\n42#1:53,2\n42#1:56\n42#1:48,3\n42#1:55\n42#1:52\n*E\n"})
public final class ContextualCloudbridgeMetricsTracker {
    @NotNull
    private final ContextualCloudbridgeMetricsMeters contextualMeters;
    @NotNull
    private final Function0<Boolean> isEnabled;

    public ContextualCloudbridgeMetricsTracker(@NotNull ContextualCloudbridgeMetricsMeters contextualMeters, @NotNull Function0<Boolean> isEnabled) {
        Intrinsics.checkNotNullParameter((Object)contextualMeters, (String)"contextualMeters");
        Intrinsics.checkNotNullParameter(isEnabled, (String)"isEnabled");
        this.contextualMeters = contextualMeters;
        this.isEnabled = isEnabled;
    }

    @NotNull
    public final ContextualCloudbridgeMetricsMeters getContextualMeters() {
        return this.contextualMeters;
    }

    @NotNull
    public final Function0<Boolean> isEnabled() {
        return this.isEnabled;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final <T> T track(@NotNull String context, @NotNull Function1<? super UsageTracker, ? extends T> block) {
        Object object;
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter(block, (String)"block");
        boolean $i$f$track = false;
        CloudbridgeMetricsTracker this_$iv = new CloudbridgeMetricsTracker(this.getContextualMeters().forContext(context), this.isEnabled());
        boolean $i$f$track2 = false;
        if (((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) {
            MetersTimer this_$iv$iv = this_$iv.getMeters().timer();
            boolean $i$f$record = false;
            Timer.Sample sample$iv$iv = this_$iv$iv.start();
            try {
                Object object2;
                boolean bl = false;
                Object object3 = this_$iv;
                try {
                    CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240$iv = object3;
                    boolean bl2 = false;
                    object2 = Result.constructor-impl((Object)block.invoke((Object)UsageTracker.box-impl(UsageTracker.constructor-impl($this$track_u24lambda_u242_u24lambda_u240$iv))));
                }
                catch (Throwable bl2) {
                    object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                }
                object3 = object2;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object3);
                if (throwable != null) {
                    Object it$iv = object2 = throwable;
                    boolean bl3 = false;
                    this_$iv.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)object3);
                Object object4 = object3;
                object = object4;
            }
            finally {
                InlineMarker.finallyStart((int)1);
                this_$iv$iv.stop(sample$iv$iv);
                InlineMarker.finallyEnd((int)1);
            }
        }
        object = block.invoke((Object)UsageTracker.box-impl(CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo()));
        return (T)object;
    }
}

