/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Clock
 *  io.micrometer.core.instrument.Counter
 *  io.micrometer.core.instrument.Meter
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.capig.extension.service.meters;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import io.micrometer.core.instrument.Clock;
import io.micrometer.core.instrument.Counter;
import io.micrometer.core.instrument.Meter;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0011\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J)\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\t\"\u00020\u0007H&\u00a2\u0006\u0002\u0010\nJ)\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\t\"\u00020\u0007H&\u00a2\u0006\u0002\u0010\rJ\u0010\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H&J)\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0006\u001a\u00020\u00072\u0012\u0010\b\u001a\n\u0012\u0006\b\u0001\u0012\u00020\u00070\t\"\u00020\u0007H&\u00a2\u0006\u0002\u0010\u0014\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/capig/extension/service/meters/Meters;", "", "clock", "Lio/micrometer/core/instrument/Clock;", "counter", "Lio/micrometer/core/instrument/Counter;", "name", "", "tags", "", "(Ljava/lang/String;[Ljava/lang/String;)Lio/micrometer/core/instrument/Counter;", "gaugeLong", "Ljava/util/concurrent/atomic/AtomicLong;", "(Ljava/lang/String;[Ljava/lang/String;)Ljava/util/concurrent/atomic/AtomicLong;", "remove", "", "meter", "Lio/micrometer/core/instrument/Meter;", "timer", "Lcom/facebook/business/capig/extension/service/meters/MetersTimer;", "(Ljava/lang/String;[Ljava/lang/String;)Lcom/facebook/business/capig/extension/service/meters/MetersTimer;", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
public interface Meters {
    @NotNull
    public Counter counter(@NotNull String var1, String ... var2);

    @NotNull
    public MetersTimer timer(@NotNull String var1, String ... var2);

    @NotNull
    public AtomicLong gaugeLong(@NotNull String var1, String ... var2);

    public void remove(@NotNull Meter var1);

    @NotNull
    public Clock clock();
}

