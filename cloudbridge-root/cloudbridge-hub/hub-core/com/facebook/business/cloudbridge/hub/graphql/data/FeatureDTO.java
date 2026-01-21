/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0015\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0013\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0007H\u00c6\u0003JB\u0010\u0018\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\b\u001a\u00020\u0007H\u00c6\u0001\u00a2\u0006\u0002\u0010\u0019J\u0013\u0010\u001a\u001a\u00020\u00072\b\u0010\u001b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001c\u001a\u00020\u001dH\u00d6\u0001J\t\u0010\u001e\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\b\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0010R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0010\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/FeatureDTO;", "", "featureCode", "", "route", "readableName", "active", "", "availableForST", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)V", "getActive", "()Ljava/lang/Boolean;", "Ljava/lang/Boolean;", "getAvailableForST", "()Z", "getFeatureCode", "()Ljava/lang/String;", "getReadableName", "getRoute", "component1", "component2", "component3", "component4", "component5", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Z)Lcom/facebook/business/cloudbridge/hub/graphql/data/FeatureDTO;", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class FeatureDTO {
    @NotNull
    private final String featureCode;
    @NotNull
    private final String route;
    @NotNull
    private final String readableName;
    @Nullable
    private final Boolean active;
    private final boolean availableForST;

    public FeatureDTO(@JsonProperty(value="featureCode") @NotNull String featureCode, @JsonProperty(value="route") @NotNull String route, @JsonProperty(value="readableName") @NotNull String readableName, @JsonProperty(value="active") @Nullable Boolean active, @JsonProperty(value="availableForST") boolean availableForST) {
        Intrinsics.checkNotNullParameter((Object)featureCode, (String)"featureCode");
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter((Object)readableName, (String)"readableName");
        this.featureCode = featureCode;
        this.route = route;
        this.readableName = readableName;
        this.active = active;
        this.availableForST = availableForST;
    }

    public /* synthetic */ FeatureDTO(String string, String string2, String string3, Boolean bl, boolean bl2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            bl2 = true;
        }
        this(string, string2, string3, bl, bl2);
    }

    @NotNull
    public final String getFeatureCode() {
        return this.featureCode;
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    public final String getReadableName() {
        return this.readableName;
    }

    @Nullable
    public final Boolean getActive() {
        return this.active;
    }

    public final boolean getAvailableForST() {
        return this.availableForST;
    }

    @NotNull
    public final String component1() {
        return this.featureCode;
    }

    @NotNull
    public final String component2() {
        return this.route;
    }

    @NotNull
    public final String component3() {
        return this.readableName;
    }

    @Nullable
    public final Boolean component4() {
        return this.active;
    }

    public final boolean component5() {
        return this.availableForST;
    }

    @NotNull
    public final FeatureDTO copy(@JsonProperty(value="featureCode") @NotNull String featureCode, @JsonProperty(value="route") @NotNull String route, @JsonProperty(value="readableName") @NotNull String readableName, @JsonProperty(value="active") @Nullable Boolean active, @JsonProperty(value="availableForST") boolean availableForST) {
        Intrinsics.checkNotNullParameter((Object)featureCode, (String)"featureCode");
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter((Object)readableName, (String)"readableName");
        return new FeatureDTO(featureCode, route, readableName, active, availableForST);
    }

    public static /* synthetic */ FeatureDTO copy$default(FeatureDTO featureDTO, String string, String string2, String string3, Boolean bl, boolean bl2, int n, Object object) {
        if ((n & 1) != 0) {
            string = featureDTO.featureCode;
        }
        if ((n & 2) != 0) {
            string2 = featureDTO.route;
        }
        if ((n & 4) != 0) {
            string3 = featureDTO.readableName;
        }
        if ((n & 8) != 0) {
            bl = featureDTO.active;
        }
        if ((n & 0x10) != 0) {
            bl2 = featureDTO.availableForST;
        }
        return featureDTO.copy(string, string2, string3, bl, bl2);
    }

    @NotNull
    public String toString() {
        return "FeatureDTO(featureCode=" + this.featureCode + ", route=" + this.route + ", readableName=" + this.readableName + ", active=" + this.active + ", availableForST=" + this.availableForST + ")";
    }

    public int hashCode() {
        int result2 = this.featureCode.hashCode();
        result2 = result2 * 31 + this.route.hashCode();
        result2 = result2 * 31 + this.readableName.hashCode();
        result2 = result2 * 31 + (this.active == null ? 0 : ((Object)this.active).hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.availableForST);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof FeatureDTO)) {
            return false;
        }
        FeatureDTO featureDTO = (FeatureDTO)other;
        if (!Intrinsics.areEqual((Object)this.featureCode, (Object)featureDTO.featureCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.route, (Object)featureDTO.route)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.readableName, (Object)featureDTO.readableName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.active, (Object)featureDTO.active)) {
            return false;
        }
        return this.availableForST == featureDTO.availableForST;
    }
}

