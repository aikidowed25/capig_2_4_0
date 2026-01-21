/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datasource;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineBasicInfoDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u001a\b\u0086\b\u0018\u00002\u00020\u0001BE\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000eJ\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\bH\u00c6\u0003J\u000f\u0010\u001f\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\u0010\u0010 \u001a\u0004\u0018\u00010\rH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0017JR\u0010!\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\u000e\b\u0002\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\rH\u00c6\u0001\u00a2\u0006\u0002\u0010\"J\u0013\u0010#\u001a\u00020\b2\b\u0010$\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010%\u001a\u00020\rH\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0014R\u0015\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\n\n\u0002\u0010\u0018\u001a\u0004\b\u0016\u0010\u0017R\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001a\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "", "id", "", "name", "type", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "active", "", "associatedPipelines", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/PipelineBasicInfoDTO;", "rateLimitQps", "", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;ZLjava/util/List;Ljava/lang/Integer;)V", "getActive", "()Z", "getAssociatedPipelines", "()Ljava/util/List;", "getId", "()Ljava/lang/String;", "getName", "getRateLimitQps", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getType", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;ZLjava/util/List;Ljava/lang/Integer;)Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datasource/DataSourceDTO;", "equals", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataSourceDTO {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    @NotNull
    private final DataSourceType type;
    private final boolean active;
    @NotNull
    private final List<PipelineBasicInfoDTO> associatedPipelines;
    @Nullable
    private final Integer rateLimitQps;

    public DataSourceDTO(@NotNull String id, @NotNull String name, @NotNull DataSourceType type, boolean active, @NotNull List<PipelineBasicInfoDTO> associatedPipelines, @Nullable Integer rateLimitQps) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(associatedPipelines, (String)"associatedPipelines");
        this.id = id;
        this.name = name;
        this.type = type;
        this.active = active;
        this.associatedPipelines = associatedPipelines;
        this.rateLimitQps = rateLimitQps;
    }

    public /* synthetic */ DataSourceDTO(String string, String string2, DataSourceType dataSourceType, boolean bl, List list, Integer n, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            string2 = "";
        }
        if ((n2 & 8) != 0) {
            bl = false;
        }
        if ((n2 & 0x10) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n2 & 0x20) != 0) {
            n = null;
        }
        this(string, string2, dataSourceType, bl, list, n);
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
    public final DataSourceType getType() {
        return this.type;
    }

    public final boolean getActive() {
        return this.active;
    }

    @NotNull
    public final List<PipelineBasicInfoDTO> getAssociatedPipelines() {
        return this.associatedPipelines;
    }

    @Nullable
    public final Integer getRateLimitQps() {
        return this.rateLimitQps;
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
    public final DataSourceType component3() {
        return this.type;
    }

    public final boolean component4() {
        return this.active;
    }

    @NotNull
    public final List<PipelineBasicInfoDTO> component5() {
        return this.associatedPipelines;
    }

    @Nullable
    public final Integer component6() {
        return this.rateLimitQps;
    }

    @NotNull
    public final DataSourceDTO copy(@NotNull String id, @NotNull String name, @NotNull DataSourceType type, boolean active, @NotNull List<PipelineBasicInfoDTO> associatedPipelines, @Nullable Integer rateLimitQps) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        Intrinsics.checkNotNullParameter(associatedPipelines, (String)"associatedPipelines");
        return new DataSourceDTO(id, name, type, active, associatedPipelines, rateLimitQps);
    }

    public static /* synthetic */ DataSourceDTO copy$default(DataSourceDTO dataSourceDTO, String string, String string2, DataSourceType dataSourceType, boolean bl, List list, Integer n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = dataSourceDTO.id;
        }
        if ((n2 & 2) != 0) {
            string2 = dataSourceDTO.name;
        }
        if ((n2 & 4) != 0) {
            dataSourceType = dataSourceDTO.type;
        }
        if ((n2 & 8) != 0) {
            bl = dataSourceDTO.active;
        }
        if ((n2 & 0x10) != 0) {
            list = dataSourceDTO.associatedPipelines;
        }
        if ((n2 & 0x20) != 0) {
            n = dataSourceDTO.rateLimitQps;
        }
        return dataSourceDTO.copy(string, string2, dataSourceType, bl, list, n);
    }

    @NotNull
    public String toString() {
        return "DataSourceDTO(id=" + this.id + ", name=" + this.name + ", type=" + this.type + ", active=" + this.active + ", associatedPipelines=" + this.associatedPipelines + ", rateLimitQps=" + this.rateLimitQps + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + this.type.hashCode();
        result = result * 31 + Boolean.hashCode(this.active);
        result = result * 31 + ((Object)this.associatedPipelines).hashCode();
        result = result * 31 + (this.rateLimitQps == null ? 0 : ((Object)this.rateLimitQps).hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourceDTO)) {
            return false;
        }
        DataSourceDTO dataSourceDTO = (DataSourceDTO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)dataSourceDTO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)dataSourceDTO.name)) {
            return false;
        }
        if (this.type != dataSourceDTO.type) {
            return false;
        }
        if (this.active != dataSourceDTO.active) {
            return false;
        }
        if (!Intrinsics.areEqual(this.associatedPipelines, dataSourceDTO.associatedPipelines)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.rateLimitQps, (Object)dataSourceDTO.rateLimitQps);
    }
}

