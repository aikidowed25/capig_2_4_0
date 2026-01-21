/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.subscription;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionType;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\b\u0018\u0000 \u00142\u00020\u0001:\u0001\u0014B\u0019\u0012\n\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\r\u0010\u000b\u001a\u00060\u0003j\u0002`\u0004H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0006H\u00c6\u0003J!\u0010\r\u001a\u00020\u00002\f\b\u0002\u0010\u0002\u001a\u00060\u0003j\u0002`\u00042\b\b\u0002\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u00062\b\u0010\u000f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0010\u001a\u00020\u0011H\u00d6\u0001J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\bR\u0015\u0010\u0002\u001a\u00060\u0003j\u0002`\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/subscription/AutomaticSubscriptionPlanUpdateRequestDTO;", "", "solutionType", "Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "Lcom/facebook/business/cloudbridge/hub/graphql/data/SolutionTypeDTO;", "isAutomatic", "", "(Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;Z)V", "()Z", "getSolutionType", "()Lcom/facebook/business/cloudbridge/infra/solutions/BuiltinSolutionType;", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class AutomaticSubscriptionPlanUpdateRequestDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final BuiltinSolutionType solutionType;
    private final boolean isAutomatic;

    public AutomaticSubscriptionPlanUpdateRequestDTO(@NotNull BuiltinSolutionType solutionType, boolean isAutomatic) {
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        this.solutionType = solutionType;
        this.isAutomatic = isAutomatic;
    }

    @NotNull
    public final BuiltinSolutionType getSolutionType() {
        return this.solutionType;
    }

    public final boolean isAutomatic() {
        return this.isAutomatic;
    }

    @NotNull
    public final BuiltinSolutionType component1() {
        return this.solutionType;
    }

    public final boolean component2() {
        return this.isAutomatic;
    }

    @NotNull
    public final AutomaticSubscriptionPlanUpdateRequestDTO copy(@NotNull BuiltinSolutionType solutionType, boolean isAutomatic) {
        Intrinsics.checkNotNullParameter((Object)solutionType, (String)"solutionType");
        return new AutomaticSubscriptionPlanUpdateRequestDTO(solutionType, isAutomatic);
    }

    public static /* synthetic */ AutomaticSubscriptionPlanUpdateRequestDTO copy$default(AutomaticSubscriptionPlanUpdateRequestDTO automaticSubscriptionPlanUpdateRequestDTO, BuiltinSolutionType builtinSolutionType, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            builtinSolutionType = automaticSubscriptionPlanUpdateRequestDTO.solutionType;
        }
        if ((n & 2) != 0) {
            bl = automaticSubscriptionPlanUpdateRequestDTO.isAutomatic;
        }
        return automaticSubscriptionPlanUpdateRequestDTO.copy(builtinSolutionType, bl);
    }

    @NotNull
    public String toString() {
        return "AutomaticSubscriptionPlanUpdateRequestDTO(solutionType=" + this.solutionType + ", isAutomatic=" + this.isAutomatic + ")";
    }

    public int hashCode() {
        int result2 = this.solutionType.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.isAutomatic);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AutomaticSubscriptionPlanUpdateRequestDTO)) {
            return false;
        }
        AutomaticSubscriptionPlanUpdateRequestDTO automaticSubscriptionPlanUpdateRequestDTO = (AutomaticSubscriptionPlanUpdateRequestDTO)other;
        if (this.solutionType != automaticSubscriptionPlanUpdateRequestDTO.solutionType) {
            return false;
        }
        return this.isAutomatic == automaticSubscriptionPlanUpdateRequestDTO.isAutomatic;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001a\u0010\u0003\u001a\u00020\u00042\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0007\u0012\u0004\u0012\u00020\u00010\u0006\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/subscription/AutomaticSubscriptionPlanUpdateRequestDTO$Companion;", "", "()V", "from", "Lcom/facebook/business/cloudbridge/hub/graphql/data/subscription/AutomaticSubscriptionPlanUpdateRequestDTO;", "map", "", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final AutomaticSubscriptionPlanUpdateRequestDTO from(@NotNull Map<String, ? extends Object> map) {
            Intrinsics.checkNotNullParameter(map, (String)"map");
            Object object = map.get("solutionType");
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type kotlin.String");
            BuiltinSolutionType solutionType = BuiltinSolutionType.valueOf((String)((String)object));
            Object object2 = map.get("isAutomatic");
            Intrinsics.checkNotNull((Object)object2, (String)"null cannot be cast to non-null type kotlin.Boolean");
            boolean isAutomatic = (Boolean)object2;
            return new AutomaticSubscriptionPlanUpdateRequestDTO(solutionType, isAutomatic);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

