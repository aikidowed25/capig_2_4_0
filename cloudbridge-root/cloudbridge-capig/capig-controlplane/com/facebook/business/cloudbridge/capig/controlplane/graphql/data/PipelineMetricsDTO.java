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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.EventActivityPipelineDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationActivityDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceActivityDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B7\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u0012\f\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\b0\u0005H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0003JC\u0010\u0016\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\u000e\b\u0002\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u00052\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u00052\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001a\u001a\u00020\u001bH\u00d6\u0001J\t\u0010\u001c\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\n0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\rR\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\b0\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineMetricsDTO;", "", "id", "", "activities", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/EventActivityPipelineDTO;", "dataSourcesActivities", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceActivityDTO;", "dataDestinationsActivities", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationActivityDTO;", "(Ljava/lang/String;Ljava/util/List;Ljava/util/List;Ljava/util/List;)V", "getActivities", "()Ljava/util/List;", "getDataDestinationsActivities", "getDataSourcesActivities", "getId", "()Ljava/lang/String;", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineMetricsDTO {
    @NotNull
    private final String id;
    @NotNull
    private final List<EventActivityPipelineDTO> activities;
    @NotNull
    private final List<DataSourceActivityDTO> dataSourcesActivities;
    @NotNull
    private final List<DataDestinationActivityDTO> dataDestinationsActivities;

    public PipelineMetricsDTO(@NotNull String id, @NotNull List<EventActivityPipelineDTO> activities, @NotNull List<DataSourceActivityDTO> dataSourcesActivities, @NotNull List<DataDestinationActivityDTO> dataDestinationsActivities) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(activities, (String)"activities");
        Intrinsics.checkNotNullParameter(dataSourcesActivities, (String)"dataSourcesActivities");
        Intrinsics.checkNotNullParameter(dataDestinationsActivities, (String)"dataDestinationsActivities");
        this.id = id;
        this.activities = activities;
        this.dataSourcesActivities = dataSourcesActivities;
        this.dataDestinationsActivities = dataDestinationsActivities;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final List<EventActivityPipelineDTO> getActivities() {
        return this.activities;
    }

    @NotNull
    public final List<DataSourceActivityDTO> getDataSourcesActivities() {
        return this.dataSourcesActivities;
    }

    @NotNull
    public final List<DataDestinationActivityDTO> getDataDestinationsActivities() {
        return this.dataDestinationsActivities;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final List<EventActivityPipelineDTO> component2() {
        return this.activities;
    }

    @NotNull
    public final List<DataSourceActivityDTO> component3() {
        return this.dataSourcesActivities;
    }

    @NotNull
    public final List<DataDestinationActivityDTO> component4() {
        return this.dataDestinationsActivities;
    }

    @NotNull
    public final PipelineMetricsDTO copy(@NotNull String id, @NotNull List<EventActivityPipelineDTO> activities, @NotNull List<DataSourceActivityDTO> dataSourcesActivities, @NotNull List<DataDestinationActivityDTO> dataDestinationsActivities) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter(activities, (String)"activities");
        Intrinsics.checkNotNullParameter(dataSourcesActivities, (String)"dataSourcesActivities");
        Intrinsics.checkNotNullParameter(dataDestinationsActivities, (String)"dataDestinationsActivities");
        return new PipelineMetricsDTO(id, activities, dataSourcesActivities, dataDestinationsActivities);
    }

    public static /* synthetic */ PipelineMetricsDTO copy$default(PipelineMetricsDTO pipelineMetricsDTO, String string, List list, List list2, List list3, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineMetricsDTO.id;
        }
        if ((n & 2) != 0) {
            list = pipelineMetricsDTO.activities;
        }
        if ((n & 4) != 0) {
            list2 = pipelineMetricsDTO.dataSourcesActivities;
        }
        if ((n & 8) != 0) {
            list3 = pipelineMetricsDTO.dataDestinationsActivities;
        }
        return pipelineMetricsDTO.copy(string, list, list2, list3);
    }

    @NotNull
    public String toString() {
        return "PipelineMetricsDTO(id=" + this.id + ", activities=" + this.activities + ", dataSourcesActivities=" + this.dataSourcesActivities + ", dataDestinationsActivities=" + this.dataDestinationsActivities + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + ((Object)this.activities).hashCode();
        result = result * 31 + ((Object)this.dataSourcesActivities).hashCode();
        result = result * 31 + ((Object)this.dataDestinationsActivities).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineMetricsDTO)) {
            return false;
        }
        PipelineMetricsDTO pipelineMetricsDTO = (PipelineMetricsDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)pipelineMetricsDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.activities, pipelineMetricsDTO.activities)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataSourcesActivities, pipelineMetricsDTO.dataSourcesActivities)) {
            return false;
        }
        return Intrinsics.areEqual(this.dataDestinationsActivities, pipelineMetricsDTO.dataDestinationsActivities);
    }
}

