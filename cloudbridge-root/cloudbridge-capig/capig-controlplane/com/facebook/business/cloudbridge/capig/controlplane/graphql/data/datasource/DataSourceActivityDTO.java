/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceActivityDTO;", "", "dataSourceId", "", "totalEventsReceived", "", "(Ljava/lang/String;J)V", "getDataSourceId", "()Ljava/lang/String;", "getTotalEventsReceived", "()J", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataSourceActivityDTO {
    @NotNull
    private final String dataSourceId;
    private final long totalEventsReceived;

    public DataSourceActivityDTO(@NotNull String dataSourceId, long totalEventsReceived) {
        Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
        this.dataSourceId = dataSourceId;
        this.totalEventsReceived = totalEventsReceived;
    }

    @NotNull
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    public final long getTotalEventsReceived() {
        return this.totalEventsReceived;
    }

    @NotNull
    public final String component1() {
        return this.dataSourceId;
    }

    public final long component2() {
        return this.totalEventsReceived;
    }

    @NotNull
    public final DataSourceActivityDTO copy(@NotNull String dataSourceId, long totalEventsReceived) {
        Intrinsics.checkNotNullParameter((Object)dataSourceId, (String)"dataSourceId");
        return new DataSourceActivityDTO(dataSourceId, totalEventsReceived);
    }

    public static /* synthetic */ DataSourceActivityDTO copy$default(DataSourceActivityDTO dataSourceActivityDTO, String string, long l, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataSourceActivityDTO.dataSourceId;
        }
        if ((n & 2) != 0) {
            l = dataSourceActivityDTO.totalEventsReceived;
        }
        return dataSourceActivityDTO.copy(string, l);
    }

    @NotNull
    public String toString() {
        return "DataSourceActivityDTO(dataSourceId=" + this.dataSourceId + ", totalEventsReceived=" + this.totalEventsReceived + ")";
    }

    public int hashCode() {
        int result = this.dataSourceId.hashCode();
        result = result * 31 + Long.hashCode(this.totalEventsReceived);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourceActivityDTO)) {
            return false;
        }
        DataSourceActivityDTO dataSourceActivityDTO = (DataSourceActivityDTO)other;
        if (!Intrinsics.areEqual((Object)this.dataSourceId, (Object)dataSourceActivityDTO.dataSourceId)) {
            return false;
        }
        return this.totalEventsReceived == dataSourceActivityDTO.totalEventsReceived;
    }
}

