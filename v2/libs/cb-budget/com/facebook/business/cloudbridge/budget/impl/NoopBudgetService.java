/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.BudgetNotification
 *  com.facebook.business.cloudbridge.budget.BudgetResult
 *  com.facebook.business.cloudbridge.budget.BudgetService
 *  com.facebook.business.cloudbridge.budget.BudgetStatus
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

import com.facebook.business.cloudbridge.budget.BudgetNotification;
import com.facebook.business.cloudbridge.budget.BudgetResult;
import com.facebook.business.cloudbridge.budget.BudgetService;
import com.facebook.business.cloudbridge.budget.BudgetStatus;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J \u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00062\b\u0010\u0007\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u000e\u0010\n\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000bJ\u000e\u0010\f\u001a\u00020\rH\u0096@\u00a2\u0006\u0002\u0010\u000bJ,\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u00112\u0006\u0010\u0012\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0014J\u0016\u0010\u0015\u001a\u00020\u000f2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0016\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/budget/impl/NoopBudgetService;", "Lcom/facebook/business/cloudbridge/budget/BudgetService;", "()V", "createBudget", "", "email", "", "maxBudget", "", "(Ljava/lang/String;Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBudgetLimit", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBudgetNotification", "Lcom/facebook/business/cloudbridge/budget/BudgetNotification;", "setAlertLimits", "Lcom/facebook/business/cloudbridge/budget/BudgetResult;", "emails", "", "minThreshold", "maxThreshold", "(Ljava/util/List;DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBudgetLimit", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.cb-budget.jar-java17"})
public final class NoopBudgetService
implements BudgetService {
    @Inject
    public NoopBudgetService() {
    }

    @Nullable
    public Object getBudgetLimit(@NotNull Continuation<? super Double> $completion) {
        return Boxing.boxDouble((double)0.0);
    }

    @Nullable
    public Object setBudgetLimit(double maxBudget, @NotNull Continuation<? super BudgetResult> $completion) {
        return new BudgetResult(BudgetStatus.SUCCESS, null, 2, null);
    }

    @Nullable
    public Object createBudget(@NotNull String email, @Nullable Double maxBudget, @NotNull Continuation<? super Unit> $completion) {
        return Unit.INSTANCE;
    }

    @Nullable
    public Object setAlertLimits(@NotNull List<String> emails, double minThreshold, double maxThreshold, @NotNull Continuation<? super BudgetResult> $completion) {
        return new BudgetResult(BudgetStatus.SUCCESS, null, 2, null);
    }

    @Nullable
    public Object getBudgetNotification(@NotNull Continuation<? super BudgetNotification> $completion) {
        return new BudgetNotification(CollectionsKt.emptyList(), CollectionsKt.emptyList());
    }
}

