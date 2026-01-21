/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.config.access.InfraMigrationConfigAccessPatterns
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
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
import com.facebook.business.cloudbridge.config.access.InfraMigrationConfigAccessPatterns;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ(\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u00060\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\bH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0013R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0014"}, d2={"Lcom/facebook/business/cloudbridge/config/access/inframigration/InfraMigrationConfigDbDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "infraMigrationConfigAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/InfraMigrationConfigAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/InfraMigrationConfigAccessPatterns;)V", "get", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "migrationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAll", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "pageLimit", "", "exclusiveStartKey", "(Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "config", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class InfraMigrationConfigDbDaoImpl
implements InfraMigrationConfigDbDao {
    @NotNull
    private final InfraMigrationConfigAccessPatterns infraMigrationConfigAccessPatterns;

    @Inject
    public InfraMigrationConfigDbDaoImpl(@NotNull InfraMigrationConfigAccessPatterns infraMigrationConfigAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigAccessPatterns, (String)"infraMigrationConfigAccessPatterns");
        this.infraMigrationConfigAccessPatterns = infraMigrationConfigAccessPatterns;
    }

    @Nullable
    public Object saveOrUpdate(@NotNull InfraMigrationConfig config, @NotNull Continuation<? super Unit> $completion) {
        this.infraMigrationConfigAccessPatterns.storeInfraMigrationConfig(config, config.getId());
        return Unit.INSTANCE;
    }

    @Nullable
    public Object get(@NotNull String migrationId, @NotNull Continuation<? super InfraMigrationConfig> $completion) {
        return this.infraMigrationConfigAccessPatterns.loadInfraMigrationConfig(migrationId);
    }

    @Nullable
    public Object getAll(@Nullable Integer pageLimit, @Nullable String exclusiveStartKey, @NotNull Continuation<? super EntityPage<InfraMigrationConfig>> $completion) {
        return this.infraMigrationConfigAccessPatterns.loadAllInfraMigrationConfigs(pageLimit, exclusiveStartKey);
    }
}

