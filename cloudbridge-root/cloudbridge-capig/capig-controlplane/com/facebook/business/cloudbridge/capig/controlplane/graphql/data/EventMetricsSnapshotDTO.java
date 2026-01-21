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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.ConversionsApiPublishSummaryDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DomainActivityDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventActivityDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventTrafficSummaryDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t\u0012\f\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0007H\u00c6\u0003J\u000f\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\n0\tH\u00c6\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0003JG\u0010\u001e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00072\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\t2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\tH\u00c6\u0001J\u0013\u0010\u001f\u001a\u00020 2\b\u0010!\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\"\u001a\u00020#H\u00d6\u0001J\t\u0010$\u001a\u00020\u0003H\u00d6\u0001R \u0010\b\u001a\b\u0012\u0004\u0012\u00020\n0\tX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\u000f\"\u0004\b\u0010\u0010\u0011R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\f0\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018\u00a8\u0006%"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventMetricsSnapshotDTO;", "", "id", "", "incoming", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventTrafficSummaryDTO;", "outgoing", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConversionsApiPublishSummaryDTO;", "activity", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventActivityDTO;", "domainActivity", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DomainActivityDTO;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventTrafficSummaryDTO;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConversionsApiPublishSummaryDTO;Ljava/util/List;Ljava/util/List;)V", "getActivity", "()Ljava/util/List;", "setActivity", "(Ljava/util/List;)V", "getDomainActivity", "getId", "()Ljava/lang/String;", "getIncoming", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventTrafficSummaryDTO;", "getOutgoing", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConversionsApiPublishSummaryDTO;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class EventMetricsSnapshotDTO {
    @NotNull
    private final String id;
    @NotNull
    private final EventTrafficSummaryDTO incoming;
    @NotNull
    private final ConversionsApiPublishSummaryDTO outgoing;
    @NotNull
    private List<EventActivityDTO> activity;
    @NotNull
    private final List<DomainActivityDTO> domainActivity;

    public EventMetricsSnapshotDTO(@NotNull String id, @NotNull EventTrafficSummaryDTO incoming, @NotNull ConversionsApiPublishSummaryDTO outgoing, @NotNull List<EventActivityDTO> activity, @NotNull List<DomainActivityDTO> domainActivity) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)incoming, (String)"incoming");
        Intrinsics.checkNotNullParameter((Object)outgoing, (String)"outgoing");
        Intrinsics.checkNotNullParameter(activity, (String)"activity");
        Intrinsics.checkNotNullParameter(domainActivity, (String)"domainActivity");
        this.id = id;
        this.incoming = incoming;
        this.outgoing = outgoing;
        this.activity = activity;
        this.domainActivity = domainActivity;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final EventTrafficSummaryDTO getIncoming() {
        return this.incoming;
    }

    @NotNull
    public final ConversionsApiPublishSummaryDTO getOutgoing() {
        return this.outgoing;
    }

    @NotNull
    public final List<EventActivityDTO> getActivity() {
        return this.activity;
    }

    public final void setActivity(@NotNull List<EventActivityDTO> list) {
        Intrinsics.checkNotNullParameter(list, (String)"<set-?>");
        this.activity = list;
    }

    @NotNull
    public final List<DomainActivityDTO> getDomainActivity() {
        return this.domainActivity;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final EventTrafficSummaryDTO component2() {
        return this.incoming;
    }

    @NotNull
    public final ConversionsApiPublishSummaryDTO component3() {
        return this.outgoing;
    }

    @NotNull
    public final List<EventActivityDTO> component4() {
        return this.activity;
    }

    @NotNull
    public final List<DomainActivityDTO> component5() {
        return this.domainActivity;
    }

    @NotNull
    public final EventMetricsSnapshotDTO copy(@NotNull String id, @NotNull EventTrafficSummaryDTO incoming, @NotNull ConversionsApiPublishSummaryDTO outgoing, @NotNull List<EventActivityDTO> activity, @NotNull List<DomainActivityDTO> domainActivity) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)incoming, (String)"incoming");
        Intrinsics.checkNotNullParameter((Object)outgoing, (String)"outgoing");
        Intrinsics.checkNotNullParameter(activity, (String)"activity");
        Intrinsics.checkNotNullParameter(domainActivity, (String)"domainActivity");
        return new EventMetricsSnapshotDTO(id, incoming, outgoing, activity, domainActivity);
    }

    public static /* synthetic */ EventMetricsSnapshotDTO copy$default(EventMetricsSnapshotDTO eventMetricsSnapshotDTO, String string, EventTrafficSummaryDTO eventTrafficSummaryDTO, ConversionsApiPublishSummaryDTO conversionsApiPublishSummaryDTO, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            string = eventMetricsSnapshotDTO.id;
        }
        if ((n & 2) != 0) {
            eventTrafficSummaryDTO = eventMetricsSnapshotDTO.incoming;
        }
        if ((n & 4) != 0) {
            conversionsApiPublishSummaryDTO = eventMetricsSnapshotDTO.outgoing;
        }
        if ((n & 8) != 0) {
            list = eventMetricsSnapshotDTO.activity;
        }
        if ((n & 0x10) != 0) {
            list2 = eventMetricsSnapshotDTO.domainActivity;
        }
        return eventMetricsSnapshotDTO.copy(string, eventTrafficSummaryDTO, conversionsApiPublishSummaryDTO, list, list2);
    }

    @NotNull
    public String toString() {
        return "EventMetricsSnapshotDTO(id=" + this.id + ", incoming=" + this.incoming + ", outgoing=" + this.outgoing + ", activity=" + this.activity + ", domainActivity=" + this.domainActivity + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.incoming.hashCode();
        result = result * 31 + this.outgoing.hashCode();
        result = result * 31 + ((Object)this.activity).hashCode();
        result = result * 31 + ((Object)this.domainActivity).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof EventMetricsSnapshotDTO)) {
            return false;
        }
        EventMetricsSnapshotDTO eventMetricsSnapshotDTO = (EventMetricsSnapshotDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)eventMetricsSnapshotDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.incoming, (Object)eventMetricsSnapshotDTO.incoming)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.outgoing, (Object)eventMetricsSnapshotDTO.outgoing)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.activity, eventMetricsSnapshotDTO.activity)) {
            return false;
        }
        return Intrinsics.areEqual(this.domainActivity, eventMetricsSnapshotDTO.domainActivity);
    }
}

