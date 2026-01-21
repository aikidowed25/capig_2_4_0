/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Timer$Sample
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.InlineMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Timer;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\b\u0005\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0005\u0018\u0000 \u00182\u00020\u0001:\u0001\u0018B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eJ:\u0010\u000f\u001a\u0002H\u0010\"\u0004\b\u0000\u0010\u00102!\u0010\u0011\u001a\u001d\u0012\u0013\u0012\u00110\u0013\u00a2\u0006\f\b\u0014\u0012\b\b\u0015\u0012\u0004\b\b(\u0016\u0012\u0004\u0012\u0002H\u00100\u0012H\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0017R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "", "meters", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsMeters;", "isEnabled", "Lkotlin/Function0;", "", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsMeters;Lkotlin/jvm/functions/Function0;)V", "()Lkotlin/jvm/functions/Function0;", "getMeters", "()Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsMeters;", "stop", "", "sample", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime;", "track", "T", "block", "Lkotlin/Function1;", "Lcom/facebook/business/cloudbridge/metrics/UsageTracker;", "Lkotlin/ParameterName;", "name", "markUsed", "(Lkotlin/jvm/functions/Function1;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudbridgeMetricsTracker.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 2 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,88:1\n55#2,3:89\n59#2:93\n1#3:92\n*S KotlinDebug\n*F\n+ 1 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n*L\n60#1:89,3\n60#1:93\n*E\n"})
public final class CloudbridgeMetricsTracker {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudbridgeMetricsMeters meters;
    @NotNull
    private final Function0<Boolean> isEnabled;
    @NotNull
    private static final CloudbridgeMetricsTracker NULL_USAGE = UsageTracker.constructor-impl(null);

    public CloudbridgeMetricsTracker(@NotNull CloudbridgeMetricsMeters meters, @NotNull Function0<Boolean> isEnabled) {
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter(isEnabled, (String)"isEnabled");
        this.meters = meters;
        this.isEnabled = isEnabled;
    }

    @NotNull
    public final CloudbridgeMetricsMeters getMeters() {
        return this.meters;
    }

    @NotNull
    public final Function0<Boolean> isEnabled() {
        return this.isEnabled;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final <T> T track(@NotNull Function1<? super UsageTracker, ? extends T> block) {
        Object object;
        Intrinsics.checkNotNullParameter(block, (String)"block");
        boolean $i$f$track = false;
        if (((Boolean)this.isEnabled().invoke()).booleanValue()) {
            MetersTimer this_$iv = this.getMeters().timer();
            boolean $i$f$record = false;
            Timer.Sample sample$iv = this_$iv.start();
            try {
                Object object2;
                boolean bl = false;
                Object object3 = this;
                try {
                    CloudbridgeMetricsTracker $this$track_u24lambda_u242_u24lambda_u240 = object3;
                    boolean bl2 = false;
                    object2 = Result.constructor-impl((Object)block.invoke((Object)UsageTracker.box-impl(UsageTracker.constructor-impl($this$track_u24lambda_u242_u24lambda_u240))));
                }
                catch (Throwable bl2) {
                    object2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)bl2));
                }
                object3 = object2;
                Throwable throwable = Result.exceptionOrNull-impl((Object)object3);
                if (throwable != null) {
                    Object it = object2 = throwable;
                    boolean bl3 = false;
                    this.getMeters().errorCounter().increment();
                }
                ResultKt.throwOnFailure((Object)object3);
                Object object4 = object3;
                object = object4;
            }
            finally {
                InlineMarker.finallyStart((int)1);
                this_$iv.stop(sample$iv);
                InlineMarker.finallyEnd((int)1);
            }
        }
        object = block.invoke((Object)UsageTracker.box-impl(Companion.getNULL_USAGE-0FyfaWo()));
        return (T)object;
    }

    public final void stop(@NotNull CloudbridgeMetricsTime sample) {
        Intrinsics.checkNotNullParameter((Object)sample, (String)"sample");
        if (((Boolean)this.isEnabled.invoke()).booleanValue()) {
            Clock clock = this.meters.clock();
            this.meters.timer().getTimer().record(CloudbridgeMetricsTime.Companion.timeSince(clock, sample));
        }
    }

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker$Companion;", "", "()V", "NULL_USAGE", "Lcom/facebook/business/cloudbridge/metrics/UsageTracker;", "getNULL_USAGE-0FyfaWo", "()Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final CloudbridgeMetricsTracker getNULL_USAGE-0FyfaWo() {
            return NULL_USAGE;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

