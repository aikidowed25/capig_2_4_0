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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationActivityDTO;", "", "dataDestinationId", "", "totalEventsPublished", "", "(Ljava/lang/String;J)V", "getDataDestinationId", "()Ljava/lang/String;", "getTotalEventsPublished", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationActivityDTO {
    @NotNull
    private final String dataDestinationId;
    private final long totalEventsPublished;

    public DataDestinationActivityDTO(@NotNull String dataDestinationId, long totalEventsPublished) {
        Intrinsics.checkNotNullParameter((Object)dataDestinationId, (String)"dataDestinationId");
        this.dataDestinationId = dataDestinationId;
        this.totalEventsPublished = totalEventsPublished;
    }

    @NotNull
    public final String getDataDestinationId() {
        return this.dataDestinationId;
    }

    public final long getTotalEventsPublished() {
        return this.totalEventsPublished;
    }

    @NotNull
    public final String component1() {
        return this.dataDestinationId;
    }

    public final long component2() {
        return this.totalEventsPublished;
    }

    @NotNull
    public final DataDestinationActivityDTO copy(@NotNull String dataDestinationId, long totalEventsPublished) {
        Intrinsics.checkNotNullParameter((Object)dataDestinationId, (String)"dataDestinationId");
        return new DataDestinationActivityDTO(dataDestinationId, totalEventsPublished);
    }

    public static /* synthetic */ DataDestinationActivityDTO copy$default(DataDestinationActivityDTO dataDestinationActivityDTO, String string, long l, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataDestinationActivityDTO.dataDestinationId;
        }
        if ((n & 2) != 0) {
            l = dataDestinationActivityDTO.totalEventsPublished;
        }
        return dataDestinationActivityDTO.copy(string, l);
    }

    @NotNull
    public String toString() {
        return "DataDestinationActivityDTO(dataDestinationId=" + this.dataDestinationId + ", totalEventsPublished=" + this.totalEventsPublished + ")";
    }

    public int hashCode() {
        int result = this.dataDestinationId.hashCode();
        result = result * 31 + Long.hashCode(this.totalEventsPublished);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationActivityDTO)) {
            return false;
        }
        DataDestinationActivityDTO dataDestinationActivityDTO = (DataDestinationActivityDTO)other;
        if (!Intrinsics.areEqual((Object)this.dataDestinationId, (Object)dataDestinationActivityDTO.dataDestinationId)) {
            return false;
        }
        return this.totalEventsPublished == dataDestinationActivityDTO.totalEventsPublished;
    }
}

