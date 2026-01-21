/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0003\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000e\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u000f\u001a\u00020\u0006H\u00c6\u0003J'\u0010\u0010\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0006H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0014H\u00d6\u0003J\b\u0010\u0015\u001a\u00020\u0003H\u0017J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\tR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\f\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserMigrationConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "id", "", "email", "userMigrationResult", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;)V", "getEmail", "()Ljava/lang/String;", "getId", "getUserMigrationResult", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationResult;", "component1", "component2", "component3", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class UserMigrationConfig
extends BaseConfigObject {
    @NotNull
    private final String id;
    @NotNull
    private final String email;
    @NotNull
    private final EntityMigrationResult userMigrationResult;

    public UserMigrationConfig(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="EMAIL") @NotNull String email, @JsonProperty(value="USER_MIGRATION_STATUS") @NotNull EntityMigrationResult userMigrationResult) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)userMigrationResult, (String)"userMigrationResult");
        this.id = id;
        this.email = email;
        this.userMigrationResult = userMigrationResult;
    }

    public /* synthetic */ UserMigrationConfig(String string, String string2, EntityMigrationResult entityMigrationResult, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 4) != 0) {
            entityMigrationResult = new EntityMigrationResult(EntityMigrationStatus.NOT_STARTED, "", null, 4, null);
        }
        this(string, string2, entityMigrationResult);
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getEmail() {
        return this.email;
    }

    @NotNull
    public final EntityMigrationResult getUserMigrationResult() {
        return this.userMigrationResult;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "USER_MIGRATION_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.email;
    }

    @NotNull
    public final EntityMigrationResult component3() {
        return this.userMigrationResult;
    }

    @NotNull
    public final UserMigrationConfig copy(@JsonProperty(value="ID") @NotNull String id, @JsonProperty(value="EMAIL") @NotNull String email, @JsonProperty(value="USER_MIGRATION_STATUS") @NotNull EntityMigrationResult userMigrationResult) {
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)email, (String)"email");
        Intrinsics.checkNotNullParameter((Object)userMigrationResult, (String)"userMigrationResult");
        return new UserMigrationConfig(id, email, userMigrationResult);
    }

    public static /* synthetic */ UserMigrationConfig copy$default(UserMigrationConfig userMigrationConfig, String string, String string2, EntityMigrationResult entityMigrationResult, int n, Object object) {
        if ((n & 1) != 0) {
            string = userMigrationConfig.id;
        }
        if ((n & 2) != 0) {
            string2 = userMigrationConfig.email;
        }
        if ((n & 4) != 0) {
            entityMigrationResult = userMigrationConfig.userMigrationResult;
        }
        return userMigrationConfig.copy(string, string2, entityMigrationResult);
    }

    @NotNull
    public String toString() {
        return "UserMigrationConfig(id=" + this.id + ", email=" + this.email + ", userMigrationResult=" + this.userMigrationResult + ")";
    }

    public int hashCode() {
        int result = this.id.hashCode();
        result = result * 31 + this.email.hashCode();
        result = result * 31 + this.userMigrationResult.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof UserMigrationConfig)) {
            return false;
        }
        UserMigrationConfig userMigrationConfig = (UserMigrationConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.id, (Object)userMigrationConfig.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)userMigrationConfig.email)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.userMigrationResult, (Object)userMigrationConfig.userMigrationResult);
    }
}

