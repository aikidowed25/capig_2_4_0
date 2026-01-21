/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.micrometer.core.instrument.Timer
 *  io.micrometer.core.instrument.Timer$Sample
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.InlineMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.capig.extension.service.meters;

import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Timer;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.InlineMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J%\u0010\t\u001a\u0002H\n\"\u0004\b\u0000\u0010\n2\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u0002H\n0\fH\u0086\b\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\rJ\u0006\u0010\u000e\u001a\u00020\u000fJ\u000e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u000fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u0082\u0002\u0007\n\u0005\b\u009920\u0001\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/capig/extension/service/meters/MetersTimer;", "", "meterRegistry", "Lio/micrometer/core/instrument/MeterRegistry;", "timer", "Lio/micrometer/core/instrument/Timer;", "(Lio/micrometer/core/instrument/MeterRegistry;Lio/micrometer/core/instrument/Timer;)V", "getTimer", "()Lio/micrometer/core/instrument/Timer;", "record", "T", "block", "Lkotlin/Function0;", "(Lkotlin/jvm/functions/Function0;)Ljava/lang/Object;", "start", "Lio/micrometer/core/instrument/Timer$Sample;", "stop", "", "sample", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
public final class MetersTimer {
    @NotNull
    private final MeterRegistry meterRegistry;
    @NotNull
    private final Timer timer;

    public MetersTimer(@NotNull MeterRegistry meterRegistry, @NotNull Timer timer) {
        Intrinsics.checkNotNullParameter((Object)meterRegistry, (String)"meterRegistry");
        Intrinsics.checkNotNullParameter((Object)timer, (String)"timer");
        this.meterRegistry = meterRegistry;
        this.timer = timer;
    }

    @NotNull
    public final Timer getTimer() {
        return this.timer;
    }

    @NotNull
    public final Timer.Sample start() {
        Timer.Sample sample = Timer.start((MeterRegistry)this.meterRegistry);
        Intrinsics.checkNotNullExpressionValue((Object)sample, (String)"start(...)");
        return sample;
    }

    public final void stop(@NotNull Timer.Sample sample) {
        Intrinsics.checkNotNullParameter((Object)sample, (String)"sample");
        sample.stop(this.timer);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    public final <T> T record(@NotNull Function0<? extends T> block) {
        Intrinsics.checkNotNullParameter(block, (String)"block");
        boolean $i$f$record = false;
        Timer.Sample sample = this.start();
        try {
            Object object = block.invoke();
            return (T)object;
        }
        finally {
            InlineMarker.finallyStart((int)1);
            this.stop(sample);
            InlineMarker.finallyEnd((int)1);
        }
    }
}

