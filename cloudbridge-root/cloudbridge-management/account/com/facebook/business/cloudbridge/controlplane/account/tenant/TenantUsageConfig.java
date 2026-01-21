/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.tenant;

import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantSpecificConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\b\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0004\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0003\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0005\u0012\b\b\u0003\u0010\u0007\u001a\u00020\u0005\u0012\b\b\u0003\u0010\b\u001a\u00020\u0005\u0012\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u0012\b\b\u0003\u0010\f\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0005H\u00c6\u0003J\u000f\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u000b0\nH\u00c6\u0003J\t\u0010\u001e\u001a\u00020\u0005H\u00c6\u0003JU\u0010\u001f\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\b\b\u0003\u0010\u0006\u001a\u00020\u00052\b\b\u0003\u0010\u0007\u001a\u00020\u00052\b\b\u0003\u0010\b\u001a\u00020\u00052\u000e\b\u0003\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n2\b\b\u0003\u0010\f\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010 \u001a\u00020!2\b\u0010\"\u001a\u0004\u0018\u00010#H\u00d6\u0003J\b\u0010$\u001a\u00020\u000bH\u0017J\t\u0010%\u001a\u00020\u0005H\u00d6\u0001J\t\u0010&\u001a\u00020\u000bH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0017\u0010\t\u001a\b\u0012\u0004\u0012\u00020\u000b0\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0006\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0013R\u0011\u0010\f\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0013R\u0011\u0010\u0007\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0013\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantUsageConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantSpecificConfigObject;", "eventReceivedCount", "", "totalDataSources", "", "totalActiveSourceCount", "totalPipelineCount", "totalActivePipelineCount", "sourceIds", "", "", "totalInactiveDestinationCount", "(JIIIILjava/util/List;I)V", "getEventReceivedCount", "()J", "getSourceIds", "()Ljava/util/List;", "getTotalActivePipelineCount", "()I", "getTotalActiveSourceCount", "getTotalDataSources", "getTotalInactiveDestinationCount", "getTotalPipelineCount", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "", "getKey", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class TenantUsageConfig
extends TenantSpecificConfigObject {
    private final long eventReceivedCount;
    private final int totalDataSources;
    private final int totalActiveSourceCount;
    private final int totalPipelineCount;
    private final int totalActivePipelineCount;
    @NotNull
    private final List<String> sourceIds;
    private final int totalInactiveDestinationCount;

    public TenantUsageConfig(@JsonProperty(value="EVENT_RECEIVED_COUNT") long eventReceivedCount, @JsonProperty(value="TOTAL_DATA_SOURCES") int totalDataSources, @JsonProperty(value="TOTAL_ACTIVE_SOURCE_COUNT") int totalActiveSourceCount, @JsonProperty(value="TOTAL_PIPELINE_COUNT") int totalPipelineCount, @JsonProperty(value="TOTAL_ACTIVE_PIPELINE_COUNT") int totalActivePipelineCount, @JsonProperty(value="SOURCE_IDS") @NotNull List<String> sourceIds, @JsonProperty(value="TOTAL_INACTIVE_DESTINATION_COUNT") int totalInactiveDestinationCount) {
        Intrinsics.checkNotNullParameter(sourceIds, (String)"sourceIds");
        this.eventReceivedCount = eventReceivedCount;
        this.totalDataSources = totalDataSources;
        this.totalActiveSourceCount = totalActiveSourceCount;
        this.totalPipelineCount = totalPipelineCount;
        this.totalActivePipelineCount = totalActivePipelineCount;
        this.sourceIds = sourceIds;
        this.totalInactiveDestinationCount = totalInactiveDestinationCount;
    }

    public /* synthetic */ TenantUsageConfig(long l, int n, int n2, int n3, int n4, List list, int n5, int n6, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n6 & 1) != 0) {
            l = 0L;
        }
        if ((n6 & 2) != 0) {
            n = 0;
        }
        if ((n6 & 4) != 0) {
            n2 = 0;
        }
        if ((n6 & 8) != 0) {
            n3 = 0;
        }
        if ((n6 & 0x10) != 0) {
            n4 = 0;
        }
        if ((n6 & 0x20) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n6 & 0x40) != 0) {
            n5 = 0;
        }
        this(l, n, n2, n3, n4, list, n5);
    }

    public final long getEventReceivedCount() {
        return this.eventReceivedCount;
    }

    public final int getTotalDataSources() {
        return this.totalDataSources;
    }

    public final int getTotalActiveSourceCount() {
        return this.totalActiveSourceCount;
    }

    public final int getTotalPipelineCount() {
        return this.totalPipelineCount;
    }

    public final int getTotalActivePipelineCount() {
        return this.totalActivePipelineCount;
    }

    @NotNull
    public final List<String> getSourceIds() {
        return this.sourceIds;
    }

    public final int getTotalInactiveDestinationCount() {
        return this.totalInactiveDestinationCount;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "TENANT_USAGE_CONFIG";
    }

    public final long component1() {
        return this.eventReceivedCount;
    }

    public final int component2() {
        return this.totalDataSources;
    }

    public final int component3() {
        return this.totalActiveSourceCount;
    }

    public final int component4() {
        return this.totalPipelineCount;
    }

    public final int component5() {
        return this.totalActivePipelineCount;
    }

    @NotNull
    public final List<String> component6() {
        return this.sourceIds;
    }

    public final int component7() {
        return this.totalInactiveDestinationCount;
    }

    @NotNull
    public final TenantUsageConfig copy(@JsonProperty(value="EVENT_RECEIVED_COUNT") long eventReceivedCount, @JsonProperty(value="TOTAL_DATA_SOURCES") int totalDataSources, @JsonProperty(value="TOTAL_ACTIVE_SOURCE_COUNT") int totalActiveSourceCount, @JsonProperty(value="TOTAL_PIPELINE_COUNT") int totalPipelineCount, @JsonProperty(value="TOTAL_ACTIVE_PIPELINE_COUNT") int totalActivePipelineCount, @JsonProperty(value="SOURCE_IDS") @NotNull List<String> sourceIds, @JsonProperty(value="TOTAL_INACTIVE_DESTINATION_COUNT") int totalInactiveDestinationCount) {
        Intrinsics.checkNotNullParameter(sourceIds, (String)"sourceIds");
        return new TenantUsageConfig(eventReceivedCount, totalDataSources, totalActiveSourceCount, totalPipelineCount, totalActivePipelineCount, sourceIds, totalInactiveDestinationCount);
    }

    public static /* synthetic */ TenantUsageConfig copy$default(TenantUsageConfig tenantUsageConfig, long l, int n, int n2, int n3, int n4, List list, int n5, int n6, Object object) {
        if ((n6 & 1) != 0) {
            l = tenantUsageConfig.eventReceivedCount;
        }
        if ((n6 & 2) != 0) {
            n = tenantUsageConfig.totalDataSources;
        }
        if ((n6 & 4) != 0) {
            n2 = tenantUsageConfig.totalActiveSourceCount;
        }
        if ((n6 & 8) != 0) {
            n3 = tenantUsageConfig.totalPipelineCount;
        }
        if ((n6 & 0x10) != 0) {
            n4 = tenantUsageConfig.totalActivePipelineCount;
        }
        if ((n6 & 0x20) != 0) {
            list = tenantUsageConfig.sourceIds;
        }
        if ((n6 & 0x40) != 0) {
            n5 = tenantUsageConfig.totalInactiveDestinationCount;
        }
        return tenantUsageConfig.copy(l, n, n2, n3, n4, list, n5);
    }

    @NotNull
    public String toString() {
        return "TenantUsageConfig(eventReceivedCount=" + this.eventReceivedCount + ", totalDataSources=" + this.totalDataSources + ", totalActiveSourceCount=" + this.totalActiveSourceCount + ", totalPipelineCount=" + this.totalPipelineCount + ", totalActivePipelineCount=" + this.totalActivePipelineCount + ", sourceIds=" + this.sourceIds + ", totalInactiveDestinationCount=" + this.totalInactiveDestinationCount + ")";
    }

    public int hashCode() {
        int result = Long.hashCode(this.eventReceivedCount);
        result = result * 31 + Integer.hashCode(this.totalDataSources);
        result = result * 31 + Integer.hashCode(this.totalActiveSourceCount);
        result = result * 31 + Integer.hashCode(this.totalPipelineCount);
        result = result * 31 + Integer.hashCode(this.totalActivePipelineCount);
        result = result * 31 + ((Object)this.sourceIds).hashCode();
        result = result * 31 + Integer.hashCode(this.totalInactiveDestinationCount);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantUsageConfig)) {
            return false;
        }
        TenantUsageConfig tenantUsageConfig = (TenantUsageConfig)((Object)other);
        if (this.eventReceivedCount != tenantUsageConfig.eventReceivedCount) {
            return false;
        }
        if (this.totalDataSources != tenantUsageConfig.totalDataSources) {
            return false;
        }
        if (this.totalActiveSourceCount != tenantUsageConfig.totalActiveSourceCount) {
            return false;
        }
        if (this.totalPipelineCount != tenantUsageConfig.totalPipelineCount) {
            return false;
        }
        if (this.totalActivePipelineCount != tenantUsageConfig.totalActivePipelineCount) {
            return false;
        }
        if (!Intrinsics.areEqual(this.sourceIds, tenantUsageConfig.sourceIds)) {
            return false;
        }
        return this.totalInactiveDestinationCount == tenantUsageConfig.totalInactiveDestinationCount;
    }

    public TenantUsageConfig() {
        this(0L, 0, 0, 0, 0, null, 0, 127, null);
    }
}

