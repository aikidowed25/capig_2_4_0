/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.budget;

import com.facebook.business.cloudbridge.budget.BudgetStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/budget/BudgetResult;", "", "status", "Lcom/facebook/business/cloudbridge/budget/BudgetStatus;", "errorMessage", "", "(Lcom/facebook/business/cloudbridge/budget/BudgetStatus;Ljava/lang/String;)V", "getErrorMessage", "()Ljava/lang/String;", "getStatus", "()Lcom/facebook/business/cloudbridge/budget/BudgetStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-budget-api.jar-java17"})
public final class BudgetResult {
    @NotNull
    private final BudgetStatus status;
    @Nullable
    private final String errorMessage;

    public BudgetResult(@NotNull BudgetStatus status, @Nullable String errorMessage) {
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        this.status = status;
        this.errorMessage = errorMessage;
    }

    public /* synthetic */ BudgetResult(BudgetStatus budgetStatus, String string, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 2) != 0) {
            string = null;
        }
        this(budgetStatus, string);
    }

    @NotNull
    public final BudgetStatus getStatus() {
        return this.status;
    }

    @Nullable
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    @NotNull
    public final BudgetStatus component1() {
        return this.status;
    }

    @Nullable
    public final String component2() {
        return this.errorMessage;
    }

    @NotNull
    public final BudgetResult copy(@NotNull BudgetStatus status, @Nullable String errorMessage) {
        Intrinsics.checkNotNullParameter((Object)((Object)status), (String)"status");
        return new BudgetResult(status, errorMessage);
    }

    public static /* synthetic */ BudgetResult copy$default(BudgetResult budgetResult, BudgetStatus budgetStatus, String string, int n, Object object) {
        if ((n & 1) != 0) {
            budgetStatus = budgetResult.status;
        }
        if ((n & 2) != 0) {
            string = budgetResult.errorMessage;
        }
        return budgetResult.copy(budgetStatus, string);
    }

    @NotNull
    public String toString() {
        return "BudgetResult(status=" + this.status + ", errorMessage=" + this.errorMessage + ")";
    }

    public int hashCode() {
        int result = this.status.hashCode();
        result = result * 31 + (this.errorMessage == null ? 0 : this.errorMessage.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudgetResult)) {
            return false;
        }
        BudgetResult budgetResult = (BudgetResult)other;
        if (this.status != budgetResult.status) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.errorMessage, (Object)budgetResult.errorMessage);
    }
}

