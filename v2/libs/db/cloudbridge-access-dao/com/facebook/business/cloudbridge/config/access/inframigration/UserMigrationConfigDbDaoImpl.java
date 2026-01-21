/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.UserMigrationConfigAccessPattern
 *  com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserMigrationConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.config.access.UserMigrationConfigAccessPattern;
import com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserMigrationConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\nJ&\u0010\u000b\u001a\u00020\f2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\r\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u000eR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/config/access/inframigration/UserMigrationConfigDbDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/inframigration/UserMigrationConfigDbDao;", "userMigrationConfigAccessPattern", "Lcom/facebook/business/cloudbridge/config/access/UserMigrationConfigAccessPattern;", "(Lcom/facebook/business/cloudbridge/config/access/UserMigrationConfigAccessPattern;)V", "get", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserMigrationConfig;", "migrationId", "", "email", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "config", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class UserMigrationConfigDbDaoImpl
implements UserMigrationConfigDbDao {
    @NotNull
    private final UserMigrationConfigAccessPattern userMigrationConfigAccessPattern;

    @Inject
    public UserMigrationConfigDbDaoImpl(@NotNull UserMigrationConfigAccessPattern userMigrationConfigAccessPattern) {
        Intrinsics.checkNotNullParameter((Object)userMigrationConfigAccessPattern, (String)"userMigrationConfigAccessPattern");
        this.userMigrationConfigAccessPattern = userMigrationConfigAccessPattern;
    }

    @Nullable
    public Object saveOrUpdate(@NotNull String migrationId, @NotNull String email, @NotNull UserMigrationConfig config, @NotNull Continuation<? super Unit> $completion) {
        this.userMigrationConfigAccessPattern.storeUserMigrationConfig(config, migrationId, email);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object get(@NotNull String migrationId, @NotNull String email, @NotNull Continuation<? super UserMigrationConfig> $completion) {
        return this.userMigrationConfigAccessPattern.loadUserMigrationConfig(migrationId, email);
    }
}

