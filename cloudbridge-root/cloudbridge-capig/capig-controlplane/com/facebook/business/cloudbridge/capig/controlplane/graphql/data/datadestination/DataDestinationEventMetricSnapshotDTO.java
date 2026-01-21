/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationEventMetricDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u001b\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationEventMetricSnapshotDTO;", "", "id", "", "activity", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationEventMetricDTO;", "(Ljava/lang/String;Ljava/util/List;)V", "getActivity", "()Ljava/util/List;", "getId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationEventMetricSnapshotDTO {
    @NotNull
    private final String id;
    @NotNull
    private final List<DataDestinationEventMetricDTO> activity;

    public DataDestinationEventMetricSnapshotDTO(@NotNull String id, @NotNull List<DataDestinationEventMetricDTO> activity) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(activity, (String)"activity");
        this.id = id;
        this.activity = activity;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<DataDestinationEventMetricDTO> getActivity() {
        return this.activity;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final List<DataDestinationEventMetricDTO> component2() {
        return this.activity;
    }

    @NotNull
    public final DataDestinationEventMetricSnapshotDTO copy(@NotNull String id, @NotNull List<DataDestinationEventMetricDTO> activity) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(activity, (String)"activity");
        return new DataDestinationEventMetricSnapshotDTO(id, activity);
    }

    public static /* synthetic */ DataDestinationEventMetricSnapshotDTO copy$default(DataDestinationEventMetricSnapshotDTO dataDestinationEventMetricSnapshotDTO, String string, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataDestinationEventMetricSnapshotDTO.id;
        }
        if ((n & 2) != 0) {
            list = dataDestinationEventMetricSnapshotDTO.activity;
        }
        return dataDestinationEventMetricSnapshotDTO.copy(string, list);
    }

    @NotNull
    public String toString() {
        return "DataDestinationEventMetricSnapshotDTO(id=" + this.id + ", activity=" + this.activity + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + ((Object)this.activity).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationEventMetricSnapshotDTO)) {
            return false;
        }
        DataDestinationEventMetricSnapshotDTO dataDestinationEventMetricSnapshotDTO = (DataDestinationEventMetricSnapshotDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataDestinationEventMetricSnapshotDTO.id)) {
            return false;
        }
        return Intrinsics.areEqual(this.activity, dataDestinationEventMetricSnapshotDTO.activity);
    }
}

