/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao$DefaultImpls
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DatasetMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBaseService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.BackupStatus;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.DatasetBackupDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.DatasetMigrationStatusDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.InfraMigrationStatusDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantBackupsDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantMigrationStatusDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DatasetMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000T\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u00012\u00020\u0002B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012J0\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0010\u001a\u00020\u00112\b\u0010\u0016\u001a\u0004\u0018\u00010\u00172\b\u0010\u0018\u001a\u0004\u0018\u00010\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0019J\u001e\u0010\u001a\u001a\u00020\u00152\u0006\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u001b\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u001cJ\u0016\u0010\u001d\u001a\u00020\u001e2\u0006\u0010\u0010\u001a\u00020\u0011H\u0096@\u00a2\u0006\u0002\u0010\u0012R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "tenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "datasetMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/DatasetMigrationConfigDbDao;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/dao/inframigration/DatasetMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "getMigrationStatus", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/InfraMigrationStatusDTO;", "migrationId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMigrationTenantStatuses", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantMigrationStatusDTO;", "pageLimit", "", "exclusiveStartKey", "(Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantMigrationStatus", "tenantId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "tenantBackups", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantBackupsDTO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nInfraMigrationJobDetailsServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfraMigrationJobDetailsServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,204:1\n774#2:205\n865#2,2:206\n1557#2:208\n1628#2,2:209\n1782#2,4:211\n1630#2:215\n1557#2:216\n1628#2,2:217\n295#2,2:219\n1557#2:221\n1628#2,3:222\n1630#2:225\n1557#2:226\n1628#2,3:227\n*S KotlinDebug\n*F\n+ 1 InfraMigrationJobDetailsServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationJobDetailsServiceImpl\n*L\n44#1:205\n44#1:206,2\n50#1:208\n50#1:209,2\n65#1:211,4\n50#1:215\n121#1:216\n121#1:217,2\n123#1:219,2\n145#1:221\n145#1:222,3\n121#1:225\n170#1:226\n170#1:227,3\n*E\n"})
public final class InfraMigrationJobDetailsServiceImpl
extends InfraMigrationBaseService
implements InfraMigrationJobDetailsService {
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final TenantMigrationConfigDbDao tenantMigrationConfigDbDao;
    @NotNull
    private final DatasetMigrationConfigDbDao datasetMigrationConfigDbDao;
    @NotNull
    private final DomainHelper domainHelper;

    @Inject
    public InfraMigrationJobDetailsServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao, @NotNull TenantMigrationConfigDbDao tenantMigrationConfigDbDao, @NotNull DatasetMigrationConfigDbDao datasetMigrationConfigDbDao, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationConfigDbDao, (String)"tenantMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)datasetMigrationConfigDbDao, (String)"datasetMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        super(remoteInstanceClient);
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.tenantMigrationConfigDbDao = tenantMigrationConfigDbDao;
        this.datasetMigrationConfigDbDao = datasetMigrationConfigDbDao;
        this.domainHelper = domainHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getMigrationTenantStatuses(@NotNull String var1_1, @Nullable Integer var2_2, @Nullable String var3_3, @NotNull Continuation<? super EntityPage<TenantMigrationStatusDTO>> $completion) {
        block21: {
            block22: {
                if (!($completion instanceof getMigrationTenantStatuses.1)) ** GOTO lbl-1000
                var36_5 = $completion;
                if ((var36_5.label & -2147483648) != 0) {
                    var36_5.label -= -2147483648;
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
                        int I$0;
                        int I$1;
                        int I$2;
                        /* synthetic */ Object result;
                        final /* synthetic */ InfraMigrationJobDetailsServiceImpl this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.getMigrationTenantStatuses(null, null, null, (Continuation<? super EntityPage<TenantMigrationStatusDTO>>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var49_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.L$2 = pageLimit;
                        $continuation.L$3 = exclusiveStartKey;
                        $continuation.label = 1;
                        v0 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                        if (v0 == var49_7) {
                            return var49_7;
                        }
                        ** GOTO lbl28
                    }
                    case 1: {
                        exclusiveStartKey = (String)$continuation.L$3;
                        pageLimit = (Integer)$continuation.L$2;
                        migrationId = (String)$continuation.L$1;
                        this = (InfraMigrationJobDetailsServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl28:
                        // 2 sources

                        v1 = (InfraMigrationConfig)v0;
                        if (v1 == null) {
                            throw new NotFoundSGException("Migration " + migrationId + " not found", null, 2, null);
                        }
                        infraMigrationConfig = v1;
                        $continuation.L$0 = this;
                        $continuation.L$1 = infraMigrationConfig;
                        $continuation.L$2 = null;
                        $continuation.L$3 = null;
                        $continuation.label = 2;
                        v2 = this.tenantMigrationConfigDbDao.getAll(infraMigrationConfig.getId(), pageLimit, exclusiveStartKey, (Continuation)$continuation);
                        if (v2 == var49_7) {
                            return var49_7;
                        }
                        ** GOTO lbl46
                    }
                    case 2: {
                        infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                        this = (InfraMigrationJobDetailsServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl46:
                        // 2 sources

                        result = (EntityPage)v2;
                        $this$filter$iv = result.getItems();
                        $i$f$filter = false;
                        var10_12 = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        for (T element$iv$iv : $this$filterTo$iv$iv) {
                            tenantMigrationConfig = (TenantMigrationConfig)element$iv$iv;
                            $i$a$-filter-InfraMigrationJobDetailsServiceImpl$getMigrationTenantStatuses$tenantStatuses$1 = false;
                            if (tenantMigrationConfig.getTenantData() == null) ** GOTO lbl-1000
                            v3 = infraMigrationConfig.getPartnerMigrationData();
                            Intrinsics.checkNotNull((Object)v3);
                            v4 = v3.getTenantMigrationData().get(tenantMigrationConfig.getOldTenantId());
                            Intrinsics.checkNotNull(v4);
                            if (((TenantMigrationData)v4).getMigrateTenant()) {
                                v5 = true;
                            } else lbl-1000:
                            // 2 sources

                            {
                                v5 = false;
                            }
                            if (!v5) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$map$iv = (List)destination$iv$iv;
                        $i$f$map = false;
                        $this$filterTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        var13_15 = $this$mapTo$iv$iv.iterator();
lbl75:
                        // 2 sources

                        while (var13_15.hasNext()) {
                            item$iv$iv = var13_15.next();
                            tenantMigrationConfig = (TenantMigrationConfig)item$iv$iv;
                            var34_36 = destination$iv$iv;
                            $i$a$-map-InfraMigrationJobDetailsServiceImpl$getMigrationTenantStatuses$tenantStatuses$2 = false;
                            v6 = infraMigrationConfig.getId();
                            v7 = tenantMigrationConfig.getTenantData();
                            Intrinsics.checkNotNull((Object)v7);
                            $continuation.L$0 = this;
                            $continuation.L$1 = infraMigrationConfig;
                            $continuation.L$2 = result;
                            $continuation.L$3 = destination$iv$iv;
                            $continuation.L$4 = var13_15;
                            $continuation.L$5 = tenantMigrationConfig;
                            $continuation.L$6 = var34_36;
                            $continuation.L$7 = null;
                            $continuation.L$8 = null;
                            $continuation.L$9 = null;
                            $continuation.L$10 = null;
                            $continuation.label = 3;
                            v8 = this.datasetMigrationConfigDbDao.getAllForTenant(v6, v7.getHubTenantData().getTenant().getId(), (Continuation)$continuation);
                            if (v8 == var49_7) {
                                return var49_7;
                            }
                            ** GOTO lbl113
                        }
                        break block21;
                    }
                    case 3: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-InfraMigrationJobDetailsServiceImpl$getMigrationTenantStatuses$tenantStatuses$2 = false;
                        var34_36 = (Collection)$continuation.L$6;
                        tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$5;
                        var13_15 = (Iterator<T>)$continuation.L$4;
                        destination$iv$iv = (Collection)$continuation.L$3;
                        result = (EntityPage)$continuation.L$2;
                        infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                        this = (InfraMigrationJobDetailsServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl113:
                        // 2 sources

                        allDatasets = (List)v8;
                        v9 = tenantMigrationConfig.getTenantData();
                        Intrinsics.checkNotNull((Object)v9);
                        v10 = v9.getHubTenantData().getTenant().getName();
                        v11 = tenantMigrationConfig.getTenantData();
                        Intrinsics.checkNotNull((Object)v11);
                        var18_20 = allDatasets;
                        var19_21 = allDatasets.size();
                        var20_22 = tenantMigrationConfig.getRetryAttempts();
                        var21_23 = tenantMigrationConfig.getAccountMigrationResult().getMessage();
                        var22_24 = null;
                        var23_25 = tenantMigrationConfig.getAccountMigrationResult().getStatus();
                        var24_26 = v11.getHubTenantData().getTenant().getId();
                        var25_27 = v10;
                        $i$f$count = false;
                        if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                            v12 = 0;
                        } else {
                            count$iv = 0;
                            for (T element$iv : $this$count$iv) {
                                it = (DatasetMigrationConfig)element$iv;
                                $i$a$-count-InfraMigrationJobDetailsServiceImpl$getMigrationTenantStatuses$tenantStatuses$2$1 = false;
                                if (!(it.getDatasetMigrationResult().getStatus() == EntityMigrationStatus.COMPLETED) || ++count$iv >= 0) continue;
                                CollectionsKt.throwCountOverflow();
                            }
                            v12 = count$iv;
                        }
                        var32_34 = v12;
                        v13 = var25_27;
                        v14 = var24_26;
                        v15 = var23_25;
                        v16 = var22_24;
                        v17 = var21_23;
                        v18 = var20_22;
                        v19 = var19_21;
                        v20 = var32_34;
                        if (tenantMigrationConfig.getNewTenantId() == null) break;
                        var32_34 = v20;
                        var19_21 = v19;
                        var20_22 = v18;
                        var21_23 = v17;
                        var22_24 = v16;
                        var23_25 = v15;
                        var24_26 = v14;
                        var25_27 = v13;
                        v21 = tenantMigrationConfig.getNewTenantId();
                        Intrinsics.checkNotNull((Object)v21);
                        $continuation.L$0 = this;
                        $continuation.L$1 = infraMigrationConfig;
                        $continuation.L$2 = result;
                        $continuation.L$3 = destination$iv$iv;
                        $continuation.L$4 = var13_15;
                        $continuation.L$5 = tenantMigrationConfig;
                        $continuation.L$6 = var21_23;
                        $continuation.L$7 = var23_25;
                        $continuation.L$8 = var24_26;
                        $continuation.L$9 = var25_27;
                        $continuation.L$10 = var34_36;
                        $continuation.I$0 = var19_21;
                        $continuation.I$1 = var20_22;
                        $continuation.I$2 = var32_34;
                        $continuation.label = 4;
                        v22 = this.domainHelper.getTenantDomainFromId(v21, (Continuation)$continuation);
                        if (v22 == var49_7) {
                            return var49_7;
                        }
                        ** GOTO lbl199
                    }
                    case 4: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-InfraMigrationJobDetailsServiceImpl$getMigrationTenantStatuses$tenantStatuses$2 = false;
                        var32_34 = $continuation.I$2;
                        var20_22 = $continuation.I$1;
                        var19_21 = $continuation.I$0;
                        var34_36 = (Collection)$continuation.L$10;
                        var25_27 = (String)$continuation.L$9;
                        var24_26 = (String)$continuation.L$8;
                        var23_25 = (EntityMigrationStatus)$continuation.L$7;
                        var22_24 = null;
                        var21_23 = (String)$continuation.L$6;
                        tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$5;
                        var13_15 = (Iterator<T>)$continuation.L$4;
                        destination$iv$iv = (Collection)$continuation.L$3;
                        result = (EntityPage)$continuation.L$2;
                        infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                        this = (InfraMigrationJobDetailsServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v22 = $result;
lbl199:
                        // 2 sources

                        var33_35 = v22;
                        v13 = var25_27;
                        v14 = var24_26;
                        v15 = var23_25;
                        v16 = var22_24;
                        v17 = var21_23;
                        v18 = var20_22;
                        v19 = var19_21;
                        v20 = var32_34;
                        v23 = var33_35 != null;
                        break block22;
                    }
                }
                v23 = false;
            }
            var37_37 = null;
            var38_38 = 8;
            var39_39 = tenantMigrationConfig.getNewTenantId();
            var40_40 = v23;
            var41_41 = v20;
            var42_42 = v19;
            var43_43 = v18;
            var44_44 = v17;
            var45_45 = v16;
            var46_46 = v15;
            var47_47 = v14;
            var48_48 = v13;
            var34_36.add(new TenantMigrationStatusDTO(var48_48, var47_47, var46_46, var45_45, var44_44, var43_43, var42_42, var41_41, var40_40 != false, var39_39, var38_38, var37_37));
            ** GOTO lbl75
        }
        tenantStatuses = (List)destination$iv$iv;
        return new EntityPage(tenantStatuses, result.getLastEvaluatedKey());
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getMigrationStatus(@NotNull String var1_1, @NotNull Continuation<? super InfraMigrationStatusDTO> $completion) {
        if (!($completion instanceof getMigrationStatus.1)) ** GOTO lbl-1000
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
                final /* synthetic */ InfraMigrationJobDetailsServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMigrationStatus(null, (Continuation<? super InfraMigrationStatusDTO>)((Continuation)this));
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
                this = (InfraMigrationJobDetailsServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                v1 = (InfraMigrationConfig)v0;
                if (v1 == null) {
                    return new InfraMigrationStatusDTO(migrationId, EntityMigrationStatus.ERROR, "Unable to find migration for the given migrationId -" + migrationId, null, false, null, false, false, 248, null);
                }
                infraMigrationConfig = v1;
                if (!infraMigrationConfig.isTenantLevelMigration()) ** GOTO lbl-1000
                v2 = infraMigrationConfig.getTenantId();
                Intrinsics.checkNotNull((Object)v2);
                $continuation.L$0 = migrationId;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.label = 2;
                v3 = this.domainHelper.getTenantDomainFromId(v2, (Continuation)$continuation);
                if (v3 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl43
            }
            case 2: {
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                migrationId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl43:
                // 2 sources

                if (v3 != null) {
                    v4 = true;
                } else lbl-1000:
                // 2 sources

                {
                    v4 = false;
                }
                is1PConfigured = v4;
                return new InfraMigrationStatusDTO(var1_1, infraMigrationConfig.getInfraMigrationResult().getStatus(), infraMigrationConfig.getInfraMigrationResult().getMessage(), null, infraMigrationConfig.isTenantLevelMigration(), infraMigrationConfig.getTenantId(), is1PConfigured != false, infraMigrationConfig.getShouldAskForCloudflareMigrationConsent(), 8, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object tenantBackups(@NotNull String var1_1, @NotNull Continuation<? super TenantBackupsDTO> $completion) {
        if (!($completion instanceof tenantBackups.1)) ** GOTO lbl-1000
        var35_3 = $completion;
        if ((var35_3.label & -2147483648) != 0) {
            var35_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationJobDetailsServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.tenantBackups(null, (Continuation<? super TenantBackupsDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var40_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v0 == var40_5) {
                    return var40_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationJobDetailsServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((v1 = (var4_6 = (InfraMigrationConfig)v0) != null && (var5_7 = var4_6.getPartnerMigrationData()) != null && (var6_8 = var5_7.getTenantMigrationData()) != null ? var6_8.values() : null) == null) {
                    v1 = CollectionsKt.emptyList();
                }
                tenantMigrationData = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = tenantMigrationData;
                $continuation.label = 2;
                v2 = TenantMigrationConfigDbDao.DefaultImpls.getAll$default((TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDao, (String)migrationId, null, null, (Continuation)$continuation, (int)6, null);
                if (v2 == var40_5) {
                    return var40_5;
                }
                ** GOTO lbl41
            }
            case 2: {
                tenantMigrationData = (Collection)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationJobDetailsServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl41:
                // 2 sources

                tenantMigrations = (EntityPage)v2;
                $continuation.L$0 = tenantMigrationData;
                $continuation.L$1 = tenantMigrations;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = this.datasetMigrationConfigDbDao.getAll(migrationId, (Continuation)$continuation);
                if (v3 == var40_5) {
                    return var40_5;
                }
                ** GOTO lbl55
            }
            case 3: {
                tenantMigrations = (EntityPage)$continuation.L$1;
                tenantMigrationData = (Collection)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl55:
                // 2 sources

                datasetMigrations = (Map)v3;
                failedBackupsCount = 0;
                successfulBackupsCount = 0;
                inProgressBackupsCount = 0;
                $this$map$iv = tenantMigrationData;
                $i$f$map = false;
                var12_15 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var17_20 = (TenantMigrationData)item$iv$iv;
                    var33_38 = destination$iv$iv;
                    $i$a$-map-InfraMigrationJobDetailsServiceImpl$tenantBackups$tenantsInfo$1 = false;
                    $this$firstOrNull$iv = tenantMigrations.getItems();
                    $i$f$firstOrNull = false;
                    for (T element$iv : $this$firstOrNull$iv) {
                        mig = (TenantMigrationConfig)element$iv;
                        $i$a$-firstOrNull-InfraMigrationJobDetailsServiceImpl$tenantBackups$tenantsInfo$1$tenantMigration$1 = false;
                        if (!Intrinsics.areEqual((Object)mig.getOldTenantId(), (Object)it.getId())) continue;
                        v4 = element$iv;
                        ** GOTO lbl77
                    }
                    v4 = null;
lbl77:
                    // 2 sources

                    tenantMigration = v4;
                    if (tenantMigration != null && tenantMigration.isCapigBackupDone() && tenantMigration.isHubBackupDone()) {
                        ++successfulBackupsCount;
                        v5 = BackupStatus.COMPLETED;
                    } else {
                        v6 = tenantMigration;
                        if ((v6 != null && (v6 = v6.getAccountMigrationResult()) != null ? v6.getStatus() : null) == EntityMigrationStatus.ERROR) {
                            ++failedBackupsCount;
                            v5 = BackupStatus.FAILED;
                        } else {
                            ++inProgressBackupsCount;
                            v5 = BackupStatus.NOT_STARTED;
                        }
                    }
                    backupStatus = v5;
                    v7 = it.getId();
                    v8 = it.getName();
                    v9 = (List)datasetMigrations.get(it.getId());
                    if (v9 == null) {
                        v9 = CollectionsKt.emptyList();
                    }
                    $i$f$firstOrNull = v9;
                    var26_31 = v8;
                    var27_32 = v7;
                    $i$f$map = false;
                    element$iv = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var30_35 = (DatasetMigrationConfig)item$iv$iv;
                        var31_36 = destination$iv$iv;
                        $i$a$-map-InfraMigrationJobDetailsServiceImpl$tenantBackups$tenantsInfo$1$1 = false;
                        var31_36.add(new DatasetBackupDTO(ds.getId()));
                    }
                    var31_36 = (List)destination$iv$iv;
                    var36_39 = backupStatus;
                    var37_40 = var31_36;
                    var38_41 = var26_31;
                    var39_42 = var27_32;
                    var33_38.add(new TenantBackupDTO(var39_42, var38_41, var37_40, var36_39));
                }
                tenantsInfo = (List)destination$iv$iv;
                return new TenantBackupsDTO(tenantsInfo, successfulBackupsCount, failedBackupsCount, inProgressBackupsCount);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getTenantMigrationStatus(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super TenantMigrationStatusDTO> $completion) {
        block10: {
            if (!($completion instanceof getTenantMigrationStatus.1)) ** GOTO lbl-1000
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
                    /* synthetic */ Object result;
                    final /* synthetic */ InfraMigrationJobDetailsServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.getTenantMigrationStatus(null, null, (Continuation<? super TenantMigrationStatusDTO>)((Continuation)this));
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
                    $continuation.L$2 = tenantId;
                    $continuation.label = 1;
                    v0 = this.tenantMigrationConfigDbDao.get(migrationId, tenantId, (Continuation)$continuation);
                    if (v0 == var20_6) {
                        return var20_6;
                    }
                    ** GOTO lbl26
                }
                case 1: {
                    tenantId = (String)$continuation.L$2;
                    migrationId = (String)$continuation.L$1;
                    this = (InfraMigrationJobDetailsServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl26:
                    // 2 sources

                    v1 = tenantMigrationConfig = (TenantMigrationConfig)v0;
                    excludedDatasets = v1 != null ? v1.getExcludedDatasetsFromMigration() : null;
                    v2 = tenantMigrationConfig;
                    if ((v2 != null ? v2.getTenantData() : null) == null) break;
                    $continuation.L$0 = tenantMigrationConfig;
                    $continuation.L$1 = excludedDatasets;
                    $continuation.L$2 = null;
                    $continuation.label = 2;
                    v3 = this.datasetMigrationConfigDbDao.getAllForTenant(migrationId, tenantId, (Continuation)$continuation);
                    if (v3 == var20_6) {
                        return var20_6;
                    }
                    ** GOTO lbl43
                }
                case 2: {
                    excludedDatasets = (HashSet)$continuation.L$1;
                    tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl43:
                    // 2 sources

                    $this$map$iv = (Iterable)v3;
                    $i$f$map = false;
                    var9_11 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var14_16 = (DatasetMigrationConfig)item$iv$iv;
                        var17_19 = destination$iv$iv;
                        $i$a$-map-InfraMigrationJobDetailsServiceImpl$getTenantMigrationStatus$datasetsMigrationStatus$1 = false;
                        status = excludedDatasets == null || excludedDatasets.contains(it.getId()) == false ? it.getDatasetMigrationResult().getStatus() : EntityMigrationStatus.NOT_SELECTED;
                        var17_19.add(new DatasetMigrationStatusDTO(it.getId(), it.getName(), status, it.getDatasetMigrationResult().getMessage(), it.getDataSetAlreadyPresent()));
                    }
                    datasetsMigrationStatus = (List)destination$iv$iv;
                    v4 = tenantMigrationConfig.getTenantData();
                    Intrinsics.checkNotNull((Object)v4);
                    v5 = v4.getHubTenantData().getTenant().getName();
                    v6 = tenantMigrationConfig.getTenantData();
                    Intrinsics.checkNotNull((Object)v6);
                    v7 = new TenantMigrationStatusDTO(v5, v6.getHubTenantData().getTenant().getId(), tenantMigrationConfig.getAccountMigrationResult().getStatus(), datasetsMigrationStatus, tenantMigrationConfig.getAccountMigrationResult().getMessage(), tenantMigrationConfig.getRetryAttempts(), 0, 0, false, null, 960, null);
                    break block10;
                }
            }
            v8 = tenantMigrationConfig;
            v7 = new TenantMigrationStatusDTO("", "", EntityMigrationStatus.ERROR, null, "", v8 != null ? v8.getRetryAttempts() : 1, 0, 0, false, null, 968, null);
        }
        return v7;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }
}

