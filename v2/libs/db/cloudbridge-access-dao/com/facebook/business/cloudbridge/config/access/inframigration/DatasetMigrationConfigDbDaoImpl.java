/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.DatasetMigrationConfigAccessPattern
 *  com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DatasetMigrationConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.config.access.DatasetMigrationConfigAccessPattern;
import com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DatasetMigrationConfig;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010$\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\b2\u0006\u0010\n\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000bJ(\u0010\f\u001a\u0014\u0012\u0004\u0012\u00020\b\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00060\u000e0\r2\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u000fJ$\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00060\u000e2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0011J&\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\u0015R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/config/access/inframigration/DatasetMigrationConfigDbDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/inframigration/DatasetMigrationConfigDbDao;", "datasetMigrationConfigAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/DatasetMigrationConfigAccessPattern;", "(Lcom/facebook/business/cloudbridge/config/access/DatasetMigrationConfigAccessPattern;)V", "get", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;", "migrationId", "", "tenantId", "datasetId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllForTenant", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "config", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class DatasetMigrationConfigDbDaoImpl
implements DatasetMigrationConfigDbDao {
    @NotNull
    private final DatasetMigrationConfigAccessPattern datasetMigrationConfigAccessPatterns;

    @Inject
    public DatasetMigrationConfigDbDaoImpl(@NotNull DatasetMigrationConfigAccessPattern datasetMigrationConfigAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)datasetMigrationConfigAccessPatterns, (String)"datasetMigrationConfigAccessPatterns");
        this.datasetMigrationConfigAccessPatterns = datasetMigrationConfigAccessPatterns;
    }

    @Nullable
    public Object saveOrUpdate(@NotNull DatasetMigrationConfig config, @NotNull String migrationId, @NotNull String tenantId, @NotNull Continuation<? super Unit> $completion) {
        this.datasetMigrationConfigAccessPatterns.storeDatasetMigrationConfig(config, migrationId, config.getId(), tenantId);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object getAllForTenant(@NotNull String migrationId, @NotNull String tenantId, @NotNull Continuation<? super List<DatasetMigrationConfig>> $completion) {
        return this.datasetMigrationConfigAccessPatterns.loadTenantDatasetConfig(migrationId, tenantId);
    }

    @Nullable
    public Object getAll(@NotNull String migrationId, @NotNull Continuation<? super Map<String, ? extends List<DatasetMigrationConfig>>> $completion) {
        return this.datasetMigrationConfigAccessPatterns.loadMigrationDatasetConfig(migrationId);
    }

    @Nullable
    public Object get(@NotNull String migrationId, @NotNull String tenantId, @NotNull String datasetId, @NotNull Continuation<? super DatasetMigrationConfig> $completion) {
        return this.datasetMigrationConfigAccessPatterns.loadDatesetMigrationConfig(migrationId, tenantId, datasetId);
    }
}

