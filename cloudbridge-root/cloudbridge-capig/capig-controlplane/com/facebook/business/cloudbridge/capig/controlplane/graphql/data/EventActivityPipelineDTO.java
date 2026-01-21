/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLName
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLName;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@GraphQLName(value="EventActivity")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BI\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\n\u0012\u0006\u0010\f\u001a\u00020\n\u0012\u0006\u0010\r\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u001a\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u001b\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001d\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\nH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\nH\u00c6\u0003J[\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\n2\b\b\u0002\u0010\f\u001a\u00020\n2\b\b\u0002\u0010\r\u001a\u00020\nH\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\r\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0014R\u0011\u0010\f\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0014\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventActivityPipelineDTO;", "", "eventName", "", "sourceTypes", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "destinationTypes", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "totalEventsPublished", "", "lastPublished", "totalEventsReceived", "lastReceived", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;JJJJ)V", "getDestinationTypes", "()Ljava/util/List;", "getEventName", "()Ljava/lang/String;", "getLastPublished", "()J", "getLastReceived", "getSourceTypes", "getTotalEventsPublished", "getTotalEventsReceived", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventActivityPipelineDTO {
    @NotNull
    private final String eventName;
    @NotNull
    private final List<DataSourceType> sourceTypes;
    @NotNull
    private final List<DataDestinationType> destinationTypes;
    private final long totalEventsPublished;
    private final long lastPublished;
    private final long totalEventsReceived;
    private final long lastReceived;

    public EventActivityPipelineDTO(@NotNull String eventName, @NotNull List<? extends DataSourceType> sourceTypes, @NotNull List<? extends DataDestinationType> destinationTypes, long totalEventsPublished, long lastPublished, long totalEventsReceived, long lastReceived) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter(sourceTypes, (String)"sourceTypes");
        Intrinsics.checkNotNullParameter(destinationTypes, (String)"destinationTypes");
        this.eventName = eventName;
        this.sourceTypes = sourceTypes;
        this.destinationTypes = destinationTypes;
        this.totalEventsPublished = totalEventsPublished;
        this.lastPublished = lastPublished;
        this.totalEventsReceived = totalEventsReceived;
        this.lastReceived = lastReceived;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final List<DataSourceType> getSourceTypes() {
        return this.sourceTypes;
    }

    @NotNull
    public final List<DataDestinationType> getDestinationTypes() {
        return this.destinationTypes;
    }

    public final long getTotalEventsPublished() {
        return this.totalEventsPublished;
    }

    public final long getLastPublished() {
        return this.lastPublished;
    }

    public final long getTotalEventsReceived() {
        return this.totalEventsReceived;
    }

    public final long getLastReceived() {
        return this.lastReceived;
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    @NotNull
    public final List<DataSourceType> component2() {
        return this.sourceTypes;
    }

    @NotNull
    public final List<DataDestinationType> component3() {
        return this.destinationTypes;
    }

    public final long component4() {
        return this.totalEventsPublished;
    }

    public final long component5() {
        return this.lastPublished;
    }

    public final long component6() {
        return this.totalEventsReceived;
    }

    public final long component7() {
        return this.lastReceived;
    }

    @NotNull
    public final EventActivityPipelineDTO copy(@NotNull String eventName, @NotNull List<? extends DataSourceType> sourceTypes, @NotNull List<? extends DataDestinationType> destinationTypes, long totalEventsPublished, long lastPublished, long totalEventsReceived, long lastReceived) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter(sourceTypes, (String)"sourceTypes");
        Intrinsics.checkNotNullParameter(destinationTypes, (String)"destinationTypes");
        return new EventActivityPipelineDTO(eventName, sourceTypes, destinationTypes, totalEventsPublished, lastPublished, totalEventsReceived, lastReceived);
    }

    public static /* synthetic */ EventActivityPipelineDTO copy$default(EventActivityPipelineDTO eventActivityPipelineDTO, String string, List list, List list2, long l, long l2, long l3, long l4, int n, Object object) {
        if ((n & 1) != 0) {
            string = eventActivityPipelineDTO.eventName;
        }
        if ((n & 2) != 0) {
            list = eventActivityPipelineDTO.sourceTypes;
        }
        if ((n & 4) != 0) {
            list2 = eventActivityPipelineDTO.destinationTypes;
        }
        if ((n & 8) != 0) {
            l = eventActivityPipelineDTO.totalEventsPublished;
        }
        if ((n & 0x10) != 0) {
            l2 = eventActivityPipelineDTO.lastPublished;
        }
        if ((n & 0x20) != 0) {
            l3 = eventActivityPipelineDTO.totalEventsReceived;
        }
        if ((n & 0x40) != 0) {
            l4 = eventActivityPipelineDTO.lastReceived;
        }
        return eventActivityPipelineDTO.copy(string, list, list2, l, l2, l3, l4);
    }

    @NotNull
    public String toString() {
        return "EventActivityPipelineDTO(eventName=" + this.eventName + ", sourceTypes=" + this.sourceTypes + ", destinationTypes=" + this.destinationTypes + ", totalEventsPublished=" + this.totalEventsPublished + ", lastPublished=" + this.lastPublished + ", totalEventsReceived=" + this.totalEventsReceived + ", lastReceived=" + this.lastReceived + ")";
    }

    public int hashCode() {
        int result = this.eventName.hashCode();
        result = result * 31 + ((Object)this.sourceTypes).hashCode();
        result = result * 31 + ((Object)this.destinationTypes).hashCode();
        result = result * 31 + Long.hashCode(this.totalEventsPublished);
        result = result * 31 + Long.hashCode(this.lastPublished);
        result = result * 31 + Long.hashCode(this.totalEventsReceived);
        result = result * 31 + Long.hashCode(this.lastReceived);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventActivityPipelineDTO)) {
            return false;
        }
        EventActivityPipelineDTO eventActivityPipelineDTO = (EventActivityPipelineDTO)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)eventActivityPipelineDTO.eventName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sourceTypes, eventActivityPipelineDTO.sourceTypes)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.destinationTypes, eventActivityPipelineDTO.destinationTypes)) {
            return false;
        }
        if (this.totalEventsPublished != eventActivityPipelineDTO.totalEventsPublished) {
            return false;
        }
        if (this.lastPublished != eventActivityPipelineDTO.lastPublished) {
            return false;
        }
        if (this.totalEventsReceived != eventActivityPipelineDTO.totalEventsReceived) {
            return false;
        }
        return this.lastReceived == eventActivityPipelineDTO.lastReceived;
    }
}

