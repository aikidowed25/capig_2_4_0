/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u001a\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001BS\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\b\b\u0002\u0010\u0006\u001a\u00020\u0003\u0012\b\b\u0002\u0010\u0007\u001a\u00020\u0003\u0012\b\b\u0002\u0010\b\u001a\u00020\t\u0012\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\b\u0002\u0010\u000b\u001a\u00020\t\u0012\b\b\u0002\u0010\f\u001a\u00020\t\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0005H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\tH\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\u001e\u001a\u00020\tH\u00c6\u0003J\t\u0010\u001f\u001a\u00020\tH\u00c6\u0003J[\u0010 \u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u000b\u001a\u00020\t2\b\b\u0002\u0010\f\u001a\u00020\tH\u00c6\u0001J\u0013\u0010!\u001a\u00020\t2\b\u0010\"\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010#\u001a\u00020$H\u00d6\u0001J\t\u0010%\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u000b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\b\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0011R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u000fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u000fR\u0011\u0010\f\u001a\u00020\t\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0011R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000f\u00a8\u0006&"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InfraMigrationStatusDTO;", "", "migrationId", "", "status", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "message", "createdAt", "isTenantLevelMigration", "", "targetTenantId", "hasTargetTenantCompleted1P", "shouldRequestConsentForCloudflareMigration", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;ZZ)V", "getCreatedAt", "()Ljava/lang/String;", "getHasTargetTenantCompleted1P", "()Z", "getMessage", "getMigrationId", "getShouldRequestConsentForCloudflareMigration", "getStatus", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "getTargetTenantId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class InfraMigrationStatusDTO {
    @NotNull
    private final String migrationId;
    @NotNull
    private final EntityMigrationStatus status;
    @NotNull
    private final String message;
    @NotNull
    private final String createdAt;
    private final boolean isTenantLevelMigration;
    @Nullable
    private final String targetTenantId;
    private final boolean hasTargetTenantCompleted1P;
    private final boolean shouldRequestConsentForCloudflareMigration;

    public InfraMigrationStatusDTO(@NotNull String migrationId, @NotNull EntityMigrationStatus status2, @NotNull String message, @NotNull String createdAt, boolean isTenantLevelMigration, @Nullable String targetTenantId, boolean hasTargetTenantCompleted1P, boolean shouldRequestConsentForCloudflareMigration) {
        Intrinsics.checkNotNullParameter((Object)migrationId, (String)"migrationId");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        this.migrationId = migrationId;
        this.status = status2;
        this.message = message;
        this.createdAt = createdAt;
        this.isTenantLevelMigration = isTenantLevelMigration;
        this.targetTenantId = targetTenantId;
        this.hasTargetTenantCompleted1P = hasTargetTenantCompleted1P;
        this.shouldRequestConsentForCloudflareMigration = shouldRequestConsentForCloudflareMigration;
    }

    public /* synthetic */ InfraMigrationStatusDTO(String string, EntityMigrationStatus entityMigrationStatus, String string2, String string3, boolean bl, String string4, boolean bl2, boolean bl3, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            string2 = "";
        }
        if ((n & 8) != 0) {
            string3 = "";
        }
        if ((n & 0x10) != 0) {
            bl = false;
        }
        if ((n & 0x20) != 0) {
            string4 = "";
        }
        if ((n & 0x40) != 0) {
            bl2 = false;
        }
        if ((n & 0x80) != 0) {
            bl3 = false;
        }
        this(string, entityMigrationStatus, string2, string3, bl, string4, bl2, bl3);
    }

    @NotNull
    public final String getMigrationId() {
        return this.migrationId;
    }

    @NotNull
    public final EntityMigrationStatus getStatus() {
        return this.status;
    }

    @NotNull
    public final String getMessage() {
        return this.message;
    }

    @NotNull
    public final String getCreatedAt() {
        return this.createdAt;
    }

    public final boolean isTenantLevelMigration() {
        return this.isTenantLevelMigration;
    }

    @Nullable
    public final String getTargetTenantId() {
        return this.targetTenantId;
    }

    public final boolean getHasTargetTenantCompleted1P() {
        return this.hasTargetTenantCompleted1P;
    }

    public final boolean getShouldRequestConsentForCloudflareMigration() {
        return this.shouldRequestConsentForCloudflareMigration;
    }

    @NotNull
    public final String component1() {
        return this.migrationId;
    }

    @NotNull
    public final EntityMigrationStatus component2() {
        return this.status;
    }

    @NotNull
    public final String component3() {
        return this.message;
    }

    @NotNull
    public final String component4() {
        return this.createdAt;
    }

    public final boolean component5() {
        return this.isTenantLevelMigration;
    }

    @Nullable
    public final String component6() {
        return this.targetTenantId;
    }

    public final boolean component7() {
        return this.hasTargetTenantCompleted1P;
    }

    public final boolean component8() {
        return this.shouldRequestConsentForCloudflareMigration;
    }

    @NotNull
    public final InfraMigrationStatusDTO copy(@NotNull String migrationId, @NotNull EntityMigrationStatus status2, @NotNull String message, @NotNull String createdAt, boolean isTenantLevelMigration, @Nullable String targetTenantId, boolean hasTargetTenantCompleted1P, boolean shouldRequestConsentForCloudflareMigration) {
        Intrinsics.checkNotNullParameter((Object)migrationId, (String)"migrationId");
        Intrinsics.checkNotNullParameter((Object)status2, (String)"status");
        Intrinsics.checkNotNullParameter((Object)message, (String)"message");
        Intrinsics.checkNotNullParameter((Object)createdAt, (String)"createdAt");
        return new InfraMigrationStatusDTO(migrationId, status2, message, createdAt, isTenantLevelMigration, targetTenantId, hasTargetTenantCompleted1P, shouldRequestConsentForCloudflareMigration);
    }

    public static /* synthetic */ InfraMigrationStatusDTO copy$default(InfraMigrationStatusDTO infraMigrationStatusDTO, String string, EntityMigrationStatus entityMigrationStatus, String string2, String string3, boolean bl, String string4, boolean bl2, boolean bl3, int n, Object object) {
        if ((n & 1) != 0) {
            string = infraMigrationStatusDTO.migrationId;
        }
        if ((n & 2) != 0) {
            entityMigrationStatus = infraMigrationStatusDTO.status;
        }
        if ((n & 4) != 0) {
            string2 = infraMigrationStatusDTO.message;
        }
        if ((n & 8) != 0) {
            string3 = infraMigrationStatusDTO.createdAt;
        }
        if ((n & 0x10) != 0) {
            bl = infraMigrationStatusDTO.isTenantLevelMigration;
        }
        if ((n & 0x20) != 0) {
            string4 = infraMigrationStatusDTO.targetTenantId;
        }
        if ((n & 0x40) != 0) {
            bl2 = infraMigrationStatusDTO.hasTargetTenantCompleted1P;
        }
        if ((n & 0x80) != 0) {
            bl3 = infraMigrationStatusDTO.shouldRequestConsentForCloudflareMigration;
        }
        return infraMigrationStatusDTO.copy(string, entityMigrationStatus, string2, string3, bl, string4, bl2, bl3);
    }

    @NotNull
    public String toString() {
        return "InfraMigrationStatusDTO(migrationId=" + this.migrationId + ", status=" + this.status + ", message=" + this.message + ", createdAt=" + this.createdAt + ", isTenantLevelMigration=" + this.isTenantLevelMigration + ", targetTenantId=" + this.targetTenantId + ", hasTargetTenantCompleted1P=" + this.hasTargetTenantCompleted1P + ", shouldRequestConsentForCloudflareMigration=" + this.shouldRequestConsentForCloudflareMigration + ")";
    }

    public int hashCode() {
        int result2 = this.migrationId.hashCode();
        result2 = result2 * 31 + this.status.hashCode();
        result2 = result2 * 31 + this.message.hashCode();
        result2 = result2 * 31 + this.createdAt.hashCode();
        result2 = result2 * 31 + Boolean.hashCode(this.isTenantLevelMigration);
        result2 = result2 * 31 + (this.targetTenantId == null ? 0 : this.targetTenantId.hashCode());
        result2 = result2 * 31 + Boolean.hashCode(this.hasTargetTenantCompleted1P);
        result2 = result2 * 31 + Boolean.hashCode(this.shouldRequestConsentForCloudflareMigration);
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof InfraMigrationStatusDTO)) {
            return false;
        }
        InfraMigrationStatusDTO infraMigrationStatusDTO = (InfraMigrationStatusDTO)other;
        if (!Intrinsics.areEqual((Object)this.migrationId, (Object)infraMigrationStatusDTO.migrationId)) {
            return false;
        }
        if (this.status != infraMigrationStatusDTO.status) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.message, (Object)infraMigrationStatusDTO.message)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdAt, (Object)infraMigrationStatusDTO.createdAt)) {
            return false;
        }
        if (this.isTenantLevelMigration != infraMigrationStatusDTO.isTenantLevelMigration) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.targetTenantId, (Object)infraMigrationStatusDTO.targetTenantId)) {
            return false;
        }
        if (this.hasTargetTenantCompleted1P != infraMigrationStatusDTO.hasTargetTenantCompleted1P) {
            return false;
        }
        return this.shouldRequestConsentForCloudflareMigration == infraMigrationStatusDTO.shouldRequestConsentForCloudflareMigration;
    }
}

