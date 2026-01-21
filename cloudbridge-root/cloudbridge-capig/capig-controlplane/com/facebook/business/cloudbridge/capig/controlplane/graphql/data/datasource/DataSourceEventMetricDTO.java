/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\r\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceEventMetricDTO;", "", "eventName", "", "totalEventsReceived", "", "lastReceived", "sourceTypes", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "(Ljava/lang/String;JJLcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;)V", "getEventName", "()Ljava/lang/String;", "getLastReceived", "()J", "getSourceTypes", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "getTotalEventsReceived", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataSourceEventMetricDTO {
    @NotNull
    private final String eventName;
    private final long totalEventsReceived;
    private final long lastReceived;
    @NotNull
    private final DataSourceType sourceTypes;

    public DataSourceEventMetricDTO(@NotNull String eventName, long totalEventsReceived, long lastReceived, @NotNull DataSourceType sourceTypes) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)sourceTypes, (String)"sourceTypes");
        this.eventName = eventName;
        this.totalEventsReceived = totalEventsReceived;
        this.lastReceived = lastReceived;
        this.sourceTypes = sourceTypes;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final long getTotalEventsReceived() {
        return this.totalEventsReceived;
    }

    public final long getLastReceived() {
        return this.lastReceived;
    }

    @NotNull
    public final DataSourceType getSourceTypes() {
        return this.sourceTypes;
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    public final long component2() {
        return this.totalEventsReceived;
    }

    public final long component3() {
        return this.lastReceived;
    }

    @NotNull
    public final DataSourceType component4() {
        return this.sourceTypes;
    }

    @NotNull
    public final DataSourceEventMetricDTO copy(@NotNull String eventName, long totalEventsReceived, long lastReceived, @NotNull DataSourceType sourceTypes) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)sourceTypes, (String)"sourceTypes");
        return new DataSourceEventMetricDTO(eventName, totalEventsReceived, lastReceived, sourceTypes);
    }

    public static /* synthetic */ DataSourceEventMetricDTO copy$default(DataSourceEventMetricDTO dataSourceEventMetricDTO, String string, long l, long l2, DataSourceType dataSourceType, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataSourceEventMetricDTO.eventName;
        }
        if ((n & 2) != 0) {
            l = dataSourceEventMetricDTO.totalEventsReceived;
        }
        if ((n & 4) != 0) {
            l2 = dataSourceEventMetricDTO.lastReceived;
        }
        if ((n & 8) != 0) {
            dataSourceType = dataSourceEventMetricDTO.sourceTypes;
        }
        return dataSourceEventMetricDTO.copy(string, l, l2, dataSourceType);
    }

    @NotNull
    public String toString() {
        return "DataSourceEventMetricDTO(eventName=" + this.eventName + ", totalEventsReceived=" + this.totalEventsReceived + ", lastReceived=" + this.lastReceived + ", sourceTypes=" + this.sourceTypes + ")";
    }

    public int hashCode() {
        int result = this.eventName.hashCode();
        result = result * 31 + Long.hashCode(this.totalEventsReceived);
        result = result * 31 + Long.hashCode(this.lastReceived);
        result = result * 31 + this.sourceTypes.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourceEventMetricDTO)) {
            return false;
        }
        DataSourceEventMetricDTO dataSourceEventMetricDTO = (DataSourceEventMetricDTO)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)dataSourceEventMetricDTO.eventName)) {
            return false;
        }
        if (this.totalEventsReceived != dataSourceEventMetricDTO.totalEventsReceived) {
            return false;
        }
        if (this.lastReceived != dataSourceEventMetricDTO.lastReceived) {
            return false;
        }
        return this.sourceTypes == dataSourceEventMetricDTO.sourceTypes;
    }
}

