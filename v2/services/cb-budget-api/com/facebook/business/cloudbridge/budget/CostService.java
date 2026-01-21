/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.budget;

import com.facebook.business.cloudbridge.budget.ResourceCostModel;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0014\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ\u000e\u0010\r\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000e\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u000f\u001a\u00020\u0010H\u00a6@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/budget/CostService;", "", "enableCostMonitoring", "", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getGranularCost", "", "Lcom/facebook/business/cloudbridge/budget/ResourceCostModel;", "getPreviousMonthsAverageCost", "", "months", "", "(ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getProjectedCost", "getTotalCost", "isCostMonitoringEnabled", "", "signals.cloudbridge.v2.services.cb-budget-api.jar-java17"})
public interface CostService {
    @Nullable
    public Object getTotalCost(@NotNull Continuation<? super Double> var1);

    @Nullable
    public Object getProjectedCost(@NotNull Continuation<? super Double> var1);

    @Nullable
    public Object getPreviousMonthsAverageCost(int var1, @NotNull Continuation<? super Double> var2);

    @Nullable
    public Object getGranularCost(@NotNull Continuation<? super List<ResourceCostModel>> var1);

    @Nullable
    public Object enableCostMonitoring(@NotNull Continuation<? super Unit> var1);

    @Nullable
    public Object isCostMonitoringEnabled(@NotNull Continuation<? super Boolean> var1);
}

