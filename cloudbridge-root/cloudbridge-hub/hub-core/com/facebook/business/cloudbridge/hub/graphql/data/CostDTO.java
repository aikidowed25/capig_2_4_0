/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010 \n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0018\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BQ\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u0012\f\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\u00030\u000bH\u00c6\u0003J\u000f\u0010!\u001a\b\u0012\u0004\u0012\u00020\r0\u000bH\u00c6\u0003Je\u0010\"\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\u00032\u000e\b\u0002\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000bH\u00c6\u0001J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020&H\u00d6\u0001J\t\u0010'\u001a\u00020\rH\u00d6\u0001R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00030\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\t\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0013\u00a8\u0006("}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/CostDTO;", "", "totalCost", "", "projectedCost", "sixMonthsAverageCost", "prevMonthCost", "costMonitoringEnabled", "", "budgetLimit", "alertThresholds", "", "alertEmailList", "", "(DDDDZDLjava/util/List;Ljava/util/List;)V", "getAlertEmailList", "()Ljava/util/List;", "getAlertThresholds", "getBudgetLimit", "()D", "getCostMonitoringEnabled", "()Z", "getPrevMonthCost", "getProjectedCost", "getSixMonthsAverageCost", "getTotalCost", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CostDTO {
    private final double totalCost;
    private final double projectedCost;
    private final double sixMonthsAverageCost;
    private final double prevMonthCost;
    private final boolean costMonitoringEnabled;
    private final double budgetLimit;
    @NotNull
    private final List<Double> alertThresholds;
    @NotNull
    private final List<String> alertEmailList;

    public CostDTO(double totalCost, double projectedCost, double sixMonthsAverageCost, double prevMonthCost, boolean costMonitoringEnabled, double budgetLimit, @NotNull List<Double> alertThresholds, @NotNull List<String> alertEmailList) {
        Intrinsics.checkNotNullParameter(alertThresholds, (String)"alertThresholds");
        Intrinsics.checkNotNullParameter(alertEmailList, (String)"alertEmailList");
        this.totalCost = totalCost;
        this.projectedCost = projectedCost;
        this.sixMonthsAverageCost = sixMonthsAverageCost;
        this.prevMonthCost = prevMonthCost;
        this.costMonitoringEnabled = costMonitoringEnabled;
        this.budgetLimit = budgetLimit;
        this.alertThresholds = alertThresholds;
        this.alertEmailList = alertEmailList;
    }

    public final double getTotalCost() {
        return this.totalCost;
    }

    public final double getProjectedCost() {
        return this.projectedCost;
    }

    public final double getSixMonthsAverageCost() {
        return this.sixMonthsAverageCost;
    }

    public final double getPrevMonthCost() {
        return this.prevMonthCost;
    }

    public final boolean getCostMonitoringEnabled() {
        return this.costMonitoringEnabled;
    }

    public final double getBudgetLimit() {
        return this.budgetLimit;
    }

    @NotNull
    public final List<Double> getAlertThresholds() {
        return this.alertThresholds;
    }

    @NotNull
    public final List<String> getAlertEmailList() {
        return this.alertEmailList;
    }

    public final double component1() {
        return this.totalCost;
    }

    public final double component2() {
        return this.projectedCost;
    }

    public final double component3() {
        return this.sixMonthsAverageCost;
    }

    public final double component4() {
        return this.prevMonthCost;
    }

    public final boolean component5() {
        return this.costMonitoringEnabled;
    }

    public final double component6() {
        return this.budgetLimit;
    }

    @NotNull
    public final List<Double> component7() {
        return this.alertThresholds;
    }

    @NotNull
    public final List<String> component8() {
        return this.alertEmailList;
    }

    @NotNull
    public final CostDTO copy(double totalCost, double projectedCost, double sixMonthsAverageCost, double prevMonthCost, boolean costMonitoringEnabled, double budgetLimit, @NotNull List<Double> alertThresholds, @NotNull List<String> alertEmailList) {
        Intrinsics.checkNotNullParameter(alertThresholds, (String)"alertThresholds");
        Intrinsics.checkNotNullParameter(alertEmailList, (String)"alertEmailList");
        return new CostDTO(totalCost, projectedCost, sixMonthsAverageCost, prevMonthCost, costMonitoringEnabled, budgetLimit, alertThresholds, alertEmailList);
    }

    public static /* synthetic */ CostDTO copy$default(CostDTO costDTO, double d, double d2, double d3, double d4, boolean bl, double d5, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            d = costDTO.totalCost;
        }
        if ((n & 2) != 0) {
            d2 = costDTO.projectedCost;
        }
        if ((n & 4) != 0) {
            d3 = costDTO.sixMonthsAverageCost;
        }
        if ((n & 8) != 0) {
            d4 = costDTO.prevMonthCost;
        }
        if ((n & 0x10) != 0) {
            bl = costDTO.costMonitoringEnabled;
        }
        if ((n & 0x20) != 0) {
            d5 = costDTO.budgetLimit;
        }
        if ((n & 0x40) != 0) {
            list = costDTO.alertThresholds;
        }
        if ((n & 0x80) != 0) {
            list2 = costDTO.alertEmailList;
        }
        return costDTO.copy(d, d2, d3, d4, bl, d5, list, list2);
    }

    @NotNull
    public String toString() {
        return "CostDTO(totalCost=" + this.totalCost + ", projectedCost=" + this.projectedCost + ", sixMonthsAverageCost=" + this.sixMonthsAverageCost + ", prevMonthCost=" + this.prevMonthCost + ", costMonitoringEnabled=" + this.costMonitoringEnabled + ", budgetLimit=" + this.budgetLimit + ", alertThresholds=" + this.alertThresholds + ", alertEmailList=" + this.alertEmailList + ")";
    }

    public int hashCode() {
        int result2 = Double.hashCode(this.totalCost);
        result2 = result2 * 31 + Double.hashCode(this.projectedCost);
        result2 = result2 * 31 + Double.hashCode(this.sixMonthsAverageCost);
        result2 = result2 * 31 + Double.hashCode(this.prevMonthCost);
        result2 = result2 * 31 + Boolean.hashCode(this.costMonitoringEnabled);
        result2 = result2 * 31 + Double.hashCode(this.budgetLimit);
        result2 = result2 * 31 + ((Object)this.alertThresholds).hashCode();
        result2 = result2 * 31 + ((Object)this.alertEmailList).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CostDTO)) {
            return false;
        }
        CostDTO costDTO = (CostDTO)other;
        if (Double.compare(this.totalCost, costDTO.totalCost) != 0) {
            return false;
        }
        if (Double.compare(this.projectedCost, costDTO.projectedCost) != 0) {
            return false;
        }
        if (Double.compare(this.sixMonthsAverageCost, costDTO.sixMonthsAverageCost) != 0) {
            return false;
        }
        if (Double.compare(this.prevMonthCost, costDTO.prevMonthCost) != 0) {
            return false;
        }
        if (this.costMonitoringEnabled != costDTO.costMonitoringEnabled) {
            return false;
        }
        if (Double.compare(this.budgetLimit, costDTO.budgetLimit) != 0) {
            return false;
        }
        if (!Intrinsics.areEqual(this.alertThresholds, costDTO.alertThresholds)) {
            return false;
        }
        return Intrinsics.areEqual(this.alertEmailList, costDTO.alertEmailList);
    }
}

