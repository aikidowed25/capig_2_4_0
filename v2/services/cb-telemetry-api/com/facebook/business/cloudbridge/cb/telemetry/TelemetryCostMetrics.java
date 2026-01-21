/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.budget.ResourceCostModel
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cb.telemetry;

import com.facebook.business.cloudbridge.budget.ResourceCostModel;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0006\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B!\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0010\b\u0001\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u0011\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0003J%\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u0010\b\u0003\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001R\u0019\u0010\u0004\u001a\n\u0012\u0004\u0012\u00020\u0006\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/TelemetryCostMetrics;", "", "totalCost", "", "costPerResource", "", "Lcom/facebook/business/cloudbridge/budget/ResourceCostModel;", "(DLjava/util/List;)V", "getCostPerResource", "()Ljava/util/List;", "getTotalCost", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public final class TelemetryCostMetrics {
    private final double totalCost;
    @Nullable
    private final List<ResourceCostModel> costPerResource;

    public TelemetryCostMetrics(@JsonProperty(value="total_cost") double totalCost, @JsonProperty(value="cost_per_resource") @Nullable List<ResourceCostModel> costPerResource) {
        this.totalCost = totalCost;
        this.costPerResource = costPerResource;
    }

    public final double getTotalCost() {
        return this.totalCost;
    }

    @Nullable
    public final List<ResourceCostModel> getCostPerResource() {
        return this.costPerResource;
    }

    public final double component1() {
        return this.totalCost;
    }

    @Nullable
    public final List<ResourceCostModel> component2() {
        return this.costPerResource;
    }

    @NotNull
    public final TelemetryCostMetrics copy(@JsonProperty(value="total_cost") double totalCost, @JsonProperty(value="cost_per_resource") @Nullable List<ResourceCostModel> costPerResource) {
        return new TelemetryCostMetrics(totalCost, costPerResource);
    }

    public static /* synthetic */ TelemetryCostMetrics copy$default(TelemetryCostMetrics telemetryCostMetrics, double d, List list, int n, Object object) {
        if ((n & 1) != 0) {
            d = telemetryCostMetrics.totalCost;
        }
        if ((n & 2) != 0) {
            list = telemetryCostMetrics.costPerResource;
        }
        return telemetryCostMetrics.copy(d, list);
    }

    @NotNull
    public String toString() {
        return "TelemetryCostMetrics(totalCost=" + this.totalCost + ", costPerResource=" + this.costPerResource + ")";
    }

    public int hashCode() {
        int result = Double.hashCode(this.totalCost);
        result = result * 31 + (this.costPerResource == null ? 0 : ((Object)this.costPerResource).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TelemetryCostMetrics)) {
            return false;
        }
        TelemetryCostMetrics telemetryCostMetrics = (TelemetryCostMetrics)other;
        if (Double.compare(this.totalCost, telemetryCostMetrics.totalCost) != 0) {
            return false;
        }
        return Intrinsics.areEqual(this.costPerResource, telemetryCostMetrics.costPerResource);
    }
}

