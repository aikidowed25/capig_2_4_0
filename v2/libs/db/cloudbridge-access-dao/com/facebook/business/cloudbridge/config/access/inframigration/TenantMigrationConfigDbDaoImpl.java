/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.config.access.TenantMigrationConfigAccessPatterns
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.config.access.TenantMigrationConfigAccessPatterns;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J \u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\nJ0\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\u00060\f2\u0006\u0010\u0007\u001a\u00020\b2\b\u0010\r\u001a\u0004\u0018\u00010\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\u0010J&\u0010\u0011\u001a\u00020\u00122\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\u0013\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/config/access/inframigration/TenantMigrationConfigDbDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "tenantMigrationConfigAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/TenantMigrationConfigAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/TenantMigrationConfigAccessPatterns;)V", "get", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "migrationId", "", "tenantId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "pageLimit", "", "exclusiveStartKey", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "config", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class TenantMigrationConfigDbDaoImpl
implements TenantMigrationConfigDbDao {
    @NotNull
    private final TenantMigrationConfigAccessPatterns tenantMigrationConfigAccessPatterns;

    @Inject
    public TenantMigrationConfigDbDaoImpl(@NotNull TenantMigrationConfigAccessPatterns tenantMigrationConfigAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)tenantMigrationConfigAccessPatterns, (String)"tenantMigrationConfigAccessPatterns");
        this.tenantMigrationConfigAccessPatterns = tenantMigrationConfigAccessPatterns;
    }

    @Nullable
    public Object saveOrUpdate(@NotNull String migrationId, @NotNull String tenantId, @NotNull TenantMigrationConfig config, @NotNull Continuation<? super Unit> $completion) {
        this.tenantMigrationConfigAccessPatterns.storeTenantMigrationConfig(config, migrationId, tenantId);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object get(@NotNull String migrationId, @NotNull String tenantId, @NotNull Continuation<? super TenantMigrationConfig> $completion) {
        return this.tenantMigrationConfigAccessPatterns.loadTenantMigrationConfig(migrationId, tenantId);
    }

    @Nullable
    public Object getAll(@NotNull String migrationId, @Nullable Integer pageLimit, @Nullable String exclusiveStartKey, @NotNull Continuation<? super EntityPage<TenantMigrationConfig>> $completion) {
        return this.tenantMigrationConfigAccessPatterns.loadAllTenantMigrationConfigs(migrationId, pageLimit, exclusiveStartKey);
    }
}

