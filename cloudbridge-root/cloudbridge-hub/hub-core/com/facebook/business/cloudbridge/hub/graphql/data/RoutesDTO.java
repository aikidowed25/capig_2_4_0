/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.hub.graphql.data.PartnerConfigDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.RouteDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B/\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\u0002\u0010\tJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J3\u0010\u0012\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000b\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/RoutesDTO;", "", "route", "", "partnerConfig", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/PartnerConfigDTO;", "solutions", "Lcom/facebook/business/cloudbridge/hub/graphql/data/RouteDTO;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getPartnerConfig", "()Ljava/util/List;", "getRoute", "()Ljava/lang/String;", "getSolutions", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class RoutesDTO {
    @NotNull
    private final String route;
    @NotNull
    private final List<PartnerConfigDTO> partnerConfig;
    @NotNull
    private final List<RouteDTO> solutions;

    public RoutesDTO(@NotNull String route, @NotNull List<PartnerConfigDTO> partnerConfig, @NotNull List<RouteDTO> solutions) {
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter(partnerConfig, (String)"partnerConfig");
        Intrinsics.checkNotNullParameter(solutions, (String)"solutions");
        this.route = route;
        this.partnerConfig = partnerConfig;
        this.solutions = solutions;
    }

    public /* synthetic */ RoutesDTO(String string, List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 4) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(string, list, list2);
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    public final List<PartnerConfigDTO> getPartnerConfig() {
        return this.partnerConfig;
    }

    @NotNull
    public final List<RouteDTO> getSolutions() {
        return this.solutions;
    }

    @NotNull
    public final String component1() {
        return this.route;
    }

    @NotNull
    public final List<PartnerConfigDTO> component2() {
        return this.partnerConfig;
    }

    @NotNull
    public final List<RouteDTO> component3() {
        return this.solutions;
    }

    @NotNull
    public final RoutesDTO copy(@NotNull String route, @NotNull List<PartnerConfigDTO> partnerConfig, @NotNull List<RouteDTO> solutions) {
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter(partnerConfig, (String)"partnerConfig");
        Intrinsics.checkNotNullParameter(solutions, (String)"solutions");
        return new RoutesDTO(route, partnerConfig, solutions);
    }

    public static /* synthetic */ RoutesDTO copy$default(RoutesDTO routesDTO, String string, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            string = routesDTO.route;
        }
        if ((n & 2) != 0) {
            list = routesDTO.partnerConfig;
        }
        if ((n & 4) != 0) {
            list2 = routesDTO.solutions;
        }
        return routesDTO.copy(string, list, list2);
    }

    @NotNull
    public String toString() {
        return "RoutesDTO(route=" + this.route + ", partnerConfig=" + this.partnerConfig + ", solutions=" + this.solutions + ")";
    }

    public int hashCode() {
        int result2 = this.route.hashCode();
        result2 = result2 * 31 + ((Object)this.partnerConfig).hashCode();
        result2 = result2 * 31 + ((Object)this.solutions).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RoutesDTO)) {
            return false;
        }
        RoutesDTO routesDTO = (RoutesDTO)other;
        if (!Intrinsics.areEqual((Object)this.route, (Object)routesDTO.route)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.partnerConfig, routesDTO.partnerConfig)) {
            return false;
        }
        return Intrinsics.areEqual(this.solutions, routesDTO.solutions);
    }

    public RoutesDTO() {
        this(null, null, null, 7, null);
    }
}

