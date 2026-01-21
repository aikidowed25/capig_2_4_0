/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventFilterDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u000f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u0019\u0010\t\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001J\u0013\u0010\n\u001a\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\r\u001a\u00020\u000eH\u00d6\u0001J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001R\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterConnectionDTO;", "", "nodes", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventFilterDTO;", "(Ljava/util/List;)V", "getNodes", "()Ljava/util/List;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventFilterConnectionDTO {
    @NotNull
    private final List<EventFilterDTO> nodes;

    public EventFilterConnectionDTO(@NotNull List<EventFilterDTO> nodes) {
        Intrinsics.checkNotNullParameter(nodes, (String)"nodes");
        this.nodes = nodes;
    }

    public /* synthetic */ EventFilterConnectionDTO(List list, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            list = CollectionsKt.emptyList();
        }
        this(list);
    }

    @NotNull
    public final List<EventFilterDTO> getNodes() {
        return this.nodes;
    }

    @NotNull
    public final List<EventFilterDTO> component1() {
        return this.nodes;
    }

    @NotNull
    public final EventFilterConnectionDTO copy(@NotNull List<EventFilterDTO> nodes) {
        Intrinsics.checkNotNullParameter(nodes, (String)"nodes");
        return new EventFilterConnectionDTO(nodes);
    }

    public static /* synthetic */ EventFilterConnectionDTO copy$default(EventFilterConnectionDTO eventFilterConnectionDTO, List list, int n, Object object) {
        if ((n & 1) != 0) {
            list = eventFilterConnectionDTO.nodes;
        }
        return eventFilterConnectionDTO.copy(list);
    }

    @NotNull
    public String toString() {
        return "EventFilterConnectionDTO(nodes=" + this.nodes + ")";
    }

    public int hashCode() {
        return ((Object)this.nodes).hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventFilterConnectionDTO)) {
            return false;
        }
        EventFilterConnectionDTO eventFilterConnectionDTO = (EventFilterConnectionDTO)other;
        return Intrinsics.areEqual(this.nodes, eventFilterConnectionDTO.nodes);
    }

    public EventFilterConnectionDTO() {
        this(null, 1, null);
    }
}

