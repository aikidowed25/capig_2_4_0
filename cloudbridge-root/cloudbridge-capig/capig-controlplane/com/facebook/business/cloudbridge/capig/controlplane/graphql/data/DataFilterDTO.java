/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00032\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0006H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DataFilterDTO;", "", "filterStatus", "", "blockedEventTypes", "", "", "(ZLjava/util/List;)V", "getBlockedEventTypes", "()Ljava/util/List;", "getFilterStatus", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataFilterDTO {
    private final boolean filterStatus;
    @NotNull
    private final List<String> blockedEventTypes;

    public DataFilterDTO(boolean filterStatus, @NotNull List<String> blockedEventTypes) {
        Intrinsics.checkNotNullParameter(blockedEventTypes, (String)"blockedEventTypes");
        this.filterStatus = filterStatus;
        this.blockedEventTypes = blockedEventTypes;
    }

    public final boolean getFilterStatus() {
        return this.filterStatus;
    }

    @NotNull
    public final List<String> getBlockedEventTypes() {
        return this.blockedEventTypes;
    }

    public final boolean component1() {
        return this.filterStatus;
    }

    @NotNull
    public final List<String> component2() {
        return this.blockedEventTypes;
    }

    @NotNull
    public final DataFilterDTO copy(boolean filterStatus, @NotNull List<String> blockedEventTypes) {
        Intrinsics.checkNotNullParameter(blockedEventTypes, (String)"blockedEventTypes");
        return new DataFilterDTO(filterStatus, blockedEventTypes);
    }

    public static /* synthetic */ DataFilterDTO copy$default(DataFilterDTO dataFilterDTO, boolean bl, List list, int n, Object object) {
        if ((n & 1) != 0) {
            bl = dataFilterDTO.filterStatus;
        }
        if ((n & 2) != 0) {
            list = dataFilterDTO.blockedEventTypes;
        }
        return dataFilterDTO.copy(bl, list);
    }

    @NotNull
    public String toString() {
        return "DataFilterDTO(filterStatus=" + this.filterStatus + ", blockedEventTypes=" + this.blockedEventTypes + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.filterStatus);
        result = result * 31 + ((Object)this.blockedEventTypes).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataFilterDTO)) {
            return false;
        }
        DataFilterDTO dataFilterDTO = (DataFilterDTO)other;
        if (this.filterStatus != dataFilterDTO.filterStatus) {
            return false;
        }
        return Intrinsics.areEqual(this.blockedEventTypes, dataFilterDTO.blockedEventTypes);
    }
}

