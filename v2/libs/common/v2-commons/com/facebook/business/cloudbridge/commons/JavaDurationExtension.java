/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons;

import java.time.Duration;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\n\u0010\u0003\u001a\u00020\u0004*\u00020\u0005\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/commons/JavaDurationExtension;", "", "()V", "isDurationPositive", "", "Ljava/time/Duration;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class JavaDurationExtension {
    @NotNull
    public static final JavaDurationExtension INSTANCE = new JavaDurationExtension();

    private JavaDurationExtension() {
    }

    public final boolean isDurationPositive(@NotNull Duration $this$isDurationPositive) {
        Intrinsics.checkNotNullParameter((Object)$this$isDurationPositive, (String)"<this>");
        return !$this$isDurationPositive.isNegative() && !$this$isDurationPositive.isZero();
    }
}

