/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.infra.utils;

import java.time.Instant;
import java.time.temporal.ChronoUnit;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\t\n\u0002\u0018\u0002\n\u0002\b\u0003\"\u0015\u0010\u0000\u001a\u00020\u0001*\u00020\u00028F\u00a2\u0006\u0006\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0005"}, d2={"microseconds", "", "Ljava/time/Instant;", "getMicroseconds", "(Ljava/time/Instant;)J", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public final class TimestampUtilsKt {
    public static final long getMicroseconds(@NotNull Instant $this$microseconds) {
        Intrinsics.checkNotNullParameter((Object)$this$microseconds, (String)"<this>");
        return ChronoUnit.MICROS.between(Instant.EPOCH, $this$microseconds);
    }
}

