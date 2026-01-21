/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 */
package com.facebook.business.cloudbridge.logging;

import com.facebook.business.cloudbridge.logging.RateLimiter;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016J\u0010\u0010\t\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/logging/FixedRateLimiter;", "Lcom/facebook/business/cloudbridge/logging/RateLimiter;", "response", "", "(Z)V", "consume", "", "requested", "", "isAvailable", "signals.cloudbridge.cloudbridge-root.cloudbridge-core.jar-java17"})
public final class FixedRateLimiter
implements RateLimiter {
    private final boolean response;

    public FixedRateLimiter(boolean response) {
        this.response = response;
    }

    public /* synthetic */ FixedRateLimiter(boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            bl = true;
        }
        this(bl);
    }

    @Override
    public boolean isAvailable(int requested) {
        return this.response;
    }

    @Override
    public void consume(int requested) {
    }

    public FixedRateLimiter() {
        this(false, 1, null);
    }
}

