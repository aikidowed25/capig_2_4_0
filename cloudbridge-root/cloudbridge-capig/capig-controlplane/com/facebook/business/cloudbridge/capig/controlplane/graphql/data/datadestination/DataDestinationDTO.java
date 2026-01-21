/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineBasicInfoDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationHttpConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.MetaCAPIConfigDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0019\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n\u0012\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u0012\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\u0002\u0010\u0010J\t\u0010\u001e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010 \u001a\u00020\u0006H\u00c6\u0003J\t\u0010!\u001a\u00020\bH\u00c6\u0003J\u000b\u0010\"\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000f\u0010#\u001a\b\u0012\u0004\u0012\u00020\r0\fH\u00c6\u0003J\u000b\u0010$\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003JY\u0010%\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\n2\u000e\b\u0002\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000fH\u00c6\u0001J\u0013\u0010&\u001a\u00020\b2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020)H\u00d6\u0001J\t\u0010*\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0017\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0018R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0018R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001d\u00a8\u0006+"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "", "id", "", "name", "type", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "active", "", "httpConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationHttpConfigDTO;", "associatedPipelines", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineBasicInfoDTO;", "metaCAPIConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/MetaCAPIConfigDTO;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;ZLcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationHttpConfigDTO;Ljava/util/List;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/MetaCAPIConfigDTO;)V", "getActive", "()Z", "getAssociatedPipelines", "()Ljava/util/List;", "getHttpConfig", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationHttpConfigDTO;", "getId", "()Ljava/lang/String;", "getMetaCAPIConfig", "()Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/MetaCAPIConfigDTO;", "getName", "getType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final DataDestinationType type;
    private final boolean active;
    @Nullable
    private final DataDestinationHttpConfigDTO httpConfig;
    @NotNull
    private final List<PipelineBasicInfoDTO> associatedPipelines;
    @Nullable
    private final MetaCAPIConfigDTO metaCAPIConfig;

    public DataDestinationDTO(@NotNull String id, @NotNull String name, @NotNull DataDestinationType type, boolean active, @Nullable DataDestinationHttpConfigDTO httpConfig, @NotNull List<PipelineBasicInfoDTO> associatedPipelines, @Nullable MetaCAPIConfigDTO metaCAPIConfig) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(associatedPipelines, (String)"associatedPipelines");
        this.id = id;
        this.name = name;
        this.type = type;
        this.active = active;
        this.httpConfig = httpConfig;
        this.associatedPipelines = associatedPipelines;
        this.metaCAPIConfig = metaCAPIConfig;
    }

    public /* synthetic */ DataDestinationDTO(String string, String string2, DataDestinationType dataDestinationType, boolean bl, DataDestinationHttpConfigDTO dataDestinationHttpConfigDTO, List list, MetaCAPIConfigDTO metaCAPIConfigDTO, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 0x10) != 0) {
            dataDestinationHttpConfigDTO = null;
        }
        if ((n & 0x20) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 0x40) != 0) {
            metaCAPIConfigDTO = null;
        }
        this(string, string2, dataDestinationType, bl, dataDestinationHttpConfigDTO, list, metaCAPIConfigDTO);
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
    public final DataDestinationType getType() {
        return this.type;
    }

    public final boolean getActive() {
        return this.active;
    }

    @Nullable
    public final DataDestinationHttpConfigDTO getHttpConfig() {
        return this.httpConfig;
    }

    @NotNull
    public final List<PipelineBasicInfoDTO> getAssociatedPipelines() {
        return this.associatedPipelines;
    }

    @Nullable
    public final MetaCAPIConfigDTO getMetaCAPIConfig() {
        return this.metaCAPIConfig;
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
    public final DataDestinationType component3() {
        return this.type;
    }

    public final boolean component4() {
        return this.active;
    }

    @Nullable
    public final DataDestinationHttpConfigDTO component5() {
        return this.httpConfig;
    }

    @NotNull
    public final List<PipelineBasicInfoDTO> component6() {
        return this.associatedPipelines;
    }

    @Nullable
    public final MetaCAPIConfigDTO component7() {
        return this.metaCAPIConfig;
    }

    @NotNull
    public final DataDestinationDTO copy(@NotNull String id, @NotNull String name, @NotNull DataDestinationType type, boolean active, @Nullable DataDestinationHttpConfigDTO httpConfig, @NotNull List<PipelineBasicInfoDTO> associatedPipelines, @Nullable MetaCAPIConfigDTO metaCAPIConfig) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(associatedPipelines, (String)"associatedPipelines");
        return new DataDestinationDTO(id, name, type, active, httpConfig, associatedPipelines, metaCAPIConfig);
    }

    public static /* synthetic */ DataDestinationDTO copy$default(DataDestinationDTO dataDestinationDTO, String string, String string2, DataDestinationType dataDestinationType, boolean bl, DataDestinationHttpConfigDTO dataDestinationHttpConfigDTO, List list, MetaCAPIConfigDTO metaCAPIConfigDTO, int n, Object object) {
        if ((n & 1) != 0) {
            string = dataDestinationDTO.id;
        }
        if ((n & 2) != 0) {
            string2 = dataDestinationDTO.name;
        }
        if ((n & 4) != 0) {
            dataDestinationType = dataDestinationDTO.type;
        }
        if ((n & 8) != 0) {
            bl = dataDestinationDTO.active;
        }
        if ((n & 0x10) != 0) {
            dataDestinationHttpConfigDTO = dataDestinationDTO.httpConfig;
        }
        if ((n & 0x20) != 0) {
            list = dataDestinationDTO.associatedPipelines;
        }
        if ((n & 0x40) != 0) {
            metaCAPIConfigDTO = dataDestinationDTO.metaCAPIConfig;
        }
        return dataDestinationDTO.copy(string, string2, dataDestinationType, bl, dataDestinationHttpConfigDTO, list, metaCAPIConfigDTO);
    }

    @NotNull
    public String toString() {
        return "DataDestinationDTO(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", active=" + this.active + ", httpConfig=" + this.httpConfig + ", associatedPipelines=" + this.associatedPipelines + ", metaCAPIConfig=" + this.metaCAPIConfig + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.type.hashCode();
        result = result * 31 + Boolean.hashCode(this.active);
        result = result * 31 + (this.httpConfig == null ? 0 : this.httpConfig.hashCode());
        result = result * 31 + ((Object)this.associatedPipelines).hashCode();
        result = result * 31 + (this.metaCAPIConfig == null ? 0 : this.metaCAPIConfig.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataDestinationDTO)) {
            return false;
        }
        DataDestinationDTO dataDestinationDTO = (DataDestinationDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataDestinationDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)dataDestinationDTO.name)) {
            return false;
        }
        if (this.type != dataDestinationDTO.type) {
            return false;
        }
        if (this.active != dataDestinationDTO.active) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.httpConfig, (Object)dataDestinationDTO.httpConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.associatedPipelines, dataDestinationDTO.associatedPipelines)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.metaCAPIConfig, (Object)dataDestinationDTO.metaCAPIConfig);
    }
}

