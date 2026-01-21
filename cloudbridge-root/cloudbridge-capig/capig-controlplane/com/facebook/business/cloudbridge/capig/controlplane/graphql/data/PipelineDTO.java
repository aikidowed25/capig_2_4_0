/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLName
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLName;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.DataFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineDestinationFilterDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource.DataSourceDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@GraphQLName(value="Pipeline")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000D\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001Bg\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n\u0012\b\b\u0002\u0010\u000e\u001a\u00020\u000f\u0012\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n\u00a2\u0006\u0002\u0010\u0012J\t\u0010 \u001a\u00020\u0003H\u00c6\u0003J\t\u0010!\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\"\u001a\u00020\u0006H\u00c6\u0003J\t\u0010#\u001a\u00020\bH\u00c6\u0003J\u000f\u0010$\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\u000f\u0010%\u001a\b\u0012\u0004\u0012\u00020\r0\nH\u00c6\u0003J\t\u0010&\u001a\u00020\u000fH\u00c6\u0003J\u000f\u0010'\u001a\b\u0012\u0004\u0012\u00020\u00110\nH\u00c6\u0003Jk\u0010(\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\u000e\b\u0002\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n2\b\b\u0002\u0010\u000e\u001a\u00020\u000f2\u000e\b\u0002\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\nH\u00c6\u0001J\u0013\u0010)\u001a\u00020\u00062\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\t\u0010-\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0017\u0010\f\u001a\b\u0012\u0004\u0012\u00020\r0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u000e\u001a\u00020\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001bR\u0017\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u0016R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001f\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDTO;", "", "id", "", "name", "active", "", "type", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineType;", "dataSources", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "dataDestinations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "dataFilter", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DataFilterDTO;", "pipelineDestinationFilters", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineDestinationFilterDTO;", "(Ljava/lang/String;Ljava/lang/String;ZLcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineType;Ljava/util/List;Ljava/util/List;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DataFilterDTO;Ljava/util/List;)V", "getActive", "()Z", "getDataDestinations", "()Ljava/util/List;", "getDataFilter", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/DataFilterDTO;", "getDataSources", "getId", "()Ljava/lang/String;", "getName", "getPipelineDestinationFilters", "getType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class PipelineDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    private final boolean active;
    @NotNull
    private final PipelineType type;
    @NotNull
    private final List<DataSourceDTO> dataSources;
    @NotNull
    private final List<DataDestinationDTO> dataDestinations;
    @NotNull
    private final DataFilterDTO dataFilter;
    @NotNull
    private final List<PipelineDestinationFilterDTO> pipelineDestinationFilters;

    public PipelineDTO(@NotNull String id, @NotNull String name, boolean active, @NotNull PipelineType type, @NotNull List<DataSourceDTO> dataSources, @NotNull List<DataDestinationDTO> dataDestinations, @NotNull DataFilterDTO dataFilter, @NotNull List<PipelineDestinationFilterDTO> pipelineDestinationFilters) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(dataSources, (String)"dataSources");
        Intrinsics.checkNotNullParameter(dataDestinations, (String)"dataDestinations");
        Intrinsics.checkNotNullParameter((Object)dataFilter, (String)"dataFilter");
        Intrinsics.checkNotNullParameter(pipelineDestinationFilters, (String)"pipelineDestinationFilters");
        this.id = id;
        this.name = name;
        this.active = active;
        this.type = type;
        this.dataSources = dataSources;
        this.dataDestinations = dataDestinations;
        this.dataFilter = dataFilter;
        this.pipelineDestinationFilters = pipelineDestinationFilters;
    }

    public /* synthetic */ PipelineDTO(String string, String string2, boolean bl, PipelineType pipelineType, List list, List list2, DataFilterDTO dataFilterDTO, List list3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = "";
        }
        if ((n & 2) != 0) {
            string2 = "";
        }
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            pipelineType = PipelineType.META_CAPI_PIPELINE;
        }
        if ((n & 0x10) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x20) != 0) {
            list2 = CollectionsKt.emptyList();
        }
        if ((n & 0x40) != 0) {
            dataFilterDTO = new DataFilterDTO(false, CollectionsKt.emptyList());
        }
        if ((n & 0x80) != 0) {
            list3 = CollectionsKt.emptyList();
        }
        this(string, string2, bl, pipelineType, list, list2, dataFilterDTO, list3);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final boolean getActive() {
        return this.active;
    }

    @NotNull
    public final PipelineType getType() {
        return this.type;
    }

    @NotNull
    public final List<DataSourceDTO> getDataSources() {
        return this.dataSources;
    }

    @NotNull
    public final List<DataDestinationDTO> getDataDestinations() {
        return this.dataDestinations;
    }

    @NotNull
    public final DataFilterDTO getDataFilter() {
        return this.dataFilter;
    }

    @NotNull
    public final List<PipelineDestinationFilterDTO> getPipelineDestinationFilters() {
        return this.pipelineDestinationFilters;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final boolean component3() {
        return this.active;
    }

    @NotNull
    public final PipelineType component4() {
        return this.type;
    }

    @NotNull
    public final List<DataSourceDTO> component5() {
        return this.dataSources;
    }

    @NotNull
    public final List<DataDestinationDTO> component6() {
        return this.dataDestinations;
    }

    @NotNull
    public final DataFilterDTO component7() {
        return this.dataFilter;
    }

    @NotNull
    public final List<PipelineDestinationFilterDTO> component8() {
        return this.pipelineDestinationFilters;
    }

    @NotNull
    public final PipelineDTO copy(@NotNull String id, @NotNull String name, boolean active, @NotNull PipelineType type, @NotNull List<DataSourceDTO> dataSources, @NotNull List<DataDestinationDTO> dataDestinations, @NotNull DataFilterDTO dataFilter, @NotNull List<PipelineDestinationFilterDTO> pipelineDestinationFilters) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(dataSources, (String)"dataSources");
        Intrinsics.checkNotNullParameter(dataDestinations, (String)"dataDestinations");
        Intrinsics.checkNotNullParameter((Object)dataFilter, (String)"dataFilter");
        Intrinsics.checkNotNullParameter(pipelineDestinationFilters, (String)"pipelineDestinationFilters");
        return new PipelineDTO(id, name, active, type, dataSources, dataDestinations, dataFilter, pipelineDestinationFilters);
    }

    public static /* synthetic */ PipelineDTO copy$default(PipelineDTO pipelineDTO, String string, String string2, boolean bl, PipelineType pipelineType, List list, List list2, DataFilterDTO dataFilterDTO, List list3, int n, Object object) {
        if ((n & 1) != 0) {
            string = pipelineDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = pipelineDTO.name;
        }
        if ((n & 4) != 0) {
            bl = pipelineDTO.active;
        }
        if ((n & 8) != 0) {
            pipelineType = pipelineDTO.type;
        }
        if ((n & 0x10) != 0) {
            list = pipelineDTO.dataSources;
        }
        if ((n & 0x20) != 0) {
            list2 = pipelineDTO.dataDestinations;
        }
        if ((n & 0x40) != 0) {
            dataFilterDTO = pipelineDTO.dataFilter;
        }
        if ((n & 0x80) != 0) {
            list3 = pipelineDTO.pipelineDestinationFilters;
        }
        return pipelineDTO.copy(string, string2, bl, pipelineType, list, list2, dataFilterDTO, list3);
    }

    @NotNull
    public String toString() {
        return "PipelineDTO(id=" + this.id + ", name=" + this.name + ", active=" + this.active + ", type=" + this.type + ", dataSources=" + this.dataSources + ", dataDestinations=" + this.dataDestinations + ", dataFilter=" + this.dataFilter + ", pipelineDestinationFilters=" + this.pipelineDestinationFilters + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + Boolean.hashCode(this.active);
        result = result * 31 + this.type.hashCode();
        result = result * 31 + ((Object)this.dataSources).hashCode();
        result = result * 31 + ((Object)this.dataDestinations).hashCode();
        result = result * 31 + this.dataFilter.hashCode();
        result = result * 31 + ((Object)this.pipelineDestinationFilters).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PipelineDTO)) {
            return false;
        }
        PipelineDTO pipelineDTO = (PipelineDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)pipelineDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)pipelineDTO.name)) {
            return false;
        }
        if (this.active != pipelineDTO.active) {
            return false;
        }
        if (this.type != pipelineDTO.type) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataSources, pipelineDTO.dataSources)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataDestinations, pipelineDTO.dataDestinations)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataFilter, (Object)pipelineDTO.dataFilter)) {
            return false;
        }
        return Intrinsics.areEqual(this.pipelineDestinationFilters, pipelineDTO.pipelineDestinationFilters);
    }

    public PipelineDTO() {
        this(null, null, false, null, null, null, null, null, 255, null);
    }
}

