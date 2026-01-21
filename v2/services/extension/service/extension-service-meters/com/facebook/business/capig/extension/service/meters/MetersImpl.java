/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Counter
 *  io.micrometer.core.instrument.Meter
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.micrometer.core.instrument.Tags
 *  io.micrometer.core.instrument.Timer
 *  io.micrometer.core.instrument.simple.SimpleMeterRegistry
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.capig.extension.service.meters;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.capig.extension.service.meters.MetersTimer;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Meter;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.Tags;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.simple.SimpleMeterRegistry;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000H\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\b\u0010\u0005\u001a\u00020\u0006H\u0016J)\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\f\"\u00020\nH\u0016\u00a2\u0006\u0002\u0010\rJ)\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\f\"\u00020\nH\u0016\u00a2\u0006\u0002\u0010\u0010J\u0010\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0013\u001a\u00020\u0014H\u0016J)\u0010\u0015\u001a\u00020\u00162\u0006\u0010\t\u001a\u00020\n2\u0012\u0010\u000b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\n0\f\"\u00020\nH\u0016\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/capig/extension/service/meters/MetersImpl;", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "meterRegistry", "Lio/micrometer/core/instrument/MeterRegistry;", "(Lio/micrometer/core/instrument/MeterRegistry;)V", "clock", "Lio/micrometer/core/instrument/Clock;", "counter", "Lio/micrometer/core/instrument/Counter;", "name", "", "tags", "", "(Ljava/lang/String;[Ljava/lang/String;)Lio/micrometer/core/instrument/Counter;", "gaugeLong", "Ljava/util/concurrent/atomic/AtomicLong;", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicLong;", "remove", "", "meter", "Lio/micrometer/core/instrument/Meter;", "timer", "Lcom/facebook/business/capig/extension/service/meters/MetersTimer;", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/facebook/business/capig/extension/service/meters/MetersTimer;", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
@SourceDebugExtension(value={"SMAP\nMetersImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 MetersImpl.kt\ncom/facebook/business/capig/extension/service/meters/MetersImpl\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,27:1\n1#2:28\n*E\n"})
public final class MetersImpl
implements Meters {
    @NotNull
    private final MeterRegistry meterRegistry;

    public MetersImpl(@NotNull MeterRegistry meterRegistry) {
        Intrinsics.checkNotNullParameter((Object)meterRegistry, (String)"meterRegistry");
        this.meterRegistry = meterRegistry;
    }

    public /* synthetic */ MetersImpl(MeterRegistry meterRegistry, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            meterRegistry = (MeterRegistry)new SimpleMeterRegistry();
        }
        this(meterRegistry);
    }

    @NotNull
    public Counter counter(@NotNull String name, String ... tags) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tags, (String)"tags");
        Counter counter = this.meterRegistry.counter(name, Arrays.copyOf(tags, tags.length));
        Intrinsics.checkNotNullExpressionValue((Object)counter, (String)"counter(...)");
        return counter;
    }

    @NotNull
    public MetersTimer timer(@NotNull String name, String ... tags) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tags, (String)"tags");
        Timer timer = this.meterRegistry.timer(name, Arrays.copyOf(tags, tags.length));
        Intrinsics.checkNotNullExpressionValue((Object)timer, (String)"timer(...)");
        return new MetersTimer(this.meterRegistry, timer);
    }

    @NotNull
    public AtomicLong gaugeLong(@NotNull String name, String ... tags) {
        AtomicLong atomicLong;
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)tags, (String)"tags");
        AtomicLong it = atomicLong = new AtomicLong();
        boolean bl = false;
        this.meterRegistry.gauge(name, (Iterable)Tags.of((String[])Arrays.copyOf(tags, tags.length)), (Number)it);
        return atomicLong;
    }

    public void remove(@NotNull Meter meter) {
        Intrinsics.checkNotNullParameter((Object)meter, (String)"meter");
        this.meterRegistry.remove(meter);
    }

    @NotNull
    public Clock clock() {
        Clock clock = this.meterRegistry.config().clock();
        Intrinsics.checkNotNullExpressionValue((Object)clock, (String)"clock(...)");
        return clock;
    }

    public MetersImpl() {
        this(null, 1, null);
    }
}

