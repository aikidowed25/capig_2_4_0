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

import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0017\b\u0087\b\u0018\u00002\u00020\u0001B7\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0003\u0010\u0007\u001a\u00020\b\u0012\b\b\u0003\u0010\t\u001a\u00020\n\u00a2\u0006\u0002\u0010\u000bJ\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\bH\u00c6\u0003J\t\u0010\u001b\u001a\u00020\nH\u00c6\u0003J;\u0010\u001c\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00062\b\b\u0003\u0010\u0007\u001a\u00020\b2\b\b\u0003\u0010\t\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\b2\b\u0010\u001e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001f\u001a\u00020\u0006H\u00d6\u0001J\t\u0010 \u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\rR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u001a\u0010\u0007\u001a\u00020\bX\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0011\"\u0004\b\u0012\u0010\u0013R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u000fR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016\u00a8\u0006!"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/TenantMigrationData;", "", "id", "", "name", "status", "", "migrateTenant", "", "accountMigrationAction", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;", "(Ljava/lang/String;Ljava/lang/String;IZLcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;)V", "getAccountMigrationAction", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;", "getId", "()Ljava/lang/String;", "getMigrateTenant", "()Z", "setMigrateTenant", "(Z)V", "getName", "getStatus", "()I", "component1", "component2", "component3", "component4", "component5", "copy", "equals", "other", "hashCode", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class TenantMigrationData {
    @NotNull
    private final String id;
    @NotNull
    private final String name;
    private final int status;
    private boolean migrateTenant;
    @NotNull
    private final AccountMigrationAction accountMigrationAction;

    public TenantMigrationData(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="STATUS") int status, @JsonProperty(value="MIGRATE_TENANT") boolean migrateTenant, @JsonProperty(value="ACCOUNT_MIGRATION_ACTION") @NotNull AccountMigrationAction accountMigrationAction) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)accountMigrationAction), (String)"accountMigrationAction");
        this.id = id;
        this.name = name;
        this.status = status;
        this.migrateTenant = migrateTenant;
        this.accountMigrationAction = accountMigrationAction;
    }

    public /* synthetic */ TenantMigrationData(String string, String string2, int n, boolean bl, AccountMigrationAction accountMigrationAction, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 8) != 0) {
            bl = true;
        }
        if ((n2 & 0x10) != 0) {
            accountMigrationAction = AccountMigrationAction.MERGE_ACCOUNT;
        }
        this(string, string2, n, bl, accountMigrationAction);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    public final int getStatus() {
        return this.status;
    }

    public final boolean getMigrateTenant() {
        return this.migrateTenant;
    }

    public final void setMigrateTenant(boolean bl) {
        this.migrateTenant = bl;
    }

    @NotNull
    public final AccountMigrationAction getAccountMigrationAction() {
        return this.accountMigrationAction;
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.name;
    }

    public final int component3() {
        return this.status;
    }

    public final boolean component4() {
        return this.migrateTenant;
    }

    @NotNull
    public final AccountMigrationAction component5() {
        return this.accountMigrationAction;
    }

    @NotNull
    public final TenantMigrationData copy(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="NAME") @NotNull String name, @JsonProperty(value="STATUS") int status, @JsonProperty(value="MIGRATE_TENANT") boolean migrateTenant, @JsonProperty(value="ACCOUNT_MIGRATION_ACTION") @NotNull AccountMigrationAction accountMigrationAction) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)((Object)accountMigrationAction), (String)"accountMigrationAction");
        return new TenantMigrationData(id, name, status, migrateTenant, accountMigrationAction);
    }

    public static /* synthetic */ TenantMigrationData copy$default(TenantMigrationData tenantMigrationData, String string, String string2, int n, boolean bl, AccountMigrationAction accountMigrationAction, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = tenantMigrationData.id;
        }
        if ((n2 & 2) != 0) {
            string2 = tenantMigrationData.name;
        }
        if ((n2 & 4) != 0) {
            n = tenantMigrationData.status;
        }
        if ((n2 & 8) != 0) {
            bl = tenantMigrationData.migrateTenant;
        }
        if ((n2 & 0x10) != 0) {
            accountMigrationAction = tenantMigrationData.accountMigrationAction;
        }
        return tenantMigrationData.copy(string, string2, n, bl, accountMigrationAction);
    }

    @NotNull
    public String toString() {
        return "TenantMigrationData(id=" + this.id + ", name=" + this.name + ", status=" + this.status + ", migrateTenant=" + this.migrateTenant + ", accountMigrationAction=" + this.accountMigrationAction + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.name.hashCode();
        result = result * 31 + Integer.hashCode(this.status);
        result = result * 31 + Boolean.hashCode(this.migrateTenant);
        result = result * 31 + this.accountMigrationAction.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof TenantMigrationData)) {
            return false;
        }
        TenantMigrationData tenantMigrationData = (TenantMigrationData)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)tenantMigrationData.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.name, (Object)tenantMigrationData.name)) {
            return false;
        }
        if (this.status != tenantMigrationData.status) {
            return false;
        }
        if (this.migrateTenant != tenantMigrationData.migrateTenant) {
            return false;
        }
        return this.accountMigrationAction == tenantMigrationData.accountMigrationAction;
    }
}

