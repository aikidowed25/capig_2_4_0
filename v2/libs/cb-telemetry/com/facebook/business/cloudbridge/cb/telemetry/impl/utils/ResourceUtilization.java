/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.fabric8.kubernetes.api.model.Quantity
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.utils;

import io.fabric8.kubernetes.api.model.Quantity;
import java.math.BigDecimal;
import java.math.RoundingMode;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/utils/ResourceUtilization;", "", "()V", "METRICS_SCALE", "", "ONE_HUNDRED_PERCENT", "", "calculateResourceUtilization", "", "used", "Lio/fabric8/kubernetes/api/model/Quantity;", "total", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class ResourceUtilization {
    @NotNull
    public static final ResourceUtilization INSTANCE = new ResourceUtilization();
    private static final long ONE_HUNDRED_PERCENT = 100L;
    private static final int METRICS_SCALE = 4;

    private ResourceUtilization() {
    }

    public final double calculateResourceUtilization(@NotNull Quantity used, @NotNull Quantity total) {
        Intrinsics.checkNotNullParameter((Object)used, (String)"used");
        Intrinsics.checkNotNullParameter((Object)total, (String)"total");
        return Quantity.getAmountInBytes((Quantity)used).divide(Quantity.getAmountInBytes((Quantity)total), 4, RoundingMode.FLOOR).multiply(BigDecimal.valueOf(100L)).doubleValue();
    }
}

