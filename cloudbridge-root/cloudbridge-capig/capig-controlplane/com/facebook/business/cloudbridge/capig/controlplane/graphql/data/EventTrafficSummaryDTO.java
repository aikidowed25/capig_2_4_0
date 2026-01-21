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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u001d\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0005H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventTrafficSummaryDTO;", "", "id", "", "eventNamesCount", "", "eventsCount", "(Ljava/lang/String;II)V", "getEventNamesCount", "()I", "getEventsCount", "getId", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventTrafficSummaryDTO {
    @NotNull
    private final String id;
    private final int eventNamesCount;
    private final int eventsCount;

    public EventTrafficSummaryDTO(@NotNull String id, int eventNamesCount, int eventsCount) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.eventNamesCount = eventNamesCount;
        this.eventsCount = eventsCount;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final int getEventNamesCount() {
        return this.eventNamesCount;
    }

    public final int getEventsCount() {
        return this.eventsCount;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final int component2() {
        return this.eventNamesCount;
    }

    public final int component3() {
        return this.eventsCount;
    }

    @NotNull
    public final EventTrafficSummaryDTO copy(@NotNull String id, int eventNamesCount, int eventsCount) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new EventTrafficSummaryDTO(id, eventNamesCount, eventsCount);
    }

    public static /* synthetic */ EventTrafficSummaryDTO copy$default(EventTrafficSummaryDTO eventTrafficSummaryDTO, String string, int n, int n2, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = eventTrafficSummaryDTO.id;
        }
        if ((n3 & 2) != 0) {
            n = eventTrafficSummaryDTO.eventNamesCount;
        }
        if ((n3 & 4) != 0) {
            n2 = eventTrafficSummaryDTO.eventsCount;
        }
        return eventTrafficSummaryDTO.copy(string, n, n2);
    }

    @NotNull
    public String toString() {
        return "EventTrafficSummaryDTO(id=" + this.id + ", eventNamesCount=" + this.eventNamesCount + ", eventsCount=" + this.eventsCount + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + Integer.hashCode(this.eventNamesCount);
        result = result * 31 + Integer.hashCode(this.eventsCount);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventTrafficSummaryDTO)) {
            return false;
        }
        EventTrafficSummaryDTO eventTrafficSummaryDTO = (EventTrafficSummaryDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)eventTrafficSummaryDTO.id)) {
            return false;
        }
        if (this.eventNamesCount != eventTrafficSummaryDTO.eventNamesCount) {
            return false;
        }
        return this.eventsCount == eventTrafficSummaryDTO.eventsCount;
    }
}

