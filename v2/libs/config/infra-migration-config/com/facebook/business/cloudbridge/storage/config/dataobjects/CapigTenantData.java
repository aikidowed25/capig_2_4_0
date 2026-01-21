/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.datamodel.dataset.DataSetData
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionsAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.datamodel.dataset.DataSetData;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionsAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0019\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0087\b\u0018\u00002\u00020\u0001By\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u0012\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u0012\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010 \u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010!\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000f\u0010\"\u001a\b\u0012\u0004\u0012\u00020\b0\u0007H\u00c6\u0003J\u0011\u0010#\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010$\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007H\u00c6\u0003J\u0011\u0010%\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007H\u00c6\u0003J\u000b\u0010&\u001a\u0004\u0018\u00010\u0010H\u00c6\u0003J\t\u0010'\u001a\u00020\u0012H\u00c6\u0003J}\u0010(\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\u000e\b\u0003\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u00072\u0010\b\u0003\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u00072\u0010\b\u0003\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u00072\u0010\b\u0003\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u00072\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00102\b\b\u0003\u0010\u0011\u001a\u00020\u0012H\u00c6\u0001J\u0013\u0010)\u001a\u00020\u00122\b\u0010*\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010+\u001a\u00020,H\u00d6\u0001J\t\u0010-\u001a\u00020.H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u0019\u0010\r\u001a\n\u0012\u0004\u0012\u00020\u000e\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0017R\u0019\u0010\u000b\u001a\n\u0012\u0004\u0012\u00020\f\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u0017R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001a\u0010\u001bR\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u001cR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001eR\u0019\u0010\t\u001a\n\u0012\u0004\u0012\u00020\n\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u0017\u00a8\u0006/"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;", "", "conversionsAPIConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConversionsAPIConfig;", "eventBridgeConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventBridgeConfig;", "dataSets", "", "Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;", "pipelineConfigs", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "dataSourceConfigs", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "dataDestinationConfigs", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "legacyTenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "isAHPSchema", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConversionsAPIConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventBridgeConfig;Ljava/util/List;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Z)V", "getConversionsAPIConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/ConversionsAPIConfig;", "getDataDestinationConfigs", "()Ljava/util/List;", "getDataSets", "getDataSourceConfigs", "getEventBridgeConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/EventBridgeConfig;", "()Z", "getLegacyTenant", "()Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "getPipelineConfigs", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class CapigTenantData {
    @Nullable
    private final ConversionsAPIConfig conversionsAPIConfig;
    @Nullable
    private final EventBridgeConfig eventBridgeConfig;
    @NotNull
    private final List<DataSetData> dataSets;
    @Nullable
    private final List<PipelineConfig> pipelineConfigs;
    @Nullable
    private final List<DataSourceConfig> dataSourceConfigs;
    @Nullable
    private final List<DataDestinationConfig> dataDestinationConfigs;
    @Nullable
    private final Tenant legacyTenant;
    private final boolean isAHPSchema;

    public CapigTenantData(@JsonProperty(value="CONVERSIONS_API_CONFIG") @Nullable ConversionsAPIConfig conversionsAPIConfig, @JsonProperty(value="EVENT_BRIDGE_CONFIG") @Nullable EventBridgeConfig eventBridgeConfig, @JsonProperty(value="DATASETS") @NotNull List<DataSetData> dataSets, @JsonProperty(value="PIPELINE_CONFIGS") @Nullable List<PipelineConfig> pipelineConfigs, @JsonProperty(value="DATASOURCE_CONFIGS") @Nullable List<DataSourceConfig> dataSourceConfigs, @JsonProperty(value="DATADESTINATION_CONFIGS") @Nullable List<DataDestinationConfig> dataDestinationConfigs, @JsonProperty(value="TENANT") @Nullable Tenant legacyTenant, @JsonProperty(value="IS_AHP_SCHEMA") boolean isAHPSchema) {
        Intrinsics.checkNotNullParameter(dataSets, (String)"dataSets");
        this.conversionsAPIConfig = conversionsAPIConfig;
        this.eventBridgeConfig = eventBridgeConfig;
        this.dataSets = dataSets;
        this.pipelineConfigs = pipelineConfigs;
        this.dataSourceConfigs = dataSourceConfigs;
        this.dataDestinationConfigs = dataDestinationConfigs;
        this.legacyTenant = legacyTenant;
        this.isAHPSchema = isAHPSchema;
    }

    public /* synthetic */ CapigTenantData(ConversionsAPIConfig conversionsAPIConfig, EventBridgeConfig eventBridgeConfig, List list, List list2, List list3, List list4, Tenant tenant, boolean bl, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            conversionsAPIConfig = null;
        }
        if ((n & 2) != 0) {
            eventBridgeConfig = null;
        }
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        if ((n & 8) != 0) {
            list2 = null;
        }
        if ((n & 0x10) != 0) {
            list3 = null;
        }
        if ((n & 0x20) != 0) {
            list4 = null;
        }
        if ((n & 0x40) != 0) {
            tenant = null;
        }
        if ((n & 0x80) != 0) {
            bl = false;
        }
        this(conversionsAPIConfig, eventBridgeConfig, list, list2, list3, list4, tenant, bl);
    }

    @Nullable
    public final ConversionsAPIConfig getConversionsAPIConfig() {
        return this.conversionsAPIConfig;
    }

    @Nullable
    public final EventBridgeConfig getEventBridgeConfig() {
        return this.eventBridgeConfig;
    }

    @NotNull
    public final List<DataSetData> getDataSets() {
        return this.dataSets;
    }

    @Nullable
    public final List<PipelineConfig> getPipelineConfigs() {
        return this.pipelineConfigs;
    }

    @Nullable
    public final List<DataSourceConfig> getDataSourceConfigs() {
        return this.dataSourceConfigs;
    }

    @Nullable
    public final List<DataDestinationConfig> getDataDestinationConfigs() {
        return this.dataDestinationConfigs;
    }

    @Nullable
    public final Tenant getLegacyTenant() {
        return this.legacyTenant;
    }

    public final boolean isAHPSchema() {
        return this.isAHPSchema;
    }

    @Nullable
    public final ConversionsAPIConfig component1() {
        return this.conversionsAPIConfig;
    }

    @Nullable
    public final EventBridgeConfig component2() {
        return this.eventBridgeConfig;
    }

    @NotNull
    public final List<DataSetData> component3() {
        return this.dataSets;
    }

    @Nullable
    public final List<PipelineConfig> component4() {
        return this.pipelineConfigs;
    }

    @Nullable
    public final List<DataSourceConfig> component5() {
        return this.dataSourceConfigs;
    }

    @Nullable
    public final List<DataDestinationConfig> component6() {
        return this.dataDestinationConfigs;
    }

    @Nullable
    public final Tenant component7() {
        return this.legacyTenant;
    }

    public final boolean component8() {
        return this.isAHPSchema;
    }

    @NotNull
    public final CapigTenantData copy(@JsonProperty(value="CONVERSIONS_API_CONFIG") @Nullable ConversionsAPIConfig conversionsAPIConfig, @JsonProperty(value="EVENT_BRIDGE_CONFIG") @Nullable EventBridgeConfig eventBridgeConfig, @JsonProperty(value="DATASETS") @NotNull List<DataSetData> dataSets, @JsonProperty(value="PIPELINE_CONFIGS") @Nullable List<PipelineConfig> pipelineConfigs, @JsonProperty(value="DATASOURCE_CONFIGS") @Nullable List<DataSourceConfig> dataSourceConfigs, @JsonProperty(value="DATADESTINATION_CONFIGS") @Nullable List<DataDestinationConfig> dataDestinationConfigs, @JsonProperty(value="TENANT") @Nullable Tenant legacyTenant, @JsonProperty(value="IS_AHP_SCHEMA") boolean isAHPSchema) {
        Intrinsics.checkNotNullParameter(dataSets, (String)"dataSets");
        return new CapigTenantData(conversionsAPIConfig, eventBridgeConfig, dataSets, pipelineConfigs, dataSourceConfigs, dataDestinationConfigs, legacyTenant, isAHPSchema);
    }

    public static /* synthetic */ CapigTenantData copy$default(CapigTenantData capigTenantData, ConversionsAPIConfig conversionsAPIConfig, EventBridgeConfig eventBridgeConfig, List list, List list2, List list3, List list4, Tenant tenant, boolean bl, int n, Object object) {
        if ((n & 1) != 0) {
            conversionsAPIConfig = capigTenantData.conversionsAPIConfig;
        }
        if ((n & 2) != 0) {
            eventBridgeConfig = capigTenantData.eventBridgeConfig;
        }
        if ((n & 4) != 0) {
            list = capigTenantData.dataSets;
        }
        if ((n & 8) != 0) {
            list2 = capigTenantData.pipelineConfigs;
        }
        if ((n & 0x10) != 0) {
            list3 = capigTenantData.dataSourceConfigs;
        }
        if ((n & 0x20) != 0) {
            list4 = capigTenantData.dataDestinationConfigs;
        }
        if ((n & 0x40) != 0) {
            tenant = capigTenantData.legacyTenant;
        }
        if ((n & 0x80) != 0) {
            bl = capigTenantData.isAHPSchema;
        }
        return capigTenantData.copy(conversionsAPIConfig, eventBridgeConfig, list, list2, list3, list4, tenant, bl);
    }

    @NotNull
    public String toString() {
        return "CapigTenantData(conversionsAPIConfig=" + this.conversionsAPIConfig + ", eventBridgeConfig=" + this.eventBridgeConfig + ", dataSets=" + this.dataSets + ", pipelineConfigs=" + this.pipelineConfigs + ", dataSourceConfigs=" + this.dataSourceConfigs + ", dataDestinationConfigs=" + this.dataDestinationConfigs + ", legacyTenant=" + this.legacyTenant + ", isAHPSchema=" + this.isAHPSchema + ")";
    }

    public int hashCode() {
        int result = this.conversionsAPIConfig == null ? 0 : this.conversionsAPIConfig.hashCode();
        result = result * 31 + (this.eventBridgeConfig == null ? 0 : this.eventBridgeConfig.hashCode());
        result = result * 31 + ((Object)this.dataSets).hashCode();
        result = result * 31 + (this.pipelineConfigs == null ? 0 : ((Object)this.pipelineConfigs).hashCode());
        result = result * 31 + (this.dataSourceConfigs == null ? 0 : ((Object)this.dataSourceConfigs).hashCode());
        result = result * 31 + (this.dataDestinationConfigs == null ? 0 : ((Object)this.dataDestinationConfigs).hashCode());
        result = result * 31 + (this.legacyTenant == null ? 0 : this.legacyTenant.hashCode());
        result = result * 31 + Boolean.hashCode(this.isAHPSchema);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof CapigTenantData)) {
            return false;
        }
        CapigTenantData capigTenantData = (CapigTenantData)other;
        if (!Intrinsics.areEqual((Object)this.conversionsAPIConfig, (Object)capigTenantData.conversionsAPIConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventBridgeConfig, (Object)capigTenantData.eventBridgeConfig)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataSets, capigTenantData.dataSets)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.pipelineConfigs, capigTenantData.pipelineConfigs)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataSourceConfigs, capigTenantData.dataSourceConfigs)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.dataDestinationConfigs, capigTenantData.dataDestinationConfigs)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.legacyTenant, (Object)capigTenantData.legacyTenant)) {
            return false;
        }
        return this.isAHPSchema == capigTenantData.isAHPSchema;
    }

    public CapigTenantData() {
        this(null, null, null, null, null, null, null, false, 255, null);
    }
}

