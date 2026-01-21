/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.data.config;

import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0016\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BM\u0012\f\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0004\u0012\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u0012\u0006\u0010\t\u001a\u00020\u0004\u00a2\u0006\u0002\u0010\nJ\u000f\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\u000f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0004H\u00c6\u0003J\u000f\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0004H\u00c6\u0003J]\u0010\u0019\u001a\u00020\u00002\u000e\b\u0002\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u000e\b\u0002\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00042\u000e\b\u0002\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\b\b\u0002\u0010\t\u001a\u00020\u0004H\u00c6\u0001J\u0013\u0010\u001a\u001a\u00020\u001b2\b\u0010\u001c\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001d\u001a\u00020\u001eH\u00d6\u0001J\t\u0010\u001f\u001a\u00020\u0004H\u00d6\u0001R\u0017\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\t\u001a\u00020\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u000eR\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\fR\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0017\u0010\u0002\u001a\b\u0012\u0004\u0012\u00020\u00040\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\f\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/data/config/ConfigCacheResultDTO;", "", "tenantPipelineIds", "", "", "tenantDataSourceIds", "tenantDestinationIds", "dataSourceStatus", "dataSourcePipelineIds", "dataSourceTenantId", "(Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/lang/String;Ljava/util/List;Ljava/lang/String;)V", "getDataSourcePipelineIds", "()Ljava/util/List;", "getDataSourceStatus", "()Ljava/lang/String;", "getDataSourceTenantId", "getTenantDataSourceIds", "getTenantDestinationIds", "getTenantPipelineIds", "component1", "component2", "component3", "component4", "component5", "component6", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class ConfigCacheResultDTO {
    @NotNull
    private final List<String> tenantPipelineIds;
    @NotNull
    private final List<String> tenantDataSourceIds;
    @NotNull
    private final List<String> tenantDestinationIds;
    @NotNull
    private final String dataSourceStatus;
    @NotNull
    private final List<String> dataSourcePipelineIds;
    @NotNull
    private final String dataSourceTenantId;

    public ConfigCacheResultDTO(@NotNull List<String> tenantPipelineIds, @NotNull List<String> tenantDataSourceIds, @NotNull List<String> tenantDestinationIds, @NotNull String dataSourceStatus, @NotNull List<String> dataSourcePipelineIds, @NotNull String dataSourceTenantId) {
        Intrinsics.checkNotNullParameter(tenantPipelineIds, (String)"tenantPipelineIds");
        Intrinsics.checkNotNullParameter(tenantDataSourceIds, (String)"tenantDataSourceIds");
        Intrinsics.checkNotNullParameter(tenantDestinationIds, (String)"tenantDestinationIds");
        Intrinsics.checkNotNullParameter((Object)dataSourceStatus, (String)"dataSourceStatus");
        Intrinsics.checkNotNullParameter(dataSourcePipelineIds, (String)"dataSourcePipelineIds");
        Intrinsics.checkNotNullParameter((Object)dataSourceTenantId, (String)"dataSourceTenantId");
        this.tenantPipelineIds = tenantPipelineIds;
        this.tenantDataSourceIds = tenantDataSourceIds;
        this.tenantDestinationIds = tenantDestinationIds;
        this.dataSourceStatus = dataSourceStatus;
        this.dataSourcePipelineIds = dataSourcePipelineIds;
        this.dataSourceTenantId = dataSourceTenantId;
    }

    @NotNull
    public final List<String> getTenantPipelineIds() {
        return this.tenantPipelineIds;
    }

    @NotNull
    public final List<String> getTenantDataSourceIds() {
        return this.tenantDataSourceIds;
    }

    @NotNull
    public final List<String> getTenantDestinationIds() {
        return this.tenantDestinationIds;
    }

    @NotNull
    public final String getDataSourceStatus() {
        return this.dataSourceStatus;
    }

    @NotNull
    public final List<String> getDataSourcePipelineIds() {
        return this.dataSourcePipelineIds;
    }

    @NotNull
    public final String getDataSourceTenantId() {
        return this.dataSourceTenantId;
    }

    @NotNull
    public final List<String> component1() {
        return this.tenantPipelineIds;
    }

    @NotNull
    public final List<String> component2() {
        return this.tenantDataSourceIds;
    }

    @NotNull
    public final List<String> component3() {
        return this.tenantDestinationIds;
    }

    @NotNull
    public final String component4() {
        return this.dataSourceStatus;
    }

    @NotNull
    public final List<String> component5() {
        return this.dataSourcePipelineIds;
    }

    @NotNull
    public final String component6() {
        return this.dataSourceTenantId;
    }

    @NotNull
    public final ConfigCacheResultDTO copy(@NotNull List<String> tenantPipelineIds, @NotNull List<String> tenantDataSourceIds, @NotNull List<String> tenantDestinationIds, @NotNull String dataSourceStatus, @NotNull List<String> dataSourcePipelineIds, @NotNull String dataSourceTenantId) {
        Intrinsics.checkNotNullParameter(tenantPipelineIds, (String)"tenantPipelineIds");
        Intrinsics.checkNotNullParameter(tenantDataSourceIds, (String)"tenantDataSourceIds");
        Intrinsics.checkNotNullParameter(tenantDestinationIds, (String)"tenantDestinationIds");
        Intrinsics.checkNotNullParameter((Object)dataSourceStatus, (String)"dataSourceStatus");
        Intrinsics.checkNotNullParameter(dataSourcePipelineIds, (String)"dataSourcePipelineIds");
        Intrinsics.checkNotNullParameter((Object)dataSourceTenantId, (String)"dataSourceTenantId");
        return new ConfigCacheResultDTO(tenantPipelineIds, tenantDataSourceIds, tenantDestinationIds, dataSourceStatus, dataSourcePipelineIds, dataSourceTenantId);
    }

    public static /* synthetic */ ConfigCacheResultDTO copy$default(ConfigCacheResultDTO configCacheResultDTO, List list, List list2, List list3, String string, List list4, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            list = configCacheResultDTO.tenantPipelineIds;
        }
        if ((n & 2) != 0) {
            list2 = configCacheResultDTO.tenantDataSourceIds;
        }
        if ((n & 4) != 0) {
            list3 = configCacheResultDTO.tenantDestinationIds;
        }
        if ((n & 8) != 0) {
            string = configCacheResultDTO.dataSourceStatus;
        }
        if ((n & 0x10) != 0) {
            list4 = configCacheResultDTO.dataSourcePipelineIds;
        }
        if ((n & 0x20) != 0) {
            string2 = configCacheResultDTO.dataSourceTenantId;
        }
        return configCacheResultDTO.copy(list, list2, list3, string, list4, string2);
    }

    @NotNull
    public String toString() {
        return "ConfigCacheResultDTO(tenantPipelineIds=" + this.tenantPipelineIds + ", tenantDataSourceIds=" + this.tenantDataSourceIds + ", tenantDestinationIds=" + this.tenantDestinationIds + ", dataSourceStatus=" + this.dataSourceStatus + ", dataSourcePipelineIds=" + this.dataSourcePipelineIds + ", dataSourceTenantId=" + this.dataSourceTenantId + ")";
    }

    public int hashCode() {
        int result2 = ((Object)this.tenantPipelineIds).hashCode();
        result2 = result2 * 31 + ((Object)this.tenantDataSourceIds).hashCode();
        result2 = result2 * 31 + ((Object)this.tenantDestinationIds).hashCode();
        result2 = result2 * 31 + this.dataSourceStatus.hashCode();
        result2 = result2 * 31 + ((Object)this.dataSourcePipelineIds).hashCode();
        result2 = result2 * 31 + this.dataSourceTenantId.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof ConfigCacheResultDTO)) {
            return false;
        }
        ConfigCacheResultDTO configCacheResultDTO = (ConfigCacheResultDTO)other;
        if (!Intrinsics.areEqual(this.tenantPipelineIds, configCacheResultDTO.tenantPipelineIds)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tenantDataSourceIds, configCacheResultDTO.tenantDataSourceIds)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.tenantDestinationIds, configCacheResultDTO.tenantDestinationIds)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dataSourceStatus, (Object)configCacheResultDTO.dataSourceStatus)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataSourcePipelineIds, configCacheResultDTO.dataSourcePipelineIds)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.dataSourceTenantId, (Object)configCacheResultDTO.dataSourceTenantId);
    }
}

