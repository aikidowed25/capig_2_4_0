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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u0007\n\u0002\b\u000e\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u0014\u001a\u00020\bH\u00c6\u0003J1\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00052\b\b\u0002\u0010\u0007\u001a\u00020\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u000bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/ConversionsApiPublishSummaryDTO;", "", "id", "", "eventNamesCount", "", "eventsCount", "publishSuccessRate", "", "(Ljava/lang/String;IIF)V", "getEventNamesCount", "()I", "getEventsCount", "getId", "()Ljava/lang/String;", "getPublishSuccessRate", "()F", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class ConversionsApiPublishSummaryDTO {
    @NotNull
    private final String id;
    private final int eventNamesCount;
    private final int eventsCount;
    private final float publishSuccessRate;

    public ConversionsApiPublishSummaryDTO(@NotNull String id, int eventNamesCount, int eventsCount, float publishSuccessRate) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.eventNamesCount = eventNamesCount;
        this.eventsCount = eventsCount;
        this.publishSuccessRate = publishSuccessRate;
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

    public final float getPublishSuccessRate() {
        return this.publishSuccessRate;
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

    public final float component4() {
        return this.publishSuccessRate;
    }

    @NotNull
    public final ConversionsApiPublishSummaryDTO copy(@NotNull String id, int eventNamesCount, int eventsCount, float publishSuccessRate) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new ConversionsApiPublishSummaryDTO(id, eventNamesCount, eventsCount, publishSuccessRate);
    }

    public static /* synthetic */ ConversionsApiPublishSummaryDTO copy$default(ConversionsApiPublishSummaryDTO conversionsApiPublishSummaryDTO, String string, int n, int n2, float f, int n3, Object object) {
        if ((n3 & 1) != 0) {
            string = conversionsApiPublishSummaryDTO.id;
        }
        if ((n3 & 2) != 0) {
            n = conversionsApiPublishSummaryDTO.eventNamesCount;
        }
        if ((n3 & 4) != 0) {
            n2 = conversionsApiPublishSummaryDTO.eventsCount;
        }
        if ((n3 & 8) != 0) {
            f = conversionsApiPublishSummaryDTO.publishSuccessRate;
        }
        return conversionsApiPublishSummaryDTO.copy(string, n, n2, f);
    }

    @NotNull
    public String toString() {
        return "ConversionsApiPublishSummaryDTO(id=" + this.id + ", eventNamesCount=" + this.eventNamesCount + ", eventsCount=" + this.eventsCount + ", publishSuccessRate=" + this.publishSuccessRate + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + Integer.hashCode(this.eventNamesCount);
        result = result * 31 + Integer.hashCode(this.eventsCount);
        result = result * 31 + Float.hashCode(this.publishSuccessRate);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConversionsApiPublishSummaryDTO)) {
            return false;
        }
        ConversionsApiPublishSummaryDTO conversionsApiPublishSummaryDTO = (ConversionsApiPublishSummaryDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)conversionsApiPublishSummaryDTO.id)) {
            return false;
        }
        if (this.eventNamesCount != conversionsApiPublishSummaryDTO.eventNamesCount) {
            return false;
        }
        if (this.eventsCount != conversionsApiPublishSummaryDTO.eventsCount) {
            return false;
        }
        return Float.compare(this.publishSuccessRate, conversionsApiPublishSummaryDTO.publishSuccessRate) == 0;
    }
}

