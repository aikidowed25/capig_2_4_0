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

import com.facebook.business.cloudbridge.budget.BudgetNotification;
import com.facebook.business.cloudbridge.budget.BudgetResult;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\"\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ\u000e\u0010\t\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\nJ\u000e\u0010\u000b\u001a\u00020\fH\u00a6@\u00a2\u0006\u0002\u0010\nJ,\u0010\r\u001a\u00020\u000e2\f\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\u00050\u00102\u0006\u0010\u0011\u001a\u00020\u00072\u0006\u0010\u0012\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u000e2\u0006\u0010\u0006\u001a\u00020\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0015\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/budget/BudgetService;", "", "createBudget", "", "email", "", "maxBudget", "", "(Ljava/lang/String;Ljava/lang/Double;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBudgetLimit", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBudgetNotification", "Lcom/facebook/business/cloudbridge/budget/BudgetNotification;", "setAlertLimits", "Lcom/facebook/business/cloudbridge/budget/BudgetResult;", "emails", "", "minThreshold", "maxThreshold", "(Ljava/util/List;DDLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setBudgetLimit", "(DLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.cb-budget-api.jar-java17"})
public interface BudgetService {
    @Nullable
    public Object getBudgetLimit(@NotNull Continuation<? super Double> var1);

    @Nullable
    public Object setBudgetLimit(double var1, @NotNull Continuation<? super BudgetResult> var3);

    @Nullable
    public Object setAlertLimits(@NotNull List<String> var1, double var2, double var4, @NotNull Continuation<? super BudgetResult> var6);

    @Nullable
    public Object createBudget(@NotNull String var1, @Nullable Double var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object getBudgetNotification(@NotNull Continuation<? super BudgetNotification> var1);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object createBudget$default(BudgetService budgetService, String string, Double d, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: createBudget");
            }
            if ((n & 2) != 0) {
                d = null;
            }
            return budgetService.createBudget(string, d, (Continuation<? super Unit>)continuation);
        }
    }
}

