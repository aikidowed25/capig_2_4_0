/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.budget;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0006\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/budget/ResourceCostModel;", "", "name", "", "totalCost", "", "(Ljava/lang/String;D)V", "getName", "()Ljava/lang/String;", "getTotalCost", "()D", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.services.cb-budget-api.jar-java17"})
public final class ResourceCostModel {
    @NotNull
    private final String name;
    private final double totalCost;

    public ResourceCostModel(@JsonProperty(value="name") @NotNull String name, @JsonProperty(value="cost") double totalCost) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        this.name = name;
        this.totalCost = totalCost;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final double getTotalCost() {
        return this.totalCost;
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    public final double component2() {
        return this.totalCost;
    }

    @NotNull
    public final ResourceCostModel copy(@JsonProperty(value="name") @NotNull String name, @JsonProperty(value="cost") double totalCost) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new ResourceCostModel(name, totalCost);
    }

    public static /* synthetic */ ResourceCostModel copy$default(ResourceCostModel resourceCostModel, String string, double d, int n, Object object) {
        if ((n & 1) != 0) {
            string = resourceCostModel.name;
        }
        if ((n & 2) != 0) {
            d = resourceCostModel.totalCost;
        }
        return resourceCostModel.copy(string, d);
    }

    @NotNull
    public String toString() {
        return "ResourceCostModel(name=" + this.name + ", totalCost=" + this.totalCost + ")";
    }

    public int hashCode() {
        int result = this.name.hashCode();
        result = result * 31 + Double.hashCode(this.totalCost);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ResourceCostModel)) {
            return false;
        }
        ResourceCostModel resourceCostModel = (ResourceCostModel)other;
        if (!Intrinsics.areEqual((Object)this.name, (Object)resourceCostModel.name)) {
            return false;
        }
        return Double.compare(this.totalCost, resourceCostModel.totalCost) == 0;
    }
}

