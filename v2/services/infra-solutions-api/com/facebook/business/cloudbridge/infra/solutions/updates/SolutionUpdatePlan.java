/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0007R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\t\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionUpdatePlan;", "", "solution", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "isAutomatic", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Z)V", "()Z", "getSolution", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class SolutionUpdatePlan {
    @NotNull
    private final BuiltinSolutionType solution;
    private final boolean isAutomatic;

    public SolutionUpdatePlan(@NotNull BuiltinSolutionType solution, boolean isAutomatic) {
        Intrinsics.checkNotNullParameter((Object)((Object)solution), (String)"solution");
        this.solution = solution;
        this.isAutomatic = isAutomatic;
    }

    @NotNull
    public final BuiltinSolutionType getSolution() {
        return this.solution;
    }

    public final boolean isAutomatic() {
        return this.isAutomatic;
    }

    @NotNull
    public final BuiltinSolutionType component1() {
        return this.solution;
    }

    public final boolean component2() {
        return this.isAutomatic;
    }

    @NotNull
    public final SolutionUpdatePlan copy(@NotNull BuiltinSolutionType solution, boolean isAutomatic) {
        Intrinsics.checkNotNullParameter((Object)((Object)solution), (String)"solution");
        return new SolutionUpdatePlan(solution, isAutomatic);
    }

    public static /* synthetic */ SolutionUpdatePlan copy$default(SolutionUpdatePlan solutionUpdatePlan, BuiltinSolutionType builtinSolutionType, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            builtinSolutionType = solutionUpdatePlan.solution;
        }
        if ((n & 2) != 0) {
            bl = solutionUpdatePlan.isAutomatic;
        }
        return solutionUpdatePlan.copy(builtinSolutionType, bl);
    }

    @NotNull
    public String toString() {
        return "SolutionUpdatePlan(solution=" + this.solution + ", isAutomatic=" + this.isAutomatic + ")";
    }

    public int hashCode() {
        int result = this.solution.hashCode();
        result = result * 31 + Boolean.hashCode(this.isAutomatic);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SolutionUpdatePlan)) {
            return false;
        }
        SolutionUpdatePlan solutionUpdatePlan = (SolutionUpdatePlan)other;
        if (this.solution != solutionUpdatePlan.solution) {
            return false;
        }
        return this.isAutomatic == solutionUpdatePlan.isAutomatic;
    }
}

