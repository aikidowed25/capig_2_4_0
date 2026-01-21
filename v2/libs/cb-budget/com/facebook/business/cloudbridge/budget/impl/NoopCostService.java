/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.CostService
 *  com.facebook.business.cloudbridge.budget.ResourceCostModel
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.budget.impl;

import com.facebook.business.cloudbridge.budget.CostService;
import com.facebook.business.cloudbridge.budget.ResourceCostModel;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u0004H\u0096@\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u0096@\u00a2\u0006\u0002\u0010\u0005J\u0016\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\fH\u0096@\u00a2\u0006\u0002\u0010\rJ\u000e\u0010\u000e\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\u000f\u001a\u00020\nH\u0096@\u00a2\u0006\u0002\u0010\u0005J\u000e\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0005\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/budget/impl/NoopCostService;", "Lcom/facebook/business/cloudbridge/budget/CostService;", "()V", "enableCostMonitoring", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGranularCost", "", "Lcom/facebook/business/cloudbridge/budget/ResourceCostModel;", "getPreviousMonthsAverageCost", "", "months", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProjectedCost", "getTotalCost", "isCostMonitoringEnabled", "", "signals.cloudbridge.v2.libs.cb-budget.jar-java17"})
public final class NoopCostService
implements CostService {
    @Inject
    public NoopCostService() {
    }

    @Nullable
    public Object getTotalCost(@NotNull Continuation<? super Double> $completion) {
        return Boxing.boxDouble((double)0.0);
    }

    @Nullable
    public Object getGranularCost(@NotNull Continuation<? super List<ResourceCostModel>> $completion) {
        return CollectionsKt.emptyList();
    }

    @Nullable
    public Object enableCostMonitoring(@NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object getPreviousMonthsAverageCost(int months, @NotNull Continuation<? super Double> $completion) {
        return Boxing.boxDouble((double)0.0);
    }

    @Nullable
    public Object getProjectedCost(@NotNull Continuation<? super Double> $completion) {
        return Boxing.boxDouble((double)0.0);
    }

    @Nullable
    public Object isCostMonitoringEnabled(@NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }
}

