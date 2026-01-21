/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Meter$Id
 *  io.micrometer.core.instrument.cumulative.CumulativeFunctionTimer
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.otlp;

import com.facebook.business.cloudbridge.metrics.otlp.StartTimeAwareMeter;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.cumulative.CumulativeFunctionTimer;
import java.util.concurrent.TimeUnit;
import java.util.function.ToDoubleFunction;
import java.util.function.ToLongFunction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000<\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003BN\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\b\u00028\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00028\u00000\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\f\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u0010J\b\u0010\u0013\u001a\u00020\u0012H\u0016R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b9\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpFunctionTimer;", "T", "Lio/micrometer/core/instrument/cumulative/CumulativeFunctionTimer;", "Lcom/facebook/business/cloudbridge/metrics/otlp/StartTimeAwareMeter;", "id", "Lio/micrometer/core/instrument/Meter$Id;", "obj", "countFunction", "Ljava/util/function/ToLongFunction;", "totalTimeFunction", "Ljava/util/function/ToDoubleFunction;", "totalTimeFunctionUnit", "Ljava/util/concurrent/TimeUnit;", "baseTimeUnit", "clock", "Lio/micrometer/core/instrument/Clock;", "(Lio/micrometer/core/instrument/Meter$Id;Ljava/lang/Object;Ljava/util/function/ToLongFunction;Ljava/util/function/ToDoubleFunction;Ljava/util/concurrent/TimeUnit;Ljava/util/concurrent/TimeUnit;Lio/micrometer/core/instrument/Clock;)V", "startTimeNanos", "", "getStartTimeNanos", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class OtlpFunctionTimer<T>
extends CumulativeFunctionTimer<T>
implements StartTimeAwareMeter {
    private final long startTimeNanos;

    public OtlpFunctionTimer(@NotNull Meter.Id id, @NotNull T obj, @NotNull ToLongFunction<T> countFunction, @NotNull ToDoubleFunction<T> totalTimeFunction, @NotNull TimeUnit totalTimeFunctionUnit, @NotNull TimeUnit baseTimeUnit, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(obj, (String)"obj");
        Intrinsics.checkNotNullParameter(countFunction, (String)"countFunction");
        Intrinsics.checkNotNullParameter(totalTimeFunction, (String)"totalTimeFunction");
        Intrinsics.checkNotNullParameter((Object)((Object)totalTimeFunctionUnit), (String)"totalTimeFunctionUnit");
        Intrinsics.checkNotNullParameter((Object)((Object)baseTimeUnit), (String)"baseTimeUnit");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        super(id, obj, countFunction, totalTimeFunction, totalTimeFunctionUnit, baseTimeUnit);
        this.startTimeNanos = TimeUnit.MILLISECONDS.toNanos(clock.wallTime());
    }

    @Override
    public long getStartTimeNanos() {
        return this.startTimeNanos;
    }
}

