/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages;

import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerFeaturesAvailability;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerConsentSettings;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerFeatures;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010%\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0013\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BG\u0012\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u0012\b\b\u0003\u0010\u0006\u001a\u00020\u0007\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t\u0012\b\b\u0003\u0010\n\u001a\u00020\u000b\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\u0002\u0010\u000eJ\u0015\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0007H\u00c6\u0003J\u000b\u0010\u001a\u001a\u0004\u0018\u00010\tH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u000bH\u00c6\u0003J\u000b\u0010\u001c\u001a\u0004\u0018\u00010\rH\u00c6\u0003JK\u0010\u001d\u001a\u00020\u00002\u0014\b\u0003\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00072\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\rH\u00c6\u0001J\u0013\u0010\u001e\u001a\u00020\u00072\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0004H\u00d6\u0001R\u0011\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u000fR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0013\u0010\f\u001a\u0004\u0018\u00010\r\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\b\u001a\u0004\u0018\u00010\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0015R\u001d\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0016\u0010\u0017\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/PartnerMigrationData;", "", "tenantMigrationData", "", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/TenantMigrationData;", "isTenantDataFetched", "", "partnerFeaturesAvailability", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerFeaturesAvailability;", "partnerConsentSettings", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerConsentSettings;", "partnerFeatures", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatures;", "(Ljava/util/Map;ZLcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerFeaturesAvailability;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerConsentSettings;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatures;)V", "()Z", "getPartnerConsentSettings", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerConsentSettings;", "getPartnerFeatures", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatures;", "getPartnerFeaturesAvailability", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerFeaturesAvailability;", "getTenantMigrationData", "()Ljava/util/Map;", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class PartnerMigrationData {
    @NotNull
    private final Map<String, TenantMigrationData> tenantMigrationData;
    private final boolean isTenantDataFetched;
    @Nullable
    private final PartnerFeaturesAvailability partnerFeaturesAvailability;
    @NotNull
    private final PartnerConsentSettings partnerConsentSettings;
    @Nullable
    private final PartnerFeatures partnerFeatures;

    public PartnerMigrationData(@JsonProperty(value="TENANT_MIGRATION_DATA") @NotNull Map<String, TenantMigrationData> tenantMigrationData, @JsonProperty(value="IS_TENANT_DATA_FETCHED") boolean isTenantDataFetched, @JsonProperty(value="PARTNER_FEATURES_AVAILABILITY") @Nullable PartnerFeaturesAvailability partnerFeaturesAvailability, @JsonProperty(value="PARTNER_CONSENT_SETTINGS") @NotNull PartnerConsentSettings partnerConsentSettings, @JsonProperty(value="PARTNER_FEATURES_MIGRATION_STATUS") @Nullable PartnerFeatures partnerFeatures) {
        Intrinsics.checkNotNullParameter(tenantMigrationData, (String)"tenantMigrationData");
        Intrinsics.checkNotNullParameter((Object)partnerConsentSettings, (String)"partnerConsentSettings");
        this.tenantMigrationData = tenantMigrationData;
        this.isTenantDataFetched = isTenantDataFetched;
        this.partnerFeaturesAvailability = partnerFeaturesAvailability;
        this.partnerConsentSettings = partnerConsentSettings;
        this.partnerFeatures = partnerFeatures;
    }

    public /* synthetic */ PartnerMigrationData(Map map, boolean bl, PartnerFeaturesAvailability partnerFeaturesAvailability, PartnerConsentSettings partnerConsentSettings, PartnerFeatures partnerFeatures, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            map = new LinkedHashMap();
        }
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            partnerFeaturesAvailability = null;
        }
        if ((n & 8) != 0) {
            partnerConsentSettings = new PartnerConsentSettings(false, false, false, 7, null);
        }
        if ((n & 0x10) != 0) {
            partnerFeatures = new PartnerFeatures(null, null, 3, null);
        }
        this(map, bl, partnerFeaturesAvailability, partnerConsentSettings, partnerFeatures);
    }

    @NotNull
    public final Map<String, TenantMigrationData> getTenantMigrationData() {
        return this.tenantMigrationData;
    }

    public final boolean isTenantDataFetched() {
        return this.isTenantDataFetched;
    }

    @Nullable
    public final PartnerFeaturesAvailability getPartnerFeaturesAvailability() {
        return this.partnerFeaturesAvailability;
    }

    @NotNull
    public final PartnerConsentSettings getPartnerConsentSettings() {
        return this.partnerConsentSettings;
    }

    @Nullable
    public final PartnerFeatures getPartnerFeatures() {
        return this.partnerFeatures;
    }

    @NotNull
    public final Map<String, TenantMigrationData> component1() {
        return this.tenantMigrationData;
    }

    public final boolean component2() {
        return this.isTenantDataFetched;
    }

    @Nullable
    public final PartnerFeaturesAvailability component3() {
        return this.partnerFeaturesAvailability;
    }

    @NotNull
    public final PartnerConsentSettings component4() {
        return this.partnerConsentSettings;
    }

    @Nullable
    public final PartnerFeatures component5() {
        return this.partnerFeatures;
    }

    @NotNull
    public final PartnerMigrationData copy(@JsonProperty(value="TENANT_MIGRATION_DATA") @NotNull Map<String, TenantMigrationData> tenantMigrationData, @JsonProperty(value="IS_TENANT_DATA_FETCHED") boolean isTenantDataFetched, @JsonProperty(value="PARTNER_FEATURES_AVAILABILITY") @Nullable PartnerFeaturesAvailability partnerFeaturesAvailability, @JsonProperty(value="PARTNER_CONSENT_SETTINGS") @NotNull PartnerConsentSettings partnerConsentSettings, @JsonProperty(value="PARTNER_FEATURES_MIGRATION_STATUS") @Nullable PartnerFeatures partnerFeatures) {
        Intrinsics.checkNotNullParameter(tenantMigrationData, (String)"tenantMigrationData");
        Intrinsics.checkNotNullParameter((Object)partnerConsentSettings, (String)"partnerConsentSettings");
        return new PartnerMigrationData(tenantMigrationData, isTenantDataFetched, partnerFeaturesAvailability, partnerConsentSettings, partnerFeatures);
    }

    public static /* synthetic */ PartnerMigrationData copy$default(PartnerMigrationData partnerMigrationData, Map map, boolean bl, PartnerFeaturesAvailability partnerFeaturesAvailability, PartnerConsentSettings partnerConsentSettings, PartnerFeatures partnerFeatures, int n, Object object) {
        if ((n & 1) != 0) {
            map = partnerMigrationData.tenantMigrationData;
        }
        if ((n & 2) != 0) {
            bl = partnerMigrationData.isTenantDataFetched;
        }
        if ((n & 4) != 0) {
            partnerFeaturesAvailability = partnerMigrationData.partnerFeaturesAvailability;
        }
        if ((n & 8) != 0) {
            partnerConsentSettings = partnerMigrationData.partnerConsentSettings;
        }
        if ((n & 0x10) != 0) {
            partnerFeatures = partnerMigrationData.partnerFeatures;
        }
        return partnerMigrationData.copy(map, bl, partnerFeaturesAvailability, partnerConsentSettings, partnerFeatures);
    }

    @NotNull
    public String toString() {
        return "PartnerMigrationData(tenantMigrationData=" + this.tenantMigrationData + ", isTenantDataFetched=" + this.isTenantDataFetched + ", partnerFeaturesAvailability=" + this.partnerFeaturesAvailability + ", partnerConsentSettings=" + this.partnerConsentSettings + ", partnerFeatures=" + this.partnerFeatures + ")";
    }

    public int hashCode() {
        int result = ((Object)this.tenantMigrationData).hashCode();
        result = result * 31 + Boolean.hashCode(this.isTenantDataFetched);
        result = result * 31 + (this.partnerFeaturesAvailability == null ? 0 : this.partnerFeaturesAvailability.hashCode());
        result = result * 31 + this.partnerConsentSettings.hashCode();
        result = result * 31 + (this.partnerFeatures == null ? 0 : this.partnerFeatures.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerMigrationData)) {
            return false;
        }
        PartnerMigrationData partnerMigrationData = (PartnerMigrationData)other;
        if (!Intrinsics.areEqual(this.tenantMigrationData, partnerMigrationData.tenantMigrationData)) {
            return false;
        }
        if (this.isTenantDataFetched != partnerMigrationData.isTenantDataFetched) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerFeaturesAvailability, (Object)partnerMigrationData.partnerFeaturesAvailability)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerConsentSettings, (Object)partnerMigrationData.partnerConsentSettings)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.partnerFeatures, (Object)partnerMigrationData.partnerFeatures);
    }

    public PartnerMigrationData() {
        this(null, false, null, null, null, 31, null);
    }
}

