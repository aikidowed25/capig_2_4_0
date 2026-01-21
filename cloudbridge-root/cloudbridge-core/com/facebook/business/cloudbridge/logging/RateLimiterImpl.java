/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.Duration
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.logging;

import com.facebook.business.cloudbridge.logging.RateLimiter;
import java.time.Clock;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.Duration;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\u0010\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0003H\u0016J\b\u0010\u0014\u001a\u00020\u0010H\u0002R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/logging/RateLimiterImpl;", "Lcom/facebook/business/cloudbridge/logging/RateLimiter;", "maxPermits", "", "interval", "Lkotlin/time/Duration;", "clock", "Ljava/time/Clock;", "(IJLjava/time/Clock;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "availablePermits", "Ljava/util/concurrent/atomic/AtomicInteger;", "intervalMillis", "", "nextRefillMillis", "Ljava/util/concurrent/atomic/AtomicLong;", "consume", "", "requested", "isAvailable", "", "refillPermits", "signals.cloudbridge.cloudbridge-root.cloudbridge-core.jar-java17"})
public final class RateLimiterImpl
implements RateLimiter {
    private final int maxPermits;
    @NotNull
    private final Clock clock;
    @NotNull
    private AtomicInteger availablePermits;
    private long intervalMillis;
    @NotNull
    private AtomicLong nextRefillMillis;

    private RateLimiterImpl(int maxPermits, long interval, Clock clock) {
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        this.maxPermits = maxPermits;
        this.clock = clock;
        this.availablePermits = new AtomicInteger(this.maxPermits);
        this.intervalMillis = Duration.getInWholeMilliseconds-impl((long)interval);
        this.nextRefillMillis = new AtomicLong(this.clock.millis() + this.intervalMillis);
    }

    @Override
    public boolean isAvailable(int requested) {
        if (this.availablePermits.get() < requested) {
            this.refillPermits();
            return this.availablePermits.get() >= requested;
        }
        return true;
    }

    @Override
    public void consume(int requested) {
        this.availablePermits.addAndGet(-requested);
    }

    private final void refillPermits() {
        long now = this.clock.millis();
        if (now >= this.nextRefillMillis.get()) {
            this.availablePermits.set(this.maxPermits);
            this.nextRefillMillis.set(now + this.intervalMillis);
        }
    }

    public /* synthetic */ RateLimiterImpl(int maxPermits, long interval, Clock clock, DefaultConstructorMarker $constructor_marker) {
        this(maxPermits, interval, clock);
    }
}

