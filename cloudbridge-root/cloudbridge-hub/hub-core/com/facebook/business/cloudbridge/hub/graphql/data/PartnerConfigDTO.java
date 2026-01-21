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

import com.facebook.business.cloudbridge.hub.graphql.data.FeatureDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J-\u0010\u0011\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0001J\u0013\u0010\u0012\u001a\u00020\u00132\b\u0010\u0014\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0015\u001a\u00020\u0016H\u00d6\u0001J\t\u0010\u0017\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\n\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/PartnerConfigDTO;", "", "route", "", "configCode", "features", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/FeatureDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getConfigCode", "()Ljava/lang/String;", "getFeatures", "()Ljava/util/List;", "getRoute", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerConfigDTO {
    @NotNull
    private final String route;
    @NotNull
    private final String configCode;
    @NotNull
    private final List<FeatureDTO> features;

    public PartnerConfigDTO(@NotNull String route, @NotNull String configCode, @NotNull List<FeatureDTO> features) {
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter((Object)configCode, (String)"configCode");
        Intrinsics.checkNotNullParameter(features, (String)"features");
        this.route = route;
        this.configCode = configCode;
        this.features = features;
    }

    @NotNull
    public final String getRoute() {
        return this.route;
    }

    @NotNull
    public final String getConfigCode() {
        return this.configCode;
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
        return this.configCode;
    }

    @NotNull
    public final List<FeatureDTO> component3() {
        return this.features;
    }

    @NotNull
    public final PartnerConfigDTO copy(@NotNull String route, @NotNull String configCode, @NotNull List<FeatureDTO> features) {
        Intrinsics.checkNotNullParameter((Object)route, (String)"route");
        Intrinsics.checkNotNullParameter((Object)configCode, (String)"configCode");
        Intrinsics.checkNotNullParameter(features, (String)"features");
        return new PartnerConfigDTO(route, configCode, features);
    }

    public static /* synthetic */ PartnerConfigDTO copy$default(PartnerConfigDTO partnerConfigDTO, String string, String string2, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = partnerConfigDTO.route;
        }
        if ((n & 2) != 0) {
            string2 = partnerConfigDTO.configCode;
        }
        if ((n & 4) != 0) {
            list = partnerConfigDTO.features;
        }
        return partnerConfigDTO.copy(string, string2, list);
    }

    @NotNull
    public String toString() {
        return "PartnerConfigDTO(route=" + this.route + ", configCode=" + this.configCode + ", features=" + this.features + ")";
    }

    public int hashCode() {
        int result2 = this.route.hashCode();
        result2 = result2 * 31 + this.configCode.hashCode();
        result2 = result2 * 31 + ((Object)this.features).hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerConfigDTO)) {
            return false;
        }
        PartnerConfigDTO partnerConfigDTO = (PartnerConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.route, (Object)partnerConfigDTO.route)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.configCode, (Object)partnerConfigDTO.configCode)) {
            return false;
        }
        return Intrinsics.areEqual(this.features, partnerConfigDTO.features);
    }
}

