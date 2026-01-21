/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0005J\u000b\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\n\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J!\u0010\u000b\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationCAPIConfigDTO;", "", "pixelId", "", "businessId", "(Ljava/lang/String;Ljava/lang/String;)V", "getBusinessId", "()Ljava/lang/String;", "getPixelId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationCAPIConfigDTO {
    @Nullable
    private final String pixelId;
    @Nullable
    private final String businessId;

    public DataDestinationCAPIConfigDTO(@Nullable String pixelId, @Nullable String businessId) {
        this.pixelId = pixelId;
        this.businessId = businessId;
    }

    @Nullable
    public final String getPixelId() {
        return this.pixelId;
    }

    @Nullable
    public final String getBusinessId() {
        return this.businessId;
    }

    @Nullable
    public final String component1() {
        return this.pixelId;
    }

    @Nullable
    public final String component2() {
        return this.businessId;
    }

    @NotNull
    public final DataDestinationCAPIConfigDTO copy(@Nullable String pixelId, @Nullable String businessId) {
        return new DataDestinationCAPIConfigDTO(pixelId, businessId);
    }

    public static /* synthetic */ DataDestinationCAPIConfigDTO copy$default(DataDestinationCAPIConfigDTO dataDestinationCAPIConfigDTO, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataDestinationCAPIConfigDTO.pixelId;
        }
        if ((n & 2) != 0) {
            string2 = dataDestinationCAPIConfigDTO.businessId;
        }
        return dataDestinationCAPIConfigDTO.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "DataDestinationCAPIConfigDTO(pixelId=" + this.pixelId + ", businessId=" + this.businessId + ")";
    }

    public int hashCode() {
        int result = this.pixelId == null ? 0 : this.pixelId.hashCode();
        result = result * 31 + (this.businessId == null ? 0 : this.businessId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationCAPIConfigDTO)) {
            return false;
        }
        DataDestinationCAPIConfigDTO dataDestinationCAPIConfigDTO = (DataDestinationCAPIConfigDTO)other;
        if (!Intrinsics.areEqual((Object)this.pixelId, (Object)dataDestinationCAPIConfigDTO.pixelId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.businessId, (Object)dataDestinationCAPIConfigDTO.businessId);
    }
}

