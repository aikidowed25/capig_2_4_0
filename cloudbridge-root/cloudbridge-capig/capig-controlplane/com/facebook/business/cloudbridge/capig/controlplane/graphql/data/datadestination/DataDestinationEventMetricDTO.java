/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationEventMetricDTO;", "", "eventName", "", "totalEventsPublished", "", "lastPublished", "destinationTypes", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "(Ljava/lang/String;JJLcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;)V", "getDestinationTypes", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "getEventName", "()Ljava/lang/String;", "getLastPublished", "()J", "getTotalEventsPublished", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationEventMetricDTO {
    @NotNull
    private final String eventName;
    private final long totalEventsPublished;
    private final long lastPublished;
    @NotNull
    private final DataDestinationType destinationTypes;

    public DataDestinationEventMetricDTO(@NotNull String eventName, long totalEventsPublished, long lastPublished, @NotNull DataDestinationType destinationTypes) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)destinationTypes, (String)"destinationTypes");
        this.eventName = eventName;
        this.totalEventsPublished = totalEventsPublished;
        this.lastPublished = lastPublished;
        this.destinationTypes = destinationTypes;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final long getTotalEventsPublished() {
        return this.totalEventsPublished;
    }

    public final long getLastPublished() {
        return this.lastPublished;
    }

    @NotNull
    public final DataDestinationType getDestinationTypes() {
        return this.destinationTypes;
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    public final long component2() {
        return this.totalEventsPublished;
    }

    public final long component3() {
        return this.lastPublished;
    }

    @NotNull
    public final DataDestinationType component4() {
        return this.destinationTypes;
    }

    @NotNull
    public final DataDestinationEventMetricDTO copy(@NotNull String eventName, long totalEventsPublished, long lastPublished, @NotNull DataDestinationType destinationTypes) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)destinationTypes, (String)"destinationTypes");
        return new DataDestinationEventMetricDTO(eventName, totalEventsPublished, lastPublished, destinationTypes);
    }

    public static /* synthetic */ DataDestinationEventMetricDTO copy$default(DataDestinationEventMetricDTO dataDestinationEventMetricDTO, String string, long l, long l2, DataDestinationType dataDestinationType, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataDestinationEventMetricDTO.eventName;
        }
        if ((n & 2) != 0) {
            l = dataDestinationEventMetricDTO.totalEventsPublished;
        }
        if ((n & 4) != 0) {
            l2 = dataDestinationEventMetricDTO.lastPublished;
        }
        if ((n & 8) != 0) {
            dataDestinationType = dataDestinationEventMetricDTO.destinationTypes;
        }
        return dataDestinationEventMetricDTO.copy(string, l, l2, dataDestinationType);
    }

    @NotNull
    public String toString() {
        return "DataDestinationEventMetricDTO(eventName=" + this.eventName + ", totalEventsPublished=" + this.totalEventsPublished + ", lastPublished=" + this.lastPublished + ", destinationTypes=" + this.destinationTypes + ")";
    }

    public int hashCode() {
        int result = this.eventName.hashCode();
        result = result * 31 + Long.hashCode(this.totalEventsPublished);
        result = result * 31 + Long.hashCode(this.lastPublished);
        result = result * 31 + this.destinationTypes.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationEventMetricDTO)) {
            return false;
        }
        DataDestinationEventMetricDTO dataDestinationEventMetricDTO = (DataDestinationEventMetricDTO)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)dataDestinationEventMetricDTO.eventName)) {
            return false;
        }
        if (this.totalEventsPublished != dataDestinationEventMetricDTO.totalEventsPublished) {
            return false;
        }
        if (this.lastPublished != dataDestinationEventMetricDTO.lastPublished) {
            return false;
        }
        return this.destinationTypes == dataDestinationEventMetricDTO.destinationTypes;
    }
}

