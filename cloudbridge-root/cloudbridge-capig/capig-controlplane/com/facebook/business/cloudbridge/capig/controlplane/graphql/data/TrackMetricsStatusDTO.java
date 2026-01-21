/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000b\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\r\u001a\u00020\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\t\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/TrackMetricsStatusDTO;", "", "id", "", "isEnabled", "", "(Ljava/lang/String;Z)V", "getId", "()Ljava/lang/String;", "()Z", "component1", "component2", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class TrackMetricsStatusDTO {
    @NotNull
    private final String id;
    private final boolean isEnabled;

    public TrackMetricsStatusDTO(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="isEnabled") boolean isEnabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        this.id = id;
        this.isEnabled = isEnabled;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    public final boolean isEnabled() {
        return this.isEnabled;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    public final boolean component2() {
        return this.isEnabled;
    }

    @NotNull
    public final TrackMetricsStatusDTO copy(@JsonProperty(value="id") @NotNull String id, @JsonProperty(value="isEnabled") boolean isEnabled) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        return new TrackMetricsStatusDTO(id, isEnabled);
    }

    public static /* synthetic */ TrackMetricsStatusDTO copy$default(TrackMetricsStatusDTO trackMetricsStatusDTO, String string, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            string = trackMetricsStatusDTO.id;
        }
        if ((n & 2) != 0) {
            bl = trackMetricsStatusDTO.isEnabled;
        }
        return trackMetricsStatusDTO.copy(string, bl);
    }

    @NotNull
    public String toString() {
        return "TrackMetricsStatusDTO(id=" + this.id + ", isEnabled=" + this.isEnabled + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + Boolean.hashCode(this.isEnabled);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TrackMetricsStatusDTO)) {
            return false;
        }
        TrackMetricsStatusDTO trackMetricsStatusDTO = (TrackMetricsStatusDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)trackMetricsStatusDTO.id)) {
            return false;
        }
        return this.isEnabled == trackMetricsStatusDTO.isEnabled;
    }
}

