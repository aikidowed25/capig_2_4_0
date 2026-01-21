/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.budget;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u0006\n\u0000\n\u0002\u0010\u000e\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\u0002\u0010\u0007J\u000f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0003J)\u0010\r\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00060\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\t\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/budget/BudgetNotification;", "", "alertThresholds", "", "", "subscribers", "", "(Ljava/util/List;Ljava/util/List;)V", "getAlertThresholds", "()Ljava/util/List;", "getSubscribers", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-budget-api.jar-java17"})
public final class BudgetNotification {
    @NotNull
    private final List<Double> alertThresholds;
    @NotNull
    private final List<String> subscribers;

    public BudgetNotification(@NotNull List<Double> alertThresholds, @NotNull List<String> subscribers) {
        Intrinsics.checkNotNullParameter(alertThresholds, (String)"alertThresholds");
        Intrinsics.checkNotNullParameter(subscribers, (String)"subscribers");
        this.alertThresholds = alertThresholds;
        this.subscribers = subscribers;
    }

    @NotNull
    public final List<Double> getAlertThresholds() {
        return this.alertThresholds;
    }

    @NotNull
    public final List<String> getSubscribers() {
        return this.subscribers;
    }

    @NotNull
    public final List<Double> component1() {
        return this.alertThresholds;
    }

    @NotNull
    public final List<String> component2() {
        return this.subscribers;
    }

    @NotNull
    public final BudgetNotification copy(@NotNull List<Double> alertThresholds, @NotNull List<String> subscribers) {
        Intrinsics.checkNotNullParameter(alertThresholds, (String)"alertThresholds");
        Intrinsics.checkNotNullParameter(subscribers, (String)"subscribers");
        return new BudgetNotification(alertThresholds, subscribers);
    }

    public static /* synthetic */ BudgetNotification copy$default(BudgetNotification budgetNotification, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            list = budgetNotification.alertThresholds;
        }
        if ((n & 2) != 0) {
            list2 = budgetNotification.subscribers;
        }
        return budgetNotification.copy(list, list2);
    }

    @NotNull
    public String toString() {
        return "BudgetNotification(alertThresholds=" + this.alertThresholds + ", subscribers=" + this.subscribers + ")";
    }

    public int hashCode() {
        int result = ((Object)this.alertThresholds).hashCode();
        result = result * 31 + ((Object)this.subscribers).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof BudgetNotification)) {
            return false;
        }
        BudgetNotification budgetNotification = (BudgetNotification)other;
        if (!Intrinsics.areEqual(this.alertThresholds, budgetNotification.alertThresholds)) {
            return false;
        }
        return Intrinsics.areEqual(this.subscribers, budgetNotification.subscribers);
    }
}

