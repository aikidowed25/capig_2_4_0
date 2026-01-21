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
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.DataDestinationShallowDTO;
import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.events.DataSourceShallowDTO;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\r\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B5\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u0012\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0011\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0012\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u00c6\u0003J=\u0010\u0015\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006H\u00c6\u0001J\u0013\u0010\u0016\u001a\u00020\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0019\u001a\u00020\u001aH\u00d6\u0001J\t\u0010\u001b\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000f\u00a8\u0006\u001c"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/PipelineIndexDTO;", "", "id", "", "name", "dataSources", "", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/DataSourceShallowDTO;", "dataDestinations", "Lcom/facebook/business/cloudbridge/cb/telemetry/impl/providers/events/DataDestinationShallowDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/util/List;)V", "getDataDestinations", "()Ljava/util/List;", "getDataSources", "getId", "()Ljava/lang/String;", "getName", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.cb-telemetry.jar-java17"})
public final class PipelineIndexDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final List<DataSourceShallowDTO> dataSources;
    @NotNull
    private final List<DataDestinationShallowDTO> dataDestinations;

    public PipelineIndexDTO(@NotNull String id, @NotNull String name, @NotNull List<DataSourceShallowDTO> dataSources, @NotNull List<DataDestinationShallowDTO> dataDestinations) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(dataSources, (String)"dataSources");
        Intrinsics.checkNotNullParameter(dataDestinations, (String)"dataDestinations");
        this.id = id;
        this.name = name;
        this.dataSources = dataSources;
        this.dataDestinations = dataDestinations;
    }

    public /* synthetic */ PipelineIndexDTO(String string, String string2, List list, List list2, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        this(string, string2, list, list2);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @NotNull
    public final List<DataSourceShallowDTO> getDataSources() {
        return this.dataSources;
    }

    @NotNull
    public final List<DataDestinationShallowDTO> getDataDestinations() {
        return this.dataDestinations;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    @NotNull
    public final List<DataSourceShallowDTO> component3() {
        return this.dataSources;
    }

    @NotNull
    public final List<DataDestinationShallowDTO> component4() {
        return this.dataDestinations;
    }

    @NotNull
    public final PipelineIndexDTO copy(@NotNull String id, @NotNull String name, @NotNull List<DataSourceShallowDTO> dataSources, @NotNull List<DataDestinationShallowDTO> dataDestinations) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter(dataSources, (String)"dataSources");
        Intrinsics.checkNotNullParameter(dataDestinations, (String)"dataDestinations");
        return new PipelineIndexDTO(id, name, dataSources, dataDestinations);
    }

    public static /* synthetic */ PipelineIndexDTO copy$default(PipelineIndexDTO pipelineIndexDTO, String string, String string2, List list, List list2, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineIndexDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = pipelineIndexDTO.name;
        }
        if ((n & 4) != 0) {
            list = pipelineIndexDTO.dataSources;
        }
        if ((n & 8) != 0) {
            list2 = pipelineIndexDTO.dataDestinations;
        }
        return pipelineIndexDTO.copy(string, string2, list, list2);
    }

    @NotNull
    public String toString() {
        return "PipelineIndexDTO(id=" + this.id + ", name=" + this.name + ", dataSources=" + this.dataSources + ", dataDestinations=" + this.dataDestinations + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + ((Object)this.dataSources).hashCode();
        result = result * 31 + ((Object)this.dataDestinations).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineIndexDTO)) {
            return false;
        }
        PipelineIndexDTO pipelineIndexDTO = (PipelineIndexDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)pipelineIndexDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)pipelineIndexDTO.name)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataSources, pipelineIndexDTO.dataSources)) {
            return false;
        }
        return Intrinsics.areEqual(this.dataDestinations, pipelineIndexDTO.dataDestinations);
    }
}

