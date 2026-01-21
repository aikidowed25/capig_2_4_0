/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerFeaturesAvailability
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerConsentSettings
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.Json
 *  io.vertx.ext.web.client.HttpResponse
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.datamodel.tenant.Tenant;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.account.TenantsDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.inframigration.PartnerFeatureMigrationConsentRequestDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBaseService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteClientSessionAuthToken;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.AccountAndSettingsMigrationState;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.HealthCheckDataDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.TenantDuplicateMigrationAction;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DomainSetupTypeDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerFeaturesAvailability;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerSMTPConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.PartnerConsentSettings;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.Json;
import io.vertx.ext.web.client.HttpResponse;
import java.util.ArrayList;
import java.util.Collection;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0086\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010$\n\u0002\b\u0002\u0018\u0000 -2\u00020\u00012\u00020\u0002:\u0001-B/\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u00142\u0006\u0010\u0016\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0017J\u0016\u0010\u0018\u001a\u00020\u00192\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u0016\u0010\u001a\u001a\u00020\u001b2\u0006\u0010\u0010\u001a\u00020\u0011H\u0082@\u00a2\u0006\u0002\u0010\u0012J\u001c\u0010\u001c\u001a\b\u0012\u0004\u0012\u00020\u001d0\u00142\u0006\u0010\u0016\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0017J$\u0010\u001e\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u000f2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0014H\u0096@\u00a2\u0006\u0002\u0010\"J\u0016\u0010#\u001a\u00020$2\u0006\u0010\u0016\u001a\u00020\u000fH\u0096@\u00a2\u0006\u0002\u0010\u0017J\u001e\u0010%\u001a\u00020\u001f2\u0006\u0010\u0016\u001a\u00020\u000f2\u0006\u0010&\u001a\u00020'H\u0096@\u00a2\u0006\u0002\u0010(J6\u0010)\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0*2\u0012\u0010+\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u001d0,2\f\u0010 \u001a\b\u0012\u0004\u0012\u00020!0\u0014H\u0002R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "tenantManager", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;", "tenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantManager;Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "fetchAccessToken", "", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchDuplicateTenants", "", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "migrationId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "fetchRemoteInstanceFeatureAvailabilityInternal", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerFeaturesAvailability;", "getAllTenantDataFromRemoteHostInternal", "Lcom/facebook/business/cloudbridge/hub/graphql/data/account/TenantsDTO;", "getAllTenantsFromRemoteHost", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/migration/stages/TenantMigrationData;", "handleUserSelectedDuplicateTenants", "", "tenantsDuplicateMigrationAction", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/TenantDuplicateMigrationAction;", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "partnerFeatureMigrationConsentRequest", "Lcom/facebook/business/cloudbridge/hub/graphql/data/inframigration/PartnerFeatureMigrationConsentRequestDTO;", "saveSelectedTenantsAndSettingsForMigration", "accountAndSettingsMigrationState", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/AccountAndSettingsMigrationState;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/AccountAndSettingsMigrationState;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTenantDataWithDuplicates", "", "tenantMigrationData", "", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nInfraTenantPreMigrationServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfraTenantPreMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,398:1\n1557#2:399\n1628#2,3:400\n1863#2,2:405\n774#2:407\n865#2,2:408\n774#2:413\n865#2,2:414\n216#3,2:403\n126#3:410\n153#3,2:411\n155#3:416\n*S KotlinDebug\n*F\n+ 1 InfraTenantPreMigrationServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationServiceImpl\n*L\n87#1:399\n87#1:400,3\n275#1:405,2\n318#1:407\n318#1:408,2\n385#1:413\n385#1:414,2\n264#1:403,2\n383#1:410\n383#1:411,2\n383#1:416\n*E\n"})
public final class InfraTenantPreMigrationServiceImpl
extends InfraMigrationBaseService
implements InfraTenantPreMigrationService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final TenantManager tenantManager;
    @NotNull
    private final TenantMigrationConfigDbDao tenantMigrationConfigDbDao;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    public static final String GET_ALL_TENANTS_QUERY = "\n        query GetAllTenants {\n          infraMigrationQueries {\n            getAllTenants {\n              tenants {\n                id\n                name\n                status\n              }\n            }\n          }\n        }\n        ";
    @NotNull
    public static final String GET_FEATURES_AVAILABILITY_QUERY = "\n        query {\n          infraMigrationQueries {\n            partnerFeaturesAvailability {\n              isSMTPSetup\n              domainSetupType\n            }\n          }\n        }\n        ";

    @Inject
    public InfraTenantPreMigrationServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao, @NotNull TenantManager tenantManager, @NotNull TenantMigrationConfigDbDao tenantMigrationConfigDbDao, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)tenantManager, (String)"tenantManager");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationConfigDbDao, (String)"tenantMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        super(remoteInstanceClient);
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.tenantManager = tenantManager;
        this.tenantMigrationConfigDbDao = tenantMigrationConfigDbDao;
        this.configDao = configDao;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getAllTenantsFromRemoteHost(@NotNull String var1_1, @NotNull Continuation<? super List<TenantMigrationData>> $completion) {
        if (!($completion instanceof getAllTenantsFromRemoteHost.1)) ** GOTO lbl-1000
        var18_3 = $completion;
        if ((var18_3.label & -2147483648) != 0) {
            var18_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ InfraTenantPreMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getAllTenantsFromRemoteHost(null, (Continuation<? super List<TenantMigrationData>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var19_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.get((String)migrationId, (Continuation)$continuation);
                if (v0 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = (InfraMigrationConfig)v0;
                if (v1 == null) {
                    throw new BadRequestSGException("Incorrect migrationId provided, unable to fetch migration data.", null, 2, null);
                }
                infraMigrationConfig = v1;
                v2 = infraMigrationConfig.getPartnerMigrationData();
                v3 = v2 != null ? v2.isTenantDataFetched() : false;
                if (v3) {
                    v4 = infraMigrationConfig.getPartnerMigrationData();
                    v5 = v4 != null ? v4.getTenantMigrationData() : null;
                    Intrinsics.checkNotNull((Object)v5);
                    return CollectionsKt.toList((Iterable)v5.values());
                }
                v6 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v6);
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.label = 2;
                v7 = this.getHealthCheckData(v6.getUrl(), (Continuation<? super HealthCheckDataDTO>)$continuation);
                if (v7 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl47
            }
            case 2: {
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl47:
                // 2 sources

                if (Intrinsics.areEqual((Object)(healthCheck = (HealthCheckDataDTO)v7).getClusterType(), (Object)ClusterType.AWS_EC2.toString())) {
                    return CollectionsKt.emptyList();
                }
                migratingTenantData = new LinkedHashMap<K, V>();
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = migratingTenantData;
                $continuation.label = 3;
                v8 = this.getAllTenantDataFromRemoteHostInternal(infraMigrationConfig, (Continuation<? super TenantsDTO>)$continuation);
                if (v8 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl64
            }
            case 3: {
                migratingTenantData = (Map)$continuation.L$2;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl64:
                // 2 sources

                getAllTenants = (TenantsDTO)v8;
                $this$map$iv = getAllTenants.getTenants();
                $i$f$map = false;
                var9_12 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var14_17 = (TenantDTO)item$iv$iv;
                    var16_19 = destination$iv$iv;
                    $i$a$-map-InfraTenantPreMigrationServiceImpl$getAllTenantsFromRemoteHost$2 = false;
                    migratingTenantData.put(it.getId(), new TenantMigrationData(it.getId(), it.getName(), it.getStatus(), false, null, 24, null));
                    var16_19.add(Unit.INSTANCE);
                }
                (List)destination$iv$iv;
                infraMigrationConfigUpdated = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.INSTANCE_DATA_FETCH_COMPLETED, null, (PartnerMigrationData)new PartnerMigrationData(migratingTenantData, true, null, null, null, 28, null), null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65525, null);
                $continuation.L$0 = migratingTenantData;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v9 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfigUpdated, (Continuation)$continuation);
                if (v9 == var19_5) {
                    return var19_5;
                }
                ** GOTO lbl97
            }
            case 4: {
                migratingTenantData = (Map)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl97:
                // 2 sources

                return CollectionsKt.toList((Iterable)migratingTenantData.values());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object partnerFeatureMigrationConsentRequest(@NotNull String var1_1, @NotNull Continuation<? super PartnerFeatureMigrationConsentRequestDTO> $completion) {
        if (!($completion instanceof partnerFeatureMigrationConsentRequest.1)) ** GOTO lbl-1000
        var14_3 = $completion;
        if ((var14_3.label & -2147483648) != 0) {
            var14_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                int I$0;
                int I$1;
                /* synthetic */ Object result;
                final /* synthetic */ InfraTenantPreMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.partnerFeatureMigrationConsentRequest(null, (Continuation<? super PartnerFeatureMigrationConsentRequestDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.get((String)migrationId, (Continuation)$continuation);
                if (v0 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                v1 = (InfraMigrationConfig)v0;
                if (v1 == null) {
                    throw new BadRequestSGException("Incorrect migrationId provided, unable to fetch migration data.", null, 2, null);
                }
                infraMigrationConfig = v1;
                v2 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v2);
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.label = 2;
                v3 = this.getHealthCheckData(v2.getUrl(), (Continuation<? super HealthCheckDataDTO>)$continuation);
                if (v3 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl40
            }
            case 2: {
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl40:
                // 2 sources

                if (Intrinsics.areEqual((Object)(healthCheck = (HealthCheckDataDTO)v3).getClusterType(), (Object)ClusterType.AWS_EC2.toString())) {
                    return new PartnerFeatureMigrationConsentRequestDTO(false, false, 3, null);
                }
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.label = 3;
                v4 = this.fetchRemoteInstanceFeatureAvailabilityInternal(infraMigrationConfig, (Continuation<? super PartnerFeaturesAvailability>)$continuation);
                if (v4 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl54
            }
            case 3: {
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl54:
                // 2 sources

                remotePartnerInstanceFeatureAvailability = (PartnerFeaturesAvailability)v4;
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = remotePartnerInstanceFeatureAvailability;
                $continuation.label = 4;
                v5 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerConfig.class), (Continuation)$continuation);
                if (v5 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl69
            }
            case 4: {
                remotePartnerInstanceFeatureAvailability = (PartnerFeaturesAvailability)$continuation.L$2;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl69:
                // 2 sources

                partnerConfig = (PartnerConfig)v5;
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = remotePartnerInstanceFeatureAvailability;
                $continuation.L$3 = partnerConfig;
                $continuation.label = 5;
                v6 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(PartnerSMTPConfig.class), (Continuation)$continuation);
                if (v6 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl86
            }
            case 5: {
                partnerConfig = (PartnerConfig)$continuation.L$3;
                remotePartnerInstanceFeatureAvailability = (PartnerFeaturesAvailability)$continuation.L$2;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl86:
                // 2 sources

                smtpConfig = (PartnerSMTPConfig)v6;
                isSmtpConfigured = partnerConfig.getSmtpEnabled() != false && ((CharSequence)smtpConfig.getHost()).length() > 0 != false;
                requestConsentForSmtpSettingsMigration = isSmtpConfigured == false && remotePartnerInstanceFeatureAvailability.isSMTPSetup() != false ? 1 : 0;
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.L$2 = remotePartnerInstanceFeatureAvailability;
                $continuation.L$3 = null;
                $continuation.I$0 = requestConsentForSmtpSettingsMigration;
                $continuation.label = 6;
                v7 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v7 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl106
            }
            case 6: {
                requestConsentForSmtpSettingsMigration = $continuation.I$0;
                remotePartnerInstanceFeatureAvailability = (PartnerFeaturesAvailability)$continuation.L$2;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl106:
                // 2 sources

                isCloudflareConfigured = ((CharSequence)((CloudflareConfig)v7).getToken()).length() > 0;
                requestConsentForCloudflareMigration = isCloudflareConfigured == false && remotePartnerInstanceFeatureAvailability.getDomainSetupType() == DomainSetupTypeDTO.CLOUDFLARE ? 1 : 0;
                v8 = infraMigrationConfig.getPartnerMigrationData();
                infraMigrationConfigUpdated = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, null, null, (PartnerMigrationData)(v8 != null ? PartnerMigrationData.copy$default((PartnerMigrationData)v8, null, (boolean)false, (PartnerFeaturesAvailability)remotePartnerInstanceFeatureAvailability, null, null, (int)27, null) : null), null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)(requestConsentForCloudflareMigration != 0), null, (int)49143, null);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.I$0 = requestConsentForSmtpSettingsMigration;
                $continuation.I$1 = requestConsentForCloudflareMigration;
                $continuation.label = 7;
                v9 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfigUpdated, (Continuation)$continuation);
                if (v9 == var15_5) {
                    return var15_5;
                }
                ** GOTO lbl125
            }
            case 7: {
                requestConsentForCloudflareMigration = $continuation.I$1;
                requestConsentForSmtpSettingsMigration = $continuation.I$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl125:
                // 2 sources

                return new PartnerFeatureMigrationConsentRequestDTO(requestConsentForSmtpSettingsMigration != 0, requestConsentForCloudflareMigration != 0);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchRemoteInstanceFeatureAvailabilityInternal(InfraMigrationConfig var1_1, Continuation<? super PartnerFeaturesAvailability> $completion) {
        if (!($completion instanceof fetchRemoteInstanceFeatureAvailabilityInternal.1)) ** GOTO lbl-1000
        var8_3 = $completion;
        if ((var8_3.label & -2147483648) != 0) {
            var8_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ InfraTenantPreMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraTenantPreMigrationServiceImpl.access$fetchRemoteInstanceFeatureAvailabilityInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v0);
                useClientCredentials = v0.getUseClientCredentials();
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.Z$0 = useClientCredentials;
                $continuation.label = 1;
                v1 = this.fetchAccessToken(infraMigrationConfig, (Continuation<? super String>)$continuation);
                if (v1 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl29
            }
            case 1: {
                useClientCredentials = $continuation.Z$0;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl29:
                // 2 sources

                accessToken = (String)v1;
                v2 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v2);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v3 = this.executeGraphQLCall(v2.getUrl() + "/hub/graphql/", "\n        query {\n          infraMigrationQueries {\n            partnerFeaturesAvailability {\n              isSMTPSetup\n              domainSetupType\n            }\n          }\n        }\n        ", null, useClientCredentials != false ? null : new RemoteClientSessionAuthToken(accessToken, null), useClientCredentials != false ? accessToken : null, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v3 == var9_5) {
                    return var9_5;
                }
                ** GOTO lbl42
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl42:
                // 2 sources

                partnerFeatureAvailabilityResponse = (HttpResponse)v3;
                v4 = partnerFeatureAvailabilityResponse.bodyAsJsonObject().getJsonObject("data").getJsonObject("infraMigrationQueries").getJsonObject("partnerFeaturesAvailability").toString();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"toString(...)");
                partnerFeaturesAvailability = v4;
                v5 = Json.CODEC.fromString(partnerFeaturesAvailability, PartnerFeaturesAvailability.class);
                Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"fromString(...)");
                return v5;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getAllTenantDataFromRemoteHostInternal(InfraMigrationConfig var1_1, Continuation<? super TenantsDTO> $completion) {
        if (!($completion instanceof getAllTenantDataFromRemoteHostInternal.1)) ** GOTO lbl-1000
        var12_3 = $completion;
        if ((var12_3.label & -2147483648) != 0) {
            var12_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ InfraTenantPreMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraTenantPreMigrationServiceImpl.access$getAllTenantDataFromRemoteHostInternal(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v0);
                useClientCredentials = v0.getUseClientCredentials();
                $continuation.L$0 = this;
                $continuation.L$1 = infraMigrationConfig;
                $continuation.Z$0 = useClientCredentials;
                $continuation.label = 1;
                v1 = this.fetchAccessToken(infraMigrationConfig, (Continuation<? super String>)$continuation);
                if (v1 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl29
            }
            case 1: {
                useClientCredentials = $continuation.Z$0;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl29:
                // 2 sources

                accessToken = (String)v1;
                v2 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v2);
                $continuation.L$0 = this;
                $continuation.L$1 = null;
                $continuation.label = 2;
                v3 = this.executeGraphQLCall(v2.getUrl() + "/hub/graphql/", "\n        query GetAllTenants {\n          infraMigrationQueries {\n            getAllTenants {\n              tenants {\n                id\n                name\n                status\n              }\n            }\n          }\n        }\n        ", null, useClientCredentials != false ? null : new RemoteClientSessionAuthToken(accessToken, null), useClientCredentials != false ? accessToken : null, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                if (v3 == var13_5) {
                    return var13_5;
                }
                ** GOTO lbl43
            }
            case 2: {
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl43:
                // 2 sources

                getAllTenantsResponse = (HttpResponse)v3;
                try {
                    jsonObj = getAllTenantsResponse.bodyAsJsonObject();
                    dataObj = jsonObj.getJsonObject("data");
                    if (dataObj != null && (queriesObj = dataObj.getJsonObject("infraMigrationQueries")) != null && (tenantsObj = queriesObj.getJsonObject("getAllTenants")) != null) {
                        v4 = tenantsObj.toString();
                        Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"toString(...)");
                        tenantList = v4;
                        v5 = Json.CODEC.fromString(tenantList, TenantsDTO.class);
                        Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"fromString(...)");
                        return v5;
                    }
                    this.getLogger().warn("Failed to parse tenant data, returning empty list");
                    return new TenantsDTO(CollectionsKt.emptyList());
                }
                catch (Exception e) {
                    this.getLogger().error("Error parsing tenant data: " + e.getMessage());
                    return new TenantsDTO(CollectionsKt.emptyList());
                }
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object fetchAccessToken(InfraMigrationConfig var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof fetchAccessToken.1)) ** GOTO lbl-1000
        var6_3 = $completion;
        if ((var6_3.label & -2147483648) != 0) {
            var6_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ InfraTenantPreMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraTenantPreMigrationServiceImpl.access$fetchAccessToken(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var7_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (infraMigrationConfig.getInstanceAccessData() == null) {
                    throw new BadRequestSGException("Access Credentials are not present", null, 2, null);
                }
                v0 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v0);
                useClientCredentials = v0.getUseClientCredentials();
                if (!useClientCredentials) {
                    v1 = infraMigrationConfig.getInstanceAccessData();
                    Intrinsics.checkNotNull((Object)v1);
                    if (v1.getSession() == null) {
                        throw new BadRequestSGException("Session Token is not present", null, 2, null);
                    }
                }
                if (useClientCredentials) ** GOTO lbl29
                v2 = infraMigrationConfig.getInstanceAccessData();
                Intrinsics.checkNotNull((Object)v2);
                v3 = v2.getSession();
                v4 = v3;
                Intrinsics.checkNotNull((Object)v3);
                ** GOTO lbl38
lbl29:
                // 1 sources

                $continuation.label = 1;
                v5 = this.getSystemAccessToken((InfraMigrationConfig)infraMigrationConfig, (Continuation<? super String>)$continuation);
                if (v5 == var7_5) {
                    return var7_5;
                }
                ** GOTO lbl37
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl37:
                // 2 sources

                v4 = (String)v5;
lbl38:
                // 2 sources

                accessToken = v4;
                return accessToken;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object saveSelectedTenantsAndSettingsForMigration(@NotNull String var1_1, @NotNull AccountAndSettingsMigrationState var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof saveSelectedTenantsAndSettingsForMigration.1)) ** GOTO lbl-1000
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
                Object L$4;
                Object L$5;
                Object L$6;
                /* synthetic */ Object result;
                final /* synthetic */ InfraTenantPreMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveSelectedTenantsAndSettingsForMigration(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = accountAndSettingsMigrationState;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v0 == var15_6) {
                    return var15_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                accountAndSettingsMigrationState = (AccountAndSettingsMigrationState)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                v1 = (InfraMigrationConfig)v0;
                if (v1 == null) {
                    throw new BadRequestSGException("Incorrect migrationId provided, unable to complete account and setting selection.", null, 2, null);
                }
                infraMigrationConfig = v1;
                if (!infraMigrationConfig.getStage().canUpdateSelection()) {
                    throw new BadRequestSGException("Cannot update Tenants and Dataset selection. Migration is currently running", null, 2, null);
                }
                v2 = infraMigrationConfig.getPartnerMigrationData();
                tenantMigrationData = v2 != null ? v2.getTenantMigrationData() : null;
                $this$forEach$iv = accountAndSettingsMigrationState.getExcludedTenantsDatasets();
                $i$f$forEach = false;
                var8_11 = $this$forEach$iv.entrySet().iterator();
lbl37:
                // 3 sources

                while (var8_11.hasNext()) {
                    element$iv = (Map.Entry<String, HashSet<String>>)var8_11.next();
                    it = element$iv;
                    $i$a$-forEach-InfraTenantPreMigrationServiceImpl$saveSelectedTenantsAndSettingsForMigration$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = accountAndSettingsMigrationState;
                    $continuation.L$3 = infraMigrationConfig;
                    $continuation.L$4 = tenantMigrationData;
                    $continuation.L$5 = var8_11;
                    $continuation.L$6 = it;
                    $continuation.label = 2;
                    v3 = this.tenantMigrationConfigDbDao.get(migrationId, (String)it.getKey(), (Continuation)$continuation);
                    if (v3 == var15_6) {
                        return var15_6;
                    }
                    ** GOTO lbl66
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-InfraTenantPreMigrationServiceImpl$saveSelectedTenantsAndSettingsForMigration$2 = false;
                it = (Map.Entry)$continuation.L$6;
                var8_11 = (Iterator)$continuation.L$5;
                tenantMigrationData = (Map)$continuation.L$4;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$3;
                accountAndSettingsMigrationState = (AccountAndSettingsMigrationState)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl66:
                // 2 sources

                if ((TenantMigrationConfig)v3 == null) {
                    throw new NullPointerException("Could not save excluded Tenants selection, found no Tenant Migration Config for tenant " + it.getKey());
                }
                tenantMigrationConfig.setExcludedDatasetsFromMigration((HashSet)it.getValue());
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = accountAndSettingsMigrationState;
                $continuation.L$3 = infraMigrationConfig;
                $continuation.L$4 = tenantMigrationData;
                $continuation.L$5 = var8_11;
                $continuation.L$6 = null;
                $continuation.label = 3;
                v4 = this.tenantMigrationConfigDbDao.saveOrUpdate(migrationId, (String)it.getKey(), tenantMigrationConfig, (Continuation)$continuation);
                if (v4 != var15_6) ** GOTO lbl37
                return var15_6;
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-InfraTenantPreMigrationServiceImpl$saveSelectedTenantsAndSettingsForMigration$2 = false;
                var8_11 = (Iterator<Map.Entry<String, HashSet<String>>>)$continuation.L$5;
                tenantMigrationData = (Map)$continuation.L$4;
                infraMigrationConfig = (InfraMigrationConfig)$continuation.L$3;
                accountAndSettingsMigrationState = (AccountAndSettingsMigrationState)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
                ** GOTO lbl37
            }
        }
        $this$forEach$iv = accountAndSettingsMigrationState.getExcludedTenants();
        $i$f$forEach = false;
        var8_11 = $this$forEach$iv.iterator();
        while (var8_11.hasNext()) {
            element$iv = var8_11.next();
            it = (String)element$iv;
            $i$a$-forEach-InfraTenantPreMigrationServiceImpl$saveSelectedTenantsAndSettingsForMigration$3 = false;
            if (tenantMigrationData == null) continue;
            v5 = (TenantMigrationData)tenantMigrationData.get(it);
            if (v5 == null) continue;
            v5.setMigrateTenant(false);
        }
        v6 = infraMigrationConfig.getPartnerMigrationData();
        if (v6 != null) {
            v7 = tenantMigrationData;
            if (v7 == null) {
                v7 = new LinkedHashMap<K, V>();
            }
            v8 = (var8_11 = infraMigrationConfig.getPartnerMigrationData()) != null ? var8_11.getPartnerConsentSettings() : null;
            Intrinsics.checkNotNull((Object)v8);
            v9 = PartnerMigrationData.copy$default((PartnerMigrationData)v6, (Map)v7, (boolean)false, null, (PartnerConsentSettings)v8.copy(accountAndSettingsMigrationState.getPartnerConsentSettings().getShouldMigrateSmtpSettings(), accountAndSettingsMigrationState.getPartnerConsentSettings().getShouldMigrateUsers(), accountAndSettingsMigrationState.getPartnerConsentSettings().getShouldMigrateCloudflare()), null, (int)22, null);
        } else {
            v9 = null;
        }
        infraMigrationConfigUpdated = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.INSTANCE_DATA_SELECTED_FOR_MIGRATION, null, v9, null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65525, null);
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.label = 4;
        v10 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfigUpdated, (Continuation)$continuation);
        if (v10 == var15_6) {
            return var15_6;
        }
        ** GOTO lbl130
        {
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl130:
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
    public Object fetchDuplicateTenants(@NotNull String var1_1, @NotNull Continuation<? super List<Tenant>> $completion) {
        block11: {
            if (!($completion instanceof fetchDuplicateTenants.1)) ** GOTO lbl-1000
            var20_3 = $completion;
            if ((var20_3.label & -2147483648) != 0) {
                var20_3.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ InfraTenantPreMigrationServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.fetchDuplicateTenants(null, (Continuation<? super List<Tenant>>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var21_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = this.infraMigrationConfigDbDao.get((String)migrationId, (Continuation)$continuation);
                    if (v0 == var21_5) {
                        return var21_5;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    infraMigrationConfig = (InfraMigrationConfig)v0;
                    duplicateTenants = CollectionsKt.emptyList();
                    if (infraMigrationConfig == null) break;
                    v1 = infraMigrationConfig.getPartnerMigrationData();
                    v2 = tenantMigrationData = v1 != null ? v1.getTenantMigrationData() : null;
                    if (tenantMigrationData == null) break block11;
                    $continuation.L$0 = tenantMigrationData;
                    $continuation.label = 2;
                    v3 = this.tenantManager.getAllTenant((Continuation)$continuation);
                    if (v3 == var21_5) {
                        return var21_5;
                    }
                    ** GOTO lbl38
                }
                case 2: {
                    tenantMigrationData = (Map)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl38:
                    // 2 sources

                    tenants = (List)v3;
                    $this$filter$iv = tenants;
                    $i$f$filter = false;
                    var9_12 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        tenant = (Tenant)element$iv$iv;
                        $i$a$-filter-InfraTenantPreMigrationServiceImpl$fetchDuplicateTenants$2 = false;
                        duplicateTenant = false;
                        for (Map.Entry<K, V> migratingTenant : tenantMigrationData.entrySet()) {
                            if (!((TenantMigrationData)migratingTenant.getValue()).getMigrateTenant() || !Intrinsics.areEqual((Object)((TenantMigrationData)migratingTenant.getValue()).getName(), (Object)tenant.getName())) continue;
                            duplicateTenant = true;
                            break;
                        }
                        if (!(duplicateTenant != false)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    duplicateTenants = (List)destination$iv$iv;
                    break block11;
                }
            }
            throw new BadRequestSGException("Incorrect migrationId provided, unable to fetch duplicate accounts.", null, 2, null);
        }
        return duplicateTenants;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object handleUserSelectedDuplicateTenants(@NotNull String var1_1, @NotNull List<TenantDuplicateMigrationAction> var2_2, @NotNull Continuation<? super Unit> $completion) {
        block9: {
            if (!($completion instanceof handleUserSelectedDuplicateTenants.1)) ** GOTO lbl-1000
            var10_4 = $completion;
            if ((var10_4.label & -2147483648) != 0) {
                var10_4.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    /* synthetic */ Object result;
                    final /* synthetic */ InfraTenantPreMigrationServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.handleUserSelectedDuplicateTenants(null, null, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantsDuplicateMigrationAction;
                    $continuation.label = 1;
                    v0 = this.infraMigrationConfigDbDao.get((String)migrationId, (Continuation)$continuation);
                    if (v0 == var11_6) {
                        return var11_6;
                    }
                    ** GOTO lbl24
                }
                case 1: {
                    tenantsDuplicateMigrationAction = (List)$continuation.L$1;
                    this = (InfraTenantPreMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl24:
                    // 2 sources

                    if ((infraMigrationConfig = (InfraMigrationConfig)v0) == null) break block9;
                    partnerMigrationData = infraMigrationConfig.getPartnerMigrationData();
                    if (partnerMigrationData == null) break;
                    tenantMigrationData = partnerMigrationData.getTenantMigrationData();
                    tenantMigrationDataUpdatedWithDuplicates = this.updateTenantDataWithDuplicates(tenantMigrationData, tenantsDuplicateMigrationAction);
                    v1 = infraMigrationConfig.getPartnerMigrationData();
                    infraMigrationConfigUpdated = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.DUPLICATES_HANDLING_COMPLETED, null, (PartnerMigrationData)(v1 != null ? PartnerMigrationData.copy$default((PartnerMigrationData)v1, tenantMigrationDataUpdatedWithDuplicates, (boolean)false, null, null, null, (int)30, null) : null), null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65525, null);
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.label = 2;
                    v2 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfigUpdated, (Continuation)$continuation);
                    if (v2 == var11_6) {
                        return var11_6;
                    }
                    ** GOTO lbl41
                }
                case 2: {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl41:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
            throw new BadRequestSGException("Could not find migration data for migrationId provided", null, 2, null);
        }
        throw new BadRequestSGException("Incorrect migrationId provided, unable to fetch migration data", null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, TenantMigrationData> updateTenantDataWithDuplicates(Map<String, TenantMigrationData> tenantMigrationData, List<TenantDuplicateMigrationAction> tenantsDuplicateMigrationAction) {
        void $this$mapTo$iv$iv;
        Map tenantMigrationDataListWithDuplicates = new LinkedHashMap();
        Map<String, TenantMigrationData> $this$map$iv = tenantMigrationData;
        boolean $i$f$map = false;
        Map<String, TenantMigrationData> map = $this$map$iv;
        Collection destination$iv$iv = new ArrayList($this$map$iv.size());
        boolean $i$f$mapTo = false;
        Iterator iterator = $this$mapTo$iv$iv.entrySet().iterator();
        while (iterator.hasNext()) {
            void it;
            void $this$filterTo$iv$iv;
            Map.Entry item$iv$iv;
            Map.Entry entry = item$iv$iv = iterator.next();
            Collection collection = destination$iv$iv;
            boolean bl = false;
            Iterable $this$filter$iv = tenantsDuplicateMigrationAction;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv2 = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                TenantDuplicateMigrationAction duplicate = (TenantDuplicateMigrationAction)element$iv$iv;
                boolean bl2 = false;
                if (!Intrinsics.areEqual((Object)duplicate.getTenantId(), (Object)((TenantMigrationData)it.getValue()).getId())) continue;
                destination$iv$iv2.add(element$iv$iv);
            }
            List isDuplicate = (List)destination$iv$iv2;
            TenantDuplicateMigrationAction duplicateTenant = (TenantDuplicateMigrationAction)CollectionsKt.firstOrNull((List)isDuplicate);
            if (duplicateTenant != null) {
                AccountMigrationAction accountMigrationAction = duplicateTenant.getAccountMigrationAction();
                TenantMigrationData.copy$default((TenantMigrationData)((TenantMigrationData)it.getValue()), null, null, (int)0, (boolean)false, (AccountMigrationAction)accountMigrationAction, (int)15, null);
            } else {
                TenantMigrationData.copy$default((TenantMigrationData)((TenantMigrationData)it.getValue()), null, null, (int)0, (boolean)false, (AccountMigrationAction)AccountMigrationAction.NEW_ACCOUNT, (int)15, null);
            }
            tenantMigrationDataListWithDuplicates.put(it.getKey(), it.getValue());
            collection.add(Unit.INSTANCE);
        }
        List cfr_ignored_0 = (List)destination$iv$iv;
        return tenantMigrationDataListWithDuplicates;
    }

    public static final /* synthetic */ Object access$fetchRemoteInstanceFeatureAvailabilityInternal(InfraTenantPreMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.fetchRemoteInstanceFeatureAvailabilityInternal(infraMigrationConfig, (Continuation<? super PartnerFeaturesAvailability>)$completion);
    }

    public static final /* synthetic */ Object access$getAllTenantDataFromRemoteHostInternal(InfraTenantPreMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.getAllTenantDataFromRemoteHostInternal(infraMigrationConfig, (Continuation<? super TenantsDTO>)$completion);
    }

    public static final /* synthetic */ Object access$fetchAccessToken(InfraTenantPreMigrationServiceImpl $this, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.fetchAccessToken(infraMigrationConfig, (Continuation<? super String>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationServiceImpl$Companion;", "", "()V", "GET_ALL_TENANTS_QUERY", "", "GET_FEATURES_AVAILABILITY_QUERY", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

