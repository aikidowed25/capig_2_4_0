/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  ch.qos.logback.classic.spi.ILoggingEvent
 *  ch.qos.logback.core.filter.Filter
 *  ch.qos.logback.core.spi.FilterReply
 *  kotlin.Lazy
 *  kotlin.LazyKt
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.logging;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.filter.Filter;
import ch.qos.logback.core.spi.FilterReply;
import com.facebook.business.cloudbridge.logging.FixedRateLimiter;
import com.facebook.business.cloudbridge.logging.RateLimiter;
import com.facebook.business.cloudbridge.logging.RateLimiterImpl;
import java.time.Clock;
import kotlin.Lazy;
import kotlin.LazyKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\b\u0012\u0004\u0012\u00020\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0003\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\u0005J\u0010\u0010\u0015\u001a\u00020\r2\u0006\u0010\u0016\u001a\u00020\u0007H\u0002J\u0010\u0010\u0017\u001a\u00020\u00182\u0006\u0010\u0019\u001a\u00020\u0002H\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001b\u0010\f\u001a\u00020\r8BX\u0082\u0084\u0002\u00a2\u0006\f\n\u0004\b\u0010\u0010\u0011\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0012\u001a\u00020\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\t\"\u0004\b\u0014\u0010\u000b\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/logging/LogThrottleFilter;", "Lch/qos/logback/core/filter/Filter;", "Lch/qos/logback/classic/spi/ILoggingEvent;", "clock", "Ljava/time/Clock;", "(Ljava/time/Clock;)V", "countLimit", "", "getCountLimit", "()I", "setCountLimit", "(I)V", "countLimiter", "Lcom/facebook/business/cloudbridge/logging/RateLimiter;", "getCountLimiter", "()Lcom/facebook/business/cloudbridge/logging/RateLimiter;", "countLimiter$delegate", "Lkotlin/Lazy;", "intervalSeconds", "getIntervalSeconds", "setIntervalSeconds", "createRateLimiter", "limit", "decide", "Lch/qos/logback/core/spi/FilterReply;", "event", "signals.cloudbridge.cloudbridge-root.cloudbridge-core.jar-java17"})
public final class LogThrottleFilter
extends Filter<ILoggingEvent> {
    @NotNull
    private final Clock clock;
    private int countLimit;
    private int intervalSeconds;
    @NotNull
    private final Lazy countLimiter$delegate;

    public LogThrottleFilter(@NotNull Clock clock) {
        Intrinsics.checkNotNullParameter((Object)clock, (String)"clock");
        this.clock = clock;
        this.countLimit = 10;
        this.intervalSeconds = 60;
        this.countLimiter$delegate = LazyKt.lazy((Function0)((Function0)new Function0<RateLimiter>(this){
            final /* synthetic */ LogThrottleFilter this$0;
            {
                this.this$0 = $receiver;
                super(0);
            }

            public final RateLimiter invoke() {
                return LogThrottleFilter.access$createRateLimiter(this.this$0, this.this$0.getCountLimit());
            }
        }));
    }

    public /* synthetic */ LogThrottleFilter(Clock clock, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            Clock clock2 = Clock.systemUTC();
            Intrinsics.checkNotNullExpressionValue((Object)clock2, (String)"systemUTC(...)");
            clock = clock2;
        }
        this(clock);
    }

    public final int getCountLimit() {
        return this.countLimit;
    }

    public final void setCountLimit(int n) {
        this.countLimit = n;
    }

    public final int getIntervalSeconds() {
        return this.intervalSeconds;
    }

    public final void setIntervalSeconds(int n) {
        this.intervalSeconds = n;
    }

    private final RateLimiter getCountLimiter() {
        Lazy lazy = this.countLimiter$delegate;
        return (RateLimiter)lazy.getValue();
    }

    private final RateLimiter createRateLimiter(int limit) {
        return limit < 0 || this.intervalSeconds < 0 ? (RateLimiter)new FixedRateLimiter(true) : (RateLimiter)new RateLimiterImpl(limit, DurationKt.toDuration((int)this.intervalSeconds, (DurationUnit)DurationUnit.SECONDS), this.clock, null);
    }

    @NotNull
    public FilterReply decide(@NotNull ILoggingEvent event) {
        FilterReply filterReply;
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        boolean countResult = this.getCountLimiter().isAvailable(1);
        if (countResult) {
            this.getCountLimiter().consume(1);
            filterReply = FilterReply.NEUTRAL;
        } else {
            filterReply = FilterReply.DENY;
        }
        return filterReply;
    }

    public LogThrottleFilter() {
        this(null, 1, null);
    }

    public static final /* synthetic */ RateLimiter access$createRateLimiter(LogThrottleFilter $this, int limit) {
        return $this.createRateLimiter(limit);
    }
}

