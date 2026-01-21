/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.PartnerMigrationConfigAccessPatterns
 *  com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerMigrationConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.config.access.PartnerMigrationConfigAccessPatterns;
import com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerMigrationConfig;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0018\u0010\u0005\u001a\u0004\u0018\u00010\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0096@\u00a2\u0006\u0002\u0010\tJ\u001e\u0010\n\u001a\u00020\u000b2\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\f\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\rR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/config/access/inframigration/PartnerMigrationConfigDbDaoImpl;", "Lcom/facebook/business/cloudbridge/dao/inframigration/PartnerMigrationConfigDbDao;", "partnerMigrationConfigAccessPatterns", "Lcom/facebook/business/cloudbridge/config/access/PartnerMigrationConfigAccessPatterns;", "(Lcom/facebook/business/cloudbridge/config/access/PartnerMigrationConfigAccessPatterns;)V", "get", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerMigrationConfig;", "migrationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveOrUpdate", "", "config", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.db.cloudbridge-access-dao.jar-java17"})
public final class PartnerMigrationConfigDbDaoImpl
implements PartnerMigrationConfigDbDao {
    @NotNull
    private final PartnerMigrationConfigAccessPatterns partnerMigrationConfigAccessPatterns;

    @Inject
    public PartnerMigrationConfigDbDaoImpl(@NotNull PartnerMigrationConfigAccessPatterns partnerMigrationConfigAccessPatterns) {
        Intrinsics.checkNotNullParameter((Object)partnerMigrationConfigAccessPatterns, (String)"partnerMigrationConfigAccessPatterns");
        this.partnerMigrationConfigAccessPatterns = partnerMigrationConfigAccessPatterns;
    }

    @Nullable
    public Object saveOrUpdate(@NotNull String migrationId, @NotNull PartnerMigrationConfig config, @NotNull Continuation<? super Unit> $completion) {
        this.partnerMigrationConfigAccessPatterns.storePartnerMigrationConfig(migrationId, config);
        return Unit.INSTANCE;
    }

    @Nullable
    public Object get(@NotNull String migrationId, @NotNull Continuation<? super PartnerMigrationConfig> $completion) {
        return this.partnerMigrationConfigAccessPatterns.loadPartnerMigrationConfig(migrationId);
    }
}

