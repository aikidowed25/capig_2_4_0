/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.subscription;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\r\u0010\u000b\u001a\u00060\u0003j\u0002`\u0004H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0006H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/subscription/AutomaticSubscriptionPlanDTO;", "", "id", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionTypeDTO;", "isAutomatic", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Z)V", "getId", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class AutomaticSubscriptionPlanDTO {
    @NotNull
    private final BuiltinSolutionType id;
    private final boolean isAutomatic;

    public AutomaticSubscriptionPlanDTO(@NotNull BuiltinSolutionType id, boolean isAutomatic) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.isAutomatic = isAutomatic;
    }

    @NotNull
    public final BuiltinSolutionType getId() {
        return this.id;
    }

    public final boolean isAutomatic() {
        return this.isAutomatic;
    }

    @NotNull
    public final BuiltinSolutionType component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.isAutomatic;
    }

    @NotNull
    public final AutomaticSubscriptionPlanDTO copy(@NotNull BuiltinSolutionType id, boolean isAutomatic) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new AutomaticSubscriptionPlanDTO(id, isAutomatic);
    }

    public static /* synthetic */ AutomaticSubscriptionPlanDTO copy$default(AutomaticSubscriptionPlanDTO automaticSubscriptionPlanDTO, BuiltinSolutionType builtinSolutionType, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            builtinSolutionType = automaticSubscriptionPlanDTO.id;
        }
        if ((n & 2) != 0) {
            bl = automaticSubscriptionPlanDTO.isAutomatic;
        }
        return automaticSubscriptionPlanDTO.copy(builtinSolutionType, bl);
    }

    @NotNull
    public String toString() {
        return "AutomaticSubscriptionPlanDTO(id=" + this.id + ", isAutomatic=" + this.isAutomatic + ")";
    }

    public int hashCode() {
        int result2 = this.id.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.isAutomatic);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomaticSubscriptionPlanDTO)) {
            return false;
        }
        AutomaticSubscriptionPlanDTO automaticSubscriptionPlanDTO = (AutomaticSubscriptionPlanDTO)other;
        if (this.id != automaticSubscriptionPlanDTO.id) {
            return false;
        }
        return this.isAutomatic == automaticSubscriptionPlanDTO.isAutomatic;
    }
}

