/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data;

import com.facebook.business.cloudbridge.hub.graphql.data.DataSourceDTO;
import java.util.Arrays;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0011\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\u0002\u0010\u0005J\u0014\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003\u00a2\u0006\u0002\u0010\u0007J\u001e\u0010\n\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010\u000bJ\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001R\u0019\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\n\n\u0002\u0010\b\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourcesDTO;", "", "dataSources", "", "Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourceDTO;", "([Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourceDTO;)V", "getDataSources", "()[Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourceDTO;", "[Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourceDTO;", "component1", "copy", "([Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourceDTO;)Lcom/facebook/business/cloudbridge/hub/graphql/data/DataSourcesDTO;", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DataSourcesDTO {
    @NotNull
    private final DataSourceDTO[] dataSources;

    public DataSourcesDTO(@NotNull DataSourceDTO[] dataSources) {
        Intrinsics.checkNotNullParameter((Object)dataSources, (String)"dataSources");
        this.dataSources = dataSources;
    }

    public /* synthetic */ DataSourcesDTO(DataSourceDTO[] dataSourceDTOArray, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            dataSourceDTOArray = new DataSourceDTO[]{};
        }
        this(dataSourceDTOArray);
    }

    @NotNull
    public final DataSourceDTO[] getDataSources() {
        return this.dataSources;
    }

    @NotNull
    public final DataSourceDTO[] component1() {
        return this.dataSources;
    }

    @NotNull
    public final DataSourcesDTO copy(@NotNull DataSourceDTO[] dataSources) {
        Intrinsics.checkNotNullParameter((Object)dataSources, (String)"dataSources");
        return new DataSourcesDTO(dataSources);
    }

    public static /* synthetic */ DataSourcesDTO copy$default(DataSourcesDTO dataSourcesDTO, DataSourceDTO[] dataSourceDTOArray, int n, Object object) {
        if ((n & 1) != 0) {
            dataSourceDTOArray = dataSourcesDTO.dataSources;
        }
        return dataSourcesDTO.copy(dataSourceDTOArray);
    }

    @NotNull
    public String toString() {
        return "DataSourcesDTO(dataSources=" + Arrays.toString(this.dataSources) + ")";
    }

    public int hashCode() {
        return Arrays.hashCode(this.dataSources);
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof DataSourcesDTO)) {
            return false;
        }
        DataSourcesDTO dataSourcesDTO = (DataSourcesDTO)other;
        return Intrinsics.areEqual((Object)this.dataSources, (Object)dataSourcesDTO.dataSources);
    }

    public DataSourcesDTO() {
        this(null, 1, null);
    }
}

