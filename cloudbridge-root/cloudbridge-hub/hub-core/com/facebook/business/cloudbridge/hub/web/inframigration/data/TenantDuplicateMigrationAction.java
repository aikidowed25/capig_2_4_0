/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.data;

import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001d\u0010\r\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantDuplicateMigrationAction;", "", "tenantId", "", "accountMigrationAction", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;)V", "getAccountMigrationAction", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;", "getTenantId", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class TenantDuplicateMigrationAction {
    @NotNull
    private final String tenantId;
    @NotNull
    private final AccountMigrationAction accountMigrationAction;

    public TenantDuplicateMigrationAction(@NotNull String tenantId, @NotNull AccountMigrationAction accountMigrationAction) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)accountMigrationAction, (String)"accountMigrationAction");
        this.tenantId = tenantId;
        this.accountMigrationAction = accountMigrationAction;
    }

    @NotNull
    public final String getTenantId() {
        return this.tenantId;
    }

    @NotNull
    public final AccountMigrationAction getAccountMigrationAction() {
        return this.accountMigrationAction;
    }

    @NotNull
    public final String component1() {
        return this.tenantId;
    }

    @NotNull
    public final AccountMigrationAction component2() {
        return this.accountMigrationAction;
    }

    @NotNull
    public final TenantDuplicateMigrationAction copy(@NotNull String tenantId, @NotNull AccountMigrationAction accountMigrationAction) {
        Intrinsics.checkNotNullParameter((Object)tenantId, (String)"tenantId");
        Intrinsics.checkNotNullParameter((Object)accountMigrationAction, (String)"accountMigrationAction");
        return new TenantDuplicateMigrationAction(tenantId, accountMigrationAction);
    }

    public static /* synthetic */ TenantDuplicateMigrationAction copy$default(TenantDuplicateMigrationAction tenantDuplicateMigrationAction, String string, AccountMigrationAction accountMigrationAction, int n, Object object) {
        if ((n & 1) != 0) {
            string = tenantDuplicateMigrationAction.tenantId;
        }
        if ((n & 2) != 0) {
            accountMigrationAction = tenantDuplicateMigrationAction.accountMigrationAction;
        }
        return tenantDuplicateMigrationAction.copy(string, accountMigrationAction);
    }

    @NotNull
    public String toString() {
        return "TenantDuplicateMigrationAction(tenantId=" + this.tenantId + ", accountMigrationAction=" + this.accountMigrationAction + ")";
    }

    public int hashCode() {
        int result2 = this.tenantId.hashCode();
        result2 = result2 * 31 + this.accountMigrationAction.hashCode();
        return result2;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantDuplicateMigrationAction)) {
            return false;
        }
        TenantDuplicateMigrationAction tenantDuplicateMigrationAction = (TenantDuplicateMigrationAction)other;
        if (!Intrinsics.areEqual((Object)this.tenantId, (Object)tenantDuplicateMigrationAction.tenantId)) {
            return false;
        }
        return this.accountMigrationAction == tenantDuplicateMigrationAction.accountMigrationAction;
    }
}

