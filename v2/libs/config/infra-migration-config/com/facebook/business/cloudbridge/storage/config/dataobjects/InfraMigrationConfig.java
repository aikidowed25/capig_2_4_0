/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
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

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.UUID;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@CoverageIgnore(reason="Config is tested in root folder, can be ignored")
@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b2\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 R2\u00020\u0001:\u0001RB#\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bB\u00b5\u0001\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u0012\b\b\u0003\u0010\u000b\u001a\u00020\f\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e\u0012\b\b\u0003\u0010\u000f\u001a\u00020\u000e\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\n\u0012\b\b\u0003\u0010\u0011\u001a\u00020\u0012\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\n\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\n\u0012\b\b\u0003\u0010\u0016\u001a\u00020\u0012\u0012\b\b\u0003\u0010\u0017\u001a\u00020\u0012\u0012\b\b\u0003\u0010\u0018\u001a\u00020\u0012\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\u0002\u0010\u001bJ\t\u00109\u001a\u00020\nH\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010=\u001a\u00020\u0012H\u00c6\u0003J\t\u0010>\u001a\u00020\u0012H\u00c6\u0003J\t\u0010?\u001a\u00020\u0012H\u00c6\u0003J\u000b\u0010@\u001a\u0004\u0018\u00010\u001aH\u00c6\u0003J\t\u0010A\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J\t\u0010D\u001a\u00020\fH\u00c6\u0003J\u0010\u0010E\u001a\u0004\u0018\u00010\u000eH\u00c6\u0003\u00a2\u0006\u0002\u0010,J\t\u0010F\u001a\u00020\u000eH\u00c6\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\t\u0010H\u001a\u00020\u0012H\u00c6\u0003J\u00be\u0001\u0010I\u001a\u00020\u00002\b\b\u0003\u0010\t\u001a\u00020\n2\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00072\b\b\u0003\u0010\u000b\u001a\u00020\f2\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\b\u0003\u0010\u000f\u001a\u00020\u000e2\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\u0011\u001a\u00020\u00122\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\n2\b\b\u0003\u0010\u0016\u001a\u00020\u00122\b\b\u0003\u0010\u0017\u001a\u00020\u00122\b\b\u0003\u0010\u0018\u001a\u00020\u00122\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u00c6\u0001\u00a2\u0006\u0002\u0010JJ\u0013\u0010K\u001a\u00020\u00122\b\u0010L\u001a\u0004\u0018\u00010MH\u00d6\u0003J\b\u0010N\u001a\u00020\nH\u0017J\t\u0010O\u001a\u00020PH\u00d6\u0001J\t\u0010Q\u001a\u00020\nH\u00d6\u0001R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0011\u0010\u000f\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001fR\u0011\u0010\u0017\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010!R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001dR\u0011\u0010\u000b\u001a\u00020\f\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010&R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u001a\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010(R\u0011\u0010\u0011\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010!R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0015\u0010\r\u001a\u0004\u0018\u00010\u000e\u00a2\u0006\n\n\u0002\u0010-\u001a\u0004\b+\u0010,R\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010/\"\u0004\b0\u00101R\u0011\u0010\u0018\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010!R\u0011\u0010\u0016\u001a\u00020\u0012\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010!R\u001a\u0010\u0002\u001a\u00020\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u00105\"\u0004\b6\u00107R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\u001d\u00a8\u0006S"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "stage", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStage;", "instanceAccessData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/MigrationInstanceAccessData;", "partnerMigrationData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/PartnerMigrationData;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStage;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/MigrationInstanceAccessData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/PartnerMigrationData;)V", "id", "", "infraMigrationResult", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "migrationStartTime", "", "createdAt", "migratingCluster", "isTenantLevelMigration", "", "tenantId", "migratingInstanceId", "boostrapMigrationCode", "skipPartnerData", "hasAtLeastOneFailedTenant", "shouldAskForCloudflareMigrationConsent", "instanceMetadata", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStage;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/MigrationInstanceAccessData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/PartnerMigrationData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;Ljava/lang/Long;JLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;)V", "getBoostrapMigrationCode", "()Ljava/lang/String;", "getCreatedAt", "()J", "getHasAtLeastOneFailedTenant", "()Z", "getId", "getInfraMigrationResult", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "getInstanceAccessData", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/MigrationInstanceAccessData;", "getInstanceMetadata", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "getMigratingCluster", "getMigratingInstanceId", "getMigrationStartTime", "()Ljava/lang/Long;", "Ljava/lang/Long;", "getPartnerMigrationData", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/PartnerMigrationData;", "setPartnerMigrationData", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/PartnerMigrationData;)V", "getShouldAskForCloudflareMigrationConsent", "getSkipPartnerData", "getStage", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStage;", "setStage", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStage;)V", "getTenantId", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MigrationStage;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/MigrationInstanceAccessData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/PartnerMigrationData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;Ljava/lang/Long;JLjava/lang/String;ZLjava/lang/String;Ljava/lang/String;Ljava/lang/String;ZZZLcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;)Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "equals", "other", "", "getKey", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class InfraMigrationConfig
extends BaseConfigObject {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final String id;
    @NotNull
    private MigrationStage stage;
    @Nullable
    private final MigrationInstanceAccessData instanceAccessData;
    @Nullable
    private PartnerMigrationData partnerMigrationData;
    @NotNull
    private final EntityMigrationResult infraMigrationResult;
    @Nullable
    private final Long migrationStartTime;
    private final long createdAt;
    @Nullable
    private final String migratingCluster;
    private final boolean isTenantLevelMigration;
    @Nullable
    private final String tenantId;
    @Nullable
    private final String migratingInstanceId;
    @Nullable
    private final String boostrapMigrationCode;
    private final boolean skipPartnerData;
    private final boolean hasAtLeastOneFailedTenant;
    private final boolean shouldAskForCloudflareMigrationConsent;
    @Nullable
    private final InstanceMetadata instanceMetadata;

    public InfraMigrationConfig(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="STAGE") @NotNull MigrationStage stage, @JsonProperty(value="INSTANCE_ACCESS_DATA") @Nullable MigrationInstanceAccessData instanceAccessData, @JsonProperty(value="PARTNER_MIGRATION_DATA") @Nullable PartnerMigrationData partnerMigrationData, @JsonProperty(value="INFRA_MIGRATION_STATUS") @NotNull EntityMigrationResult infraMigrationResult, @JsonProperty(value="MIGRATION_START_TIME") @Nullable Long migrationStartTime, @JsonProperty(value="CREATED_AT") long createdAt, @JsonProperty(value="MIGRATION_CLUSTER") @Nullable String migratingCluster, @JsonProperty(value="IS_TENANT_LEVEL_MIGRATION") boolean isTenantLevelMigration, @JsonProperty(value="TENANT_ID") @Nullable String tenantId, @JsonProperty(value="MIGRATION_INSTANCE_ID") @Nullable String migratingInstanceId, @JsonProperty(value="BOOTSTRAP_MIGRATION_CODE") @Nullable String boostrapMigrationCode, @JsonProperty(value="SKIP_PARTNER_DATA") boolean skipPartnerData, @JsonProperty(value="HAS_AT_LEAST_ONE_FAILED_TENANT") boolean hasAtLeastOneFailedTenant, @JsonProperty(value="SHOULD_ASK_FOR_CLOUDFLARE_MIGRATION_CONSENT") boolean shouldAskForCloudflareMigrationConsent, @JsonProperty(value="INSTANCE_METADATA") @Nullable InstanceMetadata instanceMetadata) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)((Object)stage), (String)"stage");
        Intrinsics.checkNotNullParameter((Object)infraMigrationResult, (String)"infraMigrationResult");
        this.id = id;
        this.stage = stage;
        this.instanceAccessData = instanceAccessData;
        this.partnerMigrationData = partnerMigrationData;
        this.infraMigrationResult = infraMigrationResult;
        this.migrationStartTime = migrationStartTime;
        this.createdAt = createdAt;
        this.migratingCluster = migratingCluster;
        this.isTenantLevelMigration = isTenantLevelMigration;
        this.tenantId = tenantId;
        this.migratingInstanceId = migratingInstanceId;
        this.boostrapMigrationCode = boostrapMigrationCode;
        this.skipPartnerData = skipPartnerData;
        this.hasAtLeastOneFailedTenant = hasAtLeastOneFailedTenant;
        this.shouldAskForCloudflareMigrationConsent = shouldAskForCloudflareMigrationConsent;
        this.instanceMetadata = instanceMetadata;
    }

    public /* synthetic */ InfraMigrationConfig(String string, MigrationStage migrationStage, MigrationInstanceAccessData migrationInstanceAccessData, PartnerMigrationData partnerMigrationData, EntityMigrationResult entityMigrationResult, Long l, long l2, String string2, boolean bl, String string3, String string4, String string5, boolean bl2, boolean bl3, boolean bl4, InstanceMetadata instanceMetadata, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            migrationInstanceAccessData = null;
        }
        if ((n & 8) != 0) {
            partnerMigrationData = null;
        }
        if ((n & 0x10) != 0) {
            entityMigrationResult = new EntityMigrationResult(EntityMigrationStatus.NOT_STARTED, "", null, 4, null);
        }
        if ((n & 0x20) != 0) {
            l = null;
        }
        if ((n & 0x40) != 0) {
            l2 = 0L;
        }
        if ((n & 0x80) != 0) {
            string2 = null;
        }
        if ((n & 0x100) != 0) {
            bl = false;
        }
        if ((n & 0x200) != 0) {
            string3 = null;
        }
        if ((n & 0x400) != 0) {
            string4 = null;
        }
        if ((n & 0x800) != 0) {
            string5 = null;
        }
        if ((n & 0x1000) != 0) {
            bl2 = false;
        }
        if ((n & 0x2000) != 0) {
            bl3 = false;
        }
        if ((n & 0x4000) != 0) {
            bl4 = false;
        }
        if ((n & 0x8000) != 0) {
            instanceMetadata = null;
        }
        this(string, migrationStage, migrationInstanceAccessData, partnerMigrationData, entityMigrationResult, l, l2, string2, bl, string3, string4, string5, bl2, bl3, bl4, instanceMetadata);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final MigrationStage getStage() {
        return this.stage;
    }

    public final void setStage(@NotNull MigrationStage migrationStage) {
        Intrinsics.checkNotNullParameter((Object)((Object)migrationStage), (String)"<set-?>");
        this.stage = migrationStage;
    }

    @Nullable
    public final MigrationInstanceAccessData getInstanceAccessData() {
        return this.instanceAccessData;
    }

    @Nullable
    public final PartnerMigrationData getPartnerMigrationData() {
        return this.partnerMigrationData;
    }

    public final void setPartnerMigrationData(@Nullable PartnerMigrationData partnerMigrationData) {
        this.partnerMigrationData = partnerMigrationData;
    }

    @NotNull
    public final EntityMigrationResult getInfraMigrationResult() {
        return this.infraMigrationResult;
    }

    @Nullable
    public final Long getMigrationStartTime() {
        return this.migrationStartTime;
    }

    public final long getCreatedAt() {
        return this.createdAt;
    }

    @Nullable
    public final String getMigratingCluster() {
        return this.migratingCluster;
    }

    public final boolean isTenantLevelMigration() {
        return this.isTenantLevelMigration;
    }

    @Nullable
    public final String getTenantId() {
        return this.tenantId;
    }

    @Nullable
    public final String getMigratingInstanceId() {
        return this.migratingInstanceId;
    }

    @Nullable
    public final String getBoostrapMigrationCode() {
        return this.boostrapMigrationCode;
    }

    public final boolean getSkipPartnerData() {
        return this.skipPartnerData;
    }

    public final boolean getHasAtLeastOneFailedTenant() {
        return this.hasAtLeastOneFailedTenant;
    }

    public final boolean getShouldAskForCloudflareMigrationConsent() {
        return this.shouldAskForCloudflareMigrationConsent;
    }

    @Nullable
    public final InstanceMetadata getInstanceMetadata() {
        return this.instanceMetadata;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "INFRA_MIGRATION_CONFIG";
    }

    public InfraMigrationConfig(@NotNull MigrationStage stage, @Nullable MigrationInstanceAccessData instanceAccessData, @Nullable PartnerMigrationData partnerMigrationData) {
        Intrinsics.checkNotNullParameter((Object)((Object)stage), (String)"stage");
        this(Companion.generateMigrationId(), stage, instanceAccessData, partnerMigrationData, null, null, 0L, null, false, null, null, null, false, false, false, null, 65520, null);
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final MigrationStage component2() {
        return this.stage;
    }

    @Nullable
    public final MigrationInstanceAccessData component3() {
        return this.instanceAccessData;
    }

    @Nullable
    public final PartnerMigrationData component4() {
        return this.partnerMigrationData;
    }

    @NotNull
    public final EntityMigrationResult component5() {
        return this.infraMigrationResult;
    }

    @Nullable
    public final Long component6() {
        return this.migrationStartTime;
    }

    public final long component7() {
        return this.createdAt;
    }

    @Nullable
    public final String component8() {
        return this.migratingCluster;
    }

    public final boolean component9() {
        return this.isTenantLevelMigration;
    }

    @Nullable
    public final String component10() {
        return this.tenantId;
    }

    @Nullable
    public final String component11() {
        return this.migratingInstanceId;
    }

    @Nullable
    public final String component12() {
        return this.boostrapMigrationCode;
    }

    public final boolean component13() {
        return this.skipPartnerData;
    }

    public final boolean component14() {
        return this.hasAtLeastOneFailedTenant;
    }

    public final boolean component15() {
        return this.shouldAskForCloudflareMigrationConsent;
    }

    @Nullable
    public final InstanceMetadata component16() {
        return this.instanceMetadata;
    }

    @NotNull
    public final InfraMigrationConfig copy(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="STAGE") @NotNull MigrationStage stage, @JsonProperty(value="INSTANCE_ACCESS_DATA") @Nullable MigrationInstanceAccessData instanceAccessData, @JsonProperty(value="PARTNER_MIGRATION_DATA") @Nullable PartnerMigrationData partnerMigrationData, @JsonProperty(value="INFRA_MIGRATION_STATUS") @NotNull EntityMigrationResult infraMigrationResult, @JsonProperty(value="MIGRATION_START_TIME") @Nullable Long migrationStartTime, @JsonProperty(value="CREATED_AT") long createdAt, @JsonProperty(value="MIGRATION_CLUSTER") @Nullable String migratingCluster, @JsonProperty(value="IS_TENANT_LEVEL_MIGRATION") boolean isTenantLevelMigration, @JsonProperty(value="TENANT_ID") @Nullable String tenantId, @JsonProperty(value="MIGRATION_INSTANCE_ID") @Nullable String migratingInstanceId, @JsonProperty(value="BOOTSTRAP_MIGRATION_CODE") @Nullable String boostrapMigrationCode, @JsonProperty(value="SKIP_PARTNER_DATA") boolean skipPartnerData, @JsonProperty(value="HAS_AT_LEAST_ONE_FAILED_TENANT") boolean hasAtLeastOneFailedTenant, @JsonProperty(value="SHOULD_ASK_FOR_CLOUDFLARE_MIGRATION_CONSENT") boolean shouldAskForCloudflareMigrationConsent, @JsonProperty(value="INSTANCE_METADATA") @Nullable InstanceMetadata instanceMetadata) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)((Object)stage), (String)"stage");
        Intrinsics.checkNotNullParameter((Object)infraMigrationResult, (String)"infraMigrationResult");
        return new InfraMigrationConfig(id, stage, instanceAccessData, partnerMigrationData, infraMigrationResult, migrationStartTime, createdAt, migratingCluster, isTenantLevelMigration, tenantId, migratingInstanceId, boostrapMigrationCode, skipPartnerData, hasAtLeastOneFailedTenant, shouldAskForCloudflareMigrationConsent, instanceMetadata);
    }

    public static /* synthetic */ InfraMigrationConfig copy$default(InfraMigrationConfig infraMigrationConfig, String string, MigrationStage migrationStage, MigrationInstanceAccessData migrationInstanceAccessData, PartnerMigrationData partnerMigrationData, EntityMigrationResult entityMigrationResult, Long l, long l2, String string2, boolean bl, String string3, String string4, String string5, boolean bl2, boolean bl3, boolean bl4, InstanceMetadata instanceMetadata, int n, Object object) {
        if ((n & 1) != 0) {
            string = infraMigrationConfig.id;
        }
        if ((n & 2) != 0) {
            migrationStage = infraMigrationConfig.stage;
        }
        if ((n & 4) != 0) {
            migrationInstanceAccessData = infraMigrationConfig.instanceAccessData;
        }
        if ((n & 8) != 0) {
            partnerMigrationData = infraMigrationConfig.partnerMigrationData;
        }
        if ((n & 0x10) != 0) {
            entityMigrationResult = infraMigrationConfig.infraMigrationResult;
        }
        if ((n & 0x20) != 0) {
            l = infraMigrationConfig.migrationStartTime;
        }
        if ((n & 0x40) != 0) {
            l2 = infraMigrationConfig.createdAt;
        }
        if ((n & 0x80) != 0) {
            string2 = infraMigrationConfig.migratingCluster;
        }
        if ((n & 0x100) != 0) {
            bl = infraMigrationConfig.isTenantLevelMigration;
        }
        if ((n & 0x200) != 0) {
            string3 = infraMigrationConfig.tenantId;
        }
        if ((n & 0x400) != 0) {
            string4 = infraMigrationConfig.migratingInstanceId;
        }
        if ((n & 0x800) != 0) {
            string5 = infraMigrationConfig.boostrapMigrationCode;
        }
        if ((n & 0x1000) != 0) {
            bl2 = infraMigrationConfig.skipPartnerData;
        }
        if ((n & 0x2000) != 0) {
            bl3 = infraMigrationConfig.hasAtLeastOneFailedTenant;
        }
        if ((n & 0x4000) != 0) {
            bl4 = infraMigrationConfig.shouldAskForCloudflareMigrationConsent;
        }
        if ((n & 0x8000) != 0) {
            instanceMetadata = infraMigrationConfig.instanceMetadata;
        }
        return infraMigrationConfig.copy(string, migrationStage, migrationInstanceAccessData, partnerMigrationData, entityMigrationResult, l, l2, string2, bl, string3, string4, string5, bl2, bl3, bl4, instanceMetadata);
    }

    @NotNull
    public String toString() {
        return "InfraMigrationConfig(id=" + this.id + ", stage=" + this.stage + ", instanceAccessData=" + this.instanceAccessData + ", partnerMigrationData=" + this.partnerMigrationData + ", infraMigrationResult=" + this.infraMigrationResult + ", migrationStartTime=" + this.migrationStartTime + ", createdAt=" + this.createdAt + ", migratingCluster=" + this.migratingCluster + ", isTenantLevelMigration=" + this.isTenantLevelMigration + ", tenantId=" + this.tenantId + ", migratingInstanceId=" + this.migratingInstanceId + ", boostrapMigrationCode=" + this.boostrapMigrationCode + ", skipPartnerData=" + this.skipPartnerData + ", hasAtLeastOneFailedTenant=" + this.hasAtLeastOneFailedTenant + ", shouldAskForCloudflareMigrationConsent=" + this.shouldAskForCloudflareMigrationConsent + ", instanceMetadata=" + this.instanceMetadata + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.stage.hashCode();
        result = result * 31 + (this.instanceAccessData == null ? 0 : this.instanceAccessData.hashCode());
        result = result * 31 + (this.partnerMigrationData == null ? 0 : this.partnerMigrationData.hashCode());
        result = result * 31 + this.infraMigrationResult.hashCode();
        result = result * 31 + (this.migrationStartTime == null ? 0 : ((Object)this.migrationStartTime).hashCode());
        result = result * 31 + Long.hashCode(this.createdAt);
        result = result * 31 + (this.migratingCluster == null ? 0 : this.migratingCluster.hashCode());
        result = result * 31 + Boolean.hashCode(this.isTenantLevelMigration);
        result = result * 31 + (this.tenantId == null ? 0 : this.tenantId.hashCode());
        result = result * 31 + (this.migratingInstanceId == null ? 0 : this.migratingInstanceId.hashCode());
        result = result * 31 + (this.boostrapMigrationCode == null ? 0 : this.boostrapMigrationCode.hashCode());
        result = result * 31 + Boolean.hashCode(this.skipPartnerData);
        result = result * 31 + Boolean.hashCode(this.hasAtLeastOneFailedTenant);
        result = result * 31 + Boolean.hashCode(this.shouldAskForCloudflareMigrationConsent);
        result = result * 31 + (this.instanceMetadata == null ? 0 : this.instanceMetadata.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfraMigrationConfig)) {
            return false;
        }
        InfraMigrationConfig infraMigrationConfig = (InfraMigrationConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.id, (Object)infraMigrationConfig.id)) {
            return false;
        }
        if (this.stage != infraMigrationConfig.stage) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.instanceAccessData, (Object)infraMigrationConfig.instanceAccessData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerMigrationData, (Object)infraMigrationConfig.partnerMigrationData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.infraMigrationResult, (Object)infraMigrationConfig.infraMigrationResult)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.migrationStartTime, (Object)infraMigrationConfig.migrationStartTime)) {
            return false;
        }
        if (this.createdAt != infraMigrationConfig.createdAt) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.migratingCluster, (Object)infraMigrationConfig.migratingCluster)) {
            return false;
        }
        if (this.isTenantLevelMigration != infraMigrationConfig.isTenantLevelMigration) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)infraMigrationConfig.tenantId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.migratingInstanceId, (Object)infraMigrationConfig.migratingInstanceId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.boostrapMigrationCode, (Object)infraMigrationConfig.boostrapMigrationCode)) {
            return false;
        }
        if (this.skipPartnerData != infraMigrationConfig.skipPartnerData) {
            return false;
        }
        if (this.hasAtLeastOneFailedTenant != infraMigrationConfig.hasAtLeastOneFailedTenant) {
            return false;
        }
        if (this.shouldAskForCloudflareMigrationConsent != infraMigrationConfig.shouldAskForCloudflareMigrationConsent) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.instanceMetadata, (Object)infraMigrationConfig.instanceMetadata);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig$Companion;", "", "()V", "generateMigrationId", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final String generateMigrationId() {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyyMMddHHmmss"));
            String string = UUID.randomUUID().toString();
            Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toString(...)");
            String id = string;
            return timestamp + "-" + id;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

