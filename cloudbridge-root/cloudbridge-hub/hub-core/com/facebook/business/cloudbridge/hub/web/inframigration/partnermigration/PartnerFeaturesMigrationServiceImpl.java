/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u00002\u00020\u0001B\u001f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ\u0016\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ\u0016\u0010\u0010\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0096@\u00a2\u0006\u0002\u0010\u000fJ*\u0010\u0011\u001a\u00020\f2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u000eH\u0082@\u00a2\u0006\u0002\u0010\u0017R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/PartnerFeaturesMigrationServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/PartnerFeaturesMigrationService;", "smtpMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/SmtpMigrationService;", "domainMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationService;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/SmtpMigrationService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/DomainMigrationService;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;)V", "logger", "Lmu/KLogger;", "migrateDomain", "", "migrationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateSmtp", "setInfraMigrationStatus", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "status", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;", "failureMessage", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/EntityMigrationStatus;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class PartnerFeaturesMigrationServiceImpl
implements PartnerFeaturesMigrationService {
    @NotNull
    private final SmtpMigrationService smtpMigrationService;
    @NotNull
    private final DomainMigrationService domainMigrationService;
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final KLogger logger;

    @Inject
    public PartnerFeaturesMigrationServiceImpl(@NotNull SmtpMigrationService smtpMigrationService, @NotNull DomainMigrationService domainMigrationService, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao) {
        Intrinsics.checkNotNullParameter((Object)smtpMigrationService, (String)"smtpMigrationService");
        Intrinsics.checkNotNullParameter((Object)domainMigrationService, (String)"domainMigrationService");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        this.smtpMigrationService = smtpMigrationService;
        this.domainMigrationService = domainMigrationService;
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object migrateDomain(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof migrateDomain.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ PartnerFeaturesMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.migrateDomain(null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                migrationId = (String)$continuation.L$1;
                this = (PartnerFeaturesMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = (InfraMigrationConfig)v0;
                if (v1 == null) {
                    throw new BadRequestSGException("Invalid migration Id " + migrationId, null, 2, null);
                }
                infraMigrationConfig = v1;
                if (infraMigrationConfig.getInfraMigrationResult().getStatus() == EntityMigrationStatus.STARTED) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = infraMigrationConfig;
                $continuation.label = 2;
                v2 = this.infraMigrationConfigDbDao.saveOrUpdate(InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.DOMAIN_MIGRATION, null, null, (EntityMigrationResult)new EntityMigrationResult(EntityMigrationStatus.STARTED, null, null, 6, null), null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65517, null), (Continuation)$continuation);
                ** if (v2 != var7_5) goto lbl39
lbl38:
                // 1 sources

                return var7_5;
lbl39:
                // 1 sources

                ** GOTO lbl48
            }
            case 2: {
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (PartnerFeaturesMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl48:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = this.domainMigrationService.migrate(migrationId, (Continuation<? super Unit>)$continuation);
                ** if (v3 != var7_5) goto lbl55
lbl54:
                // 1 sources

                return var7_5;
lbl55:
                // 1 sources

                ** GOTO lbl63
            }
            case 3: {
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (PartnerFeaturesMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl63:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.label = 4;
                v4 = PartnerFeaturesMigrationServiceImpl.setInfraMigrationStatus$default(this, infraMigrationConfig, EntityMigrationStatus.COMPLETED, null, (Continuation)$continuation, 4, null);
                ** if (v4 != var7_5) goto lbl69
lbl68:
                // 1 sources

                return var7_5;
lbl69:
                // 1 sources

                ** GOTO lbl90
            }
            case 4: {
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (PartnerFeaturesMigrationServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
                    ** GOTO lbl90
                }
                catch (Exception e) {
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.label = 5;
                    v5 = this.setInfraMigrationStatus((InfraMigrationConfig)var3_6, EntityMigrationStatus.ERROR, e.getMessage(), (Continuation<? super Unit>)$continuation);
                    if (v5 == var7_5) {
                        return var7_5;
                    }
                    ** GOTO lbl90
                }
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl90:
                // 4 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object migrateSmtp(@NotNull String migrationId, @NotNull Continuation<? super Unit> $completion) {
        Object object = this.smtpMigrationService.handleMigration(migrationId, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object setInfraMigrationStatus(InfraMigrationConfig infraMigrationConfig, EntityMigrationStatus status2, String failureMessage, Continuation<? super Unit> $completion) {
        String string = failureMessage;
        if (string == null) {
            string = "";
        }
        Object object = this.infraMigrationConfigDbDao.saveOrUpdate(InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.MIGRATION_COMPLETE, null, null, (EntityMigrationResult)new EntityMigrationResult(status2, string, null, 4, null), null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65517, null), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    static /* synthetic */ Object setInfraMigrationStatus$default(PartnerFeaturesMigrationServiceImpl partnerFeaturesMigrationServiceImpl, InfraMigrationConfig infraMigrationConfig, EntityMigrationStatus entityMigrationStatus, String string, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            string = null;
        }
        return partnerFeaturesMigrationServiceImpl.setInfraMigrationStatus(infraMigrationConfig, entityMigrationStatus, string, (Continuation<? super Unit>)continuation);
    }

    public static final /* synthetic */ Object access$setInfraMigrationStatus(PartnerFeaturesMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, EntityMigrationStatus status2, String failureMessage, Continuation $completion) {
        return $this.setInfraMigrationStatus(infraMigrationConfig, status2, failureMessage, (Continuation<? super Unit>)$completion);
    }
}

