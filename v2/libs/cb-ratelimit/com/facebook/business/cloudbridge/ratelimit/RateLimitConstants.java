/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.ratelimit;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\u0007\u001a\u00020\u0004X\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0006R\u000e\u0010\t\u001a\u00020\nX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/ratelimit/RateLimitConstants;", "", "()V", "DEFAULT_RATE_LIMIT", "", "getDEFAULT_RATE_LIMIT", "()I", "EVALUATION_WINDOW_SECONDS", "getEVALUATION_WINDOW_SECONDS", "RATE_LIMIT_QPS_CONFIG_KEY", "", "signals.cloudbridge.v2.libs.cb-ratelimit.jar-java17"})
public final class RateLimitConstants {
    @NotNull
    public static final RateLimitConstants INSTANCE = new RateLimitConstants();
    private static final int DEFAULT_RATE_LIMIT = 100;
    private static final int EVALUATION_WINDOW_SECONDS = 30;
    @NotNull
    public static final String RATE_LIMIT_QPS_CONFIG_KEY = "rateLimitQps";

    private RateLimitConstants() {
    }

    public final int getDEFAULT_RATE_LIMIT() {
        return DEFAULT_RATE_LIMIT;
    }

    public final int getEVALUATION_WINDOW_SECONDS() {
        return EVALUATION_WINDOW_SECONDS;
    }
}

