/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.ResourceCostModel
 *  com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.drivers;

import com.facebook.business.cloudbridge.budget.ResourceCostModel;
import com.facebook.business.cloudbridge.cb.telemetry.drivers.CostInsightDriver;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0006\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0006J\u000e\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/drivers/NoopCostInsightDriver;", "Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CostInsightDriver;", "()V", "getCostForEachResource", "", "Lcom/facebook/business/cloudbridge/budget/ResourceCostModel;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTotalCost", "", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class NoopCostInsightDriver
implements CostInsightDriver {
    @Inject
    public NoopCostInsightDriver() {
    }

    @Nullable
    public Object getTotalCost(@NotNull Continuation<? super Double> $completion) {
        return Boxing.boxDouble((double)0.0);
    }

    @Nullable
    public Object getCostForEachResource(@NotNull Continuation<? super List<ResourceCostModel>> $completion) {
        return CollectionsKt.emptyList();
    }
}

