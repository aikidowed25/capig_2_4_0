/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBaseService;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData;
import java.util.Iterator;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000z\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0002\u0018\u00002\u00020\u00012\u00020\u0002B?\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u00a2\u0006\u0002\u0010\u0011J(\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0016\u001a\u00020\u00152\b\u0010\u0017\u001a\u0004\u0018\u00010\u0018H\u0096@\u00a2\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00152\b\u0010\u001c\u001a\u0004\u0018\u00010\u001dH\u0096@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u001b2\u0006\u0010 \u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0002\u0010!J \u0010\"\u001a\u0004\u0018\u00010\u00132\u0006\u0010#\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u0015H\u0082@\u00a2\u0006\u0002\u0010%J\u001e\u0010&\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010(J\u0016\u0010)\u001a\u00020\u001b2\u0006\u0010\u0014\u001a\u00020\u0015H\u0096@\u00a2\u0006\u0002\u0010*J<\u0010+\u001a\u00020\u001b2\f\u0010,\u001a\b\u0012\u0004\u0012\u00020.0-2\u0006\u0010\u0014\u001a\u00020\u00152\u0006\u0010'\u001a\u00020\u00152\u0006\u0010/\u001a\u00020\u00152\u0006\u00100\u001a\u000201H\u0082@\u00a2\u0006\u0002\u00102R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u00063"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "tenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "userManager", "Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;", "userMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/UserMigrationConfigDbDao;", "userDataBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;", "partnerMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/PartnerMigrationConfigDbDao;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/controlplane/account/user/UserManager;Lcom/facebook/business/cloudbridge/dao/inframigration/UserMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;Lcom/facebook/business/cloudbridge/dao/inframigration/PartnerMigrationConfigDbDao;)V", "backupHubData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HubTenantData;", "migrationId", "", "tenantId", "tenantMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "backupPartner", "", "partnerData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createHubTenantDataConfigs", "hubTenantData", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HubTenantData;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHubTenantData", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreHubData", "oldTenantId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restorePartnerHubData", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreUserData", "userData", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/UserData;", "newTenantId", "isPartnerUser", "", "(Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nHubDataBackupAndRestoreServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 HubDataBackupAndRestoreServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,222:1\n1863#2,2:223\n1863#2,2:225\n1863#2,2:227\n*S KotlinDebug\n*F\n+ 1 HubDataBackupAndRestoreServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreServiceImpl\n*L\n103#1:223,2\n170#1:225,2\n209#1:227,2\n*E\n"})
public final class HubDataBackupAndRestoreServiceImpl
extends InfraMigrationBaseService
implements HubDataBackupAndRestoreService {
    @NotNull
    private final TenantMigrationConfigDbDao tenantMigrationConfigDbDao;
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final UserManager userManager;
    @NotNull
    private final UserMigrationConfigDbDao userMigrationConfigDbDao;
    @NotNull
    private final UserDataBackupService userDataBackupService;
    @NotNull
    private final PartnerMigrationConfigDbDao partnerMigrationConfigDbDao;

    @Inject
    public HubDataBackupAndRestoreServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull TenantMigrationConfigDbDao tenantMigrationConfigDbDao, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao, @NotNull UserManager userManager, @NotNull UserMigrationConfigDbDao userMigrationConfigDbDao, @NotNull UserDataBackupService userDataBackupService, @NotNull PartnerMigrationConfigDbDao partnerMigrationConfigDbDao) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationConfigDbDao, (String)"tenantMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)userManager, (String)"userManager");
        Intrinsics.checkNotNullParameter((Object)userMigrationConfigDbDao, (String)"userMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)userDataBackupService, (String)"userDataBackupService");
        Intrinsics.checkNotNullParameter((Object)partnerMigrationConfigDbDao, (String)"partnerMigrationConfigDbDao");
        super(remoteInstanceClient);
        this.tenantMigrationConfigDbDao = tenantMigrationConfigDbDao;
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.userManager = userManager;
        this.userMigrationConfigDbDao = userMigrationConfigDbDao;
        this.userDataBackupService = userDataBackupService;
        this.partnerMigrationConfigDbDao = partnerMigrationConfigDbDao;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object backupHubData(@NotNull String var1_1, @NotNull String var2_2, @Nullable TenantMigrationConfig var3_3, @NotNull Continuation<? super HubTenantData> $completion) {
        if (!($completion instanceof backupHubData.1)) ** GOTO lbl-1000
        var10_5 = $completion;
        if ((var10_5.label & -2147483648) != 0) {
            var10_5.label -= -2147483648;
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
                final /* synthetic */ HubDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.backupHubData(null, null, null, (Continuation<? super HubTenantData>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                hubTenantData = new Ref.ObjectRef();
                v0 = tenantMigrationConfig;
                v1 /* !! */  = v0 != null && (v0 = v0.getTenantData()) != null ? v0.getHubTenantData() : (hubTenantData.element = null);
                if (hubTenantData.element != null) break;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = tenantId;
                $continuation.L$3 = tenantMigrationConfig;
                $continuation.L$4 = hubTenantData;
                $continuation.label = 1;
                v2 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v2 == var11_7) {
                    return var11_7;
                }
                ** GOTO lbl34
            }
            case 1: {
                hubTenantData = (Ref.ObjectRef)$continuation.L$4;
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl34:
                // 2 sources

                if ((infraMigrationConfig = (InfraMigrationConfig)v2) == null) break;
                $i$a$-let-HubDataBackupAndRestoreServiceImpl$backupHubData$2 = false;
                var8_12 = hubTenantData;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = tenantMigrationConfig;
                $continuation.L$3 = hubTenantData;
                $continuation.L$4 = var8_12;
                $continuation.label = 2;
                v3 = this.getHubTenantData(infraMigrationConfig, tenantId, (Continuation<? super HubTenantData>)$continuation);
                if (v3 == var11_7) {
                    return var11_7;
                }
                ** GOTO lbl56
            }
            case 2: {
                $i$a$-let-HubDataBackupAndRestoreServiceImpl$backupHubData$2 = false;
                var8_12 = (Ref.ObjectRef)$continuation.L$4;
                hubTenantData = (Ref.ObjectRef)$continuation.L$3;
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl56:
                // 2 sources

                var8_12.element = v3;
                break;
            }
        }
        v4 = tenantMigrationConfig;
        if (!(v4 != null ? v4.isHubBackupDone() : false)) {
            v5 = hubTenantData.element;
            Intrinsics.checkNotNull((Object)v5);
            $continuation.L$0 = hubTenantData;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.label = 3;
            v6 = this.createHubTenantDataConfigs((HubTenantData)v5, migrationId, (Continuation<? super Unit>)$continuation);
            if (v6 == var11_7) {
                return var11_7;
            }
        }
        ** GOTO lbl80
        {
            case 3: {
                hubTenantData = (Ref.ObjectRef)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl80:
                // 2 sources

                v7 = hubTenantData.element;
                Intrinsics.checkNotNull((Object)v7);
                return v7;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object restoreHubData(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof restoreHubData.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ HubDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.restoreHubData(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.label = 1;
                v0 = this.tenantMigrationConfigDbDao.get(migrationId, oldTenantId, (Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                v1 = (TenantMigrationConfig)v0;
                if (v1 == null) {
                    throw new Exception("Not able to find tenant migration config");
                }
                tenantMigrationConfig = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = tenantMigrationConfig;
                $continuation.label = 2;
                v2 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v2 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl46
            }
            case 2: {
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                v3 = (v4 = (infraMigrationConfig = (InfraMigrationConfig)v2)) != null && (v4 = v4.getPartnerMigrationData()) != null && (v4 = v4.getPartnerConsentSettings()) != null ? v4.getShouldMigrateUsers() : false;
                if (!v3) break;
                v5 = tenantMigrationConfig.getTenantData();
                v6 = v5 != null && (v5 = v5.getHubTenantData()) != null ? v5.getUserData() : null;
                Intrinsics.checkNotNull((Object)v6);
                v7 = tenantMigrationConfig.getNewTenantId();
                Intrinsics.checkNotNull((Object)v7);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v8 = this.restoreUserData(v6, var1_1, var2_2, v7, false, (Continuation<? super Unit>)$continuation);
                if (v8 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl65
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl65:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object restorePartnerHubData(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof restorePartnerHubData.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ HubDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.restorePartnerHubData(null, (Continuation<? super Unit>)((Continuation)this));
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
                v0 = this.partnerMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v0 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                migrationId = (String)$continuation.L$1;
                this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((partnerMigrationConfig = (PartnerMigrationConfig)v0) == null || (partnerData = partnerMigrationConfig.getPartnerData()) == null) break;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v1 = this.restoreUserData(partnerData.getUserData(), migrationId, "", "", true, (Continuation<? super Unit>)$continuation);
                if (v1 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl35
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl35:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getHubTenantData(InfraMigrationConfig infraMigrationConfig, String tenantId, Continuation<? super HubTenantData> $completion) {
        MigrationInstanceAccessData migrationInstanceAccessData = infraMigrationConfig.getInstanceAccessData();
        Intrinsics.checkNotNull((Object)migrationInstanceAccessData);
        return this.getTenantDataFromRemoteHost(migrationInstanceAccessData.getUrl() + "/hub/migration/hub-data", infraMigrationConfig, tenantId, Reflection.getOrCreateKotlinClass(HubTenantData.class), $completion);
    }

    /*
     * Exception decompiling
     */
    private final Object restoreUserData(List<UserData> var1_1, String var2_2, String var3_3, String var4_4, boolean var5_5, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [6[SWITCH], 11[CASE]], but top level block is 3[TRYBLOCK]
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

    /*
     * Unable to fully structure code
     */
    private final Object createHubTenantDataConfigs(HubTenantData var1_1, String var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof createHubTenantDataConfigs.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ HubDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return HubDataBackupAndRestoreServiceImpl.access$createHubTenantDataConfigs(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = hubTenantData.getUserData();
                $i$f$forEach = false;
                var6_9 = $this$forEach$iv.iterator();
lbl15:
                // 3 sources

                while (var6_9.hasNext()) {
                    element$iv = var6_9.next();
                    userData = (UserData)element$iv;
                    $i$a$-forEach-HubDataBackupAndRestoreServiceImpl$createHubTenantDataConfigs$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = var6_9;
                    $continuation.label = 1;
                    v0 = this.userMigrationConfigDbDao.saveOrUpdate(migrationId, userData.getUser().getEmail(), new UserMigrationConfig(userData.getUser().getId(), userData.getUser().getEmail(), new EntityMigrationResult(EntityMigrationStatus.NOT_STARTED, null, null, 6, null)), (Continuation)$continuation);
                    if (v0 != var12_6) continue;
                    return var12_6;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-HubDataBackupAndRestoreServiceImpl$createHubTenantDataConfigs$2 = false;
                var6_9 = (Iterator<T>)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object backupPartner(@NotNull String var1_1, @Nullable PartnerData var2_2, @NotNull Continuation<? super Unit> $completion) {
        block20: {
            block19: {
                if (!($completion instanceof backupPartner.1)) ** GOTO lbl-1000
                var14_4 = $completion;
                if ((var14_4.label & -2147483648) != 0) {
                    var14_4.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        Object L$3;
                        /* synthetic */ Object result;
                        final /* synthetic */ HubDataBackupAndRestoreServiceImpl this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.backupPartner(null, null, (Continuation<? super Unit>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        partnerDataFinal = new Ref.ObjectRef();
                        partnerDataFinal.element = partnerData;
                        if (partnerDataFinal.element != null) break block19;
                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.L$2 = partnerDataFinal;
                        $continuation.label = 1;
                        v0 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                        if (v0 == var15_6) {
                            return var15_6;
                        }
                        ** GOTO lbl29
                    }
                    case 1: {
                        partnerDataFinal = (Ref.ObjectRef)$continuation.L$2;
                        migrationId = (String)$continuation.L$1;
                        this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl29:
                        // 2 sources

                        v1 = infraMigrationConfig = (InfraMigrationConfig)v0;
                        if (v1 == null) break;
                        it = v1;
                        $i$a$-let-HubDataBackupAndRestoreServiceImpl$backupPartner$2 = false;
                        v2 = it.getInstanceAccessData();
                        url = v2 != null ? v2.getUrl() : null;
                        v3 = it.getInstanceAccessData();
                        clientId = v3 != null ? v3.getClientId() : null;
                        v4 = it.getInstanceAccessData();
                        v5 = clientSecret = v4 != null ? v4.getClientSecret() : null;
                        if (url == null || clientId == null || clientSecret == null) {
                            return Unit.INSTANCE;
                        }
                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.L$2 = partnerDataFinal;
                        $continuation.L$3 = url;
                        $continuation.label = 2;
                        v6 = this.getSystemAccessToken(url, clientId, clientSecret, (Continuation<? super String>)$continuation);
                        if (v6 == var15_6) {
                            return var15_6;
                        }
                        ** GOTO lbl58
                    }
                    case 2: {
                        $i$a$-let-HubDataBackupAndRestoreServiceImpl$backupPartner$2 = false;
                        url = (String)$continuation.L$3;
                        partnerDataFinal = (Ref.ObjectRef)$continuation.L$2;
                        migrationId = (String)$continuation.L$1;
                        this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl58:
                        // 2 sources

                        v7 = (String)v6;
                        if (v7 == null) {
                            return Unit.INSTANCE;
                        }
                        accessToken = v7;
                        var12_16 = partnerDataFinal;
                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.L$2 = partnerDataFinal;
                        $continuation.L$3 = var12_16;
                        $continuation.label = 3;
                        v8 = this.getPartnerData(url, accessToken, (Continuation<? super PartnerData>)$continuation);
                        if (v8 == var15_6) {
                            return var15_6;
                        }
                        ** GOTO lbl80
                    }
                    case 3: {
                        $i$a$-let-HubDataBackupAndRestoreServiceImpl$backupPartner$2 = false;
                        var12_16 = (Ref.ObjectRef)$continuation.L$3;
                        partnerDataFinal = (Ref.ObjectRef)$continuation.L$2;
                        migrationId = (String)$continuation.L$1;
                        this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl80:
                        // 2 sources

                        var12_16.element = v8;
                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.L$2 = partnerDataFinal;
                        $continuation.L$3 = null;
                        $continuation.label = 4;
                        v9 = this.partnerMigrationConfigDbDao.saveOrUpdate(migrationId, new PartnerMigrationConfig((PartnerData)partnerDataFinal.element), (Continuation)$continuation);
                        if (v9 == var15_6) {
                            return var15_6;
                        }
                        ** GOTO lbl115
                    }
                    case 4: {
                        $i$a$-let-HubDataBackupAndRestoreServiceImpl$backupPartner$2 = false;
                        partnerDataFinal = (Ref.ObjectRef)$continuation.L$2;
                        migrationId = (String)$continuation.L$1;
                        this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v9 = $result;
                        ** GOTO lbl115
                    }
                }
                ** GOTO lbl115
            }
            $continuation.L$0 = this;
            $continuation.L$1 = migrationId;
            $continuation.L$2 = partnerDataFinal;
            $continuation.label = 5;
            v10 = this.partnerMigrationConfigDbDao.saveOrUpdate(migrationId, new PartnerMigrationConfig((PartnerData)partnerDataFinal.element), (Continuation)$continuation);
            if (v10 == var15_6) {
                return var15_6;
            }
            ** GOTO lbl115
            {
                case 5: {
                    partnerDataFinal = (Ref.ObjectRef)$continuation.L$2;
                    migrationId = (String)$continuation.L$1;
                    this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v10 = $result;
lbl115:
                    // 5 sources

                    if ((v11 /* !! */  = (PartnerData)partnerDataFinal.element) == null || (v11 /* !! */  = v11 /* !! */ .getUserData()) == null) break;
                    $this$forEach$iv = (Iterable)v11 /* !! */ ;
                    $i$f$forEach = false;
                    var8_12 = $this$forEach$iv.iterator();
lbl119:
                    // 3 sources

                    while (var8_12.hasNext()) {
                        element$iv = var8_12.next();
                        userData = (UserData)element$iv;
                        $i$a$-forEach-HubDataBackupAndRestoreServiceImpl$backupPartner$3 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.L$2 = var8_12;
                        $continuation.label = 6;
                        v12 = this.userMigrationConfigDbDao.saveOrUpdate(migrationId, userData.getUser().getEmail(), new UserMigrationConfig(userData.getUser().getId(), userData.getUser().getEmail(), new EntityMigrationResult(EntityMigrationStatus.NOT_STARTED, null, null, 6, null)), (Continuation)$continuation);
                        if (v12 != var15_6) continue;
                        return var15_6;
                    }
                    break block20;
                }
                case 6: {
                    $i$f$forEach = false;
                    $i$a$-forEach-HubDataBackupAndRestoreServiceImpl$backupPartner$3 = false;
                    var8_12 = (Iterator<T>)$continuation.L$2;
                    migrationId = (String)$continuation.L$1;
                    this = (HubDataBackupAndRestoreServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v12 = $result;
                    ** GOTO lbl119
                }
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$getHubTenantData(HubDataBackupAndRestoreServiceImpl $this, InfraMigrationConfig infraMigrationConfig, String tenantId, Continuation $completion) {
        return $this.getHubTenantData(infraMigrationConfig, tenantId, (Continuation<? super HubTenantData>)$completion);
    }

    public static final /* synthetic */ Object access$restoreUserData(HubDataBackupAndRestoreServiceImpl $this, List userData, String migrationId, String oldTenantId, String newTenantId, boolean isPartnerUser, Continuation $completion) {
        return $this.restoreUserData(userData, migrationId, oldTenantId, newTenantId, isPartnerUser, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$createHubTenantDataConfigs(HubDataBackupAndRestoreServiceImpl $this, HubTenantData hubTenantData, String migrationId, Continuation $completion) {
        return $this.createHubTenantDataConfigs(hubTenantData, migrationId, (Continuation<? super Unit>)$completion);
    }
}

