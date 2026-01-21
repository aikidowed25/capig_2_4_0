/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBaseService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InfraMigrationStatusDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.MigrationOperationStatus;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupsDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationService;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00ae\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002BW\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u00a2\u0006\u0002\u0010\u0017J@\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\u001a0\u00192\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001f\u001a\u00020 2\u000e\u0010!\u001a\n\u0012\u0004\u0012\u00020\u001e\u0018\u00010\"H\u0096@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010&J0\u0010'\u001a\b\u0012\u0004\u0012\u00020(0\u00192\u0006\u0010%\u001a\u00020\u001e2\b\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\b\u0010\u001d\u001a\u0004\u0018\u00010\u001eH\u0096@\u00a2\u0006\u0002\u0010)J\u001e\u0010*\u001a\u00020+2\u0006\u0010,\u001a\u00020-2\u0006\u0010.\u001a\u00020/H\u0082@\u00a2\u0006\u0002\u00100J\u001e\u00101\u001a\u00020(2\u0006\u0010%\u001a\u00020\u001e2\u0006\u00102\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u00103J(\u00104\u001a\u0010\u0012\u0004\u0012\u00020 \u0012\u0006\u0012\u0004\u0018\u00010\u001e052\u0006\u0010%\u001a\u00020\u001e2\b\u0010,\u001a\u0004\u0018\u00010-H\u0002J\u0016\u00106\u001a\u0002072\u0006\u0010%\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010&J&\u00108\u001a\u0002092\u0006\u0010%\u001a\u00020\u001e2\u0006\u0010:\u001a\u00020\u001e2\u0006\u0010.\u001a\u00020/H\u0096@\u00a2\u0006\u0002\u0010;J\u0016\u0010<\u001a\u0002072\u0006\u0010=\u001a\u00020>H\u0082@\u00a2\u0006\u0002\u0010?J\u0016\u0010@\u001a\u0002072\u0006\u0010=\u001a\u00020>H\u0082@\u00a2\u0006\u0002\u0010?J\u0016\u0010A\u001a\u00020>2\u0006\u0010=\u001a\u00020>H\u0082@\u00a2\u0006\u0002\u0010?J \u0010B\u001a\u0002072\u0006\u0010%\u001a\u00020\u001e2\b\u0010C\u001a\u0004\u0018\u00010\u001eH\u0096@\u00a2\u0006\u0002\u00103J\u0016\u0010D\u001a\u00020E2\u0006\u0010%\u001a\u00020\u001eH\u0096@\u00a2\u0006\u0002\u0010&R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006F"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationService;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "tenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "infraMigrationJobDetailsService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsService;", "capigBackupAndRestoreService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreService;", "hubDataBackupAndRestoreService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreService;", "infraMigrationBackupService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;", "partnerFeaturesMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/PartnerFeaturesMigrationService;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/partnermigration/PartnerFeaturesMigrationService;)V", "getAllMigrations", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InfraMigrationStatusDTO;", "pageLimit", "", "exclusiveStartKey", "", "filterOnlyTenantLevel", "", "filterTenantIds", "", "(Ljava/lang/Integer;Ljava/lang/String;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMigrationStatus", "migrationId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMigrationTenantStatuses", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantMigrationStatusDTO;", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOrCreateTenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "tenantMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "accountMigrationAction", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantMigrationStatus", "tenantId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isValidToRestore", "Lkotlin/Pair;", "migrateInstance", "", "restoreTenant", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus;", "oldTenantId", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/AccountMigrationAction;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setMigrationAsCompleted", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "setMigrationAsFailed", "setMigrationRestoreJobAsStarted", "setMigrationStatusFailed", "errorMessage", "tenantBackups", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantBackupsDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nInfraMigrationServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfraMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,419:1\n1863#2,2:420\n774#2:424\n865#2,2:425\n1557#2:427\n1628#2,3:428\n216#3,2:422\n*S KotlinDebug\n*F\n+ 1 InfraMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationServiceImpl\n*L\n113#1:420,2\n361#1:424\n361#1:425,2\n365#1:427\n365#1:428,3\n134#1:422,2\n*E\n"})
public final class InfraMigrationServiceImpl
extends InfraMigrationBaseService
implements InfraMigrationService {
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final TenantMigrationConfigDbDao tenantMigrationConfigDbDao;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final InfraMigrationJobDetailsService infraMigrationJobDetailsService;
    @NotNull
    private final CapigDataBackupAndRestoreService capigBackupAndRestoreService;
    @NotNull
    private final HubDataBackupAndRestoreService hubDataBackupAndRestoreService;
    @NotNull
    private final InfraMigrationBackupService infraMigrationBackupService;
    @NotNull
    private final PartnerFeaturesMigrationService partnerFeaturesMigrationService;

    @Inject
    public InfraMigrationServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao, @NotNull TenantMigrationConfigDbDao tenantMigrationConfigDbDao, @NotNull TenantManager tenantManager, @NotNull TenantDbDao tenantDbDao, @NotNull InfraMigrationJobDetailsService infraMigrationJobDetailsService, @NotNull CapigDataBackupAndRestoreService capigBackupAndRestoreService, @NotNull HubDataBackupAndRestoreService hubDataBackupAndRestoreService, @NotNull InfraMigrationBackupService infraMigrationBackupService, @NotNull PartnerFeaturesMigrationService partnerFeaturesMigrationService) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationConfigDbDao, (String)"tenantMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)infraMigrationJobDetailsService, (String)"infraMigrationJobDetailsService");
        Intrinsics.checkNotNullParameter((Object)capigBackupAndRestoreService, (String)"capigBackupAndRestoreService");
        Intrinsics.checkNotNullParameter((Object)hubDataBackupAndRestoreService, (String)"hubDataBackupAndRestoreService");
        Intrinsics.checkNotNullParameter((Object)infraMigrationBackupService, (String)"infraMigrationBackupService");
        Intrinsics.checkNotNullParameter((Object)partnerFeaturesMigrationService, (String)"partnerFeaturesMigrationService");
        super(remoteInstanceClient);
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.tenantMigrationConfigDbDao = tenantMigrationConfigDbDao;
        this.tenantManager = tenantManager;
        this.tenantDbDao = tenantDbDao;
        this.infraMigrationJobDetailsService = infraMigrationJobDetailsService;
        this.capigBackupAndRestoreService = capigBackupAndRestoreService;
        this.hubDataBackupAndRestoreService = hubDataBackupAndRestoreService;
        this.infraMigrationBackupService = infraMigrationBackupService;
        this.partnerFeaturesMigrationService = partnerFeaturesMigrationService;
    }

    @Override
    @Nullable
    public Object getMigrationStatus(@NotNull String migrationId, @NotNull Continuation<? super InfraMigrationStatusDTO> $completion) {
        return this.infraMigrationJobDetailsService.getMigrationStatus(migrationId, $completion);
    }

    @Override
    @Nullable
    public Object tenantBackups(@NotNull String migrationId, @NotNull Continuation<? super TenantBackupsDTO> $completion) {
        return this.infraMigrationJobDetailsService.tenantBackups(migrationId, $completion);
    }

    @Override
    @Nullable
    public Object getMigrationTenantStatuses(@NotNull String migrationId, @Nullable Integer pageLimit, @Nullable String exclusiveStartKey, @NotNull Continuation<? super EntityPage<TenantMigrationStatusDTO>> $completion) {
        return this.infraMigrationJobDetailsService.getMigrationTenantStatuses(migrationId, pageLimit, exclusiveStartKey, $completion);
    }

    @Override
    @Nullable
    public Object getTenantMigrationStatus(@NotNull String migrationId, @NotNull String tenantId, @NotNull Continuation<? super TenantMigrationStatusDTO> $completion) {
        return this.infraMigrationJobDetailsService.getTenantMigrationStatus(migrationId, tenantId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object setMigrationRestoreJobAsStarted(InfraMigrationConfig var1_1, Continuation<? super InfraMigrationConfig> $completion) {
        if (!($completion instanceof setMigrationRestoreJobAsStarted.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraMigrationServiceImpl.access$setMigrationRestoreJobAsStarted(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                infraMigrationConfigUpdated = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.RESTORE, null, null, (EntityMigrationResult)new EntityMigrationResult(EntityMigrationStatus.STARTED, null, null, 6, null), (Long)Boxing.boxLong((long)System.currentTimeMillis()), (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65485, null);
                $continuation.L$0 = infraMigrationConfigUpdated;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfigUpdated, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl23
            }
            case 1: {
                infraMigrationConfigUpdated = (InfraMigrationConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                return infraMigrationConfigUpdated;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object migrateInstance(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [0[TRYBLOCK]], but top level block is 24[WHILELOOP]
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.processEndingBlocks(Op04StructuredStatement.java:435)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:484)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op03SimpleStatement.createInitialStructuredBlock(Op03SimpleStatement.java:736)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:850)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisOrWrapFail(CodeAnalyser.java:278)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysis(CodeAnalyser.java:201)
         *     at org.benf.cfr.reader.entities.attributes.AttributeCode.analyse(AttributeCode.java:94)
         *     at org.benf.cfr.reader.entities.Method.analyse(Method.java:531)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseMid(ClassFile.java:1055)
         *     at org.benf.cfr.reader.entities.ClassFile.analyseTop(ClassFile.java:942)
         *     at org.benf.cfr.reader.Driver.doJarVersionTypes(Driver.java:257)
         *     at org.benf.cfr.reader.Driver.doJar(Driver.java:139)
         *     at org.benf.cfr.reader.CfrDriverImpl.analyse(CfrDriverImpl.java:76)
         *     at org.benf.cfr.reader.Main.main(Main.java:54)
         */
        throw new IllegalStateException("Decompilation failed");
    }

    private final Object setMigrationAsFailed(InfraMigrationConfig infraMigrationConfig, Continuation<? super Unit> $completion) {
        Object object = this.infraMigrationConfigDbDao.saveOrUpdate(InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, null, null, null, (EntityMigrationResult)new EntityMigrationResult(EntityMigrationStatus.ERROR, "Could not complete migration. Check Migration Status for more details", null, 4, null), null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65519, null), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    private final Object setMigrationAsCompleted(InfraMigrationConfig infraMigrationConfig, Continuation<? super Unit> $completion) {
        Object object = this.infraMigrationConfigDbDao.saveOrUpdate(InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.MIGRATION_COMPLETE, null, null, (EntityMigrationResult)new EntityMigrationResult(EntityMigrationStatus.COMPLETED, "Migration completed successfully", null, 4, null), null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65517, null), $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object restoreTenant(@NotNull String var1_1, @NotNull String var2_2, @NotNull AccountMigrationAction var3_3, @NotNull Continuation<? super MigrationOperationStatus> $completion) {
        if (!($completion instanceof restoreTenant.1)) ** GOTO lbl-1000
        var15_5 = $completion;
        if ((var15_5.label & -2147483648) != 0) {
            var15_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.restoreTenant(null, null, null, (Continuation<? super MigrationOperationStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                migrationOperationStatus = new Ref.ObjectRef();
                migrationOperationStatus.element = MigrationOperationStatus.SUCCESS;
                var13_10 = tenantMigrationConfig = new Ref.ObjectRef();
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = accountMigrationAction;
                $continuation.L$4 = migrationOperationStatus;
                $continuation.L$5 = tenantMigrationConfig;
                $continuation.L$6 = var13_10;
                $continuation.label = 1;
                v0 = this.tenantMigrationConfigDbDao.get(migrationId, oldTenantId, (Continuation)$continuation);
                if (v0 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl37
            }
            case 1: {
                var13_10 = (Ref.ObjectRef)$continuation.L$6;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$5;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$4;
                accountMigrationAction = (AccountMigrationAction)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = var13_10.element = $result;
lbl37:
                // 2 sources

                if (((Boolean)(restoreValidation = this.isValidToRestore(migrationId, (TenantMigrationConfig)tenantMigrationConfig.element)).getFirst()).booleanValue()) break;
                this.getLogger().error((Function0)new Function0<Object>(restoreValidation){
                    final /* synthetic */ Pair<Boolean, String> $restoreValidation;
                    {
                        this.$restoreValidation = $restoreValidation;
                        super(0);
                    }

                    public final Object invoke() {
                        return this.$restoreValidation.getSecond();
                    }
                });
                v1 = restoreValidation.getSecond();
                Intrinsics.checkNotNull((Object)v1);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 2;
                v2 = this.recordTenantMigrationError(migrationId, oldTenantId, (String)v1, this.tenantMigrationConfigDbDao, (Continuation<? super Unit>)$continuation);
                if (v2 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl56
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl56:
                // 2 sources

                return MigrationOperationStatus.FAILURE;
            }
        }
        var8_12 = this;
        $this$restoreTenant_u24lambda_u245 = (InfraMigrationServiceImpl)var8_12;
        $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3 = false;
        v3 = tenantMigrationConfig.element;
        Intrinsics.checkNotNull((Object)v3);
        v4 = (TenantMigrationConfig)tenantMigrationConfig.element;
        tenantMigrationConfig.element = TenantMigrationConfig.copy$default((TenantMigrationConfig)((TenantMigrationConfig)v3), null, (EntityMigrationResult)new EntityMigrationResult(EntityMigrationStatus.STARTED, null, null, 6, null), null, (boolean)false, (int)((v4 != null ? v4.getRetryAttempts() : 1) + 1), (boolean)false, (boolean)false, (boolean)false, null, null, null, (int)2029, null);
        v5 = $this$restoreTenant_u24lambda_u245.tenantMigrationConfigDbDao;
        v6 = tenantMigrationConfig.element;
        Intrinsics.checkNotNull((Object)v6);
        $continuation.L$0 = this;
        $continuation.L$1 = migrationId;
        $continuation.L$2 = oldTenantId;
        $continuation.L$3 = accountMigrationAction;
        $continuation.L$4 = migrationOperationStatus;
        $continuation.L$5 = tenantMigrationConfig;
        $continuation.L$6 = $this$restoreTenant_u24lambda_u245;
        $continuation.label = 3;
        v7 = v5.saveOrUpdate(migrationId, oldTenantId, (TenantMigrationConfig)v6, (Continuation)$continuation);
        ** if (v7 != var16_7) goto lbl81
lbl80:
        // 1 sources

        return var16_7;
lbl81:
        // 1 sources

        ** GOTO lbl95
        {
            case 3: {
                $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3 = false;
                $this$restoreTenant_u24lambda_u245 = (InfraMigrationServiceImpl)$continuation.L$6;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$5;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$4;
                accountMigrationAction = (AccountMigrationAction)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl95:
                // 2 sources

                v8 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v8);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = migrationOperationStatus;
                $continuation.L$4 = tenantMigrationConfig;
                $continuation.L$5 = $this$restoreTenant_u24lambda_u245;
                $continuation.L$6 = null;
                $continuation.label = 4;
                v9 = $this$restoreTenant_u24lambda_u245.getOrCreateTenant((TenantMigrationConfig)v8, accountMigrationAction, (Continuation<? super Tenant>)$continuation);
                ** if (v9 != var16_7) goto lbl108
lbl107:
                // 1 sources

                return var16_7;
lbl108:
                // 1 sources

                ** GOTO lbl121
            }
            case 4: {
                $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3 = false;
                $this$restoreTenant_u24lambda_u245 = (InfraMigrationServiceImpl)$continuation.L$5;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$4;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl121:
                // 2 sources

                tenant = (Tenant)v9;
                v10 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v10);
                tenantMigrationConfig.element = TenantMigrationConfig.copy$default((TenantMigrationConfig)((TenantMigrationConfig)v10), null, null, (String)tenant.getId(), (boolean)false, (int)0, (boolean)false, (boolean)false, (boolean)false, null, null, null, (int)2043, null);
                v11 = $this$restoreTenant_u24lambda_u245.tenantMigrationConfigDbDao;
                v12 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v12);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = migrationOperationStatus;
                $continuation.L$4 = tenantMigrationConfig;
                $continuation.L$5 = $this$restoreTenant_u24lambda_u245;
                $continuation.label = 5;
                v13 = v11.saveOrUpdate(migrationId, oldTenantId, (TenantMigrationConfig)v12, (Continuation)$continuation);
                ** if (v13 != var16_7) goto lbl138
lbl137:
                // 1 sources

                return var16_7;
lbl138:
                // 1 sources

                ** GOTO lbl151
            }
            case 5: {
                $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3 = false;
                $this$restoreTenant_u24lambda_u245 = (InfraMigrationServiceImpl)$continuation.L$5;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$4;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v13 = $result;
lbl151:
                // 2 sources

                v14 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v14);
                if (((TenantMigrationConfig)v14).isCAPIGMigrated()) ** GOTO lbl218
                v15 = $this$restoreTenant_u24lambda_u245.capigBackupAndRestoreService;
                v16 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v16);
                v17 = ((TenantMigrationConfig)v16).getTenantData();
                v18 /* !! */  = v17 != null ? v17.getHubTenantData() : null;
                Intrinsics.checkNotNull((Object)v18 /* !! */ );
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = migrationOperationStatus;
                $continuation.L$4 = tenantMigrationConfig;
                $continuation.L$5 = $this$restoreTenant_u24lambda_u245;
                $continuation.label = 6;
                v19 = v15.restoreCapigData(migrationId, v18 /* !! */ .getTenant(), (Continuation<? super MigrationOperationStatus>)$continuation);
                ** if (v19 != var16_7) goto lbl170
lbl169:
                // 1 sources

                return var16_7;
lbl170:
                // 1 sources

                ** GOTO lbl183
            }
            case 6: {
                $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3 = false;
                $this$restoreTenant_u24lambda_u245 = (InfraMigrationServiceImpl)$continuation.L$5;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$4;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v19 = $result;
lbl183:
                // 2 sources

                if ((capigDataRestoreMigrationOperationStatus = (MigrationOperationStatus)v19) == MigrationOperationStatus.FAILURE) {
                    migrationOperationStatus.element = MigrationOperationStatus.FAILURE;
                    v20 = tenantMigrationConfig.element;
                    Intrinsics.checkNotNull((Object)v20);
                    tenantMigrationConfig.element = TenantMigrationConfig.copy$default((TenantMigrationConfig)((TenantMigrationConfig)v20), null, null, null, (boolean)false, (int)0, (boolean)false, (boolean)false, (boolean)false, null, null, null, (int)2015, null);
                } else {
                    v21 = tenantMigrationConfig.element;
                    Intrinsics.checkNotNull((Object)v21);
                    tenantMigrationConfig.element = TenantMigrationConfig.copy$default((TenantMigrationConfig)((TenantMigrationConfig)v21), null, null, null, (boolean)false, (int)0, (boolean)true, (boolean)false, (boolean)false, null, null, null, (int)2015, null);
                }
                v22 = $this$restoreTenant_u24lambda_u245.tenantMigrationConfigDbDao;
                v23 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v23);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = migrationOperationStatus;
                $continuation.L$4 = tenantMigrationConfig;
                $continuation.L$5 = $this$restoreTenant_u24lambda_u245;
                $continuation.label = 7;
                v24 = v22.saveOrUpdate(migrationId, oldTenantId, (TenantMigrationConfig)v23, (Continuation)$continuation);
                ** if (v24 != var16_7) goto lbl205
lbl204:
                // 1 sources

                return var16_7;
lbl205:
                // 1 sources

                ** GOTO lbl218
            }
            case 7: {
                $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3 = false;
                $this$restoreTenant_u24lambda_u245 = (InfraMigrationServiceImpl)$continuation.L$5;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$4;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v24 = $result;
lbl218:
                // 3 sources

                v25 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v25);
                if (((TenantMigrationConfig)v25).isHubMigrated()) ** GOTO lbl272
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = migrationOperationStatus;
                $continuation.L$4 = tenantMigrationConfig;
                $continuation.L$5 = $this$restoreTenant_u24lambda_u245;
                $continuation.label = 8;
                v26 = $this$restoreTenant_u24lambda_u245.hubDataBackupAndRestoreService.restoreHubData(migrationId, oldTenantId, (Continuation<? super Unit>)$continuation);
                ** if (v26 != var16_7) goto lbl231
lbl230:
                // 1 sources

                return var16_7;
lbl231:
                // 1 sources

                ** GOTO lbl244
            }
            case 8: {
                $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3 = false;
                $this$restoreTenant_u24lambda_u245 = (InfraMigrationServiceImpl)$continuation.L$5;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$4;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v26 = $result;
lbl244:
                // 2 sources

                v27 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v27);
                tenantMigrationConfig.element = TenantMigrationConfig.copy$default((TenantMigrationConfig)((TenantMigrationConfig)v27), null, null, null, (boolean)true, (int)0, (boolean)false, (boolean)false, (boolean)false, null, null, null, (int)2039, null);
                v28 = $this$restoreTenant_u24lambda_u245.tenantMigrationConfigDbDao;
                v29 = tenantMigrationConfig.element;
                Intrinsics.checkNotNull((Object)v29);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = migrationOperationStatus;
                $continuation.L$4 = tenantMigrationConfig;
                $continuation.L$5 = null;
                $continuation.label = 9;
                v30 = v28.saveOrUpdate(migrationId, oldTenantId, (TenantMigrationConfig)v29, (Continuation)$continuation);
                ** if (v30 != var16_7) goto lbl260
lbl259:
                // 1 sources

                return var16_7;
lbl260:
                // 1 sources

                ** GOTO lbl272
            }
            case 9: {
                $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3 = false;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$4;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v30 = $result;
lbl272:
                    // 3 sources

                    var9_13 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3) {
                    var9_13 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-InfraMigrationServiceImpl$restoreTenant$3));
                }
                var8_12 = var9_13;
                if (Result.isSuccess-impl((Object)var8_12)) {
                    (Unit)var8_12;
                    $i$a$-onSuccess-InfraMigrationServiceImpl$restoreTenant$4 = false;
                    accountMigrationResult = migrationOperationStatus.element == MigrationOperationStatus.FAILURE ? new EntityMigrationResult(EntityMigrationStatus.ERROR, "Could not migrate account. Check Migration Status for more details", null, 4, null) : new EntityMigrationResult(EntityMigrationStatus.COMPLETED, "Account migration completed successfully", null, 4, null);
                    v31 = tenantMigrationConfig.element;
                    Intrinsics.checkNotNull((Object)v31);
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = oldTenantId;
                    $continuation.L$3 = migrationOperationStatus;
                    $continuation.L$4 = tenantMigrationConfig;
                    $continuation.L$5 = var8_12;
                    $continuation.L$6 = null;
                    $continuation.label = 10;
                    v32 = this.tenantMigrationConfigDbDao.saveOrUpdate(migrationId, oldTenantId, TenantMigrationConfig.copy$default((TenantMigrationConfig)((TenantMigrationConfig)v31), null, (EntityMigrationResult)accountMigrationResult, null, (boolean)false, (int)0, (boolean)false, (boolean)false, (boolean)false, null, null, null, (int)2045, null), (Continuation)$continuation);
                    if (v32 == var16_7) {
                        return var16_7;
                    }
                }
                ** GOTO lbl307
            }
            case 10: {
                $i$a$-onSuccess-InfraMigrationServiceImpl$restoreTenant$4 = false;
                var8_12 = $continuation.L$5;
                tenantMigrationConfig = (Ref.ObjectRef)$continuation.L$4;
                migrationOperationStatus = (Ref.ObjectRef)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v32 = $result;
lbl307:
                // 2 sources

                v33 = Result.exceptionOrNull-impl((Object)var8_12);
                if (v33 == null) break;
                it = var9_13 = v33;
                $i$a$-onFailure-InfraMigrationServiceImpl$restoreTenant$5 = false;
                this.getLogger().error((Throwable)it, (Function0)new Function0<Object>(migrationId, (Ref.ObjectRef<TenantMigrationConfig>)tenantMigrationConfig){
                    final /* synthetic */ String $migrationId;
                    final /* synthetic */ Ref.ObjectRef<TenantMigrationConfig> $tenantMigrationConfig;
                    {
                        this.$migrationId = $migrationId;
                        this.$tenantMigrationConfig = $tenantMigrationConfig;
                        super(0);
                    }

                    public final Object invoke() {
                        Object object = this.$tenantMigrationConfig.element;
                        Intrinsics.checkNotNull((Object)object);
                        TenantData tenantData = ((TenantMigrationConfig)object).getTenantData();
                        return "Account restoration for migrationId: " + this.$migrationId + " and accountId: " + (tenantData != null && (tenantData = tenantData.getHubTenantData()) != null && (tenantData = tenantData.getTenant()) != null ? tenantData.getName() : null) + " failed";
                    }
                });
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.label = 11;
                v34 = this.recordTenantMigrationError(var1_1, var2_2, "Account migration has failed. Please retry migration again!", this.tenantMigrationConfigDbDao, (Continuation<? super Unit>)$continuation);
                if (v34 == var16_7) {
                    return var16_7;
                }
                ** GOTO lbl328
            }
            case 11: {
                $i$a$-onFailure-InfraMigrationServiceImpl$restoreTenant$5 = false;
                ResultKt.throwOnFailure((Object)$result);
                v34 = $result;
lbl328:
                // 2 sources

                return MigrationOperationStatus.FAILURE;
            }
        }
        return migrationOperationStatus.element;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Pair<Boolean, String> isValidToRestore(String migrationId, TenantMigrationConfig tenantMigrationConfig) {
        if (tenantMigrationConfig == null) {
            return TuplesKt.to((Object)false, (Object)"Account migration has failed due to missing configurations. Please retry migration.");
        }
        if (tenantMigrationConfig.getTenantData() == null) {
            return TuplesKt.to((Object)false, (Object)("Account migration for migrationId: " + migrationId + " failed due to: TenantData not found."));
        }
        if (tenantMigrationConfig.getAccountMigrationResult().getStatus() != EntityMigrationStatus.COMPLETED && !tenantMigrationConfig.canBeRetried()) {
            return TuplesKt.to((Object)false, (Object)"Automatic migration attempt limit reached.");
        }
        return TuplesKt.to((Object)true, null);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object setMigrationStatusFailed(@NotNull String var1_1, @Nullable String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof setMigrationStatusFailed.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.setMigrationStatusFailed(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = errorMessage;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                errorMessage = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                v1 = (InfraMigrationConfig)v0;
                if (v1 == null) {
                    throw new IllegalArgumentException("Could not set Migration status as failed. No Inframigration could be found with the migrationId " + migrationId);
                }
                infraMigration = v1;
                v2 = errorMessage;
                if (v2 == null) {
                    v2 = "";
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v3 = this.infraMigrationConfigDbDao.saveOrUpdate(InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigration, null, null, null, null, (EntityMigrationResult)new EntityMigrationResult(EntityMigrationStatus.ERROR, v2, null, 4, null), null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65519, null), (Continuation)$continuation);
                if (v3 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl44
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl44:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getAllMigrations(@Nullable Integer var1_1, @Nullable String var2_2, boolean var3_3, @Nullable List<String> var4_4, @NotNull Continuation<? super EntityPage<InfraMigrationStatusDTO>> $completion) {
        if (!($completion instanceof getAllMigrations.1)) ** GOTO lbl-1000
        var20_6 = $completion;
        if ((var20_6.label & -2147483648) != 0) {
            var20_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                boolean Z$0;
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllMigrations(null, null, false, null, (Continuation<? super EntityPage<InfraMigrationStatusDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var21_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = filterTenantIds;
                $continuation.Z$0 = filterOnlyTenantLevel;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.getAll((Integer)pageLimit, (String)exclusiveStartKey, (Continuation)$continuation);
                if (v0 == var21_8) {
                    return var21_8;
                }
                ** GOTO lbl24
            }
            case 1: {
                filterOnlyTenantLevel = $continuation.Z$0;
                filterTenantIds = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                result = (EntityPage)v0;
                resultItems = result.getItems();
                if (filterOnlyTenantLevel && !((var8_11 = (Collection)filterTenantIds) == null || var8_11.isEmpty() != false)) {
                    $this$filter$iv = resultItems;
                    $i$f$filter = false;
                    var10_14 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (InfraMigrationConfig)element$iv$iv;
                        $i$a$-filter-InfraMigrationServiceImpl$getAllMigrations$2 = false;
                        if (!(it.isTenantLevelMigration() != false && CollectionsKt.contains((Iterable)filterTenantIds, (Object)it.getTenantId()) != false)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    resultItems = (List)destination$iv$iv;
                }
                $this$map$iv = resultItems;
                $i$f$map = false;
                destination$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    $i$a$-filter-InfraMigrationServiceImpl$getAllMigrations$2 = (InfraMigrationConfig)item$iv$iv;
                    var18_26 = destination$iv$iv;
                    $i$a$-map-InfraMigrationServiceImpl$getAllMigrations$migrations$1 = false;
                    var18_26.add(new InfraMigrationStatusDTO(it.getId(), it.getInfraMigrationResult().getStatus(), it.getInfraMigrationResult().getMessage(), String.valueOf(it.getCreatedAt()), false, null, false, false, 240, null));
                }
                migrations = (List)destination$iv$iv;
                return new EntityPage(migrations, result.getLastEvaluatedKey());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getOrCreateTenant(TenantMigrationConfig var1_1, AccountMigrationAction var2_2, Continuation<? super Tenant> $completion) {
        if (!($completion instanceof getOrCreateTenant.1)) ** GOTO lbl-1000
        var11_4 = $completion;
        if ((var11_4.label & -2147483648) != 0) {
            var11_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                Object L$4;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraMigrationServiceImpl.access$getOrCreateTenant(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                newTenantId = tenantMigrationConfig.getNewTenantId();
                v0 = tenantMigrationConfig.getTenantData();
                oldTenantId = v0 != null && (v0 = v0.getHubTenantData()) != null && (v0 = v0.getTenant()) != null ? v0.getId() : null;
                v1 = tenantMigrationConfig.getTenantData();
                canPartnerManage = v1 != null && (v1 = v1.getHubTenantData()) != null && (v1 = v1.getTenant()) != null ? Boxing.boxBoolean((boolean)v1.getCanPartnerManage()) : null;
                v2 = tenantMigrationConfig.getTenantData();
                v3 = v2 != null && (v2 = v2.getHubTenantData()) != null && (v2 = v2.getTenant()) != null ? v2.getName() : (tenantName = null);
                if (newTenantId == null) ** GOTO lbl40
                $continuation.L$0 = this;
                $continuation.L$1 = accountMigrationAction;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = canPartnerManage;
                $continuation.L$4 = tenantName;
                $continuation.label = 1;
                v4 = this.tenantDbDao.getById((Serializable)newTenantId, (Continuation)$continuation);
                if (v4 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl38
            }
            case 1: {
                tenantName = (String)$continuation.L$4;
                canPartnerManage = (Boolean)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                accountMigrationAction = (AccountMigrationAction)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl38:
                // 2 sources

                if ((tenant = (Tenant)v4) != null) {
                    return tenant;
                }
lbl40:
                // 3 sources

                v5 = tenantName;
                Intrinsics.checkNotNull((Object)v5);
                $continuation.L$0 = this;
                $continuation.L$1 = accountMigrationAction;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = canPartnerManage;
                $continuation.L$4 = tenantName;
                $continuation.label = 2;
                v6 = this.tenantDbDao.getTenantsByName(v5, (Continuation)$continuation);
                if (v6 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl60
            }
            case 2: {
                tenantName = (String)$continuation.L$4;
                canPartnerManage = (Boolean)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                accountMigrationAction = (AccountMigrationAction)$continuation.L$1;
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl60:
                // 2 sources

                if ((tenant = (Tenant)CollectionsKt.firstOrNull((List)((List)v6))) == null) break;
                if (accountMigrationAction != AccountMigrationAction.MERGE_ACCOUNT) ** GOTO lbl64
                v7 = tenant;
                ** GOTO lbl93
lbl64:
                // 1 sources

                v8 = tenantName + "-" + oldTenantId + "-new";
                v9 = canPartnerManage;
                Intrinsics.checkNotNull((Object)v9);
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v10 = this.tenantManager.createTenant(v8, v9.booleanValue(), false, (Continuation)$continuation);
                if (v10 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl81
            }
            case 3: {
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl81:
                // 2 sources

                newTenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)v10;
                $continuation.L$0 = null;
                $continuation.label = 4;
                v11 = this.tenantDbDao.getById((Serializable)newTenant.getId(), (Continuation)$continuation);
                if (v11 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl91
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
lbl91:
                // 2 sources

                if ((v7 = (Tenant)v11) == null) {
                    throw new NoSuchElementException();
                }
lbl93:
                // 3 sources

                return v7;
            }
        }
        v12 = canPartnerManage;
        Intrinsics.checkNotNull((Object)v12);
        $continuation.L$0 = this;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.label = 5;
        v13 = this.tenantManager.createTenant(tenantName, v12.booleanValue(), false, (Continuation)$continuation);
        if (v13 == var12_6) {
            return var12_6;
        }
        ** GOTO lbl110
        {
            case 5: {
                this = (InfraMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v13 = $result;
lbl110:
                // 2 sources

                oldTenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)v13;
                $continuation.L$0 = null;
                $continuation.label = 6;
                v14 = this.tenantDbDao.getById((Serializable)oldTenant.getId(), (Continuation)$continuation);
                if (v14 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl120
            }
            case 6: {
                ResultKt.throwOnFailure((Object)$result);
                v14 = $result;
lbl120:
                // 2 sources

                v15 = (Tenant)v14;
                if (v15 == null) {
                    throw new NoSuchElementException();
                }
                return v15;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$setMigrationRestoreJobAsStarted(InfraMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.setMigrationRestoreJobAsStarted(infraMigrationConfig, (Continuation<? super InfraMigrationConfig>)$completion);
    }

    public static final /* synthetic */ Object access$setMigrationAsFailed(InfraMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.setMigrationAsFailed(infraMigrationConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$setMigrationAsCompleted(InfraMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.setMigrationAsCompleted(infraMigrationConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getOrCreateTenant(InfraMigrationServiceImpl $this, TenantMigrationConfig tenantMigrationConfig, AccountMigrationAction accountMigrationAction, Continuation $completion) {
        return $this.getOrCreateTenant(tenantMigrationConfig, accountMigrationAction, (Continuation<? super Tenant>)$completion);
    }
}

