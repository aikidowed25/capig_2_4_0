/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Meter$Id
 *  io.micrometer.core.instrument.cumulative.CumulativeFunctionCounter
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.otlp;

import com.facebook.business.cloudbridge.metrics.otlp.StartTimeAwareMeter;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.cumulative.CumulativeFunctionCounter;
import java.util.concurrent.TimeUnit;
import java.util.function.ToDoubleFunction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\t\n\u0002\b\u0002\b\u0000\u0018\u0000*\u0004\b\u0000\u0010\u00012\b\u0012\u0004\u0012\u0002H\u00010\u00022\u00020\u0003B0\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\u0010\u0006\u001a\u0004\b\u00028\u0000\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00028\u00000\b\u0012\u0006\u0010\t\u001a\u00020\n\u00f8\u0001\u0000\u00a2\u0006\u0002\u0010\u000bJ\b\u0010\u000e\u001a\u00020\rH\u0016R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u0004\n\u0002\b9\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/OtlpFunctionCounter;", "T", "Lio/micrometer/core/instrument/cumulative/CumulativeFunctionCounter;", "Lcom/facebook/business/cloudbridge/metrics/otlp/StartTimeAwareMeter;", "id", "Lio/micrometer/core/instrument/Meter$Id;", "obj", "f", "Ljava/util/function/ToDoubleFunction;", "clock", "Lio/micrometer/core/instrument/Clock;", "(Lio/micrometer/core/instrument/Meter$Id;Ljava/lang/Object;Ljava/util/function/ToDoubleFunction;Lio/micrometer/core/instrument/Clock;)V", "startTimeNanos", "", "getStartTimeNanos", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public final class OtlpFunctionCounter<T>
extends CumulativeFunctionCounter<T>
implements StartTimeAwareMeter {
    private final long startTimeNanos;

    public OtlpFunctionCounter(@NotNull Meter.Id id, @NotNull T obj, @NotNull ToDoubleFunction<T> f, @NotNull Clock clock) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(obj, (String)"obj");
        Intrinsics.checkNotNullParameter(f, (String)"f");
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        super(id, obj, f);
        this.startTimeNanos = TimeUnit.MILLISECONDS.toNanos(clock.wallTime());
    }

    @Override
    public long getStartTimeNanos() {
        return this.startTimeNanos;
    }
}

