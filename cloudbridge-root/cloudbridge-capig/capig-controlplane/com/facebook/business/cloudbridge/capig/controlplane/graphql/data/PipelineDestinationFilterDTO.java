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

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0010\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B+\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\u0002\u0010\tJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0013\u001a\u00020\u0006H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0003J7\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\bH\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00062\b\u0010\u0017\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0018\u001a\u00020\u0019H\u00d6\u0001J\t\u0010\u001a\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00030\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00a8\u0006\u001b"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDestinationFilterDTO;", "", "id", "", "destinationId", "destinationFilterStatus", "", "destinationFilterBlockedEventTypes", "", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;)V", "getDestinationFilterBlockedEventTypes", "()Ljava/util/List;", "getDestinationFilterStatus", "()Z", "getDestinationId", "()Ljava/lang/String;", "getId", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineDestinationFilterDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String destinationId;
    private final boolean destinationFilterStatus;
    @NotNull
    private final List<String> destinationFilterBlockedEventTypes;

    public PipelineDestinationFilterDTO(@NotNull String id, @NotNull String destinationId, boolean destinationFilterStatus, @NotNull List<String> destinationFilterBlockedEventTypes) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Intrinsics.checkNotNullParameter(destinationFilterBlockedEventTypes, (String)"destinationFilterBlockedEventTypes");
        this.id = id;
        this.destinationId = destinationId;
        this.destinationFilterStatus = destinationFilterStatus;
        this.destinationFilterBlockedEventTypes = destinationFilterBlockedEventTypes;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getDestinationId() {
        return this.destinationId;
    }

    public final boolean getDestinationFilterStatus() {
        return this.destinationFilterStatus;
    }

    @NotNull
    public final List<String> getDestinationFilterBlockedEventTypes() {
        return this.destinationFilterBlockedEventTypes;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.destinationId;
    }

    public final boolean component3() {
        return this.destinationFilterStatus;
    }

    @NotNull
    public final List<String> component4() {
        return this.destinationFilterBlockedEventTypes;
    }

    @NotNull
    public final PipelineDestinationFilterDTO copy(@NotNull String id, @NotNull String destinationId, boolean destinationFilterStatus, @NotNull List<String> destinationFilterBlockedEventTypes) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)destinationId, (String)"destinationId");
        Intrinsics.checkNotNullParameter(destinationFilterBlockedEventTypes, (String)"destinationFilterBlockedEventTypes");
        return new PipelineDestinationFilterDTO(id, destinationId, destinationFilterStatus, destinationFilterBlockedEventTypes);
    }

    public static /* synthetic */ PipelineDestinationFilterDTO copy$default(PipelineDestinationFilterDTO pipelineDestinationFilterDTO, String string, String string2, boolean bl, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineDestinationFilterDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = pipelineDestinationFilterDTO.destinationId;
        }
        if ((n & 4) != 0) {
            bl = pipelineDestinationFilterDTO.destinationFilterStatus;
        }
        if ((n & 8) != 0) {
            list = pipelineDestinationFilterDTO.destinationFilterBlockedEventTypes;
        }
        return pipelineDestinationFilterDTO.copy(string, string2, bl, list);
    }

    @NotNull
    public String toString() {
        return "PipelineDestinationFilterDTO(id=" + this.id + ", destinationId=" + this.destinationId + ", destinationFilterStatus=" + this.destinationFilterStatus + ", destinationFilterBlockedEventTypes=" + this.destinationFilterBlockedEventTypes + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.destinationId.hashCode();
        result = result * 31 + Boolean.hashCode(this.destinationFilterStatus);
        result = result * 31 + ((Object)this.destinationFilterBlockedEventTypes).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineDestinationFilterDTO)) {
            return false;
        }
        PipelineDestinationFilterDTO pipelineDestinationFilterDTO = (PipelineDestinationFilterDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)pipelineDestinationFilterDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.destinationId, (Object)pipelineDestinationFilterDTO.destinationId)) {
            return false;
        }
        if (this.destinationFilterStatus != pipelineDestinationFilterDTO.destinationFilterStatus) {
            return false;
        }
        return Intrinsics.areEqual(this.destinationFilterBlockedEventTypes, pipelineDestinationFilterDTO.destinationFilterBlockedEventTypes);
    }
}

