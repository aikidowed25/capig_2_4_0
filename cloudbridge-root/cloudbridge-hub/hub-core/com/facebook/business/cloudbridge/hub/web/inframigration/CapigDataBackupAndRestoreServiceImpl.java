/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationService
 *  com.facebook.business.capig.data.portability.RestorePixelResult
 *  com.facebook.business.capig.data.portability.RestoreStatus
 *  com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.dataset.DataSetData
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DatasetMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.capig.data.portability.CapigDataMigrationService;
import com.facebook.business.capig.data.portability.RestorePixelResult;
import com.facebook.business.capig.data.portability.RestoreStatus;
import com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.dataset.DataSetData;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBaseService;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.MigrationOperationStatus;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DatasetMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationResult;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u009c\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0003\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u00002\u00020\u00012\u00020\u0002:\u0001CB7\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ(\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\b\u0010\u0015\u001a\u0004\u0018\u00010\u0016H\u0096@\u00a2\u0006\u0002\u0010\u0017J&\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010\u001cJ \u0010\u001d\u001a\u0004\u0018\u00010\u00112\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u001b\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010 J6\u0010!\u001a\u00020\u00192\u0006\u0010\"\u001a\u00020#2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'H\u0082@\u00a2\u0006\u0002\u0010(J`\u0010)\u001a\u0004\u0018\u00010*2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010&\u001a\u00020'2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020,H\u0082@\u00a2\u0006\u0002\u00102J\u001e\u00103\u001a\u0002042\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u00105\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u00106Jd\u00107\u001a\u0002042\u0006\u0010&\u001a\u00020'2\f\u00108\u001a\b\u0012\u0004\u0012\u00020%092\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00132\u0006\u0010-\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020,H\u0082@\u00a2\u0006\u0002\u0010:J.\u0010;\u001a\u00020\u00192\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010$\u001a\u00020%2\u0006\u0010\u001a\u001a\u00020\u00112\u0006\u0010+\u001a\u00020,H\u0082@\u00a2\u0006\u0002\u0010<J.\u0010=\u001a\u00020>2\u0006\u0010?\u001a\u00020>2\u0006\u0010$\u001a\u00020%2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010@JV\u0010A\u001a\u00020*2\u0006\u0010?\u001a\u00020>2\u0006\u0010$\u001a\u00020%2\u0006\u0010-\u001a\u00020\u00132\u0006\u0010\u001b\u001a\u00020\u00132\u0006\u0010.\u001a\u00020/2\u0006\u00100\u001a\u00020\u00132\u0006\u00101\u001a\u00020,2\u0006\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u0013H\u0082@\u00a2\u0006\u0002\u0010BR\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006D"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreService;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "tenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "datasetMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/DatasetMigrationConfigDbDao;", "capigDataMigrationService", "Lcom/facebook/business/capig/data/portability/CapigDataMigrationService;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/dao/inframigration/DatasetMigrationConfigDbDao;Lcom/facebook/business/capig/data/portability/CapigDataMigrationService;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;)V", "backupCapigData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;", "migrationId", "", "oldTenantId", "tenantMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createConfigsFromTenantData", "", "capigTenantData", "tenantId", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCapigTenantData", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleDatasetMigrationError", "error", "", "currentDataSet", "Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;", "tenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "(Ljava/lang/Throwable;Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processDatasetMigration", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreServiceImpl$DatasetMigrationResult;", "isMigrationDataOnAhpSchema", "", "oldInstanceId", "migratingClusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "sourceInstanceUrl", "isSourceInstanceTenantOptimized", "(Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;ZLjava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreCapigData", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus;", "oldTenant", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreDataset", "datasetData", "", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;ZLjava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreDatasetToDb", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startDatasetMigration", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;", "datasetMigrationConfig", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateBridgeConfigAndSaveStatus", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;ZLjava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "DatasetMigrationResult", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapigDataBackupAndRestoreServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapigDataBackupAndRestoreServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,351:1\n774#2:352\n865#2,2:353\n1863#2,2:355\n1863#2,2:357\n*S KotlinDebug\n*F\n+ 1 CapigDataBackupAndRestoreServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreServiceImpl\n*L\n76#1:352\n76#1:353,2\n118#1:355,2\n158#1:357,2\n*E\n"})
public final class CapigDataBackupAndRestoreServiceImpl
extends InfraMigrationBaseService
implements CapigDataBackupAndRestoreService {
    @NotNull
    private final TenantMigrationConfigDbDao tenantMigrationConfigDbDao;
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final DatasetMigrationConfigDbDao datasetMigrationConfigDbDao;
    @NotNull
    private final CapigDataMigrationService capigDataMigrationService;
    @NotNull
    private final TenantDbDao tenantDbDao;

    @Inject
    public CapigDataBackupAndRestoreServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull TenantMigrationConfigDbDao tenantMigrationConfigDbDao, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao, @NotNull DatasetMigrationConfigDbDao datasetMigrationConfigDbDao, @NotNull CapigDataMigrationService capigDataMigrationService, @NotNull TenantDbDao tenantDbDao) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationConfigDbDao, (String)"tenantMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)datasetMigrationConfigDbDao, (String)"datasetMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)capigDataMigrationService, (String)"capigDataMigrationService");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        super(remoteInstanceClient);
        this.tenantMigrationConfigDbDao = tenantMigrationConfigDbDao;
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.datasetMigrationConfigDbDao = datasetMigrationConfigDbDao;
        this.capigDataMigrationService = capigDataMigrationService;
        this.tenantDbDao = tenantDbDao;
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object backupCapigData(@NotNull String var1_1, @NotNull String var2_2, @Nullable TenantMigrationConfig var3_3, @NotNull Continuation<? super CapigTenantData> $completion) {
        if (!($completion instanceof backupCapigData.1)) ** GOTO lbl-1000
        var11_5 = $completion;
        if ((var11_5.label & -2147483648) != 0) {
            var11_5.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.backupCapigData(null, null, null, (Continuation<? super CapigTenantData>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                capigTenantData = new Ref.ObjectRef();
                v0 = tenantMigrationConfig;
                v1 /* !! */  = v0 != null && (v0 = v0.getTenantData()) != null ? v0.getCapigTenantData() : (capigTenantData.element = null);
                if (capigTenantData.element != null) break;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = tenantMigrationConfig;
                $continuation.L$4 = capigTenantData;
                $continuation.label = 1;
                v2 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v2 == var12_7) {
                    return var12_7;
                }
                ** GOTO lbl34
            }
            case 1: {
                capigTenantData = (Ref.ObjectRef)$continuation.L$4;
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl34:
                // 2 sources

                v3 = infraMigrationConfig = (InfraMigrationConfig)v2;
                if (v3 == null) break;
                it = v3;
                $i$a$-let-CapigDataBackupAndRestoreServiceImpl$backupCapigData$2 = false;
                var9_13 = capigTenantData;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = tenantMigrationConfig;
                $continuation.L$4 = capigTenantData;
                $continuation.L$5 = var9_13;
                $continuation.label = 2;
                v4 = this.getCapigTenantData(it, oldTenantId, (Continuation<? super CapigTenantData>)$continuation);
                if (v4 == var12_7) {
                    return var12_7;
                }
                ** GOTO lbl60
            }
            case 2: {
                $i$a$-let-CapigDataBackupAndRestoreServiceImpl$backupCapigData$2 = false;
                var9_13 = (Ref.ObjectRef)$continuation.L$5;
                capigTenantData = (Ref.ObjectRef)$continuation.L$4;
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl60:
                // 2 sources

                var9_13.element = v4;
                break;
            }
        }
        v5 = tenantMigrationConfig;
        if (!(v5 != null ? v5.isCapigBackupDone() : false)) {
            v6 = capigTenantData.element;
            Intrinsics.checkNotNull((Object)v6);
            $continuation.L$0 = capigTenantData;
            $continuation.L$1 = null;
            $continuation.L$2 = null;
            $continuation.L$3 = null;
            $continuation.L$4 = null;
            $continuation.L$5 = null;
            $continuation.label = 3;
            v7 = this.createConfigsFromTenantData((CapigTenantData)v6, migrationId, oldTenantId, (Continuation<? super Unit>)$continuation);
            if (v7 == var12_7) {
                return var12_7;
            }
        }
        ** GOTO lbl85
        {
            case 3: {
                capigTenantData = (Ref.ObjectRef)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl85:
                // 2 sources

                v8 = capigTenantData.element;
                Intrinsics.checkNotNull((Object)v8);
                return v8;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Override
    @Nullable
    public Object restoreCapigData(@NotNull String var1_1, @NotNull com.facebook.business.cloudbridge.datamodel.tenant.Tenant var2_2, @NotNull Continuation<? super MigrationOperationStatus> $completion) {
        if (!($completion instanceof restoreCapigData.1)) ** GOTO lbl-1000
        var19_4 = $completion;
        if ((var19_4.label & -2147483648) != 0) {
            var19_4.label -= -2147483648;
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.restoreCapigData(null, null, (Continuation<? super MigrationOperationStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenant;
                $continuation.label = 1;
                v0 = this.tenantMigrationConfigDbDao.get(migrationId, oldTenant.getId(), (Continuation)$continuation);
                if (v0 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                oldTenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                v1 = (TenantMigrationConfig)v0;
                if (v1 == null) {
                    throw new Exception("Not able to find Account migration config");
                }
                tenantMigrationConfig = v1;
                datasetsToExcludeFromMigration = tenantMigrationConfig.getExcludedDatasetsFromMigration();
                v2 = tenantMigrationConfig.getNewTenantId();
                Intrinsics.checkNotNull((Object)v2);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenant;
                $continuation.L$3 = tenantMigrationConfig;
                $continuation.L$4 = datasetsToExcludeFromMigration;
                $continuation.label = 2;
                v3 = this.tenantDbDao.getById((Serializable)v2, (Continuation)$continuation);
                if (v3 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl51
            }
            case 2: {
                datasetsToExcludeFromMigration = (HashSet)$continuation.L$4;
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$3;
                oldTenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl51:
                // 2 sources

                if ((v4 = (Tenant)v3) == null || (v4 = TenantEntityUtilKt.toTenant((Tenant)v4)) == null) {
                    throw new NoSuchElementException("Tenant not found");
                }
                newTenant = v4;
                v5 = tenantMigrationConfig.getTenantData();
                v6 /* !! */  = v5 != null ? v5.getCapigTenantData() : null;
                Intrinsics.checkNotNull((Object)v6 /* !! */ );
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenant;
                $continuation.L$3 = tenantMigrationConfig;
                $continuation.L$4 = datasetsToExcludeFromMigration;
                $continuation.L$5 = newTenant;
                $continuation.label = 3;
                v7 = this.capigDataMigrationService.restoreCapigTenantLevelConfigs(newTenant, v6 /* !! */ , (Continuation)$continuation);
                if (v7 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl77
            }
            case 3: {
                newTenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$5;
                datasetsToExcludeFromMigration = (HashSet)$continuation.L$4;
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$3;
                oldTenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl77:
                // 2 sources

                datasetsHashSet = CollectionsKt.toHashSet((Iterable)datasetsToExcludeFromMigration);
                v8 = tenantMigrationConfig.getTenantData();
                Intrinsics.checkNotNull((Object)v8);
                $this$filter$iv = v8.getCapigTenantData().getDataSets();
                $i$f$filter = false;
                var11_15 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (DataSetData)element$iv$iv;
                    $i$a$-filter-CapigDataBackupAndRestoreServiceImpl$restoreCapigData$dataSets$1 = false;
                    if (!(datasetsHashSet.contains(it.getId()) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                dataSets = (List)destination$iv$iv;
                v9 = tenantMigrationConfig.getTenantData();
                Intrinsics.checkNotNull((Object)v9);
                isMigrationDataOnAhpSchema = v9.getCapigTenantData().isAHPSchema();
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenant;
                $continuation.L$3 = tenantMigrationConfig;
                $continuation.L$4 = newTenant;
                $continuation.L$5 = dataSets;
                $continuation.Z$0 = isMigrationDataOnAhpSchema;
                $continuation.label = 4;
                v10 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v10 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl118
            }
            case 4: {
                isMigrationDataOnAhpSchema = $continuation.Z$0;
                dataSets = (List)$continuation.L$5;
                newTenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$4;
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$3;
                oldTenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl118:
                // 2 sources

                Intrinsics.checkNotNull((Object)v10);
                infraMigrationConfig = (InfraMigrationConfig)v10;
                destination$iv$iv = infraMigrationConfig.getMigratingCluster();
                if (destination$iv$iv == null || StringsKt.isBlank((CharSequence)destination$iv$iv) != false) {
                    v11 = ClusterType.UNKNOWN;
                } else {
                    v12 = infraMigrationConfig.getMigratingCluster();
                    Intrinsics.checkNotNull((Object)v12);
                    v11 = ClusterType.valueOf((String)v12);
                }
                clusterType = v11;
                v13 = infraMigrationConfig.getInstanceMetadata();
                sourceInstanceUrl = v13 != null ? v13.getHostDomain() : null;
                v14 = tenantMigrationConfig.getTenantData();
                Intrinsics.checkNotNull((Object)v14);
                isSourceInstanceTenantOptimized = CollectionsKt.any((Iterable)v14.getHubTenantData().getTenant().getIngressDomains());
                var14_18 = sourceInstanceUrl;
                if (var14_18 == null || StringsKt.isBlank((CharSequence)var14_18) != false) break;
                v15 = oldTenant.getId();
                v16 = infraMigrationConfig.getMigratingInstanceId();
                Intrinsics.checkNotNull((Object)v16);
                v17 = tenantMigrationConfig.getTenantData();
                Intrinsics.checkNotNull((Object)v17);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 5;
                v18 = this.restoreDataset(newTenant, dataSets, var1_1, v15, v16, clusterType, v17.getCapigTenantData(), isMigrationDataOnAhpSchema != false, sourceInstanceUrl, isSourceInstanceTenantOptimized != false, (Continuation<? super MigrationOperationStatus>)$continuation);
                if (v18 == var20_6) {
                    return var20_6;
                }
                ** GOTO lbl154
            }
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v18 = $result;
lbl154:
                // 2 sources

                return v18;
            }
        }
        return MigrationOperationStatus.FAILURE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object createConfigsFromTenantData(CapigTenantData var1_1, String var2_2, String var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof createConfigsFromTenantData.1)) ** GOTO lbl-1000
        var12_5 = $completion;
        if ((var12_5.label & -2147483648) != 0) {
            var12_5.label -= -2147483648;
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
                final /* synthetic */ CapigDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataBackupAndRestoreServiceImpl.access$createConfigsFromTenantData(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = capigTenantData.getDataSets();
                $i$f$forEach = false;
                var7_10 = $this$forEach$iv.iterator();
lbl15:
                // 4 sources

                while (var7_10.hasNext()) {
                    element$iv = var7_10.next();
                    dataset = (DataSetData)element$iv;
                    $i$a$-forEach-CapigDataBackupAndRestoreServiceImpl$createConfigsFromTenantData$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = tenantId;
                    $continuation.L$3 = var7_10;
                    $continuation.L$4 = dataset;
                    $continuation.label = 1;
                    v0 = this.datasetMigrationConfigDbDao.get(migrationId, tenantId, dataset.getId(), (Continuation)$continuation);
                    if (v0 == var13_7) {
                        return var13_7;
                    }
                    ** GOTO lbl40
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataBackupAndRestoreServiceImpl$createConfigsFromTenantData$2 = false;
                dataset = (DataSetData)$continuation.L$4;
                var7_10 = (Iterator)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl40:
                // 2 sources

                if (v0 != null) ** GOTO lbl15
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = tenantId;
                $continuation.L$3 = var7_10;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v1 = this.datasetMigrationConfigDbDao.saveOrUpdate(new DatasetMigrationConfig(dataset.getId(), dataset.getName(), dataset.getType(), false, null, 24, null), migrationId, tenantId, (Continuation)$continuation);
                if (v1 != var13_7) ** GOTO lbl15
                return var13_7;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataBackupAndRestoreServiceImpl$createConfigsFromTenantData$2 = false;
                var7_10 = (Iterator)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
                ** GOTO lbl15
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getCapigTenantData(InfraMigrationConfig infraMigrationConfig, String tenantId, Continuation<? super CapigTenantData> $completion) {
        MigrationInstanceAccessData migrationInstanceAccessData = infraMigrationConfig.getInstanceAccessData();
        Intrinsics.checkNotNull((Object)migrationInstanceAccessData);
        return this.getTenantDataFromRemoteHost(migrationInstanceAccessData.getUrl() + "/hub/migration/capig-data", infraMigrationConfig, tenantId, Reflection.getOrCreateKotlinClass(CapigTenantData.class), $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object restoreDataset(com.facebook.business.cloudbridge.datamodel.tenant.Tenant var1_1, List<DataSetData> var2_2, String var3_3, String var4_4, String var5_5, ClusterType var6_6, CapigTenantData var7_7, boolean var8_8, String var9_9, boolean var10_10, Continuation<? super MigrationOperationStatus> $completion) {
        block14: {
            if (!($completion instanceof restoreDataset.1)) ** GOTO lbl-1000
            var24_12 = $completion;
            if ((var24_12.label & -2147483648) != 0) {
                var24_12.label -= -2147483648;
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
                    Object L$7;
                    Object L$8;
                    Object L$9;
                    Object L$10;
                    boolean Z$0;
                    boolean Z$1;
                    /* synthetic */ Object result;
                    final /* synthetic */ CapigDataBackupAndRestoreServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return CapigDataBackupAndRestoreServiceImpl.access$restoreDataset(this.this$0, null, null, null, null, null, null, null, false, null, false, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var25_14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    migrationOperationStatus = new Ref.ObjectRef();
                    migrationOperationStatus.element = MigrationOperationStatus.SUCCESS;
                    $this$forEach$iv = (Iterable)datasetData;
                    $i$f$forEach = false;
                    var15_18 = $this$forEach$iv.iterator();
lbl17:
                    // 3 sources

                    while (var15_18.hasNext()) {
                        element$iv = var15_18.next();
                        currentDataSet = (DataSetData)element$iv;
                        $i$a$-forEach-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2 = false;
                        var19_22 = this;
                        $this$restoreDataset_u24lambda_u245_u24lambda_u243 = (CapigDataBackupAndRestoreServiceImpl)var19_22;
                        $i$a$-runCatching-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2$1 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenant;
                        $continuation.L$2 = migrationId;
                        $continuation.L$3 = oldTenantId;
                        $continuation.L$4 = oldInstanceId;
                        $continuation.L$5 = migratingClusterType;
                        $continuation.L$6 = capigTenantData;
                        $continuation.L$7 = sourceInstanceUrl;
                        $continuation.L$8 = migrationOperationStatus;
                        $continuation.L$9 = var15_18;
                        $continuation.L$10 = currentDataSet;
                        $continuation.Z$0 = isMigrationDataOnAhpSchema;
                        $continuation.Z$1 = isSourceInstanceTenantOptimized;
                        $continuation.label = 1;
                        v0 = $this$restoreDataset_u24lambda_u245_u24lambda_u243.processDatasetMigration(currentDataSet, migrationId, oldTenantId, tenant, capigTenantData, isMigrationDataOnAhpSchema != false, oldInstanceId, migratingClusterType, sourceInstanceUrl, isSourceInstanceTenantOptimized != false, (Continuation<? super DatasetMigrationResult>)$continuation);
                        ** if (v0 != var25_14) goto lbl44
lbl43:
                        // 1 sources

                        return var25_14;
lbl44:
                        // 1 sources

                        ** GOTO lbl67
                    }
                    break block14;
                }
                case 1: {
                    $i$f$forEach = false;
                    $i$a$-forEach-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2 = false;
                    $i$a$-runCatching-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2$1 = false;
                    isSourceInstanceTenantOptimized = $continuation.Z$1;
                    isMigrationDataOnAhpSchema = $continuation.Z$0;
                    currentDataSet = (DataSetData)$continuation.L$10;
                    var15_18 = (Iterator)$continuation.L$9;
                    migrationOperationStatus = (Ref.ObjectRef)$continuation.L$8;
                    sourceInstanceUrl = (String)$continuation.L$7;
                    capigTenantData = (CapigTenantData)$continuation.L$6;
                    migratingClusterType = (ClusterType)$continuation.L$5;
                    oldInstanceId = (String)$continuation.L$4;
                    oldTenantId = (String)$continuation.L$3;
                    migrationId = (String)$continuation.L$2;
                    tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                    this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl67:
                        // 2 sources

                        v1 = datasetMigrationConfig = (DatasetMigrationResult)v0;
                        if ((v1 != null ? v1.getRestoreStatus() : null) == RestoreStatus.FAILURE) {
                            migrationOperationStatus.element = MigrationOperationStatus.FAILURE;
                        }
                        var20_23 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable $i$a$-runCatching-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2$1) {
                        var20_23 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2$1));
                    }
                    var19_22 = var20_23;
                    v2 = Result.exceptionOrNull-impl((Object)var19_22);
                    if (v2 == null) break;
                    it = var20_23 = v2;
                    $i$a$-onFailure-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = migrationId;
                    $continuation.L$3 = oldTenantId;
                    $continuation.L$4 = oldInstanceId;
                    $continuation.L$5 = migratingClusterType;
                    $continuation.L$6 = capigTenantData;
                    $continuation.L$7 = sourceInstanceUrl;
                    $continuation.L$8 = migrationOperationStatus;
                    $continuation.L$9 = var15_18;
                    $continuation.L$10 = var19_22;
                    $continuation.Z$0 = isMigrationDataOnAhpSchema;
                    $continuation.Z$1 = isSourceInstanceTenantOptimized;
                    $continuation.label = 2;
                    v3 = this.handleDatasetMigrationError((Throwable)it, currentDataSet, migrationId, oldTenantId, tenant, (Continuation<? super Unit>)$continuation);
                    if (v3 == var25_14) {
                        return var25_14;
                    }
                    ** GOTO lbl118
                }
                case 2: {
                    $i$f$forEach = false;
                    $i$a$-forEach-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2 = false;
                    $i$a$-onFailure-CapigDataBackupAndRestoreServiceImpl$restoreDataset$2$2 = false;
                    isSourceInstanceTenantOptimized = $continuation.Z$1;
                    isMigrationDataOnAhpSchema = $continuation.Z$0;
                    var19_22 = $continuation.L$10;
                    var15_18 = (Iterator)$continuation.L$9;
                    migrationOperationStatus = (Ref.ObjectRef)$continuation.L$8;
                    sourceInstanceUrl = (String)$continuation.L$7;
                    capigTenantData = (CapigTenantData)$continuation.L$6;
                    migratingClusterType = (ClusterType)$continuation.L$5;
                    oldInstanceId = (String)$continuation.L$4;
                    oldTenantId = (String)$continuation.L$3;
                    migrationId = (String)$continuation.L$2;
                    tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                    this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl118:
                    // 2 sources

                    migrationOperationStatus.element = MigrationOperationStatus.FAILURE;
                    ** GOTO lbl17
                }
            }
            ** GOTO lbl17
        }
        return migrationOperationStatus.element;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object processDatasetMigration(DataSetData var1_1, String var2_2, String var3_3, com.facebook.business.cloudbridge.datamodel.tenant.Tenant var4_4, CapigTenantData var5_5, boolean var6_6, String var7_7, ClusterType var8_8, String var9_9, boolean var10_10, Continuation<? super DatasetMigrationResult> $completion) {
        if (!($completion instanceof processDatasetMigration.1)) ** GOTO lbl-1000
        var15_12 = $completion;
        if ((var15_12.label & -2147483648) != 0) {
            var15_12.label -= -2147483648;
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
                Object L$7;
                Object L$8;
                boolean Z$0;
                boolean Z$1;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataBackupAndRestoreServiceImpl.access$processDatasetMigration(this.this$0, null, null, null, null, null, false, null, null, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_14 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = currentDataSet;
                $continuation.L$2 = migrationId;
                $continuation.L$3 = oldTenantId;
                $continuation.L$4 = tenant;
                $continuation.L$5 = capigTenantData;
                $continuation.L$6 = oldInstanceId;
                $continuation.L$7 = migratingClusterType;
                $continuation.L$8 = sourceInstanceUrl;
                $continuation.Z$0 = isMigrationDataOnAhpSchema;
                $continuation.Z$1 = isSourceInstanceTenantOptimized;
                $continuation.label = 1;
                v0 = this.datasetMigrationConfigDbDao.get(migrationId, oldTenantId, currentDataSet.getId(), (Continuation)$continuation);
                if (v0 == var16_14) {
                    return var16_14;
                }
                ** GOTO lbl42
            }
            case 1: {
                isSourceInstanceTenantOptimized = $continuation.Z$1;
                isMigrationDataOnAhpSchema = $continuation.Z$0;
                sourceInstanceUrl = (String)$continuation.L$8;
                migratingClusterType = (ClusterType)$continuation.L$7;
                oldInstanceId = (String)$continuation.L$6;
                capigTenantData = (CapigTenantData)$continuation.L$5;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$4;
                oldTenantId = (String)$continuation.L$3;
                migrationId = (String)$continuation.L$2;
                currentDataSet = (DataSetData)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl42:
                // 2 sources

                v1 = (DatasetMigrationConfig)v0;
                if (v1 == null) {
                    return null;
                }
                datasetMigrationConfig = v1;
                if (datasetMigrationConfig.getDatasetMigrationResult().getStatus() == EntityMigrationStatus.COMPLETED) {
                    return new DatasetMigrationResult(datasetMigrationConfig, RestoreStatus.SUCCESS);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = currentDataSet;
                $continuation.L$2 = migrationId;
                $continuation.L$3 = oldTenantId;
                $continuation.L$4 = tenant;
                $continuation.L$5 = capigTenantData;
                $continuation.L$6 = oldInstanceId;
                $continuation.L$7 = migratingClusterType;
                $continuation.L$8 = sourceInstanceUrl;
                $continuation.Z$0 = isMigrationDataOnAhpSchema;
                $continuation.Z$1 = isSourceInstanceTenantOptimized;
                $continuation.label = 2;
                v2 = this.startDatasetMigration(datasetMigrationConfig, currentDataSet, migrationId, oldTenantId, (Continuation<? super DatasetMigrationConfig>)$continuation);
                if (v2 == var16_14) {
                    return var16_14;
                }
                ** GOTO lbl78
            }
            case 2: {
                isSourceInstanceTenantOptimized = $continuation.Z$1;
                isMigrationDataOnAhpSchema = $continuation.Z$0;
                sourceInstanceUrl = (String)$continuation.L$8;
                migratingClusterType = (ClusterType)$continuation.L$7;
                oldInstanceId = (String)$continuation.L$6;
                capigTenantData = (CapigTenantData)$continuation.L$5;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$4;
                oldTenantId = (String)$continuation.L$3;
                migrationId = (String)$continuation.L$2;
                currentDataSet = (DataSetData)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl78:
                // 2 sources

                if (!(updatedConfig = (DatasetMigrationConfig)v2).getDataSetAlreadyPresent()) {
                    $continuation.L$0 = this;
                    $continuation.L$1 = currentDataSet;
                    $continuation.L$2 = migrationId;
                    $continuation.L$3 = oldTenantId;
                    $continuation.L$4 = tenant;
                    $continuation.L$5 = oldInstanceId;
                    $continuation.L$6 = migratingClusterType;
                    $continuation.L$7 = sourceInstanceUrl;
                    $continuation.L$8 = updatedConfig;
                    $continuation.Z$0 = isSourceInstanceTenantOptimized;
                    $continuation.label = 3;
                    v3 = this.restoreDatasetToDb(tenant.getId(), currentDataSet, capigTenantData, isMigrationDataOnAhpSchema != false, (Continuation<? super Unit>)$continuation);
                    if (v3 == var16_14) {
                        return var16_14;
                    }
                }
                ** GOTO lbl107
            }
            case 3: {
                isSourceInstanceTenantOptimized = $continuation.Z$0;
                updatedConfig = (DatasetMigrationConfig)$continuation.L$8;
                sourceInstanceUrl = (String)$continuation.L$7;
                migratingClusterType = (ClusterType)$continuation.L$6;
                oldInstanceId = (String)$continuation.L$5;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$4;
                oldTenantId = (String)$continuation.L$3;
                migrationId = (String)$continuation.L$2;
                currentDataSet = (DataSetData)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl107:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 4;
                v4 = this.updateBridgeConfigAndSaveStatus(updatedConfig, var1_1, oldInstanceId, tenant.getId(), migratingClusterType, sourceInstanceUrl, isSourceInstanceTenantOptimized != false, var2_2, oldTenantId, (Continuation<? super DatasetMigrationResult>)$continuation);
                if (v4 == var16_14) {
                    return var16_14;
                }
                ** GOTO lbl124
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl124:
                // 2 sources

                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object startDatasetMigration(DatasetMigrationConfig var1_1, DataSetData var2_2, String var3_3, String var4_4, Continuation<? super DatasetMigrationConfig> $completion) {
        if (!($completion instanceof startDatasetMigration.1)) ** GOTO lbl-1000
        var9_6 = $completion;
        if ((var9_6.label & -2147483648) != 0) {
            var9_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataBackupAndRestoreServiceImpl.access$startDatasetMigration(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = datasetMigrationConfig;
                $continuation.L$2 = migrationId;
                $continuation.L$3 = oldTenantId;
                $continuation.label = 1;
                v0 = this.capigDataMigrationService.getDataSetExist(currentDataSet.getId(), (Continuation)$continuation);
                if (v0 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                oldTenantId = (String)$continuation.L$3;
                migrationId = (String)$continuation.L$2;
                datasetMigrationConfig = (DatasetMigrationConfig)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                updatedConfig = DatasetMigrationConfig.copy$default((DatasetMigrationConfig)datasetMigrationConfig, null, null, null, (boolean)((datasetExist = ((Boolean)v0).booleanValue()) != false), (EntityMigrationResult)new EntityMigrationResult(EntityMigrationStatus.STARTED, null, null, 6, null), (int)7, null);
                $continuation.L$0 = updatedConfig;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.datasetMigrationConfigDbDao.saveOrUpdate(updatedConfig, var3_3, oldTenantId, (Continuation)$continuation);
                if (v1 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl42
            }
            case 2: {
                updatedConfig = (DatasetMigrationConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl42:
                // 2 sources

                return updatedConfig;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object restoreDatasetToDb(String tenantId, DataSetData currentDataSet, CapigTenantData capigTenantData, boolean isMigrationDataOnAhpSchema, Continuation<? super Unit> $completion) {
        Object object = this.capigDataMigrationService.restoreDataset(tenantId, currentDataSet, capigTenantData, isMigrationDataOnAhpSchema, $completion);
        if (object == IntrinsicsKt.getCOROUTINE_SUSPENDED()) {
            return object;
        }
        return Unit.INSTANCE;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateBridgeConfigAndSaveStatus(DatasetMigrationConfig var1_1, DataSetData var2_2, String var3_3, String var4_4, ClusterType var5_5, String var6_6, boolean var7_7, String var8_8, String var9_9, Continuation<? super DatasetMigrationResult> $completion) {
        if (!($completion instanceof updateBridgeConfigAndSaveStatus.1)) ** GOTO lbl-1000
        var15_11 = $completion;
        if ((var15_11.label & -2147483648) != 0) {
            var15_11.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataBackupAndRestoreServiceImpl.access$updateBridgeConfigAndSaveStatus(this.this$0, null, null, null, null, null, null, false, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var16_13 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = datasetMigrationConfig;
                $continuation.L$2 = migrationId;
                $continuation.L$3 = oldTenantId;
                $continuation.label = 1;
                v0 = this.capigDataMigrationService.updateOpenBridgeConfig(currentDataSet.getId(), var3_3, (String)tenantId, (ClusterType)migratingClusterType, (String)sourceInstanceUrl, isSourceInstanceTenantOptimized != false, (Continuation)$continuation);
                if (v0 == var16_13) {
                    return var16_13;
                }
                ** GOTO lbl28
            }
            case 1: {
                oldTenantId = (String)$continuation.L$3;
                migrationId = (String)$continuation.L$2;
                datasetMigrationConfig = (DatasetMigrationConfig)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                datasetMigrationStatus = (restorePixelResult = (RestorePixelResult)v0).getRestoreStatus() == RestoreStatus.SUCCESS ? new EntityMigrationResult(EntityMigrationStatus.COMPLETED, "Dataset successfully migrated", null, 4, null) : new EntityMigrationResult(EntityMigrationStatus.ERROR, "Partially restored dataset and failed to update connection with Meta. Please add it manually.", null, 4, null);
                updatedConfig = DatasetMigrationConfig.copy$default((DatasetMigrationConfig)datasetMigrationConfig, null, null, null, (boolean)false, (EntityMigrationResult)datasetMigrationStatus, (int)15, null);
                $continuation.L$0 = restorePixelResult;
                $continuation.L$1 = updatedConfig;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.datasetMigrationConfigDbDao.saveOrUpdate(updatedConfig, migrationId, oldTenantId, (Continuation)$continuation);
                if (v1 == var16_13) {
                    return var16_13;
                }
                ** GOTO lbl44
            }
            case 2: {
                updatedConfig = (DatasetMigrationConfig)$continuation.L$1;
                restorePixelResult = (RestorePixelResult)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                return new DatasetMigrationResult(updatedConfig, restorePixelResult.getRestoreStatus());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object handleDatasetMigrationError(Throwable var1_1, DataSetData var2_2, String var3_3, String var4_4, com.facebook.business.cloudbridge.datamodel.tenant.Tenant var5_5, Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleDatasetMigrationError.1)) ** GOTO lbl-1000
        var9_7 = $completion;
        if ((var9_7.label & -2147483648) != 0) {
            var9_7.label -= -2147483648;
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
                final /* synthetic */ CapigDataBackupAndRestoreServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataBackupAndRestoreServiceImpl.access$handleDatasetMigrationError(this.this$0, null, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var10_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = error;
                $continuation.L$2 = migrationId;
                $continuation.L$3 = oldTenantId;
                $continuation.L$4 = tenant;
                $continuation.label = 1;
                v0 = this.datasetMigrationConfigDbDao.get(migrationId, oldTenantId, currentDataSet.getId(), (Continuation)$continuation);
                if (v0 == var10_9) {
                    return var10_9;
                }
                ** GOTO lbl30
            }
            case 1: {
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$4;
                oldTenantId = (String)$continuation.L$3;
                migrationId = (String)$continuation.L$2;
                error = (Throwable)$continuation.L$1;
                this = (CapigDataBackupAndRestoreServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl30:
                // 2 sources

                if ((datasetMigrationConfig = (DatasetMigrationConfig)v0) == null) break;
                this.getLogger().error((Function0)new Function0<Object>(migrationId, tenant, datasetMigrationConfig, error){
                    final /* synthetic */ String $migrationId;
                    final /* synthetic */ com.facebook.business.cloudbridge.datamodel.tenant.Tenant $tenant;
                    final /* synthetic */ DatasetMigrationConfig $datasetMigrationConfig;
                    final /* synthetic */ Throwable $error;
                    {
                        this.$migrationId = $migrationId;
                        this.$tenant = $tenant;
                        this.$datasetMigrationConfig = $datasetMigrationConfig;
                        this.$error = $error;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Dataset with migrationId: " + this.$migrationId + " and tenant: " + this.$tenant.getName() + " and " + this.$datasetMigrationConfig.getId() + " failed due to " + this.$error.getMessage();
                    }
                });
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v1 = this.datasetMigrationConfigDbDao.saveOrUpdate(DatasetMigrationConfig.copy$default((DatasetMigrationConfig)datasetMigrationConfig, null, null, null, (boolean)false, (EntityMigrationResult)new EntityMigrationResult(EntityMigrationStatus.ERROR, "Could not migrate dataset. Please add it manually.", null, 4, null), (int)15, null), var3_3, oldTenantId, (Continuation)$continuation);
                if (v1 == var10_9) {
                    return var10_9;
                }
                ** GOTO lbl45
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl45:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static final /* synthetic */ Object access$createConfigsFromTenantData(CapigDataBackupAndRestoreServiceImpl $this, CapigTenantData capigTenantData, String migrationId, String tenantId, Continuation $completion) {
        return $this.createConfigsFromTenantData(capigTenantData, migrationId, tenantId, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getCapigTenantData(CapigDataBackupAndRestoreServiceImpl $this, InfraMigrationConfig infraMigrationConfig, String tenantId, Continuation $completion) {
        return $this.getCapigTenantData(infraMigrationConfig, tenantId, (Continuation<? super CapigTenantData>)$completion);
    }

    public static final /* synthetic */ Object access$restoreDataset(CapigDataBackupAndRestoreServiceImpl $this, com.facebook.business.cloudbridge.datamodel.tenant.Tenant tenant, List datasetData, String migrationId, String oldTenantId, String oldInstanceId, ClusterType migratingClusterType, CapigTenantData capigTenantData, boolean isMigrationDataOnAhpSchema, String sourceInstanceUrl, boolean isSourceInstanceTenantOptimized, Continuation $completion) {
        return $this.restoreDataset(tenant, datasetData, migrationId, oldTenantId, oldInstanceId, migratingClusterType, capigTenantData, isMigrationDataOnAhpSchema, sourceInstanceUrl, isSourceInstanceTenantOptimized, (Continuation<? super MigrationOperationStatus>)$completion);
    }

    public static final /* synthetic */ Object access$processDatasetMigration(CapigDataBackupAndRestoreServiceImpl $this, DataSetData currentDataSet, String migrationId, String oldTenantId, com.facebook.business.cloudbridge.datamodel.tenant.Tenant tenant, CapigTenantData capigTenantData, boolean isMigrationDataOnAhpSchema, String oldInstanceId, ClusterType migratingClusterType, String sourceInstanceUrl, boolean isSourceInstanceTenantOptimized, Continuation $completion) {
        return $this.processDatasetMigration(currentDataSet, migrationId, oldTenantId, tenant, capigTenantData, isMigrationDataOnAhpSchema, oldInstanceId, migratingClusterType, sourceInstanceUrl, isSourceInstanceTenantOptimized, (Continuation<? super DatasetMigrationResult>)$completion);
    }

    public static final /* synthetic */ Object access$startDatasetMigration(CapigDataBackupAndRestoreServiceImpl $this, DatasetMigrationConfig datasetMigrationConfig, DataSetData currentDataSet, String migrationId, String oldTenantId, Continuation $completion) {
        return $this.startDatasetMigration(datasetMigrationConfig, currentDataSet, migrationId, oldTenantId, (Continuation<? super DatasetMigrationConfig>)$completion);
    }

    public static final /* synthetic */ Object access$restoreDatasetToDb(CapigDataBackupAndRestoreServiceImpl $this, String tenantId, DataSetData currentDataSet, CapigTenantData capigTenantData, boolean isMigrationDataOnAhpSchema, Continuation $completion) {
        return $this.restoreDatasetToDb(tenantId, currentDataSet, capigTenantData, isMigrationDataOnAhpSchema, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateBridgeConfigAndSaveStatus(CapigDataBackupAndRestoreServiceImpl $this, DatasetMigrationConfig datasetMigrationConfig, DataSetData currentDataSet, String oldInstanceId, String tenantId, ClusterType migratingClusterType, String sourceInstanceUrl, boolean isSourceInstanceTenantOptimized, String migrationId, String oldTenantId, Continuation $completion) {
        return $this.updateBridgeConfigAndSaveStatus(datasetMigrationConfig, currentDataSet, oldInstanceId, tenantId, migratingClusterType, sourceInstanceUrl, isSourceInstanceTenantOptimized, migrationId, oldTenantId, (Continuation<? super DatasetMigrationResult>)$completion);
    }

    public static final /* synthetic */ Object access$handleDatasetMigrationError(CapigDataBackupAndRestoreServiceImpl $this, Throwable error, DataSetData currentDataSet, String migrationId, String oldTenantId, com.facebook.business.cloudbridge.datamodel.tenant.Tenant tenant, Continuation $completion) {
        return $this.handleDatasetMigrationError(error, currentDataSet, migrationId, oldTenantId, tenant, (Continuation<? super Unit>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0082\b\u0018\u00002\u00020\u0001B\u0017\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u000b\u0010\u000b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0005H\u00c6\u0003J\u001f\u0010\r\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u0005H\u00c6\u0001J\u0013\u0010\u000e\u001a\u00020\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0011\u001a\u00020\u0012H\u00d6\u0001J\t\u0010\u0013\u001a\u00020\u0014H\u00d6\u0001R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreServiceImpl$DatasetMigrationResult;", "", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;", "restoreStatus", "Lcom/facebook/business/capig/data/portability/RestoreStatus;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;Lcom/facebook/business/capig/data/portability/RestoreStatus;)V", "getConfig", "()Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DatasetMigrationConfig;", "getRestoreStatus", "()Lcom/facebook/business/capig/data/portability/RestoreStatus;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    private static final class DatasetMigrationResult {
        @Nullable
        private final DatasetMigrationConfig config;
        @NotNull
        private final RestoreStatus restoreStatus;

        public DatasetMigrationResult(@Nullable DatasetMigrationConfig config, @NotNull RestoreStatus restoreStatus) {
            Intrinsics.checkNotNullParameter((Object)restoreStatus, (String)"restoreStatus");
            this.config = config;
            this.restoreStatus = restoreStatus;
        }

        @Nullable
        public final DatasetMigrationConfig getConfig() {
            return this.config;
        }

        @NotNull
        public final RestoreStatus getRestoreStatus() {
            return this.restoreStatus;
        }

        @Nullable
        public final DatasetMigrationConfig component1() {
            return this.config;
        }

        @NotNull
        public final RestoreStatus component2() {
            return this.restoreStatus;
        }

        @NotNull
        public final DatasetMigrationResult copy(@Nullable DatasetMigrationConfig config, @NotNull RestoreStatus restoreStatus) {
            Intrinsics.checkNotNullParameter((Object)restoreStatus, (String)"restoreStatus");
            return new DatasetMigrationResult(config, restoreStatus);
        }

        public static /* synthetic */ DatasetMigrationResult copy$default(DatasetMigrationResult datasetMigrationResult, DatasetMigrationConfig datasetMigrationConfig, RestoreStatus restoreStatus, int n, Object object) {
            if ((n & 1) != 0) {
                datasetMigrationConfig = datasetMigrationResult.config;
            }
            if ((n & 2) != 0) {
                restoreStatus = datasetMigrationResult.restoreStatus;
            }
            return datasetMigrationResult.copy(datasetMigrationConfig, restoreStatus);
        }

        @NotNull
        public String toString() {
            return "DatasetMigrationResult(config=" + this.config + ", restoreStatus=" + this.restoreStatus + ")";
        }

        public int hashCode() {
            int result2 = this.config == null ? 0 : this.config.hashCode();
            result2 = result2 * 31 + this.restoreStatus.hashCode();
            return result2;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof DatasetMigrationResult)) {
                return false;
            }
            DatasetMigrationResult datasetMigrationResult = (DatasetMigrationResult)other;
            if (!Intrinsics.areEqual((Object)this.config, (Object)datasetMigrationResult.config)) {
                return false;
            }
            return this.restoreStatus == datasetMigrationResult.restoreStatus;
        }
    }
}

