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
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.hub.graphql.data.FeatureDTO;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B3\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0010\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J7\u0010\u0014\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0001J\u0013\u0010\u0015\u001a\u00020\u00162\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\r\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/RouteDTO;", "", "route", "", "solutionCode", "readableName", "features", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/FeatureDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getFeatures", "()Ljava/util/List;", "getReadableName", "()Ljava/lang/String;", "getRoute", "getSolutionCode", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class RouteDTO {
    @NotNull
    private final String route;
    @NotNull
    private final String solutionCode;
    @NotNull
    private final String readableName;
    @NotNull
    private final List<FeatureDTO> features;

    public RouteDTO(@JsonProperty(value="route") @NotNull String route, @JsonProperty(value="solutionCode") @NotNull String solutionCode, @JsonProperty(value="readableName") @NotNull String readableName, @JsonProperty(value="features") @NotNull List<FeatureDTO> features) {
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter((Object)solutionCode, (String)"solutionCode");
        Intrinsics.checkNotNullParameter((Object)readableName, (String)"readableName");
        Intrinsics.checkNotNullParameter(features, (String)"features");
        this.route = route;
        this.solutionCode = solutionCode;
        this.readableName = readableName;
        this.features = features;
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    public final String getSolutionCode() {
        return this.solutionCode;
    }

    @NotNull
    public final String getReadableName() {
        return this.readableName;
    }

    @NotNull
    public final List<FeatureDTO> getFeatures() {
        return this.features;
    }

    @NotNull
    public final String component1() {
        return this.route;
    }

    @NotNull
    public final String component2() {
        return this.solutionCode;
    }

    @NotNull
    public final String component3() {
        return this.readableName;
    }

    @NotNull
    public final List<FeatureDTO> component4() {
        return this.features;
    }

    @NotNull
    public final RouteDTO copy(@JsonProperty(value="route") @NotNull String route, @JsonProperty(value="solutionCode") @NotNull String solutionCode, @JsonProperty(value="readableName") @NotNull String readableName, @JsonProperty(value="features") @NotNull List<FeatureDTO> features) {
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter((Object)solutionCode, (String)"solutionCode");
        Intrinsics.checkNotNullParameter((Object)readableName, (String)"readableName");
        Intrinsics.checkNotNullParameter(features, (String)"features");
        return new RouteDTO(route, solutionCode, readableName, features);
    }

    public static /* synthetic */ RouteDTO copy$default(RouteDTO routeDTO, String string, String string2, String string3, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = routeDTO.route;
        }
        if ((n & 2) != 0) {
            string2 = routeDTO.solutionCode;
        }
        if ((n & 4) != 0) {
            string3 = routeDTO.readableName;
        }
        if ((n & 8) != 0) {
            list = routeDTO.features;
        }
        return routeDTO.copy(string, string2, string3, list);
    }

    @NotNull
    public String toString() {
        return "RouteDTO(route=" + this.route + ", solutionCode=" + this.solutionCode + ", readableName=" + this.readableName + ", features=" + this.features + ")";
    }

    public int hashCode() {
        int result2 = this.route.hashCode();
        result2 = result2 * 31 + this.solutionCode.hashCode();
        result2 = result2 * 31 + this.readableName.hashCode();
        result2 = result2 * 31 + ((Object)this.features).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof RouteDTO)) {
            return false;
        }
        RouteDTO routeDTO = (RouteDTO)other;
        if (!Intrinsics.areEqual((Object)this.route, (Object)routeDTO.route)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.solutionCode, (Object)routeDTO.solutionCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.readableName, (Object)routeDTO.readableName)) {
            return false;
        }
        return Intrinsics.areEqual(this.features, routeDTO.features);
    }
}

