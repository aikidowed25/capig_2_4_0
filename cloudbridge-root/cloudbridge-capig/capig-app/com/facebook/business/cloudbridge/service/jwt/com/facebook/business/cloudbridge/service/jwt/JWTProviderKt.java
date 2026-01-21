/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.service.jwt;

import com.facebook.business.cloudbridge.service.jwt.JWTProviderKt;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0014\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0002\u001a\u00020\u0003X\u0082T\u00a2\u0006\u0002\n\u0000\"\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"JWT_BLOCKS_NUMBER", "", "PUBLIC_KEYS_URL", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.jwt.jar-java17"})
public final class JWTProviderKt {
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    private static final int JWT_BLOCKS_NUMBER = 3;
    @NotNull
    private static final String PUBLIC_KEYS_URL = "https://www.facebook.com/.well-known/capig/jwks";

    public static final /* synthetic */ KLogger access$getLogger$p() {
        return logger;
    }
}

