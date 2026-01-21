/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationService
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotAuthorizedSGException
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao$DefaultImpls
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.LegacyBackupData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.UserData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonArray
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.kotlin.core.json.JsonKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.capig.data.portability.CapigDataMigrationService;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.InternalServerSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotAuthorizedSGException;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantStatus;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBaseService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteClientSessionAuthToken;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.HealthCheckDataDTO;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.MigrationOperationStatus;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BackupData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HubTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.LegacyBackupData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MigrationStage;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.TenantMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.UserData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.EntityMigrationStatus;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.AccountMigrationAction;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.MigrationInstanceAccessData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.PartnerMigrationData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.migration.stages.TenantMigrationData;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonArray;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.kotlin.core.json.JsonKt;
import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.Base64;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00a8\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0012\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u000b\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 O2\u00020\u00012\u00020\u0002:\u0001OBg\b\u0007\u0012\u0006\u0010\u0003\u001a\u00020\u0004\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\u0006\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u0012\u0006\u0010\r\u001a\u00020\u000e\u0012\u0006\u0010\u000f\u001a\u00020\u0010\u0012\u0006\u0010\u0011\u001a\u00020\u0012\u0012\u0006\u0010\u0013\u001a\u00020\u0014\u0012\u0006\u0010\u0015\u001a\u00020\u0016\u0012\u0006\u0010\u0017\u001a\u00020\u0018\u0012\u0006\u0010\u0019\u001a\u00020\u001a\u00a2\u0006\u0002\u0010\u001bJ(\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010 \u001a\u00020\u001f2\b\u0010!\u001a\u0004\u0018\u00010\"H\u0096@\u00a2\u0006\u0002\u0010#J\u0016\u0010$\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001fH\u0096@\u00a2\u0006\u0002\u0010&J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010+J>\u0010,\u001a\u00020(2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00101\u001a\u000202H\u0082@\u00a2\u0006\u0002\u00103J\u000e\u00104\u001a\u00020(H\u0096@\u00a2\u0006\u0002\u00105J&\u00106\u001a\u00020(2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u001fH\u0096@\u00a2\u0006\u0002\u00107J\u001e\u00108\u001a\u00020(2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00101\u001a\u000202H\u0082@\u00a2\u0006\u0002\u00109J*\u0010:\u001a\b\u0012\u0004\u0012\u00020<0;2\u0006\u0010\u001e\u001a\u00020\u001f2\f\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001f0;H\u0082@\u00a2\u0006\u0002\u0010>J\u0010\u0010?\u001a\u00020@2\u0006\u0010)\u001a\u00020*H\u0002J\u0016\u0010A\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001fH\u0082@\u00a2\u0006\u0002\u0010&J\u001e\u0010B\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010DJ\u0016\u0010E\u001a\u00020\u001f2\u0006\u0010C\u001a\u00020(H\u0096@\u00a2\u0006\u0002\u0010FJF\u0010G\u001a\u00020\u001f2\u0006\u0010-\u001a\u00020\u001f2\u0006\u0010.\u001a\u00020\u001f2\u0006\u0010/\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u001f2\u0006\u00100\u001a\u00020\u001f2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u00101\u001a\u000202H\u0096@\u00a2\u0006\u0002\u0010IJ&\u0010J\u001a\u00020%2\u0006\u0010\u001e\u001a\u00020\u001f2\u0006\u0010H\u001a\u00020\u001f2\u0006\u0010K\u001a\u00020LH\u0082@\u00a2\u0006\u0002\u0010MJ\u0016\u0010N\u001a\u00020@2\u0006\u0010C\u001a\u00020(H\u0096@\u00a2\u0006\u0002\u0010FR\u000e\u0010\r\u001a\u00020\u000eX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0012X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0016X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u001aX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0010X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006P"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupServiceImpl;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBaseService;", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupService;", "remoteInstanceClient", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "capigBackupAndRestoreService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreService;", "hubDataBackupAndRestoreService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreService;", "tenantMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;", "infraMigrationConfigDbDao", "Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;", "backupEncryptionService", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "capigDataMigrationService", "Lcom/facebook/business/capig/data/portability/CapigDataMigrationService;", "userDataBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "infraTenantPreMigrationService", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "(Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;Lcom/facebook/business/cloudbridge/hub/web/inframigration/CapigDataBackupAndRestoreService;Lcom/facebook/business/cloudbridge/hub/web/inframigration/HubDataBackupAndRestoreService;Lcom/facebook/business/cloudbridge/dao/inframigration/TenantMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/dao/inframigration/InfraMigrationConfigDbDao;Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/capig/data/portability/CapigDataMigrationService;Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraTenantPreMigrationService;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;)V", "backupTenant", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/MigrationOperationStatus;", "migrationId", "", "oldTenantId", "tenantConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "backupTenantsForMigration", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "decryptBackup", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;", "data", "", "([BLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getBackupDataFromRemoteHost", "url", "username", "password", "migratingClusterType", "instanceMetadata", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCurrentSystemBackup", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getFileBasedBackupFromRemoteHostEC2Legacy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getNonLegacyBackupData", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantBackupData", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/TenantData;", "tenantIds", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "isLegacyBackup", "", "markInstanceDataFetched", "processBackupData", "backupData", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveBackup", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BackupData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "saveBackupFromRemoteHostIntoOneTenant", "currentHostTenantId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateTenantConfiguration", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateBackupData", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nInfraMigrationBackupServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 InfraMigrationBackupServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupServiceImpl\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,468:1\n216#2,2:469\n216#2,2:490\n1863#3,2:471\n774#3:473\n865#3,2:474\n1557#3:476\n1628#3,3:477\n1557#3:480\n1628#3,3:481\n1557#3:484\n1628#3,3:485\n1863#3,2:488\n1863#3,2:492\n*S KotlinDebug\n*F\n+ 1 InfraMigrationBackupServiceImpl.kt\ncom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupServiceImpl\n*L\n105#1:469,2\n280#1:490,2\n107#1:471,2\n188#1:473\n188#1:474,2\n189#1:476\n189#1:477,3\n233#1:480\n233#1:481,3\n246#1:484\n246#1:485,3\n267#1:488,2\n428#1:492,2\n*E\n"})
public final class InfraMigrationBackupServiceImpl
extends InfraMigrationBaseService
implements InfraMigrationBackupService {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CapigDataBackupAndRestoreService capigBackupAndRestoreService;
    @NotNull
    private final HubDataBackupAndRestoreService hubDataBackupAndRestoreService;
    @NotNull
    private final TenantMigrationConfigDbDao tenantMigrationConfigDbDao;
    @NotNull
    private final InfraMigrationConfigDbDao infraMigrationConfigDbDao;
    @NotNull
    private final BackupEncryptionService backupEncryptionService;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final CapigDataMigrationService capigDataMigrationService;
    @NotNull
    private final UserDataBackupService userDataBackupService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final InfraTenantPreMigrationService infraTenantPreMigrationService;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private static final Set<TenantStatus> ALLOWED_TENANT_STATUSES_FOR_BACKUP;
    @NotNull
    private static final String BACKUP_DATA_MUTATION = "\n            mutation BackupDownloadButton_Mutation {\n                backupMutations {\n                    backup {\n                        __typename\n                        ... on BackupCompletionStatusSuccessful {\n                            encryptedBackupData\n                        }\n                        ... on BackupCompletionStatusFailed {\n                            errorMessage\n                        }\n                    }\n                }\n            }\n        ";
    @NotNull
    private static final String BACKUP_PRIVATE_KEY_MUTATION = "\n            mutation BackupModalPrivateKey_Mutation {\n                backupMutations {\n                    refreshPrivateKey {\n                        id\n                        key\n                    }\n                }\n            }\n        ";

    @Inject
    public InfraMigrationBackupServiceImpl(@NotNull RemoteInstanceClient remoteInstanceClient, @NotNull CapigDataBackupAndRestoreService capigBackupAndRestoreService, @NotNull HubDataBackupAndRestoreService hubDataBackupAndRestoreService, @NotNull TenantMigrationConfigDbDao tenantMigrationConfigDbDao, @NotNull InfraMigrationConfigDbDao infraMigrationConfigDbDao, @NotNull BackupEncryptionService backupEncryptionService, @NotNull TenantDbDao tenantDbDao, @NotNull CapigDataMigrationService capigDataMigrationService, @NotNull UserDataBackupService userDataBackupService, @NotNull ClusterMetadata clusterMetadata, @NotNull InfraTenantPreMigrationService infraTenantPreMigrationService, @NotNull DomainHelper domainHelper) {
        Intrinsics.checkNotNullParameter((Object)remoteInstanceClient, (String)"remoteInstanceClient");
        Intrinsics.checkNotNullParameter((Object)capigBackupAndRestoreService, (String)"capigBackupAndRestoreService");
        Intrinsics.checkNotNullParameter((Object)hubDataBackupAndRestoreService, (String)"hubDataBackupAndRestoreService");
        Intrinsics.checkNotNullParameter((Object)tenantMigrationConfigDbDao, (String)"tenantMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)infraMigrationConfigDbDao, (String)"infraMigrationConfigDbDao");
        Intrinsics.checkNotNullParameter((Object)backupEncryptionService, (String)"backupEncryptionService");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)capigDataMigrationService, (String)"capigDataMigrationService");
        Intrinsics.checkNotNullParameter((Object)userDataBackupService, (String)"userDataBackupService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)infraTenantPreMigrationService, (String)"infraTenantPreMigrationService");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        super(remoteInstanceClient);
        this.capigBackupAndRestoreService = capigBackupAndRestoreService;
        this.hubDataBackupAndRestoreService = hubDataBackupAndRestoreService;
        this.tenantMigrationConfigDbDao = tenantMigrationConfigDbDao;
        this.infraMigrationConfigDbDao = infraMigrationConfigDbDao;
        this.backupEncryptionService = backupEncryptionService;
        this.tenantDbDao = tenantDbDao;
        this.capigDataMigrationService = capigDataMigrationService;
        this.userDataBackupService = userDataBackupService;
        this.clusterMetadata = clusterMetadata;
        this.infraTenantPreMigrationService = infraTenantPreMigrationService;
        this.domainHelper = domainHelper;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object backupTenantsForMigration(@NotNull String var1_1, @NotNull Continuation<? super Unit> $completion) {
        block18: {
            block17: {
                if (!($completion instanceof backupTenantsForMigration.1)) ** GOTO lbl-1000
                var13_3 = $completion;
                if ((var13_3.label & -2147483648) != 0) {
                    var13_3.label -= -2147483648;
                } else lbl-1000:
                // 2 sources

                {
                    $continuation = new ContinuationImpl(this, $completion){
                        Object L$0;
                        Object L$1;
                        Object L$2;
                        /* synthetic */ Object result;
                        final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.backupTenantsForMigration(null, (Continuation<? super Unit>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.label = 1;
                        v0 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                        if (v0 == var14_5) {
                            return var14_5;
                        }
                        ** GOTO lbl24
                    }
                    case 1: {
                        migrationId = (String)$continuation.L$1;
                        this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl24:
                        // 2 sources

                        v1 = (v2 = (infraMigrationConfig = (InfraMigrationConfig)v0)) != null && (v2 = v2.getPartnerMigrationData()) != null ? v2.getTenantMigrationData() : (tenants = null);
                        if (infraMigrationConfig != null && infraMigrationConfig.getStage() != MigrationStage.BACKUP) {
                            infraMigrationConfig = InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.BACKUP, null, null, null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65533, null);
                            $continuation.L$0 = this;
                            $continuation.L$1 = migrationId;
                            $continuation.L$2 = tenants;
                            $continuation.label = 2;
                            v3 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfig, (Continuation)$continuation);
                            if (v3 == var14_5) {
                                return var14_5;
                            }
                        }
                        ** GOTO lbl41
                    }
                    case 2: {
                        tenants = (Map)$continuation.L$2;
                        migrationId = (String)$continuation.L$1;
                        this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl41:
                        // 2 sources

                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.L$2 = tenants;
                        $continuation.label = 3;
                        v4 = TenantMigrationConfigDbDao.DefaultImpls.getAll$default((TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDao, (String)migrationId, null, null, (Continuation)$continuation, (int)6, null);
                        if (v4 == var14_5) {
                            return var14_5;
                        }
                        ** GOTO lbl55
                    }
                    case 3: {
                        tenants = (Map)$continuation.L$2;
                        migrationId = (String)$continuation.L$1;
                        this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl55:
                        // 2 sources

                        if ((tenantConfigs = ((EntityPage)v4).getItems()).isEmpty()) {
                            v5 = tenants;
                            if (v5 == null) break;
                            $this$forEach$iv = v5;
                            $i$f$forEach = false;
                            var8_13 = $this$forEach$iv.entrySet().iterator();
lbl61:
                            // 3 sources

                            while (var8_13.hasNext()) {
                                it = element$iv = (Map.Entry)var8_13.next();
                                $i$a$-forEach-InfraMigrationBackupServiceImpl$backupTenantsForMigration$2 = false;
                                $continuation.L$0 = this;
                                $continuation.L$1 = migrationId;
                                $continuation.L$2 = var8_13;
                                $continuation.label = 4;
                                v6 = this.backupTenant(migrationId, (String)it.getKey(), null, (Continuation<? super MigrationOperationStatus>)$continuation);
                                if (v6 != var14_5) continue;
                                return var14_5;
                            }
                            break;
                        }
                        break block17;
                    }
                    case 4: {
                        $i$f$forEach = false;
                        $i$a$-forEach-InfraMigrationBackupServiceImpl$backupTenantsForMigration$2 = false;
                        var8_13 = (Iterator<Map.Entry<K, V>>)$continuation.L$2;
                        migrationId = (String)$continuation.L$1;
                        this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
                        ** GOTO lbl61
                    }
                }
                break block18;
            }
            $this$forEach$iv = tenantConfigs;
            $i$f$forEach = false;
            var8_14 = $this$forEach$iv.iterator();
lbl87:
            // 4 sources

            while (var8_14.hasNext()) {
                element$iv = var8_14.next();
                it = (TenantMigrationConfig)element$iv;
                $i$a$-forEach-InfraMigrationBackupServiceImpl$backupTenantsForMigration$3 = false;
                if (it.getAccountMigrationResult().getStatus() != EntityMigrationStatus.ERROR) continue;
                v7 = it.getOldTenantId();
                Intrinsics.checkNotNull((Object)v7);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = var8_14;
                $continuation.label = 5;
                v8 = this.backupTenant(migrationId, v7, it, (Continuation<? super MigrationOperationStatus>)$continuation);
                if (v8 != var14_5) continue;
                return var14_5;
            }
            {
                break;
                case 5: {
                    $i$f$forEach = false;
                    $i$a$-forEach-InfraMigrationBackupServiceImpl$backupTenantsForMigration$3 = false;
                    var8_14 = (Iterator<T>)$continuation.L$2;
                    migrationId = (String)$continuation.L$1;
                    this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v8 = $result;
                    ** GOTO lbl87
                }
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
    public Object backupTenant(@NotNull String var1_1, @NotNull String var2_2, @Nullable TenantMigrationConfig var3_3, @NotNull Continuation<? super MigrationOperationStatus> $completion) {
        if (!($completion instanceof backupTenant.1)) ** GOTO lbl-1000
        var16_5 = $completion;
        if ((var16_5.label & -2147483648) != 0) {
            var16_5.label -= -2147483648;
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
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.backupTenant(null, null, null, (Continuation<? super MigrationOperationStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var17_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_8 = this;
                $this$backupTenant_u24lambda_u242 = var5_8;
                $i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2 = false;
                v0 = tenantConfig;
                if (v0 != null) ** GOTO lbl40
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = $this$backupTenant_u24lambda_u242;
                $continuation.label = 1;
                v1 = $this$backupTenant_u24lambda_u242.tenantMigrationConfigDbDao.get(migrationId, oldTenantId, (Continuation)$continuation);
                ** if (v1 != var17_7) goto lbl28
lbl27:
                // 1 sources

                return var17_7;
lbl28:
                // 1 sources

                ** GOTO lbl39
            }
            case 1: {
                $i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2 = false;
                $this$backupTenant_u24lambda_u242 = (InfraMigrationBackupServiceImpl)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                v0 = (TenantMigrationConfig)v1;
lbl40:
                // 2 sources

                tenantMigrationConfig = v0;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = $this$backupTenant_u24lambda_u242;
                $continuation.L$4 = tenantMigrationConfig;
                $continuation.label = 2;
                v2 = $this$backupTenant_u24lambda_u242.capigBackupAndRestoreService.backupCapigData(migrationId, oldTenantId, tenantMigrationConfig, (Continuation<? super CapigTenantData>)$continuation);
                ** if (v2 != var17_7) goto lbl50
lbl49:
                // 1 sources

                return var17_7;
lbl50:
                // 1 sources

                ** GOTO lbl62
            }
            case 2: {
                $i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2 = false;
                tenantMigrationConfig = (TenantMigrationConfig)$continuation.L$4;
                $this$backupTenant_u24lambda_u242 = (InfraMigrationBackupServiceImpl)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl62:
                // 2 sources

                capigTenantData = (CapigTenantData)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = $this$backupTenant_u24lambda_u242;
                $continuation.L$4 = capigTenantData;
                $continuation.label = 3;
                v3 = $this$backupTenant_u24lambda_u242.hubDataBackupAndRestoreService.backupHubData(migrationId, oldTenantId, tenantMigrationConfig, (Continuation<? super HubTenantData>)$continuation);
                ** if (v3 != var17_7) goto lbl72
lbl71:
                // 1 sources

                return var17_7;
lbl72:
                // 1 sources

                ** GOTO lbl84
            }
            case 3: {
                $i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2 = false;
                capigTenantData = (CapigTenantData)$continuation.L$4;
                $this$backupTenant_u24lambda_u242 = (InfraMigrationBackupServiceImpl)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl84:
                // 2 sources

                hubTenantData = (HubTenantData)v3;
                var11_18 = new TenantData(hubTenantData, capigTenantData);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = $this$backupTenant_u24lambda_u242;
                $continuation.L$4 = hubTenantData;
                $continuation.label = 4;
                v4 = $this$backupTenant_u24lambda_u242.tenantMigrationConfigDbDao.saveOrUpdate(migrationId, oldTenantId, new TenantMigrationConfig(var11_18, null, null, false, 0, false, true, true, oldTenantId, null, null, 1598, null), (Continuation)$continuation);
                ** if (v4 != var17_7) goto lbl95
lbl94:
                // 1 sources

                return var17_7;
lbl95:
                // 1 sources

                ** GOTO lbl107
            }
            case 4: {
                $i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2 = false;
                hubTenantData = (HubTenantData)$continuation.L$4;
                $this$backupTenant_u24lambda_u242 = (InfraMigrationBackupServiceImpl)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl107:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = $this$backupTenant_u24lambda_u242;
                $continuation.L$4 = hubTenantData;
                $continuation.label = 5;
                v5 = $this$backupTenant_u24lambda_u242.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                ** if (v5 != var17_7) goto lbl116
lbl115:
                // 1 sources

                return var17_7;
lbl116:
                // 1 sources

                ** GOTO lbl128
            }
            case 5: {
                $i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2 = false;
                hubTenantData = (HubTenantData)$continuation.L$4;
                $this$backupTenant_u24lambda_u242 = (InfraMigrationBackupServiceImpl)$continuation.L$3;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl128:
                // 2 sources

                v6 = infraMigrationConfig = (InfraMigrationConfig)v5;
                Intrinsics.checkNotNull((Object)v6);
                if (v6.getPartnerMigrationData() == null) {
                    infraMigrationConfig.setPartnerMigrationData(new PartnerMigrationData(null, false, null, null, null, 31, null));
                }
                v7 = haveTenantData = (var12_19 = infraMigrationConfig.getPartnerMigrationData()) != null && (var13_20 = var12_19.getTenantMigrationData()) != null ? Boxing.boxBoolean((boolean)var13_20.containsKey(oldTenantId)) : null;
                if (!Intrinsics.areEqual(haveTenantData, (Object)Boxing.boxBoolean((boolean)false))) ** GOTO lbl158
                v8 = infraMigrationConfig.getPartnerMigrationData();
                Intrinsics.checkNotNull((Object)v8);
                v8.getTenantMigrationData().put(oldTenantId, new TenantMigrationData(oldTenantId, hubTenantData.getTenant().getName(), hubTenantData.getTenant().getStatus().ordinal(), false, AccountMigrationAction.MERGE_ACCOUNT, 8, null));
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = oldTenantId;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 6;
                v9 = $this$backupTenant_u24lambda_u242.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfig, (Continuation)$continuation);
                ** if (v9 != var17_7) goto lbl148
lbl147:
                // 1 sources

                return var17_7;
lbl148:
                // 1 sources

                ** GOTO lbl158
            }
            case 6: {
                $i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2 = false;
                oldTenantId = (String)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v9 = $result;
lbl158:
                    // 3 sources

                    var6_9 = Result.constructor-impl((Object)Unit.INSTANCE);
                }
                catch (Throwable $i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2) {
                    var6_9 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-InfraMigrationBackupServiceImpl$backupTenant$2));
                }
                var5_8 = var6_9;
                v10 = Result.exceptionOrNull-impl((Object)var5_8);
                if (v10 == null) break;
                it = var6_9 = v10;
                $i$a$-onFailure-InfraMigrationBackupServiceImpl$backupTenant$3 = false;
                this.getLogger().error((Throwable)it, (Function0)backupTenant.3.1.INSTANCE);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 7;
                v11 = this.recordTenantMigrationError(var1_1, var2_2, "Account backup data failed. Please retry migration!", this.tenantMigrationConfigDbDao, (Continuation<? super Unit>)$continuation);
                if (v11 == var17_7) {
                    return var17_7;
                }
                ** GOTO lbl183
            }
            case 7: {
                $i$a$-onFailure-InfraMigrationBackupServiceImpl$backupTenant$3 = false;
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
lbl183:
                // 2 sources

                return MigrationOperationStatus.FAILURE;
            }
        }
        return MigrationOperationStatus.SUCCESS;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getCurrentSystemBackup(@NotNull Continuation<? super BackupData> $completion) {
        if (!($completion instanceof getCurrentSystemBackup.1)) ** GOTO lbl-1000
        var24_2 = $completion;
        if ((var24_2.label & -2147483648) != 0) {
            var24_2.label -= -2147483648;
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
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCurrentSystemBackup((Continuation<? super BackupData>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var31_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getAll((Continuation)$continuation);
                if (v0 == var31_4) {
                    return var31_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                tenants = (List)v0;
                $this$filter$iv = tenants;
                $i$f$filter = false;
                var6_9 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (Tenant)element$iv$iv;
                    $i$a$-filter-InfraMigrationBackupServiceImpl$getCurrentSystemBackup$tenantData$1 = false;
                    if (!InfraMigrationBackupServiceImpl.ALLOWED_TENANT_STATUSES_FOR_BACKUP.contains(TenantStatus.fromInt((int)it.getStatus()))) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$map$iv = (List)destination$iv$iv;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var9_12 = $this$mapTo$iv$iv.iterator();
lbl41:
                // 2 sources

                while (var9_12.hasNext()) {
                    item$iv$iv = var9_12.next();
                    it = (Tenant)item$iv$iv;
                    var16_19 = destination$iv$iv;
                    $i$a$-map-InfraMigrationBackupServiceImpl$getCurrentSystemBackup$tenantData$2 = false;
                    v1 = it.getId();
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getId(...)");
                    $continuation.L$0 = this;
                    $continuation.L$1 = destination$iv$iv;
                    $continuation.L$2 = var9_12;
                    $continuation.L$3 = it;
                    $continuation.L$4 = var16_19;
                    $continuation.L$5 = null;
                    $continuation.label = 2;
                    v2 = this.capigDataMigrationService.getCapigTenantData(v1, (Continuation)$continuation);
                    if (v2 == var31_4) {
                        return var31_4;
                    }
                    ** GOTO lbl71
                }
                break;
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-InfraMigrationBackupServiceImpl$getCurrentSystemBackup$tenantData$2 = false;
                var16_19 = (Collection)$continuation.L$4;
                it = (Tenant)$continuation.L$3;
                var9_12 = (Iterator<T>)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl71:
                // 2 sources

                capigTenantInfo = (CapigTenantData)v2;
                v3 = it.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = destination$iv$iv;
                $continuation.L$2 = var9_12;
                $continuation.L$3 = it;
                $continuation.L$4 = capigTenantInfo;
                $continuation.L$5 = var16_19;
                $continuation.label = 3;
                v4 = this.userDataBackupService.getUserDataForTenant(v3, (Continuation<? super List<UserData>>)$continuation);
                if (v4 == var31_4) {
                    return var31_4;
                }
                ** GOTO lbl97
            }
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-InfraMigrationBackupServiceImpl$getCurrentSystemBackup$tenantData$2 = false;
                var16_19 = (Collection)$continuation.L$5;
                capigTenantInfo = (CapigTenantData)$continuation.L$4;
                it = (Tenant)$continuation.L$3;
                var9_12 = (Iterator)$continuation.L$2;
                destination$iv$iv = (Collection)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl97:
                // 2 sources

                tenantUsers = (List)v4;
                hubTenantData = new HubTenantData(tenantUsers, TenantEntityUtilKt.toTenant((Tenant)it));
                var16_19.add(new TenantData(hubTenantData, capigTenantInfo));
                ** GOTO lbl41
            }
        }
        tenantData = (List)destination$iv$iv;
        $continuation.L$0 = this;
        $continuation.L$1 = tenantData;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.label = 4;
        v5 = this.userDataBackupService.getUserDataForPartner((Continuation<? super List<UserData>>)$continuation);
        if (v5 == var31_4) {
            return var31_4;
        }
        ** GOTO lbl119
        {
            case 4: {
                tenantData = (List)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl119:
                // 2 sources

                partnerUserData = (List)v5;
                partnerData = new PartnerData(partnerUserData);
                var20_21 = this.clusterMetadata.getClusterType();
                var19_22 = this.clusterMetadata.getInstanceId();
                var18_23 = this.clusterMetadata.getAppVersion();
                var17_24 = 1;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantData;
                $continuation.L$2 = partnerData;
                $continuation.L$3 = var18_23;
                $continuation.L$4 = var19_22;
                $continuation.L$5 = var20_21;
                $continuation.I$0 = var17_24;
                $continuation.label = 5;
                v6 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v6 == var31_4) {
                    return var31_4;
                }
                ** GOTO lbl147
            }
            case 5: {
                var17_24 = $continuation.I$0;
                var20_21 = (ClusterType)$continuation.L$5;
                var19_22 = (String)$continuation.L$4;
                var18_23 = (String)$continuation.L$3;
                partnerData = (PartnerData)$continuation.L$2;
                tenantData = (List)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl147:
                // 2 sources

                var21_25 = v6;
                var21_25 = "https://" + var21_25;
                $continuation.L$0 = tenantData;
                $continuation.L$1 = partnerData;
                $continuation.L$2 = var18_23;
                $continuation.L$3 = var19_22;
                $continuation.L$4 = var20_21;
                $continuation.L$5 = var21_25;
                $continuation.I$0 = var17_24;
                $continuation.label = 6;
                v7 = this.domainHelper.getFallbackHostDomain((Continuation)$continuation);
                if (v7 == var31_4) {
                    return var31_4;
                }
                ** GOTO lbl171
            }
            case 6: {
                var17_24 = $continuation.I$0;
                var21_25 = (String)$continuation.L$5;
                var20_21 = (ClusterType)$continuation.L$4;
                var19_22 = (String)$continuation.L$3;
                var18_23 = (String)$continuation.L$2;
                partnerData = (PartnerData)$continuation.L$1;
                tenantData = (List)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl171:
                // 2 sources

                var22_26 = v7;
                var25_27 = "https://" + var22_26;
                var26_28 = var21_25;
                var27_29 = var20_21;
                var28_30 = var19_22;
                var29_31 = var18_23;
                var30_32 = var17_24;
                instanceMetadata = new InstanceMetadata(var30_32 != 0, var29_31, var28_30, var27_29, (String)var26_28, var25_27);
                return new BackupData(partnerData, tenantData, instanceMetadata);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getBackupDataFromRemoteHost(String url, String username, String password, String migratingClusterType, String migrationId, InstanceMetadata instanceMetadata, Continuation<? super BackupData> $completion) {
        if (Intrinsics.areEqual((Object)migratingClusterType, (Object)ClusterType.AWS_EC2.toString())) {
            return this.getFileBasedBackupFromRemoteHostEC2Legacy(url, username, password, $completion);
        }
        return this.getNonLegacyBackupData(migrationId, instanceMetadata, $completion);
    }

    /*
     * Unable to fully structure code
     */
    private final Object getNonLegacyBackupData(String var1_1, InstanceMetadata var2_2, Continuation<? super BackupData> $completion) {
        if (!($completion instanceof getNonLegacyBackupData.1)) ** GOTO lbl-1000
        var16_4 = $completion;
        if ((var16_4.label & -2147483648) != 0) {
            var16_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraMigrationBackupServiceImpl.access$getNonLegacyBackupData(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = instanceMetadata;
                $continuation.label = 1;
                v0 = this.infraTenantPreMigrationService.getAllTenantsFromRemoteHost(migrationId, (Continuation<? super List<TenantMigrationData>>)$continuation);
                if (v0 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                instanceMetadata = (InstanceMetadata)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                $this$map$iv = (Iterable)v0;
                $i$f$map = false;
                var7_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                for (T item$iv$iv : $this$mapTo$iv$iv) {
                    var12_14 = (TenantMigrationData)item$iv$iv;
                    var14_16 = destination$iv$iv;
                    $i$a$-map-InfraMigrationBackupServiceImpl$getNonLegacyBackupData$tenantIds$1 = false;
                    var14_16.add(it.getId());
                }
                tenantIds = CollectionsKt.toList((Iterable)((List)destination$iv$iv));
                $continuation.L$0 = instanceMetadata;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.getTenantBackupData(migrationId, tenantIds, (Continuation<? super List<TenantData>>)$continuation);
                if (v1 == var17_6) {
                    return var17_6;
                }
                ** GOTO lbl51
            }
            case 2: {
                instanceMetadata = (InstanceMetadata)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl51:
                // 2 sources

                tenantsBackupData = (List)v1;
                return new BackupData(new PartnerData(CollectionsKt.emptyList()), tenantsBackupData, instanceMetadata);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object getTenantBackupData(String var1_1, List<String> var2_2, Continuation<? super List<TenantData>> $completion) {
        if (!($completion instanceof getTenantBackupData.1)) ** GOTO lbl-1000
        var17_4 = $completion;
        if ((var17_4.label & -2147483648) != 0) {
            var17_4.label -= -2147483648;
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
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraMigrationBackupServiceImpl.access$getTenantBackupData(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var18_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$map$iv = (Iterable)tenantIds;
                $i$f$map = false;
                var6_9 = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var9_12 = $this$mapTo$iv$iv.iterator();
lbl18:
                // 2 sources

                while (var9_12.hasNext()) {
                    item$iv$iv = var9_12.next();
                    var11_14 = (String)item$iv$iv;
                    var15_18 = destination$iv$iv;
                    $i$a$-map-InfraMigrationBackupServiceImpl$getTenantBackupData$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var9_12;
                    $continuation.L$4 = it;
                    $continuation.L$5 = var15_18;
                    $continuation.label = 1;
                    v0 = this.capigBackupAndRestoreService.backupCapigData(migrationId, it, null, (Continuation<? super CapigTenantData>)$continuation);
                    if (v0 == var18_6) {
                        return var18_6;
                    }
                    ** GOTO lbl47
                }
                break;
            }
            case 1: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-InfraMigrationBackupServiceImpl$getTenantBackupData$2 = false;
                var15_18 = (Collection)$continuation.L$5;
                it = (String)$continuation.L$4;
                var9_12 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl47:
                // 2 sources

                capigTenantData = (CapigTenantData)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = destination$iv$iv;
                $continuation.L$3 = var9_12;
                $continuation.L$4 = capigTenantData;
                $continuation.L$5 = var15_18;
                $continuation.label = 2;
                v1 = this.hubDataBackupAndRestoreService.backupHubData(migrationId, it, null, (Continuation<? super HubTenantData>)$continuation);
                if (v1 == var18_6) {
                    return var18_6;
                }
                ** GOTO lbl71
            }
            case 2: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-InfraMigrationBackupServiceImpl$getTenantBackupData$2 = false;
                var15_18 = (Collection)$continuation.L$5;
                capigTenantData = (CapigTenantData)$continuation.L$4;
                var9_12 = (Iterator)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl71:
                // 2 sources

                hubTenantData = (HubTenantData)v1;
                var15_18.add(new TenantData(hubTenantData, capigTenantData));
                ** GOTO lbl18
            }
        }
        return CollectionsKt.toList((Iterable)((List)destination$iv$iv));
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object processBackupData(String var1_1, BackupData var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof processBackupData.1)) ** GOTO lbl-1000
        var12_4 = $completion;
        if ((var12_4.label & -2147483648) != 0) {
            var12_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraMigrationBackupServiceImpl.access$processBackupData(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$forEach$iv = backupData.getTenantData();
                $i$f$forEach = false;
                var6_9 = $this$forEach$iv.iterator();
lbl15:
                // 3 sources

                while (var6_9.hasNext()) {
                    element$iv = var6_9.next();
                    it = (TenantData)element$iv;
                    $i$a$-forEach-InfraMigrationBackupServiceImpl$processBackupData$2 = false;
                    tenantMigrationConfig = new TenantMigrationConfig(it, null, null, false, 0, false, false, false, it.getHubTenantData().getTenant().getId(), null, null, 1790, null);
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = var6_9;
                    $continuation.label = 1;
                    v0 = this.backupTenant(migrationId, it.getHubTenantData().getTenant().getId(), tenantMigrationConfig, (Continuation<? super MigrationOperationStatus>)$continuation);
                    if (v0 != var13_6) continue;
                    return var13_6;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-InfraMigrationBackupServiceImpl$processBackupData$2 = false;
                var6_9 = (Iterator<T>)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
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
     */
    private final Object updateTenantConfiguration(String var1_1, String var2_2, InfraMigrationConfig var3_3, Continuation<? super Unit> $completion) {
        block15: {
            if (!($completion instanceof updateTenantConfiguration.1)) ** GOTO lbl-1000
            var18_5 = $completion;
            if ((var18_5.label & -2147483648) != 0) {
                var18_5.label -= -2147483648;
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
                    final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return InfraMigrationBackupServiceImpl.access$updateTenantConfiguration(this.this$0, null, null, null, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var19_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = infraMigrationConfig.getPartnerMigrationData();
                    if (v0 == null || (v0 = v0.getTenantMigrationData()) == null) break block15;
                    $this$forEach$iv = v0;
                    $i$f$forEach = false;
                    var7_10 = $this$forEach$iv.entrySet().iterator();
lbl17:
                    // 4 sources

                    while (var7_10.hasNext()) {
                        it = element$iv = (Map.Entry)var7_10.next();
                        $i$a$-forEach-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2 = false;
                        oldTenantId = ((TenantMigrationData)it.getValue()).getId();
                        var12_15 = this;
                        $this$updateTenantConfiguration_u24lambda_u2411_u24lambda_u249 = (InfraMigrationBackupServiceImpl)var12_15;
                        $i$a$-runCatching-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2$1 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = migrationId;
                        $continuation.L$2 = currentHostTenantId;
                        $continuation.L$3 = var7_10;
                        $continuation.L$4 = oldTenantId;
                        $continuation.L$5 = $this$updateTenantConfiguration_u24lambda_u2411_u24lambda_u249;
                        $continuation.label = 1;
                        v1 = $this$updateTenantConfiguration_u24lambda_u2411_u24lambda_u249.tenantMigrationConfigDbDao.get(migrationId, oldTenantId, (Continuation)$continuation);
                        ** if (v1 != var19_7) goto lbl37
lbl36:
                        // 1 sources

                        return var19_7;
lbl37:
                        // 1 sources

                        ** GOTO lbl53
                    }
                    break block15;
                }
                case 1: {
                    $i$f$forEach = false;
                    $i$a$-forEach-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2 = false;
                    $i$a$-runCatching-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2$1 = false;
                    $this$updateTenantConfiguration_u24lambda_u2411_u24lambda_u249 = (InfraMigrationBackupServiceImpl)$continuation.L$5;
                    oldTenantId = (String)$continuation.L$4;
                    var7_10 = (Iterator)$continuation.L$3;
                    currentHostTenantId = (String)$continuation.L$2;
                    migrationId = (String)$continuation.L$1;
                    this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl53:
                    // 2 sources

                    Intrinsics.checkNotNull((var15_20 = (TenantMigrationConfig)v1) != null ? TenantMigrationConfig.copy$default((TenantMigrationConfig)var15_20, null, null, (String)currentHostTenantId, (boolean)false, (int)0, (boolean)false, (boolean)false, (boolean)false, null, null, null, (int)2043, null) : null);
                    tenantMigrationConfig = tenantMigrationConfig;
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = currentHostTenantId;
                    $continuation.L$3 = var7_10;
                    $continuation.L$4 = oldTenantId;
                    $continuation.L$5 = null;
                    $continuation.label = 2;
                    v2 = $this$updateTenantConfiguration_u24lambda_u2411_u24lambda_u249.tenantMigrationConfigDbDao.saveOrUpdate(migrationId, oldTenantId, tenantMigrationConfig, (Continuation)$continuation);
                    ** if (v2 != var19_7) goto lbl65
lbl64:
                    // 1 sources

                    return var19_7;
lbl65:
                    // 1 sources

                    ** GOTO lbl79
                }
                case 2: {
                    $i$f$forEach = false;
                    $i$a$-forEach-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2 = false;
                    $i$a$-runCatching-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2$1 = false;
                    oldTenantId = (String)$continuation.L$4;
                    var7_10 = (Iterator)$continuation.L$3;
                    currentHostTenantId = (String)$continuation.L$2;
                    migrationId = (String)$continuation.L$1;
                    this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl79:
                        // 2 sources

                        var13_16 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable $i$a$-runCatching-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2$1) {
                        var13_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2$1));
                    }
                    var12_15 = var13_16;
                    v3 = Result.exceptionOrNull-impl((Object)var12_15);
                    if (v3 == null) break;
                    ex = var13_16 = v3;
                    $i$a$-onFailure-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = currentHostTenantId;
                    $continuation.L$3 = var7_10;
                    $continuation.L$4 = var12_15;
                    $continuation.L$5 = null;
                    $continuation.label = 3;
                    v4 = this.recordTenantMigrationError(migrationId, oldTenantId, "Account backup data failed due to:  " + ex.getMessage(), this.tenantMigrationConfigDbDao, (Continuation<? super Unit>)$continuation);
                    if (v4 != var19_7) ** GOTO lbl17
                    return var19_7;
                }
                case 3: {
                    $i$f$forEach = false;
                    $i$a$-forEach-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2 = false;
                    $i$a$-onFailure-InfraMigrationBackupServiceImpl$updateTenantConfiguration$2$2 = false;
                    var12_15 = $continuation.L$4;
                    var7_10 = (Iterator)$continuation.L$3;
                    currentHostTenantId = (String)$continuation.L$2;
                    migrationId = (String)$continuation.L$1;
                    this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v4 = $result;
                    ** GOTO lbl17
                }
            }
            ** GOTO lbl17
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object saveBackupFromRemoteHostIntoOneTenant(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, @NotNull InstanceMetadata var7_7, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof saveBackupFromRemoteHostIntoOneTenant.1)) ** GOTO lbl-1000
        var12_9 = $completion;
        if ((var12_9.label & -2147483648) != 0) {
            var12_9.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveBackupFromRemoteHostIntoOneTenant(null, null, null, null, null, null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var13_11 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = currentHostTenantId;
                $continuation.L$2 = migrationId;
                $continuation.label = 1;
                v0 = this.getBackupDataFromRemoteHost(var1_1, var2_2, var3_3, (String)migratingClusterType, migrationId, (InstanceMetadata)instanceMetadata, (Continuation<? super BackupData>)$continuation);
                if (v0 == var13_11) {
                    return var13_11;
                }
                ** GOTO lbl26
            }
            case 1: {
                migrationId = (String)$continuation.L$2;
                currentHostTenantId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                backupData = (BackupData)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = currentHostTenantId;
                $continuation.L$2 = migrationId;
                $continuation.label = 2;
                v1 = this.processBackupData(migrationId, backupData, (Continuation<? super Unit>)$continuation);
                if (v1 == var13_11) {
                    return var13_11;
                }
                ** GOTO lbl41
            }
            case 2: {
                migrationId = (String)$continuation.L$2;
                currentHostTenantId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl41:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = currentHostTenantId;
                $continuation.L$2 = migrationId;
                $continuation.label = 3;
                v2 = this.infraMigrationConfigDbDao.get(migrationId, (Continuation)$continuation);
                if (v2 == var13_11) {
                    return var13_11;
                }
                ** GOTO lbl55
            }
            case 3: {
                migrationId = (String)$continuation.L$2;
                currentHostTenantId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl55:
                // 2 sources

                Intrinsics.checkNotNull((Object)v2);
                infraMigrationConfig = (InfraMigrationConfig)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = migrationId;
                $continuation.L$2 = null;
                $continuation.label = 4;
                v3 = this.updateTenantConfiguration(migrationId, currentHostTenantId, infraMigrationConfig, (Continuation<? super Unit>)$continuation);
                if (v3 == var13_11) {
                    return var13_11;
                }
                ** GOTO lbl70
            }
            case 4: {
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl70:
                // 2 sources

                $continuation.L$0 = migrationId;
                $continuation.L$1 = null;
                $continuation.label = 5;
                v4 = this.markInstanceDataFetched(migrationId, (Continuation<? super Unit>)$continuation);
                if (v4 == var13_11) {
                    return var13_11;
                }
                ** GOTO lbl81
            }
            case 5: {
                migrationId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl81:
                // 2 sources

                return migrationId;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object validateBackupData(@NotNull BackupData backupData, @NotNull Continuation<? super Boolean> $completion) {
        if (this.clusterMetadata.getClusterType() != ClusterType.SKAFFOLD && backupData.getInstanceMetadata() == null) {
            return Boxing.boxBoolean((boolean)false);
        }
        InstanceMetadata instanceMetadata = backupData.getInstanceMetadata();
        Intrinsics.checkNotNull((Object)instanceMetadata);
        this.validateVersionCompatibility(instanceMetadata, this.clusterMetadata);
        return Boxing.boxBoolean((boolean)true);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getFileBasedBackupFromRemoteHostEC2Legacy(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull Continuation<? super BackupData> $completion) {
        if (!($completion instanceof getFileBasedBackupFromRemoteHostEC2Legacy.1)) ** GOTO lbl-1000
        var14_5 = $completion;
        if ((var14_5.label & -2147483648) != 0) {
            var14_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getFileBasedBackupFromRemoteHostEC2Legacy(null, null, null, (Continuation<? super BackupData>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.label = 1;
                v0 = this.getWebSession(url, (String)username, (String)password, (Continuation<? super String>)$continuation);
                ** if (v0 != var15_7) goto lbl20
lbl19:
                // 1 sources

                return var15_7;
lbl20:
                // 1 sources

                ** GOTO lbl28
            }
            case 1: {
                url = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                sessionCookie = (String)v0;
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = sessionCookie;
                $continuation.label = 2;
                v1 = this.getHealthCheckData(url, (Continuation<? super HealthCheckDataDTO>)$continuation);
                ** if (v1 != var15_7) goto lbl36
lbl35:
                // 1 sources

                return var15_7;
lbl36:
                // 1 sources

                ** GOTO lbl45
            }
            case 2: {
                sessionCookie = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl45:
                // 2 sources

                healthCheckData = (HealthCheckDataDTO)v1;
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = sessionCookie;
                $continuation.L$3 = healthCheckData;
                $continuation.label = 3;
                v2 = this.executeGraphQLCall(url + "/hub/graphql/", "\n            mutation BackupModalPrivateKey_Mutation {\n                backupMutations {\n                    refreshPrivateKey {\n                        id\n                        key\n                    }\n                }\n            }\n        ", null, new RemoteClientSessionAuthToken(sessionCookie, null), null, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                ** if (v2 != var15_7) goto lbl54
lbl53:
                // 1 sources

                return var15_7;
lbl54:
                // 1 sources

                ** GOTO lbl64
            }
            case 3: {
                healthCheckData = (HealthCheckDataDTO)$continuation.L$3;
                sessionCookie = (String)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl64:
                // 2 sources

                privateKey = (HttpResponse)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = healthCheckData;
                $continuation.L$3 = privateKey;
                $continuation.label = 4;
                v3 = this.executeGraphQLCall(url + "/hub/graphql/", "\n            mutation BackupDownloadButton_Mutation {\n                backupMutations {\n                    backup {\n                        __typename\n                        ... on BackupCompletionStatusSuccessful {\n                            encryptedBackupData\n                        }\n                        ... on BackupCompletionStatusFailed {\n                            errorMessage\n                        }\n                    }\n                }\n            }\n        ", null, new RemoteClientSessionAuthToken(sessionCookie, null), null, (Continuation<? super HttpResponse<Buffer>>)$continuation);
                ** if (v3 != var15_7) goto lbl73
lbl72:
                // 1 sources

                return var15_7;
lbl73:
                // 1 sources

                ** GOTO lbl83
            }
            case 4: {
                privateKey = (HttpResponse)$continuation.L$3;
                healthCheckData = (HealthCheckDataDTO)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl83:
                // 2 sources

                backupDataFomHost = (HttpResponse)v3;
                v4 = backupDataFomHost.bodyAsJsonObject().getJsonObject("data").getJsonObject("backupMutations").getJsonObject("backup");
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getJsonObject(...)");
                backupDataVal = (String)JsonKt.get((JsonObject)v4, (String)"encryptedBackupData");
                v5 = privateKey.bodyAsJsonObject().getJsonObject("data").getJsonObject("backupMutations").getJsonObject("refreshPrivateKey");
                Intrinsics.checkNotNullExpressionValue((Object)v5, (String)"getJsonObject(...)");
                keyVal = (String)JsonKt.get((JsonObject)v5, (String)"key");
                var12_15 = backupDataVal;
                v6 = var12_15.getBytes(Charsets.UTF_8);
                Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getBytes(...)");
                v7 = new ByteArrayInputStream(v6);
                var12_15 = Base64.getDecoder().decode(keyVal);
                Intrinsics.checkNotNullExpressionValue((Object)var12_15, (String)"decode(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = url;
                $continuation.L$2 = healthCheckData;
                $continuation.L$3 = null;
                $continuation.label = 5;
                v8 = this.backupEncryptionService.decryptBackupToByteArray(v7, (byte[])var12_15, (Continuation<? super byte[]>)$continuation);
                ** if (v8 != var15_7) goto lbl104
lbl103:
                // 1 sources

                return var15_7;
lbl104:
                // 1 sources

                ** GOTO lbl113
            }
            case 5: {
                healthCheckData = (HealthCheckDataDTO)$continuation.L$2;
                url = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl113:
                // 2 sources

                byteArray = (byte[])v8;
                $continuation.L$0 = url;
                $continuation.L$1 = healthCheckData;
                $continuation.L$2 = null;
                $continuation.label = 6;
                v9 = this.decryptBackup(byteArray, (Continuation<? super BackupData>)$continuation);
                ** if (v9 != var15_7) goto lbl121
lbl120:
                // 1 sources

                return var15_7;
lbl121:
                // 1 sources

                ** GOTO lbl129
            }
            case 6: {
                healthCheckData = (HealthCheckDataDTO)$continuation.L$1;
                url = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v9 = $result;
lbl129:
                    // 2 sources

                    backupData = (BackupData)v9;
                    return BackupData.copy$default((BackupData)backupData, null, null, (InstanceMetadata)new InstanceMetadata(false, "", healthCheckData.getInstanceId(), ClusterType.AWS_EC2, url, var1_1), (int)3, null);
                }
                catch (Exception e) {
                    var6_10 = e;
                    if (var6_10 instanceof NotAuthorizedSGException != false ? true : var6_10 instanceof InternalServerSGException) {
                        throw e;
                    }
                    throw new BadRequestSGException("Problem fetching data from server", null, 2, null);
                }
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
    public Object saveBackup(@NotNull BackupData var1_1, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof saveBackup.1)) ** GOTO lbl-1000
        var13_3 = $completion;
        if ((var13_3.label & -2147483648) != 0) {
            var13_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.saveBackup(null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                migrationId = InfraMigrationConfig.Companion.generateMigrationId();
                var5_7 = MigrationStage.CLIENT_CREDENTIALS_STORED;
                v0 = backupData.getInstanceMetadata();
                var6_8 = String.valueOf(v0 != null ? v0.getClusterType() : null);
                v1 = backupData.getInstanceMetadata();
                v2 = v1 != null ? v1.getInstanceId() : null;
                Intrinsics.checkNotNull((Object)v2);
                var7_10 = v2;
                v3 /* !! */  = backupData.getInstanceMetadata();
                if (v3 /* !! */  == null || (v3 /* !! */  = v3 /* !! */ .getHostDomain()) == null) {
                    v3 /* !! */  = "";
                }
                var8_11 = new MigrationInstanceAccessData((String)v3 /* !! */ , "", "", false, null, 24, null);
                var9_12 = backupData.getInstanceMetadata();
                infraMigrationConfig = InfraMigrationBaseService.createMigration$default(this, migrationId, var5_7, var8_11, var6_8, var7_10, true, false, null, false, var9_12, 256, null);
                $continuation.L$0 = this;
                $continuation.L$1 = backupData;
                $continuation.L$2 = migrationId;
                $continuation.label = 1;
                v4 = this.infraMigrationConfigDbDao.saveOrUpdate(infraMigrationConfig, (Continuation)$continuation);
                if (v4 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl40
            }
            case 1: {
                migrationId = (String)$continuation.L$2;
                backupData = (BackupData)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl40:
                // 2 sources

                $this$forEach$iv = backupData.getTenantData();
                $i$f$forEach = false;
                var7_10 = $this$forEach$iv.iterator();
lbl43:
                // 3 sources

                while (var7_10.hasNext()) {
                    element$iv = var7_10.next();
                    it = (TenantData)element$iv;
                    $i$a$-forEach-InfraMigrationBackupServiceImpl$saveBackup$2 = false;
                    tenantMigrationConfig = new TenantMigrationConfig(it, null, null, false, 0, false, false, false, it.getHubTenantData().getTenant().getId(), null, null, 1790, null);
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationId;
                    $continuation.L$2 = var7_10;
                    $continuation.label = 2;
                    v5 = this.backupTenant(migrationId, it.getHubTenantData().getTenant().getId(), tenantMigrationConfig, (Continuation<? super MigrationOperationStatus>)$continuation);
                    if (v5 != var14_5) continue;
                    return var14_5;
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-InfraMigrationBackupServiceImpl$saveBackup$2 = false;
                var7_10 = (Iterator)$continuation.L$2;
                migrationId = (String)$continuation.L$1;
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
                ** GOTO lbl43
            }
        }
        $continuation.L$0 = migrationId;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.label = 3;
        v6 = this.markInstanceDataFetched(migrationId, (Continuation<? super Unit>)$continuation);
        if (v6 == var14_5) {
            return var14_5;
        }
        ** GOTO lbl77
        {
            case 3: {
                migrationId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl77:
                // 2 sources

                return migrationId;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object markInstanceDataFetched(String var1_1, Continuation<? super Unit> $completion) {
        if (!($completion instanceof markInstanceDataFetched.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ InfraMigrationBackupServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return InfraMigrationBackupServiceImpl.access$markInstanceDataFetched(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.infraMigrationConfigDbDao.get((String)migrationId, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (InfraMigrationBackupServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                infraMigrationConfig = (InfraMigrationConfig)v0;
                v1 = infraMigrationConfig.getPartnerMigrationData();
                $continuation.L$0 = null;
                $continuation.label = 2;
                v2 = this.infraMigrationConfigDbDao.saveOrUpdate(InfraMigrationConfig.copy$default((InfraMigrationConfig)infraMigrationConfig, null, (MigrationStage)MigrationStage.INSTANCE_DATA_FETCH_COMPLETED, null, (PartnerMigrationData)(v1 != null ? PartnerMigrationData.copy$default((PartnerMigrationData)v1, null, (boolean)true, null, null, null, (int)29, null) : null), null, null, (long)0L, null, (boolean)false, null, null, null, (boolean)false, (boolean)false, (boolean)false, null, (int)65525, null), (Continuation)$continuation);
                if (v2 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl34
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl34:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Override
    @Nullable
    public Object decryptBackup(@NotNull byte[] data2, @NotNull Continuation<? super BackupData> $completion) {
        BackupData backupData;
        boolean isLegacyBackup = this.isLegacyBackup(data2);
        if (isLegacyBackup) {
            LegacyBackupData legacyBackupData = LegacyBackupData.Companion.deserialize(data2);
            backupData = LegacyBackupData.Companion.toBackupData(legacyBackupData);
        } else {
            backupData = BackupData.Companion.deserialize(data2);
        }
        return backupData;
    }

    private final boolean isLegacyBackup(byte[] data2) {
        JsonObject backup2 = new JsonObject(Buffer.buffer((byte[])data2));
        JsonArray tenants = backup2.getJsonArray("TENANT_DATA");
        if (tenants.size() > 0) {
            Object object = tenants.getValue(0);
            Intrinsics.checkNotNull((Object)object, (String)"null cannot be cast to non-null type io.vertx.core.json.JsonObject");
            JsonObject capigData = (JsonObject)object;
            return capigData.containsKey("TENANT");
        }
        return false;
    }

    public static final /* synthetic */ Object access$getBackupDataFromRemoteHost(InfraMigrationBackupServiceImpl $this, String url, String username, String password, String migratingClusterType, String migrationId, InstanceMetadata instanceMetadata, Continuation $completion) {
        return $this.getBackupDataFromRemoteHost(url, username, password, migratingClusterType, migrationId, instanceMetadata, (Continuation<? super BackupData>)$completion);
    }

    public static final /* synthetic */ Object access$getNonLegacyBackupData(InfraMigrationBackupServiceImpl $this, String migrationId, InstanceMetadata instanceMetadata, Continuation $completion) {
        return $this.getNonLegacyBackupData(migrationId, instanceMetadata, (Continuation<? super BackupData>)$completion);
    }

    public static final /* synthetic */ Object access$getTenantBackupData(InfraMigrationBackupServiceImpl $this, String migrationId, List tenantIds, Continuation $completion) {
        return $this.getTenantBackupData(migrationId, tenantIds, (Continuation<? super List<TenantData>>)$completion);
    }

    public static final /* synthetic */ Object access$processBackupData(InfraMigrationBackupServiceImpl $this, String migrationId, BackupData backupData, Continuation $completion) {
        return $this.processBackupData(migrationId, backupData, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$updateTenantConfiguration(InfraMigrationBackupServiceImpl $this, String migrationId, String currentHostTenantId, InfraMigrationConfig infraMigrationConfig, Continuation $completion) {
        return $this.updateTenantConfiguration(migrationId, currentHostTenantId, infraMigrationConfig, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$markInstanceDataFetched(InfraMigrationBackupServiceImpl $this, String migrationId, Continuation $completion) {
        return $this.markInstanceDataFetched(migrationId, (Continuation<? super Unit>)$completion);
    }

    static {
        Object[] objectArray = new TenantStatus[]{TenantStatus.ACTIVE, TenantStatus.DEACTIVATED};
        ALLOWED_TENANT_STATUSES_FOR_BACKUP = SetsKt.setOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\"\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0014\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0007X\u0082T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/InfraMigrationBackupServiceImpl$Companion;", "", "()V", "ALLOWED_TENANT_STATUSES_FOR_BACKUP", "", "Lcom/facebook/business/cloudbridge/controlplane/account/tenant/TenantStatus;", "BACKUP_DATA_MUTATION", "", "BACKUP_PRIVATE_KEY_MUTATION", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

