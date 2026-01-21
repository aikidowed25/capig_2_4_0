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
package com.facebook.business.cloudbridge.storage.config.dataobjects.migration;

import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0002\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u000fH\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/PartnerFeatureMigrationStatus;", "", "migrationResult", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;)V", "getMigrationResult", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class PartnerFeatureMigrationStatus {
    @NotNull
    private final EntityMigrationResult migrationResult;

    public PartnerFeatureMigrationStatus(@NotNull EntityMigrationResult migrationResult) {
        Intrinsics.checkNotNullParameter((Object)migrationResult, (String)"migrationResult");
        this.migrationResult = migrationResult;
    }

    public /* synthetic */ PartnerFeatureMigrationStatus(EntityMigrationResult entityMigrationResult, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            entityMigrationResult = new EntityMigrationResult(EntityMigrationStatus.NOT_STARTED, null, null, 6, null);
        }
        this(entityMigrationResult);
    }

    @NotNull
    public final EntityMigrationResult getMigrationResult() {
        return this.migrationResult;
    }

    @NotNull
    public final EntityMigrationResult component1() {
        return this.migrationResult;
    }

    @NotNull
    public final PartnerFeatureMigrationStatus copy(@NotNull EntityMigrationResult migrationResult) {
        Intrinsics.checkNotNullParameter((Object)migrationResult, (String)"migrationResult");
        return new PartnerFeatureMigrationStatus(migrationResult);
    }

    public static /* synthetic */ PartnerFeatureMigrationStatus copy$default(PartnerFeatureMigrationStatus partnerFeatureMigrationStatus, EntityMigrationResult entityMigrationResult, int n, Object object) {
        if ((n & 1) != 0) {
            entityMigrationResult = partnerFeatureMigrationStatus.migrationResult;
        }
        return partnerFeatureMigrationStatus.copy(entityMigrationResult);
    }

    @NotNull
    public String toString() {
        return "PartnerFeatureMigrationStatus(migrationResult=" + this.migrationResult + ")";
    }

    public int hashCode() {
        return this.migrationResult.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof PartnerFeatureMigrationStatus)) {
            return false;
        }
        PartnerFeatureMigrationStatus partnerFeatureMigrationStatus = (PartnerFeatureMigrationStatus)other;
        return Intrinsics.areEqual((Object)this.migrationResult, (Object)partnerFeatureMigrationStatus.migrationResult);
    }

    public PartnerFeatureMigrationStatus() {
        this(null, 1, null);
    }
}

