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
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/utils/MetricsValue;", "", "()V", "generateMetricsValue", "", "quantity", "Lio/fabric8/kubernetes/api/model/Quantity;", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class MetricsValue {
    @NotNull
    public static final MetricsValue INSTANCE = new MetricsValue();

    private MetricsValue() {
    }

    @NotNull
    public final String generateMetricsValue(@NotNull Quantity quantity) {
        Intrinsics.checkNotNullParameter((Object)quantity, (String)"quantity");
        return quantity.getAmount() + quantity.getFormat();
    }
}

