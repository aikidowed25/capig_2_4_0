/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.HashSet;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\"\n\u0002\u0010\u0000\n\u0002\b\u0005\b\u0087\b\u0018\u0000 92\u00020\u0001:\u00019B\u0089\u0001\u0012\n\b\u0001\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0003\u0010\u0004\u001a\u00020\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\b\u001a\u00020\t\u0012\b\b\u0003\u0010\n\u001a\u00020\u000b\u0012\b\b\u0003\u0010\f\u001a\u00020\t\u0012\b\b\u0003\u0010\r\u001a\u00020\t\u0012\b\b\u0003\u0010\u000e\u001a\u00020\t\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u0012\u0018\b\u0003\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0011j\b\u0012\u0004\u0012\u00020\u0007`\u0012\u0012\b\b\u0003\u0010\u0013\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0014J\u0006\u0010&\u001a\u00020\tJ\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0019\u0010(\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0011j\b\u0012\u0004\u0012\u00020\u0007`\u0012H\u00c6\u0003J\t\u0010)\u001a\u00020\u0005H\u00c6\u0003J\t\u0010*\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010+\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010,\u001a\u00020\tH\u00c6\u0003J\t\u0010-\u001a\u00020\u000bH\u00c6\u0003J\t\u0010.\u001a\u00020\tH\u00c6\u0003J\t\u0010/\u001a\u00020\tH\u00c6\u0003J\t\u00100\u001a\u00020\tH\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\u008d\u0001\u00102\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\b\u001a\u00020\t2\b\b\u0003\u0010\n\u001a\u00020\u000b2\b\b\u0003\u0010\f\u001a\u00020\t2\b\b\u0003\u0010\r\u001a\u00020\t2\b\b\u0003\u0010\u000e\u001a\u00020\t2\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00072\u0018\b\u0003\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0011j\b\u0012\u0004\u0012\u00020\u0007`\u00122\b\b\u0003\u0010\u0013\u001a\u00020\u0005H\u00c6\u0001J\u0013\u00103\u001a\u00020\t2\b\u00104\u001a\u0004\u0018\u000105H\u00d6\u0003J\b\u00106\u001a\u00020\u0007H\u0017J\t\u00107\u001a\u00020\u000bH\u00d6\u0001J\t\u00108\u001a\u00020\u0007H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R*\u0010\u0010\u001a\u0012\u0012\u0004\u0012\u00020\u00070\u0011j\b\u0012\u0004\u0012\u00020\u0007`\u0012X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0017\u0010\u0018\"\u0004\b\u0019\u0010\u001aR\u0011\u0010\f\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\u001bR\u0011\u0010\r\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u001bR\u0011\u0010\u000e\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u001bR\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u001bR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010 R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u001a\u0010\u0013\u001a\u00020\u0005X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b#\u0010\u0016\"\u0004\b$\u0010%\u00a8\u0006:"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "tenantData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantData;", "accountMigrationResult", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "newTenantId", "", "isHubMigrated", "", "retryAttempts", "", "isCAPIGMigrated", "isCapigBackupDone", "isHubBackupDone", "oldTenantId", "excludedDatasetsFromMigration", "Ljava/util/HashSet;", "Lkotlin/collections/HashSet;", "tenantDomainOptimizationStatus", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;Ljava/lang/String;ZIZZZLjava/lang/String;Ljava/util/HashSet;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;)V", "getAccountMigrationResult", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "getExcludedDatasetsFromMigration", "()Ljava/util/HashSet;", "setExcludedDatasetsFromMigration", "(Ljava/util/HashSet;)V", "()Z", "getNewTenantId", "()Ljava/lang/String;", "getOldTenantId", "getRetryAttempts", "()I", "getTenantData", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantData;", "getTenantDomainOptimizationStatus", "setTenantDomainOptimizationStatus", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;)V", "canBeRetried", "component1", "component10", "component11", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "other", "", "getKey", "hashCode", "toString", "Companion", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class TenantMigrationConfig
extends BaseConfigObject {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final TenantData tenantData;
    @NotNull
    private final EntityMigrationResult accountMigrationResult;
    @Nullable
    private final String newTenantId;
    private final boolean isHubMigrated;
    private final int retryAttempts;
    private final boolean isCAPIGMigrated;
    private final boolean isCapigBackupDone;
    private final boolean isHubBackupDone;
    @Nullable
    private final String oldTenantId;
    @NotNull
    private HashSet<String> excludedDatasetsFromMigration;
    @NotNull
    private EntityMigrationResult tenantDomainOptimizationStatus;
    public static final int MAX_RETRY_COUNT = 10;

    public TenantMigrationConfig(@JsonProperty(value="TENANT_DATA") @Nullable TenantData tenantData, @JsonProperty(value="ACCOUNT_MIGRATION_STATUS") @NotNull EntityMigrationResult accountMigrationResult, @JsonProperty(value="NEW_TENANT_ID") @Nullable String newTenantId, @JsonProperty(value="IS_HUB_MIGRATED") boolean isHubMigrated, @JsonProperty(value="RETRY_ATTEMPTS") int retryAttempts, @JsonProperty(value="IS_CAPIG_MIGRATED") boolean isCAPIGMigrated, @JsonProperty(value="IS_CAPIG_BACKUP_DONE") boolean isCapigBackupDone, @JsonProperty(value="IS_HUB_BACKUP_DONE") boolean isHubBackupDone, @JsonProperty(value="OLD_TENANT_ID") @Nullable String oldTenantId, @JsonProperty(value="EXCLUDED_DATASETS_FROM_MIGRATION") @NotNull HashSet<String> excludedDatasetsFromMigration, @JsonProperty(value="TENANT_DOMAIN_OPTIMIZATION_STATUS") @NotNull EntityMigrationResult tenantDomainOptimizationStatus) {
        Intrinsics.checkNotNullParameter((Object)accountMigrationResult, (String)"accountMigrationResult");
        Intrinsics.checkNotNullParameter(excludedDatasetsFromMigration, (String)"excludedDatasetsFromMigration");
        Intrinsics.checkNotNullParameter((Object)tenantDomainOptimizationStatus, (String)"tenantDomainOptimizationStatus");
        this.tenantData = tenantData;
        this.accountMigrationResult = accountMigrationResult;
        this.newTenantId = newTenantId;
        this.isHubMigrated = isHubMigrated;
        this.retryAttempts = retryAttempts;
        this.isCAPIGMigrated = isCAPIGMigrated;
        this.isCapigBackupDone = isCapigBackupDone;
        this.isHubBackupDone = isHubBackupDone;
        this.oldTenantId = oldTenantId;
        this.excludedDatasetsFromMigration = excludedDatasetsFromMigration;
        this.tenantDomainOptimizationStatus = tenantDomainOptimizationStatus;
    }

    public /* synthetic */ TenantMigrationConfig(TenantData tenantData, EntityMigrationResult entityMigrationResult, String string, boolean bl, int n, boolean bl2, boolean bl3, boolean bl4, String string2, HashSet hashSet, EntityMigrationResult entityMigrationResult2, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 2) != 0) {
            entityMigrationResult = new EntityMigrationResult(EntityMigrationStatus.NOT_STARTED, "", null, 4, null);
        }
        if ((n2 & 4) != 0) {
            string = null;
        }
        if ((n2 & 8) != 0) {
            bl = false;
        }
        if ((n2 & 0x10) != 0) {
            n = 1;
        }
        if ((n2 & 0x20) != 0) {
            bl2 = false;
        }
        if ((n2 & 0x40) != 0) {
            bl3 = false;
        }
        if ((n2 & 0x80) != 0) {
            bl4 = false;
        }
        if ((n2 & 0x100) != 0) {
            string2 = null;
        }
        if ((n2 & 0x200) != 0) {
            hashSet = new HashSet<String>();
        }
        if ((n2 & 0x400) != 0) {
            entityMigrationResult2 = new EntityMigrationResult(EntityMigrationStatus.NOT_STARTED, "", null, 4, null);
        }
        this(tenantData, entityMigrationResult, string, bl, n, bl2, bl3, bl4, string2, hashSet, entityMigrationResult2);
    }

    @Nullable
    public final TenantData getTenantData() {
        return this.tenantData;
    }

    @NotNull
    public final EntityMigrationResult getAccountMigrationResult() {
        return this.accountMigrationResult;
    }

    @Nullable
    public final String getNewTenantId() {
        return this.newTenantId;
    }

    public final boolean isHubMigrated() {
        return this.isHubMigrated;
    }

    public final int getRetryAttempts() {
        return this.retryAttempts;
    }

    public final boolean isCAPIGMigrated() {
        return this.isCAPIGMigrated;
    }

    public final boolean isCapigBackupDone() {
        return this.isCapigBackupDone;
    }

    public final boolean isHubBackupDone() {
        return this.isHubBackupDone;
    }

    @Nullable
    public final String getOldTenantId() {
        return this.oldTenantId;
    }

    @NotNull
    public final HashSet<String> getExcludedDatasetsFromMigration() {
        return this.excludedDatasetsFromMigration;
    }

    public final void setExcludedDatasetsFromMigration(@NotNull HashSet<String> hashSet) {
        Intrinsics.checkNotNullParameter(hashSet, (String)"<set-?>");
        this.excludedDatasetsFromMigration = hashSet;
    }

    @NotNull
    public final EntityMigrationResult getTenantDomainOptimizationStatus() {
        return this.tenantDomainOptimizationStatus;
    }

    public final void setTenantDomainOptimizationStatus(@NotNull EntityMigrationResult entityMigrationResult) {
        Intrinsics.checkNotNullParameter((Object)entityMigrationResult, (String)"<set-?>");
        this.tenantDomainOptimizationStatus = entityMigrationResult;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "TENANT_MIGRATION_CONFIG";
    }

    public final boolean canBeRetried() {
        return this.retryAttempts < 10;
    }

    @Nullable
    public final TenantData component1() {
        return this.tenantData;
    }

    @NotNull
    public final EntityMigrationResult component2() {
        return this.accountMigrationResult;
    }

    @Nullable
    public final String component3() {
        return this.newTenantId;
    }

    public final boolean component4() {
        return this.isHubMigrated;
    }

    public final int component5() {
        return this.retryAttempts;
    }

    public final boolean component6() {
        return this.isCAPIGMigrated;
    }

    public final boolean component7() {
        return this.isCapigBackupDone;
    }

    public final boolean component8() {
        return this.isHubBackupDone;
    }

    @Nullable
    public final String component9() {
        return this.oldTenantId;
    }

    @NotNull
    public final HashSet<String> component10() {
        return this.excludedDatasetsFromMigration;
    }

    @NotNull
    public final EntityMigrationResult component11() {
        return this.tenantDomainOptimizationStatus;
    }

    @NotNull
    public final TenantMigrationConfig copy(@JsonProperty(value="TENANT_DATA") @Nullable TenantData tenantData, @JsonProperty(value="ACCOUNT_MIGRATION_STATUS") @NotNull EntityMigrationResult accountMigrationResult, @JsonProperty(value="NEW_TENANT_ID") @Nullable String newTenantId, @JsonProperty(value="IS_HUB_MIGRATED") boolean isHubMigrated, @JsonProperty(value="RETRY_ATTEMPTS") int retryAttempts, @JsonProperty(value="IS_CAPIG_MIGRATED") boolean isCAPIGMigrated, @JsonProperty(value="IS_CAPIG_BACKUP_DONE") boolean isCapigBackupDone, @JsonProperty(value="IS_HUB_BACKUP_DONE") boolean isHubBackupDone, @JsonProperty(value="OLD_TENANT_ID") @Nullable String oldTenantId, @JsonProperty(value="EXCLUDED_DATASETS_FROM_MIGRATION") @NotNull HashSet<String> excludedDatasetsFromMigration, @JsonProperty(value="TENANT_DOMAIN_OPTIMIZATION_STATUS") @NotNull EntityMigrationResult tenantDomainOptimizationStatus) {
        Intrinsics.checkNotNullParameter((Object)accountMigrationResult, (String)"accountMigrationResult");
        Intrinsics.checkNotNullParameter(excludedDatasetsFromMigration, (String)"excludedDatasetsFromMigration");
        Intrinsics.checkNotNullParameter((Object)tenantDomainOptimizationStatus, (String)"tenantDomainOptimizationStatus");
        return new TenantMigrationConfig(tenantData, accountMigrationResult, newTenantId, isHubMigrated, retryAttempts, isCAPIGMigrated, isCapigBackupDone, isHubBackupDone, oldTenantId, excludedDatasetsFromMigration, tenantDomainOptimizationStatus);
    }

    public static /* synthetic */ TenantMigrationConfig copy$default(TenantMigrationConfig tenantMigrationConfig, TenantData tenantData, EntityMigrationResult entityMigrationResult, String string, boolean bl, int n, boolean bl2, boolean bl3, boolean bl4, String string2, HashSet hashSet, EntityMigrationResult entityMigrationResult2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            tenantData = tenantMigrationConfig.tenantData;
        }
        if ((n2 & 2) != 0) {
            entityMigrationResult = tenantMigrationConfig.accountMigrationResult;
        }
        if ((n2 & 4) != 0) {
            string = tenantMigrationConfig.newTenantId;
        }
        if ((n2 & 8) != 0) {
            bl = tenantMigrationConfig.isHubMigrated;
        }
        if ((n2 & 0x10) != 0) {
            n = tenantMigrationConfig.retryAttempts;
        }
        if ((n2 & 0x20) != 0) {
            bl2 = tenantMigrationConfig.isCAPIGMigrated;
        }
        if ((n2 & 0x40) != 0) {
            bl3 = tenantMigrationConfig.isCapigBackupDone;
        }
        if ((n2 & 0x80) != 0) {
            bl4 = tenantMigrationConfig.isHubBackupDone;
        }
        if ((n2 & 0x100) != 0) {
            string2 = tenantMigrationConfig.oldTenantId;
        }
        if ((n2 & 0x200) != 0) {
            hashSet = tenantMigrationConfig.excludedDatasetsFromMigration;
        }
        if ((n2 & 0x400) != 0) {
            entityMigrationResult2 = tenantMigrationConfig.tenantDomainOptimizationStatus;
        }
        return tenantMigrationConfig.copy(tenantData, entityMigrationResult, string, bl, n, bl2, bl3, bl4, string2, hashSet, entityMigrationResult2);
    }

    @NotNull
    public String toString() {
        return "TenantMigrationConfig(tenantData=" + this.tenantData + ", accountMigrationResult=" + this.accountMigrationResult + ", newTenantId=" + this.newTenantId + ", isHubMigrated=" + this.isHubMigrated + ", retryAttempts=" + this.retryAttempts + ", isCAPIGMigrated=" + this.isCAPIGMigrated + ", isCapigBackupDone=" + this.isCapigBackupDone + ", isHubBackupDone=" + this.isHubBackupDone + ", oldTenantId=" + this.oldTenantId + ", excludedDatasetsFromMigration=" + this.excludedDatasetsFromMigration + ", tenantDomainOptimizationStatus=" + this.tenantDomainOptimizationStatus + ")";
    }

    public int hashCode() {
        int result = this.tenantData == null ? 0 : this.tenantData.hashCode();
        result = result * 31 + this.accountMigrationResult.hashCode();
        result = result * 31 + (this.newTenantId == null ? 0 : this.newTenantId.hashCode());
        result = result * 31 + Boolean.hashCode(this.isHubMigrated);
        result = result * 31 + Integer.hashCode(this.retryAttempts);
        result = result * 31 + Boolean.hashCode(this.isCAPIGMigrated);
        result = result * 31 + Boolean.hashCode(this.isCapigBackupDone);
        result = result * 31 + Boolean.hashCode(this.isHubBackupDone);
        result = result * 31 + (this.oldTenantId == null ? 0 : this.oldTenantId.hashCode());
        result = result * 31 + this.excludedDatasetsFromMigration.hashCode();
        result = result * 31 + this.tenantDomainOptimizationStatus.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantMigrationConfig)) {
            return false;
        }
        TenantMigrationConfig tenantMigrationConfig = (TenantMigrationConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.tenantData, (Object)tenantMigrationConfig.tenantData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.accountMigrationResult, (Object)tenantMigrationConfig.accountMigrationResult)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.newTenantId, (Object)tenantMigrationConfig.newTenantId)) {
            return false;
        }
        if (this.isHubMigrated != tenantMigrationConfig.isHubMigrated) {
            return false;
        }
        if (this.retryAttempts != tenantMigrationConfig.retryAttempts) {
            return false;
        }
        if (this.isCAPIGMigrated != tenantMigrationConfig.isCAPIGMigrated) {
            return false;
        }
        if (this.isCapigBackupDone != tenantMigrationConfig.isCapigBackupDone) {
            return false;
        }
        if (this.isHubBackupDone != tenantMigrationConfig.isHubBackupDone) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.oldTenantId, (Object)tenantMigrationConfig.oldTenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.excludedDatasetsFromMigration, tenantMigrationConfig.excludedDatasetsFromMigration)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.tenantDomainOptimizationStatus, (Object)tenantMigrationConfig.tenantDomainOptimizationStatus);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig$Companion;", "", "()V", "MAX_RETRY_COUNT", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

