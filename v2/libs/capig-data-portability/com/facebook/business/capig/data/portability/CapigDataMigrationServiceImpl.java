/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodel.dataset.DataSetData
 *  com.facebook.business.cloudbridge.datamodel.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSet
 *  com.facebook.business.cloudbridge.datamodels.dataset.DataSetType
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient$DefaultImpls
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.SourceAndStorageConfig
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelMigrationResultVO
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.TenantSpecificConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionsAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  com.facebook.business.cloudbridge.telemetry.InfraEvent
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.google.gson.Gson
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$BooleanRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.capig.data.portability;

import com.facebook.business.capig.data.portability.CapigDataMigrationService;
import com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl;
import com.facebook.business.capig.data.portability.CapigDataMigrationServiceImplKt;
import com.facebook.business.capig.data.portability.RestorePixelResult;
import com.facebook.business.capig.data.portability.util.AhpSchemaMigrationStatus;
import com.facebook.business.capig.data.portability.util.MigrateDataSetToAhpSchemaKt;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodel.dataset.DataSetData;
import com.facebook.business.cloudbridge.datamodel.tenant.TenantEntityUtilKt;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSet;
import com.facebook.business.cloudbridge.datamodels.dataset.DataSetType;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.datamodels.tenant.TenantIngressDomain;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.SourceAndStorageConfig;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.vos.AhPixelMigrationResultVO;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.TenantSpecificConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AHPixelStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CapigTenantData;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionsAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.EventBridgeConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.facebook.business.cloudbridge.telemetry.InfraEvent;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.google.gson.Gson;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import java.io.Serializable;
import java.time.Clock;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00cc\u0001\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u000b\n\u0002\u0010\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00020\u0001Bw\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u00a2\u0006\u0002\u0010\u001eJ\u0018\u0010\u001f\u001a\u00020 2\u0006\u0010!\u001a\u00020 2\u0006\u0010\"\u001a\u00020 H\u0002J\u0010\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020&H\u0002J\u0016\u0010'\u001a\u00020(2\u0006\u0010)\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010+J\u0018\u0010,\u001a\u0004\u0018\u00010-2\u0006\u0010)\u001a\u00020*H\u0082@\u00a2\u0006\u0002\u0010+J\u0016\u0010.\u001a\u00020 2\u0006\u0010/\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010+J$\u00100\u001a\b\u0012\u0004\u0012\u000202012\u0006\u0010)\u001a\u00020*2\f\u00103\u001a\b\u0012\u0004\u0012\u00020401H\u0002J\u0010\u00105\u001a\u00020 2\u0006\u00106\u001a\u00020*H\u0002J\u000e\u00107\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u00108J\u001e\u00109\u001a\u00020 2\u0006\u0010)\u001a\u00020*2\u0006\u0010:\u001a\u00020*H\u0096@\u00a2\u0006\u0002\u0010;J)\u0010<\u001a\u0004\u0018\u0001H=\"\u0004\b\u0000\u0010=2\b\u0010!\u001a\u0004\u0018\u0001H=2\b\u0010\"\u001a\u0004\u0018\u0001H=H\u0002\u00a2\u0006\u0002\u0010>J\u001e\u0010?\u001a\u00020@2\u0006\u0010)\u001a\u00020*2\u0006\u0010A\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010BJ\u001e\u0010C\u001a\u00020@2\u0006\u0010D\u001a\u00020E2\u0006\u0010A\u001a\u00020(H\u0096@\u00a2\u0006\u0002\u0010FJ.\u0010G\u001a\u00020@2\u0006\u0010)\u001a\u00020*2\u0006\u0010H\u001a\u0002022\u0006\u0010A\u001a\u00020(2\u0006\u0010I\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u0010JJ\u001e\u0010K\u001a\u00020@2\u0006\u0010)\u001a\u00020*2\u0006\u0010A\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u0010BJF\u0010L\u001a\u00020@2\u0006\u0010D\u001a\u00020E2\u0006\u0010M\u001a\u00020N2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001012\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u0001012\u0006\u0010R\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010SJF\u0010T\u001a\u00020@2\u0006\u0010D\u001a\u00020E2\u000e\u0010O\u001a\n\u0012\u0004\u0012\u000204\u0018\u0001012\u000e\u0010P\u001a\n\u0012\u0004\u0012\u00020Q\u0018\u0001012\u000e\u0010U\u001a\n\u0012\u0004\u0012\u00020N\u0018\u000101H\u0082@\u00a2\u0006\u0002\u0010VJ>\u0010W\u001a\u00020X2\u0006\u0010Y\u001a\u00020*2\u0006\u0010Z\u001a\u00020*2\u0006\u0010)\u001a\u00020*2\u0006\u0010[\u001a\u00020\\2\u0006\u0010]\u001a\u00020*2\u0006\u0010^\u001a\u00020 H\u0096@\u00a2\u0006\u0002\u0010_R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006`"}, d2={"Lcom/facebook/business/capig/data/portability/CapigDataMigrationServiceImpl;", "Lcom/facebook/business/capig/data/portability/CapigDataMigrationService;", "tenantAwareConfigDao", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "openBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "pipelineServiceIdGenerator", "Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "ahPixelConfigSgwDbManager", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigSgwDbManager;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "ahpPixelService", "Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;", "(Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelConfigSgwDbManager;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/pipeline/source/ahPixel/AhPixelService;)V", "boolMergeConfig", "", "existingVal", "incomingVal", "convertDataSourceToDataSetType", "Lcom/facebook/business/cloudbridge/datamodels/dataset/DataSetType;", "dataSourceType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceType;", "getCapigTenantData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;", "tenantId", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getCoreTenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "getDataSetExist", "dataSetId", "getDataSets", "", "Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;", "dataSourceConfigs", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataSourceConfig;", "isDefaultUrl", "url", "migrateALLPipelinesToSGW", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "migrateMetaPipelineToSGW", "pipelineId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "nullConfigMerge", "T", "(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;", "restoreCAPIConfigData", "", "capigTenantData", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreCapigTenantLevelConfigs", "tenant", "Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreDataset", "dataSetData", "isMigrationDataOnAhpSchema", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodel/dataset/DataSetData;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CapigTenantData;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "restoreEventBridgeData", "restorePipeline", "pipelineConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "dataSourceConfig", "dataDestinationConfigs", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "updateOB", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Ljava/util/List;Ljava/util/List;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateNonMetaPipelineConfigs", "pipelineConfigs", "(Lcom/facebook/business/cloudbridge/datamodel/tenant/Tenant;Ljava/util/List;Ljava/util/List;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOpenBridgeConfig", "Lcom/facebook/business/capig/data/portability/RestorePixelResult;", "pixelId", "migratingInstanceId", "migratingClusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "sourceInstanceUrl", "isSourceInstanceTenantOptimized", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/ClusterType;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.capig-data-portability.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCapigDataMigrationServiceImpl.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CapigDataMigrationServiceImpl.kt\ncom/facebook/business/capig/data/portability/CapigDataMigrationServiceImpl\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,580:1\n774#2:581\n865#2,2:582\n1863#2:584\n1864#2:586\n230#2:587\n295#2,2:588\n231#2:590\n774#2:591\n865#2,2:592\n1557#2:594\n1628#2,3:595\n774#2:598\n865#2,2:599\n1863#2,2:601\n1863#2:603\n230#2,2:604\n1864#2:606\n1863#2:607\n230#2,2:608\n1864#2:610\n1#3:585\n*S KotlinDebug\n*F\n+ 1 CapigDataMigrationServiceImpl.kt\ncom/facebook/business/capig/data/portability/CapigDataMigrationServiceImpl\n*L\n284#1:581\n284#1:582,2\n285#1:584\n285#1:586\n372#1:587\n373#1:588,2\n372#1:590\n471#1:591\n471#1:592,2\n472#1:594\n472#1:595,3\n493#1:598\n493#1:599,2\n494#1:601,2\n505#1:603\n511#1:604,2\n505#1:606\n514#1:607\n522#1:608,2\n514#1:610\n*E\n"})
public final class CapigDataMigrationServiceImpl
implements CapigDataMigrationService {
    @NotNull
    private final TenantAwareConfigDao tenantAwareConfigDao;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    private final OpenBridgeClient openBridgeClient;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final PipelineServiceIdGenerator pipelineServiceIdGenerator;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final AhPixelConfigSgwDbManager ahPixelConfigSgwDbManager;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final AhPixelService ahpPixelService;

    @Inject
    public CapigDataMigrationServiceImpl(@NotNull TenantAwareConfigDao tenantAwareConfigDao, @NotNull TenantDbDao tenantDbDao, @NotNull PipelineDbDao pipelineDbDao, @NotNull DataSourceDbDao dataSourceDbDao, @NotNull DataDestinationDbDao dataDestinationDbDao, @NotNull OpenBridgeClient openBridgeClient, @NotNull ClusterMetadata clusterMetadata, @NotNull PipelineServiceIdGenerator pipelineServiceIdGenerator, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull DomainHelper domainHelper, @NotNull AhPixelConfigSgwDbManager ahPixelConfigSgwDbManager, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull ConfigDao configDao, @NotNull AhPixelService ahpPixelService) {
        Intrinsics.checkNotNullParameter((Object)tenantAwareConfigDao, (String)"tenantAwareConfigDao");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeClient, (String)"openBridgeClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)pipelineServiceIdGenerator, (String)"pipelineServiceIdGenerator");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)ahPixelConfigSgwDbManager, (String)"ahPixelConfigSgwDbManager");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)ahpPixelService, (String)"ahpPixelService");
        this.tenantAwareConfigDao = tenantAwareConfigDao;
        this.tenantDbDao = tenantDbDao;
        this.pipelineDbDao = pipelineDbDao;
        this.dataSourceDbDao = dataSourceDbDao;
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.openBridgeClient = openBridgeClient;
        this.clusterMetadata = clusterMetadata;
        this.pipelineServiceIdGenerator = pipelineServiceIdGenerator;
        this.telemetryLogger = telemetryLogger;
        this.domainHelper = domainHelper;
        this.ahPixelConfigSgwDbManager = ahPixelConfigSgwDbManager;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.configDao = configDao;
        this.ahpPixelService = ahpPixelService;
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getCapigTenantData(@NotNull String var1_1, @NotNull Continuation<? super CapigTenantData> $completion) {
        if (!($completion instanceof getCapigTenantData.1)) ** GOTO lbl-1000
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
                Object L$3;
                Object L$4;
                Object L$5;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCapigTenantData(null, (Continuation<? super CapigTenantData>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((tenant = (Tenant)v0) == null) break;
                v1 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"getId(...)");
                configDao = this.tenantAwareConfigDao.forTenant(v1);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = configDao;
                $continuation.label = 2;
                v2 = configDao.readConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)$continuation);
                if (v2 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl40
            }
            case 2: {
                configDao = (TenantSpecificConfigDao)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl40:
                // 2 sources

                eventBridgeConfig = (EventBridgeConfig)v2;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = eventBridgeConfig;
                $continuation.label = 3;
                v3 = configDao.readConfig(Reflection.getOrCreateKotlinClass(ConversionsAPIConfig.class), (Continuation)$continuation);
                if (v3 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl55
            }
            case 3: {
                eventBridgeConfig = (EventBridgeConfig)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl55:
                // 2 sources

                conversionsApiConfig = (ConversionsAPIConfig)v3;
                v4 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v4, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = eventBridgeConfig;
                $continuation.L$3 = conversionsApiConfig;
                $continuation.label = 4;
                v5 = this.pipelineDbDao.getAllForTenant(v4, (Continuation)$continuation);
                if (v5 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl74
            }
            case 4: {
                conversionsApiConfig = (ConversionsAPIConfig)$continuation.L$3;
                eventBridgeConfig = (EventBridgeConfig)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl74:
                // 2 sources

                pipelineConfigs = (List)v5;
                v6 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = eventBridgeConfig;
                $continuation.L$3 = conversionsApiConfig;
                $continuation.L$4 = pipelineConfigs;
                $continuation.label = 5;
                v7 = this.dataSourceDbDao.getAllForTenant(v6, (Continuation)$continuation);
                if (v7 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl95
            }
            case 5: {
                pipelineConfigs = (List)$continuation.L$4;
                conversionsApiConfig = (ConversionsAPIConfig)$continuation.L$3;
                eventBridgeConfig = (EventBridgeConfig)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl95:
                // 2 sources

                dataSourceConfigs = (List)v7;
                v8 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v8, (String)"getId(...)");
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = eventBridgeConfig;
                $continuation.L$3 = conversionsApiConfig;
                $continuation.L$4 = pipelineConfigs;
                $continuation.L$5 = dataSourceConfigs;
                $continuation.label = 6;
                v9 = this.dataDestinationDbDao.getAllForTenant(v8, (Continuation)$continuation);
                if (v9 == var14_5) {
                    return var14_5;
                }
                ** GOTO lbl118
            }
            case 6: {
                dataSourceConfigs = (List)$continuation.L$5;
                pipelineConfigs = (List)$continuation.L$4;
                conversionsApiConfig = (ConversionsAPIConfig)$continuation.L$3;
                eventBridgeConfig = (EventBridgeConfig)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl118:
                // 2 sources

                dataDestinationConfigs = (List)v9;
                v10 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)v10, (String)"getId(...)");
                dataSets = this.getDataSets(v10, dataSourceConfigs);
                capigTenantData = new CapigTenantData(conversionsApiConfig, eventBridgeConfig, dataSets, pipelineConfigs, dataSourceConfigs, dataDestinationConfigs, null, true, 64, null);
                capigTenantData.getDataSets();
                return capigTenantData;
            }
        }
        throw new NotFoundSGException("Unable to find tenant from tenantId provided.", null, 2, null);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object restoreCapigTenantLevelConfigs(@NotNull com.facebook.business.cloudbridge.datamodel.tenant.Tenant var1_1, @NotNull CapigTenantData var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof restoreCapigTenantLevelConfigs.1)) ** GOTO lbl-1000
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
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.restoreCapigTenantLevelConfigs(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                tenantId = tenant.getId();
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = capigTenantData;
                $continuation.L$3 = tenantId;
                $continuation.label = 1;
                v0 = this.restoreEventBridgeData(tenantId, capigTenantData, (Continuation<? super Unit>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl29
            }
            case 1: {
                tenantId = (String)$continuation.L$3;
                capigTenantData = (CapigTenantData)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = capigTenantData;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.restoreCAPIConfigData(tenantId, capigTenantData, (Continuation<? super Unit>)$continuation);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl44
            }
            case 2: {
                capigTenantData = (CapigTenantData)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl44:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v2 = this.updateNonMetaPipelineConfigs(var1_1, capigTenantData.getDataSourceConfigs(), capigTenantData.getDataDestinationConfigs(), capigTenantData.getPipelineConfigs(), (Continuation<? super Unit>)$continuation);
                if (v2 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl55
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl55:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object restoreCAPIConfigData(String var1_1, CapigTenantData var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof restoreCAPIConfigData.1)) ** GOTO lbl-1000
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
                final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataMigrationServiceImpl.access$restoreCAPIConfigData(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var12_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                CapigDataMigrationServiceImplKt.access$getLogger$p().info((Function0)new Function0<Object>(tenantId){
                    final /* synthetic */ String $tenantId;
                    {
                        this.$tenantId = $tenantId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Updating ConversionsAPIConfig for " + this.$tenantId;
                    }
                });
                v0 = capigTenantData.getConversionsAPIConfig();
                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                incomingConversionsAPIConfig = v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = incomingConversionsAPIConfig;
                $continuation.label = 1;
                v1 = this.tenantAwareConfigDao.forTenant(tenantId).readConfig(Reflection.getOrCreateKotlinClass(ConversionsAPIConfig.class), (Continuation)$continuation);
                if (v1 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl31
            }
            case 1: {
                incomingConversionsAPIConfig = (ConversionsAPIConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                existingConversionsAPIConfig = (ConversionsAPIConfig)v1;
                var7_9 = MapsKt.plus((Map)existingConversionsAPIConfig.getConfigPerPixel(), (Map)incomingConversionsAPIConfig.getConfigPerPixel());
                var8_10 = this.nullConfigMerge(existingConversionsAPIConfig.getBusinessId(), incomingConversionsAPIConfig.getBusinessId());
                var9_11 = this.boolMergeConfig(existingConversionsAPIConfig.getBatchingEnabled(), incomingConversionsAPIConfig.getBatchingEnabled());
                mergedConversionsAPIConfig = ConversionsAPIConfig.copy$default((ConversionsAPIConfig)incomingConversionsAPIConfig, (String)var8_10, (long)0L, (boolean)(var9_11 != false), (Map)var7_9, (int)2, null);
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v2 = this.tenantAwareConfigDao.forTenant(tenantId).writeConfig((BaseConfigObject)mergedConversionsAPIConfig, (Continuation)$continuation);
                if (v2 == var12_6) {
                    return var12_6;
                }
                ** GOTO lbl47
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl47:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object restoreEventBridgeData(String var1_1, CapigTenantData var2_2, Continuation<? super Unit> $completion) {
        if (!($completion instanceof restoreEventBridgeData.1)) ** GOTO lbl-1000
        var8_4 = $completion;
        if ((var8_4.label & -2147483648) != 0) {
            var8_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataMigrationServiceImpl.access$restoreEventBridgeData(this.this$0, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var9_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                CapigDataMigrationServiceImplKt.access$getLogger$p().info((Function0)new Function0<Object>(tenantId){
                    final /* synthetic */ String $tenantId;
                    {
                        this.$tenantId = $tenantId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Updating EventBridgeConfig for " + this.$tenantId;
                    }
                });
                v0 = capigTenantData.getEventBridgeConfig();
                if (v0 == null) {
                    return Unit.INSTANCE;
                }
                incomingEventBridgeConfig = v0;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = incomingEventBridgeConfig;
                $continuation.label = 1;
                v1 = this.tenantAwareConfigDao.forTenant(tenantId).readConfig(Reflection.getOrCreateKotlinClass(EventBridgeConfig.class), (Continuation)$continuation);
                if (v1 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl31
            }
            case 1: {
                incomingEventBridgeConfig = (EventBridgeConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl31:
                // 2 sources

                existingEventBridgeConfig = (EventBridgeConfig)v1;
                mergedEventBridgeConfig = incomingEventBridgeConfig.copy(MapsKt.plus((Map)existingEventBridgeConfig.getConfigPerPixel(), (Map)incomingEventBridgeConfig.getConfigPerPixel()), this.boolMergeConfig(existingEventBridgeConfig.getGenerateExternalId(), incomingEventBridgeConfig.getGenerateExternalId()), this.boolMergeConfig(existingEventBridgeConfig.getEventEnrichment(), incomingEventBridgeConfig.getEventEnrichment()), this.nullConfigMerge(existingEventBridgeConfig.getFbLoginIDFlag(), incomingEventBridgeConfig.getFbLoginIDFlag()));
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v2 = this.tenantAwareConfigDao.forTenant(tenantId).writeConfig((BaseConfigObject)mergedEventBridgeConfig, (Continuation)$continuation);
                if (v2 == var9_6) {
                    return var9_6;
                }
                ** GOTO lbl44
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl44:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final Object getCoreTenant(String tenantId, Continuation<? super Tenant> $completion) {
        return this.tenantDbDao.getById((Serializable)((Object)tenantId), $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object getDataSetExist(@NotNull String var1_1, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof getDataSetExist.1)) ** GOTO lbl-1000
        var5_3 = $completion;
        if ((var5_3.label & -2147483648) != 0) {
            var5_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataSetExist(null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.dataSourceDbDao.getTenantId((String)dataSetId, (Continuation)$continuation);
                if (v0 == var6_5) {
                    return var6_5;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                return Boxing.boxBoolean((boolean)((existingTenantId = (String)v0) != null));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object migrateMetaPipelineToSGW(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Boolean> $completion) throws Exception {
        if (!($completion instanceof migrateMetaPipelineToSGW.1)) ** GOTO lbl-1000
        var27_4 = $completion;
        if ((var27_4.label & -2147483648) != 0) {
            var27_4.label -= -2147483648;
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
                final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.migrateMetaPipelineToSGW(null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var28_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.label = 1;
                v0 = this.pipelineDbDao.getById(tenantId, (String)pipelineId, (Continuation)$continuation);
                if (v0 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                if ((pipelineConfig = (PipelineConfig)v0) == null || CollectionsKt.firstOrNull((List)pipelineConfig.getSourceConfig()) == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                source = (SourceConfig)CollectionsKt.first((List)pipelineConfig.getSourceConfig());
                pipelineConfig.setType(PipelineType.GATEWAY_PIPELINE.toString());
                pipelineConfig.setSourceConfig(CollectionsKt.listOf((Object)new SourceConfig(source.getId(), DataSourceType.ADVERTISER_HOSTED_PIXEL.toString())));
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = pipelineConfig;
                $continuation.label = 2;
                v1 = this.pipelineDbDao.update(tenantId, pipelineConfig, (Continuation)$continuation);
                if (v1 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl43
            }
            case 2: {
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl43:
                // 2 sources

                sourceId = ((SourceConfig)CollectionsKt.first((List)pipelineConfig.getSourceConfig())).getId();
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sourceId;
                $continuation.label = 3;
                v2 = this.ahPixelConfigSgwDbManager.loadSourceAndStorageConfig(tenantId, sourceId, true, (Continuation)$continuation);
                if (v2 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl58
            }
            case 3: {
                sourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl58:
                // 2 sources

                var7_10 = (SourceAndStorageConfig)v2;
                sourceConfig = var7_10.component1();
                ahpConfig = var7_10.component2();
                v3 = sourceConfig;
                Intrinsics.checkNotNull((Object)v3);
                v3.setType(DataSourceType.ADVERTISER_HOSTED_PIXEL.toString());
                v4 = ahpConfig;
                Intrinsics.checkNotNull((Object)v4);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sourceId;
                $continuation.L$3 = ahpConfig;
                $continuation.label = 4;
                v5 = this.ahPixelConfigSgwDbManager.persistSourceAndStorageConfig(tenantId, sourceConfig, v4, (Continuation)$continuation);
                if (v5 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl83
            }
            case 4: {
                ahpConfig = (AHPixelStorageConfig)$continuation.L$3;
                sourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl83:
                // 3 sources

                $i$a$-runCatching-CapigDataMigrationServiceImpl$migrateMetaPipelineToSGW$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sourceId;
                $continuation.L$3 = ahpConfig;
                $continuation.label = 5;
                v6 = this.ahpPixelService.importFromMetaPixel(tenantId, sourceId, sourceId, false, false, (Continuation)$continuation);
                ** if (v6 != var28_6) goto lbl94
lbl93:
                // 1 sources

                return var28_6;
lbl94:
                // 1 sources

                ** GOTO lbl106
            }
            case 5: {
                $i$a$-runCatching-CapigDataMigrationServiceImpl$migrateMetaPipelineToSGW$2 = false;
                ahpConfig = (AHPixelStorageConfig)$continuation.L$3;
                sourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v6 = $result;
lbl106:
                    // 2 sources

                    $i$a$-runCatching-CapigDataMigrationServiceImpl$migrateMetaPipelineToSGW$2 = Result.constructor-impl((Object)((AhPixelMigrationResultVO)v6));
                }
                catch (Throwable var11_15) {
                    $i$a$-runCatching-CapigDataMigrationServiceImpl$migrateMetaPipelineToSGW$2 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var11_15));
                }
                v7 = Result.exceptionOrNull-impl((Object)$i$a$-runCatching-CapigDataMigrationServiceImpl$migrateMetaPipelineToSGW$2);
                if (v7 != null) {
                    var11_16 = v7;
                    $i$a$-onFailure-CapigDataMigrationServiceImpl$migrateMetaPipelineToSGW$3 = false;
                    CapigDataMigrationServiceImplKt.access$getLogger$p().error((Function0)new Function0<Object>(sourceId, tenantId){
                        final /* synthetic */ String $sourceId;
                        final /* synthetic */ String $tenantId;
                        {
                            this.$sourceId = $sourceId;
                            this.$tenantId = $tenantId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Failed to load meta settings for " + this.$sourceId + " of tenant " + this.$tenantId;
                        }
                    });
                }
                metaConfig = (MetaCAPIConfig)new Gson().fromJson(ahpConfig.getMetaCAPIConfig(), MetaCAPIConfig.class);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sourceId;
                $continuation.L$3 = metaConfig;
                $continuation.label = 6;
                v8 = this.tenantDbDao.getByIdFast((Serializable)tenantId, (Continuation)$continuation);
                if (v8 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl134
            }
            case 6: {
                metaConfig = (MetaCAPIConfig)$continuation.L$3;
                sourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl134:
                // 2 sources

                Intrinsics.checkNotNull((Object)v8);
                tenant = (Tenant)v8;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sourceId;
                $continuation.L$3 = metaConfig;
                $continuation.L$4 = tenant;
                $continuation.label = 7;
                v9 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                if (v9 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl154
            }
            case 7: {
                tenant = (Tenant)$continuation.L$4;
                metaConfig = (MetaCAPIConfig)$continuation.L$3;
                sourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl154:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v9;
                endpoint = "https://" + optimalAndFallbackDomain.getOptimalDomain();
                v10 = tenant.getIngressDomains();
                Intrinsics.checkNotNullExpressionValue((Object)v10, (String)"getIngressDomains(...)");
                v11 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)v10);
                var15_20 = v11 != null ? v11.getIngressDomain() : null;
                if (var15_20 == null || StringsKt.isBlank((CharSequence)var15_20) != false) {
                    v12 = optimalAndFallbackDomain.getOptimalDomain();
                } else {
                    var16_21 = tenant.getIngressDomains();
                    Intrinsics.checkNotNullExpressionValue((Object)var16_21, (String)"getIngressDomains(...)");
                    v13 = (TenantIngressDomain)CollectionsKt.firstOrNull((List)var16_21);
                    v12 = v13 != null ? v13.getIngressDomain() : null;
                    if (v12 == null) {
                        v12 = "";
                    }
                }
                ingressDomain = v12;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sourceId;
                $continuation.L$3 = metaConfig;
                $continuation.L$4 = endpoint;
                $continuation.label = 8;
                v14 = this.domainHelper.getStaticDomainForTenant(ingressDomain, (Continuation)$continuation);
                if (v14 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl188
            }
            case 8: {
                endpoint = (String)$continuation.L$4;
                metaConfig = (MetaCAPIConfig)$continuation.L$3;
                sourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v14 = $result;
lbl188:
                // 2 sources

                cdnDBasedDomain = (String)v14;
                cdnBaseDomainUrl = "https://" + cdnDBasedDomain;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sourceId;
                $continuation.L$3 = metaConfig;
                $continuation.L$4 = endpoint;
                $continuation.L$5 = cdnBaseDomainUrl;
                $continuation.label = 9;
                v15 = this.ahpConfigFeatures.getSGWSideLoadingDefaultForMigration((Continuation)$continuation);
                if (v15 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl210
            }
            case 9: {
                cdnBaseDomainUrl = (String)$continuation.L$5;
                endpoint = (String)$continuation.L$4;
                metaConfig = (MetaCAPIConfig)$continuation.L$3;
                sourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v15 = $result;
lbl210:
                // 2 sources

                isSideLoadingDefaultEnabled = (Boolean)v15;
                var18_24 = this.openBridgeClient;
                v16 = metaConfig.getDestinationId();
                Intrinsics.checkNotNull((Object)v16);
                var19_25 = CollectionsKt.listOf((Object)v16);
                var20_26 = this.clusterMetadata.getInstanceId();
                var21_27 = this.clusterMetadata.getAppVersion();
                var22_28 = this.clusterMetadata.getClusterType().getValue();
                var23_29 = metaConfig.getBusinessId();
                var24_30 = metaConfig.getAccessToken();
                var25_31 = metaConfig.getApiVersion();
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.label = 10;
                v17 = var18_24.bulkOnboardOrUpdateOpenBridge(var1_1, var19_25, var23_29, var25_31, var24_30, (String)endpoint, var20_26, var21_27, var22_28, true, null, sourceId, (String)cdnBaseDomainUrl, Boxing.boxBoolean((boolean)(isSideLoadingDefaultEnabled != false)), (Continuation)$continuation);
                if (v17 == var28_6) {
                    return var28_6;
                }
                ** GOTO lbl235
            }
            case 10: {
                ResultKt.throwOnFailure((Object)$result);
                v17 = $result;
lbl235:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object migrateALLPipelinesToSGW(@NotNull Continuation<? super Boolean> $completion) {
        block31: {
            if (!($completion instanceof migrateALLPipelinesToSGW.1)) ** GOTO lbl-1000
            var20_2 = $completion;
            if ((var20_2.label & -2147483648) != 0) {
                var20_2.label -= -2147483648;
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
                    final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.migrateALLPipelinesToSGW((Continuation<? super Boolean>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var21_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.label = 1;
                    v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CapigDataMigrationService.FPMigrationTenantCache.class), (Continuation)$continuation);
                    if (v0 == var21_4) {
                        return var21_4;
                    }
                    ** GOTO lbl22
                }
                case 1: {
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl22:
                    // 2 sources

                    if ((migrationCache = (CapigDataMigrationService.FPMigrationTenantCache)v0).getPendingTenants() != null) ** GOTO lbl52
                    var18_6 = migrationCache;
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationCache;
                    $continuation.L$2 = var18_6;
                    $continuation.label = 2;
                    v1 = this.tenantDbDao.getAllTenantIds((Continuation)$continuation);
                    if (v1 == var21_4) {
                        return var21_4;
                    }
                    ** GOTO lbl38
                }
                case 2: {
                    var18_6 = (CapigDataMigrationService.FPMigrationTenantCache)$continuation.L$2;
                    migrationCache = (CapigDataMigrationService.FPMigrationTenantCache)$continuation.L$1;
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
lbl38:
                    // 2 sources

                    var18_6.setPendingTenants((List)v1);
                    $continuation.L$0 = this;
                    $continuation.L$1 = migrationCache;
                    $continuation.L$2 = null;
                    $continuation.label = 3;
                    v2 = this.configDao.writeConfig((BaseConfigObject)migrationCache, (Continuation)$continuation);
                    if (v2 == var21_4) {
                        return var21_4;
                    }
                    ** GOTO lbl52
                }
                case 3: {
                    migrationCache = (CapigDataMigrationService.FPMigrationTenantCache)$continuation.L$1;
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl52:
                    // 3 sources

                    if ((v3 = migrationCache.getPendingTenants()) == null || (v3 = CollectionsKt.toMutableList((Collection)v3)) == null) {
                        v3 = tenantsLeft = (List)new ArrayList<E>();
                    }
                    if ((v4 = migrationCache.getPendingTenants()) == null) {
                        v4 = CollectionsKt.emptyList();
                    }
                    var4_8 = v4.iterator();
lbl57:
                    // 3 sources

                    while (var4_8.hasNext()) {
                        tenantId = (String)var4_8.next();
                        completed = new Ref.BooleanRef();
                        completed.element = true;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantsLeft;
                        $continuation.L$2 = var4_8;
                        $continuation.L$3 = tenantId;
                        $continuation.L$4 = completed;
                        $continuation.label = 4;
                        v5 = this.pipelineDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                        if (v5 == var21_4) {
                            return var21_4;
                        }
                        ** GOTO lbl80
                    }
                    break;
                }
                case 4: {
                    completed = (Ref.BooleanRef)$continuation.L$4;
                    tenantId = (String)$continuation.L$3;
                    var4_8 = (Iterator)$continuation.L$2;
                    tenantsLeft = (List)$continuation.L$1;
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl80:
                    // 2 sources

                    $this$filter$iv = (Iterable)v5;
                    $i$f$filter = false;
                    var9_13 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (PipelineConfig)element$iv$iv;
                        $i$a$-filter-CapigDataMigrationServiceImpl$migrateALLPipelinesToSGW$2 = false;
                        if (!(it.getType() == null || Intrinsics.areEqual((Object)it.getType(), (Object)PipelineType.META_CAPI_PIPELINE.toString()) != false)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $this$forEach$iv = (List)destination$iv$iv;
                    $i$f$forEach = false;
                    var9_13 = $this$forEach$iv.iterator();
lbl95:
                    // 5 sources

                    while (var9_13.hasNext()) {
                        element$iv = var9_13.next();
                        pipeline = (PipelineConfig)element$iv;
                        $i$a$-forEach-CapigDataMigrationServiceImpl$migrateALLPipelinesToSGW$3 = false;
                        sourceConfig = (SourceConfig)CollectionsKt.firstOrNull((List)pipeline.getSourceConfig());
                        if (((Collection)pipeline.getSourceConfig()).size() != 1) continue;
                        v6 = sourceConfig;
                        if (!Intrinsics.areEqual((Object)(v6 != null ? v6.getType() : null), (Object)DataSourceType.META_PIXEL.toString())) continue;
                        $i$a$-runCatching-CapigDataMigrationServiceImpl$migrateALLPipelinesToSGW$3$1 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantsLeft;
                        $continuation.L$2 = var4_8;
                        $continuation.L$3 = tenantId;
                        $continuation.L$4 = completed;
                        $continuation.L$5 = var9_13;
                        $continuation.L$6 = sourceConfig;
                        $continuation.label = 5;
                        v7 = this.migrateMetaPipelineToSGW(tenantId, pipeline.getId(), (Continuation<? super Boolean>)$continuation);
                        ** if (v7 != var21_4) goto lbl118
lbl117:
                        // 1 sources

                        return var21_4;
lbl118:
                        // 1 sources

                        ** GOTO lbl135
                    }
                    break block31;
                }
                case 5: {
                    $i$f$forEach = false;
                    $i$a$-forEach-CapigDataMigrationServiceImpl$migrateALLPipelinesToSGW$3 = false;
                    $i$a$-runCatching-CapigDataMigrationServiceImpl$migrateALLPipelinesToSGW$3$1 = false;
                    sourceConfig = (SourceConfig)$continuation.L$6;
                    var9_13 = (Iterator)$continuation.L$5;
                    completed = (Ref.BooleanRef)$continuation.L$4;
                    tenantId = (String)$continuation.L$3;
                    var4_8 = (Iterator)$continuation.L$2;
                    tenantsLeft = (List)$continuation.L$1;
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v7 = $result;
lbl135:
                        // 2 sources

                        var14_20 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)((Boolean)v7)));
                    }
                    catch (Throwable var15_24) {
                        var14_20 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var15_24));
                    }
                    if (Result.exceptionOrNull-impl((Object)var14_20) == null) break;
                    it = var15_25;
                    $i$a$-onFailure-CapigDataMigrationServiceImpl$migrateALLPipelinesToSGW$3$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantsLeft;
                    $continuation.L$2 = var4_8;
                    $continuation.L$3 = tenantId;
                    $continuation.L$4 = completed;
                    $continuation.L$5 = var9_13;
                    $continuation.L$6 = var14_20;
                    $continuation.label = 6;
                    v8 = this.telemetryLogger.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "1PMigrationEvent", AhpSchemaMigrationStatus.ERROR.toString(), "Pipeline migration failed for tenant " + tenantId + " and pixel " + sourceConfig + ".id, " + it.getMessage()), (Continuation)$continuation);
                    if (v8 == var21_4) {
                        return var21_4;
                    }
                    ** GOTO lbl168
                }
                case 6: {
                    $i$f$forEach = false;
                    $i$a$-forEach-CapigDataMigrationServiceImpl$migrateALLPipelinesToSGW$3 = false;
                    $i$a$-onFailure-CapigDataMigrationServiceImpl$migrateALLPipelinesToSGW$3$2 = false;
                    var14_20 = $continuation.L$6;
                    var9_13 = (Iterator)$continuation.L$5;
                    completed = (Ref.BooleanRef)$continuation.L$4;
                    tenantId = (String)$continuation.L$3;
                    var4_8 = (Iterator)$continuation.L$2;
                    tenantsLeft = (List)$continuation.L$1;
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v8 = $result;
lbl168:
                    // 2 sources

                    completed.element = false;
                    ** GOTO lbl95
                }
            }
            ** GOTO lbl95
        }
        if (completed.element) {
            tenantsLeft.remove(tenantId);
        }
        $continuation.L$0 = this;
        $continuation.L$1 = tenantsLeft;
        $continuation.L$2 = var4_8;
        $continuation.L$3 = tenantId;
        $continuation.L$4 = null;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.label = 7;
        v9 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CapigDataMigrationService.FPMigrationTenantCache.class), (Function1)new Function1<CapigDataMigrationService.FPMigrationTenantCache, CapigDataMigrationService.FPMigrationTenantCache>((List<String>)tenantsLeft){
            final /* synthetic */ List<String> $tenantsLeft;
            {
                this.$tenantsLeft = $tenantsLeft;
                super(1);
            }

            public final CapigDataMigrationService.FPMigrationTenantCache invoke(CapigDataMigrationService.FPMigrationTenantCache config) {
                Intrinsics.checkNotNullParameter((Object)((Object)config), (String)"config");
                return config.copy(this.$tenantsLeft);
            }
        }, (Continuation)$continuation);
        if (v9 == var21_4) {
            return var21_4;
        }
        ** GOTO lbl196
        {
            case 7: {
                tenantId = (String)$continuation.L$3;
                var4_8 = (Iterator)$continuation.L$2;
                tenantsLeft = (List)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
lbl196:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantsLeft;
                $continuation.L$2 = var4_8;
                $continuation.L$3 = null;
                $continuation.label = 8;
                v10 = this.telemetryLogger.log(new InfraEvent(String.valueOf(Clock.systemUTC().millis()), "1PMigrationEvent", "COMPLETED", "Pipeline migration completed for tenant " + tenantId), (Continuation)$continuation);
                if (v10 != var21_4) ** GOTO lbl57
                return var21_4;
            }
            case 8: {
                var4_8 = (Iterator<String>)$continuation.L$2;
                tenantsLeft = (List)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
                ** GOTO lbl57
            }
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.label = 9;
        v11 = this.ahpConfigFeatures.updateCapigDeprecated((Continuation)$continuation);
        if (v11 == var21_4) {
            return var21_4;
        }
        ** GOTO lbl222
        {
            case 9: {
                ResultKt.throwOnFailure((Object)$result);
                v11 = $result;
lbl222:
                // 2 sources

                return Boxing.boxBoolean((boolean)true);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Override
    @Nullable
    public Object restoreDataset(@NotNull String var1_1, @NotNull DataSetData var2_2, @NotNull CapigTenantData var3_3, boolean var4_4, @NotNull Continuation<? super Unit> $completion) {
        block19: {
            if (!($completion instanceof restoreDataset.1)) ** GOTO lbl-1000
            var22_6 = $completion;
            if ((var22_6.label & -2147483648) != 0) {
                var22_6.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    Object L$1;
                    Object L$2;
                    Object L$3;
                    Object L$4;
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.restoreDataset(null, null, null, false, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var23_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = dataSetData;
                    $continuation.L$3 = capigTenantData;
                    $continuation.Z$0 = isMigrationDataOnAhpSchema;
                    $continuation.label = 1;
                    v0 = this.getCoreTenant(tenantId, (Continuation<? super Tenant>)$continuation);
                    if (v0 == var23_8) {
                        return var23_8;
                    }
                    ** GOTO lbl30
                }
                case 1: {
                    isMigrationDataOnAhpSchema = $continuation.Z$0;
                    capigTenantData = (CapigTenantData)$continuation.L$3;
                    dataSetData = (DataSetData)$continuation.L$2;
                    tenantId = (String)$continuation.L$1;
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl30:
                    // 2 sources

                    v1 = (Tenant)v0;
                    if (v1 == null) {
                        return Unit.INSTANCE;
                    }
                    coreTenant = v1;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = dataSetData;
                    $continuation.L$3 = capigTenantData;
                    $continuation.L$4 = coreTenant;
                    $continuation.Z$0 = isMigrationDataOnAhpSchema;
                    $continuation.label = 2;
                    v2 = this.getDataSetExist(dataSetData.getId(), (Continuation<? super Boolean>)$continuation);
                    if (v2 == var23_8) {
                        return var23_8;
                    }
                    ** GOTO lbl54
                }
                case 2: {
                    isMigrationDataOnAhpSchema = $continuation.Z$0;
                    coreTenant = (Tenant)$continuation.L$4;
                    capigTenantData = (CapigTenantData)$continuation.L$3;
                    dataSetData = (DataSetData)$continuation.L$2;
                    tenantId = (String)$continuation.L$1;
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl54:
                    // 2 sources

                    if (((Boolean)v2).booleanValue()) break;
                    dataSet = new DataSet(dataSetData.getId(), dataSetData.getName(), dataSetData.getBusinessId(), dataSetData.getType().name(), coreTenant);
                    if (isMigrationDataOnAhpSchema) break;
                    infraEventSource = "RestoreDataset";
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = capigTenantData;
                    $continuation.L$3 = dataSet;
                    $continuation.L$4 = infraEventSource;
                    $continuation.label = 3;
                    v3 = this.dataDestinationDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                    if (v3 == var23_8) {
                        return var23_8;
                    }
                    ** GOTO lbl76
                }
                case 3: {
                    infraEventSource = (String)$continuation.L$4;
                    dataSet = (DataSet)$continuation.L$3;
                    capigTenantData = (CapigTenantData)$continuation.L$2;
                    tenantId = (String)$continuation.L$1;
                    this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl76:
                    // 2 sources

                    existingDestinations = (List)v3;
                    sessionId = String.valueOf(Clock.systemUTC().millis());
                    v4 = capigTenantData.getEventBridgeConfig();
                    Intrinsics.checkNotNull((Object)v4);
                    v5 = v4.getConfigPerPixel();
                    v6 = capigTenantData.getConversionsAPIConfig();
                    Intrinsics.checkNotNull((Object)v6);
                    $continuation.L$0 = null;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.label = 4;
                    v7 = MigrateDataSetToAhpSchemaKt.migrateDataSetToAhpSchema(var1_1, dataSet, this.telemetryLogger, infraEventSource, sessionId, v5, this.dataSourceDbDao, this.pipelineServiceIdGenerator, this.pipelineDbDao, v6.getConfigPerPixel(), this.dataDestinationDbDao, existingDestinations, (Continuation<? super Unit>)$continuation);
                    if (v7 == var23_8) {
                        return var23_8;
                    }
                    ** GOTO lbl96
                }
                case 4: {
                    ResultKt.throwOnFailure((Object)$result);
                    v7 = $result;
lbl96:
                    // 2 sources

                    return Unit.INSTANCE;
                }
            }
            v8 = capigTenantData.getPipelineConfigs();
            Intrinsics.checkNotNull((Object)v8);
            $this$first$iv = v8;
            $i$f$first = false;
            for (T element$iv : $this$first$iv) {
                block18: {
                    pipeline = (PipelineConfig)element$iv;
                    $i$a$-first-CapigDataMigrationServiceImpl$restoreDataset$pipelineConfig$1 = false;
                    $this$firstOrNull$iv = pipeline.getSourceConfig();
                    $i$f$firstOrNull = false;
                    for (T element$iv : $this$firstOrNull$iv) {
                        it = (SourceConfig)element$iv;
                        $i$a$-firstOrNull-CapigDataMigrationServiceImpl$restoreDataset$pipelineConfig$1$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getId(), (Object)dataSetData.getId())) continue;
                        v9 = element$iv;
                        break block18;
                    }
                    v9 = null;
                }
                if (!(v9 != null)) continue;
                break block19;
            }
            throw new NoSuchElementException("Collection contains no element matching the predicate.");
        }
        pipelineConfig = (PipelineConfig)element$iv;
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.L$4 = null;
        $continuation.label = 5;
        v10 = this.restorePipeline(TenantEntityUtilKt.toTenant((Tenant)coreTenant), pipelineConfig, capigTenantData.getDataSourceConfigs(), capigTenantData.getDataDestinationConfigs(), false, (Continuation<? super Unit>)$continuation);
        if (v10 == var23_8) {
            return var23_8;
        }
        ** GOTO lbl132
        {
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl132:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Override
    @Nullable
    public Object updateOpenBridgeConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull ClusterType var4_4, @NotNull String var5_5, boolean var6_6, @NotNull Continuation<? super RestorePixelResult> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [13[CASE], 7[SWITCH]], but top level block is 5[TRYBLOCK]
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

    private final boolean isDefaultUrl(String url) {
        return StringsKt.contains((CharSequence)url, (CharSequence)"cloudfront.net", (boolean)true) || StringsKt.contains((CharSequence)url, (CharSequence)"awsapprunner.com", (boolean)true) || StringsKt.endsWith((String)url, (String)".run.app", (boolean)true);
    }

    /*
     * WARNING - void declaration
     */
    private final List<DataSetData> getDataSets(String tenantId, List<DataSourceConfig> dataSourceConfigs) {
        void $this$mapTo$iv$iv;
        DataSourceConfig it;
        Iterable $this$filterTo$iv$iv;
        Iterable $this$filter$iv = dataSourceConfigs;
        boolean $i$f$filter = false;
        Iterable iterable = $this$filter$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$filterTo = false;
        for (Object element$iv$iv : $this$filterTo$iv$iv) {
            it = (DataSourceConfig)element$iv$iv;
            boolean bl = false;
            if (!Intrinsics.areEqual((Object)it.getType(), (Object)DataSourceType.META_PIXEL.toString())) continue;
            destination$iv$iv.add(element$iv$iv);
        }
        Iterable $this$map$iv = (List)destination$iv$iv;
        boolean $i$f$map = false;
        $this$filterTo$iv$iv = $this$map$iv;
        destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void d;
            it = (DataSourceConfig)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            collection.add(new DataSetData(d.getId(), d.getName(), "", tenantId, this.convertDataSourceToDataSetType(DataSourceType.valueOf((String)d.getType()))));
        }
        return (List)destination$iv$iv;
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateNonMetaPipelineConfigs(com.facebook.business.cloudbridge.datamodel.tenant.Tenant var1_1, List<DataSourceConfig> var2_2, List<DataDestinationConfig> var3_3, List<PipelineConfig> var4_4, Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateNonMetaPipelineConfigs.1)) ** GOTO lbl-1000
        var16_6 = $completion;
        if ((var16_6.label & -2147483648) != 0) {
            var16_6.label -= -2147483648;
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
                final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataMigrationServiceImpl.access$updateNonMetaPipelineConfigs(this.this$0, null, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var17_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (pipelineConfigs == null) break;
                $this$filter$iv = (Iterable)pipelineConfigs;
                $i$f$filter = false;
                var8_11 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    it = (PipelineConfig)element$iv$iv;
                    $i$a$-filter-CapigDataMigrationServiceImpl$updateNonMetaPipelineConfigs$2 = false;
                    if (!(Intrinsics.areEqual((Object)it.getType(), (Object)PipelineType.META_CAPI_PIPELINE.toString()) == false)) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                $this$forEach$iv = (List)destination$iv$iv;
                $i$f$forEach = false;
                var8_11 = $this$forEach$iv.iterator();
lbl28:
                // 3 sources

                while (var8_11.hasNext()) {
                    element$iv = var8_11.next();
                    it = (PipelineConfig)element$iv;
                    $i$a$-forEach-CapigDataMigrationServiceImpl$updateNonMetaPipelineConfigs$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = dataSourceConfig;
                    $continuation.L$3 = dataDestinationConfigs;
                    $continuation.L$4 = var8_11;
                    $continuation.label = 1;
                    v0 = this.restorePipeline(tenant, it, dataSourceConfig, dataDestinationConfigs, true, (Continuation<? super Unit>)$continuation);
                    if (v0 != var17_8) continue;
                    return var17_8;
                }
                break;
            }
            case 1: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$updateNonMetaPipelineConfigs$3 = false;
                var8_11 = (Iterator)$continuation.L$4;
                dataDestinationConfigs = (List)$continuation.L$3;
                dataSourceConfig = (List)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
                ** GOTO lbl28
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object restorePipeline(com.facebook.business.cloudbridge.datamodel.tenant.Tenant var1_1, PipelineConfig var2_2, List<DataSourceConfig> var3_3, List<DataDestinationConfig> var4_4, boolean var5_5, Continuation<? super Unit> $completion) {
        if (!($completion instanceof restorePipeline.1)) ** GOTO lbl-1000
        var30_7 = $completion;
        if ((var30_7.label & -2147483648) != 0) {
            var30_7.label -= -2147483648;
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
                Object L$11;
                Object L$12;
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ CapigDataMigrationServiceImpl this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return CapigDataMigrationServiceImpl.access$restorePipeline(this.this$0, null, null, null, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var31_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipelineConfig;
                $continuation.L$3 = dataSourceConfig;
                $continuation.L$4 = dataDestinationConfigs;
                $continuation.Z$0 = updateOB;
                $continuation.label = 1;
                v0 = this.pipelineDbDao.update(tenant.getId(), pipelineConfig, (Continuation)$continuation);
                if (v0 == var31_9) {
                    return var31_9;
                }
                ** GOTO lbl32
            }
            case 1: {
                updateOB = $continuation.Z$0;
                dataDestinationConfigs = (List)$continuation.L$4;
                dataSourceConfig = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl32:
                // 2 sources

                $this$forEach$iv = pipelineConfig.getSourceConfig();
                $i$f$forEach = false;
                var9_12 = $this$forEach$iv.iterator();
lbl35:
                // 4 sources

                while (var9_12.hasNext()) {
                    element$iv = var9_12.next();
                    pipelineSource = (SourceConfig)element$iv;
                    $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenant;
                    $continuation.L$2 = pipelineConfig;
                    $continuation.L$3 = dataSourceConfig;
                    $continuation.L$4 = dataDestinationConfigs;
                    $continuation.L$5 = var9_12;
                    $continuation.L$6 = pipelineSource;
                    $continuation.Z$0 = updateOB;
                    $continuation.label = 2;
                    v1 = this.getDataSetExist(pipelineSource.getId(), (Continuation<? super Boolean>)$continuation);
                    if (v1 == var31_9) {
                        return var31_9;
                    }
                    ** GOTO lbl66
                }
                break;
            }
            case 2: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$2 = false;
                updateOB = $continuation.Z$0;
                pipelineSource = (SourceConfig)$continuation.L$6;
                var9_12 = (Iterator)$continuation.L$5;
                dataDestinationConfigs = (List)$continuation.L$4;
                dataSourceConfig = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl66:
                // 2 sources

                if (((Boolean)v1).booleanValue()) {
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipelineConfig;
                $continuation.L$3 = dataSourceConfig;
                $continuation.L$4 = dataDestinationConfigs;
                $continuation.L$5 = var9_12;
                $continuation.L$6 = pipelineSource;
                $continuation.Z$0 = updateOB;
                $continuation.label = 3;
                v2 = this.pipelineDbDao.createPipelineDataSourceEdge(tenant.getId(), pipelineConfig.getId(), pipelineSource.getId(), (Continuation)$continuation);
                if (v2 == var31_9) {
                    return var31_9;
                }
                ** GOTO lbl94
            }
            case 3: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$2 = false;
                updateOB = $continuation.Z$0;
                pipelineSource = (SourceConfig)$continuation.L$6;
                var9_12 = (Iterator)$continuation.L$5;
                dataDestinationConfigs = (List)$continuation.L$4;
                dataSourceConfig = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl94:
                // 2 sources

                if (dataSourceConfig == null) ** GOTO lbl35
                var13_16 = dataSourceConfig;
                var14_17 = tenant.getId();
                var15_20 = this.dataSourceDbDao;
                $i$f$first = false;
                for (T element$iv : $this$first$iv) {
                    it = (DataSourceConfig)element$iv;
                    $i$a$-first-CapigDataMigrationServiceImpl$restorePipeline$2$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getId(), (Object)pipelineSource.getId())) continue;
                    ** GOTO lbl105
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
lbl105:
                // 1 sources

                var21_29 /* !! */  = element$iv;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipelineConfig;
                $continuation.L$3 = dataSourceConfig;
                $continuation.L$4 = dataDestinationConfigs;
                $continuation.L$5 = var9_12;
                $continuation.L$6 = null;
                $continuation.Z$0 = updateOB;
                $continuation.label = 4;
                v3 = var15_20.update(var14_17, (DataSourceConfig)var21_29 /* !! */ , (Continuation)$continuation);
                if (v3 != var31_9) ** GOTO lbl35
                return var31_9;
            }
            case 4: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$2 = false;
                updateOB = $continuation.Z$0;
                var9_12 = (Iterator<T>)$continuation.L$5;
                dataDestinationConfigs = (List)$continuation.L$4;
                dataSourceConfig = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
                ** GOTO lbl35
            }
        }
        $this$forEach$iv = pipelineConfig.getDestinationConfig();
        $i$f$forEach = false;
        var9_12 = $this$forEach$iv.iterator();
lbl134:
        // 5 sources

        while (var9_12.hasNext()) {
            element$iv = var9_12.next();
            pipelineDestination = (DestinationConfig)element$iv;
            $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$3 = false;
            $continuation.L$0 = this;
            $continuation.L$1 = tenant;
            $continuation.L$2 = pipelineConfig;
            $continuation.L$3 = dataDestinationConfigs;
            $continuation.L$4 = var9_12;
            $continuation.L$5 = pipelineDestination;
            $continuation.L$6 = null;
            $continuation.Z$0 = updateOB;
            $continuation.label = 5;
            v4 = this.pipelineDbDao.createPipelineDataDestinationEdge(tenant.getId(), pipelineConfig.getId(), pipelineDestination.getId(), (Continuation)$continuation);
            if (v4 == var31_9) {
                return var31_9;
            }
            ** GOTO lbl164
        }
        {
            break;
            case 5: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$3 = false;
                updateOB = $continuation.Z$0;
                pipelineDestination = (DestinationConfig)$continuation.L$5;
                var9_12 = (Iterator)$continuation.L$4;
                dataDestinationConfigs = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl164:
                // 2 sources

                if (dataDestinationConfigs == null) ** GOTO lbl134
                $this$first$iv = dataDestinationConfigs;
                $i$f$first = false;
                var15_20 = $this$first$iv.iterator();
                while (var15_20.hasNext()) {
                    element$iv = var15_20.next();
                    it = (DataDestinationConfig)element$iv;
                    $i$a$-first-CapigDataMigrationServiceImpl$restorePipeline$3$currentDataDestinationConfig$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getId(), (Object)pipelineDestination.getId())) continue;
                    ** GOTO lbl175
                }
                throw new NoSuchElementException("Collection contains no element matching the predicate.");
lbl175:
                // 1 sources

                currentDataDestinationConfig = (DataDestinationConfig)element$iv;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipelineConfig;
                $continuation.L$3 = dataDestinationConfigs;
                $continuation.L$4 = var9_12;
                $continuation.L$5 = pipelineDestination;
                $continuation.L$6 = currentDataDestinationConfig;
                $continuation.Z$0 = updateOB;
                $continuation.label = 6;
                v5 = this.dataDestinationDbDao.update(tenant.getId(), currentDataDestinationConfig, (Continuation)$continuation);
                if (v5 == var31_9) {
                    return var31_9;
                }
                ** GOTO lbl202
            }
            case 6: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$3 = false;
                updateOB = $continuation.Z$0;
                currentDataDestinationConfig = (DataDestinationConfig)$continuation.L$6;
                pipelineDestination = (DestinationConfig)$continuation.L$5;
                var9_12 = (Iterator)$continuation.L$4;
                dataDestinationConfigs = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl202:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipelineConfig;
                $continuation.L$3 = dataDestinationConfigs;
                $continuation.L$4 = var9_12;
                $continuation.L$5 = currentDataDestinationConfig;
                $continuation.L$6 = null;
                $continuation.Z$0 = updateOB;
                $continuation.label = 7;
                v6 = this.dataDestinationDbDao.getById(tenant.getId(), pipelineDestination.getId(), (Continuation)$continuation);
                if (v6 == var31_9) {
                    return var31_9;
                }
                ** GOTO lbl227
            }
            case 7: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$3 = false;
                updateOB = $continuation.Z$0;
                currentDataDestinationConfig = (DataDestinationConfig)$continuation.L$5;
                var9_12 = (Iterator)$continuation.L$4;
                dataDestinationConfigs = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl227:
                // 2 sources

                currentDestination = (DataDestinationConfig)v6;
                if (!updateOB || currentDestination == null || !Intrinsics.areEqual((Object)currentDestination.getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString()) || (pixelId = (var15_20 = (MetaCAPIConfig)ConversionKt.readConfig((Map)currentDestination.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class))) != null ? var15_20.getDestinationId() : null) == null) ** GOTO lbl134
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipelineConfig;
                $continuation.L$3 = dataDestinationConfigs;
                $continuation.L$4 = var9_12;
                $continuation.L$5 = pixelId;
                $continuation.L$6 = currentDataDestinationConfig;
                $continuation.Z$0 = updateOB;
                $continuation.label = 8;
                v7 = this.domainHelper.getOptimalHostDomain((Continuation)$continuation);
                if (v7 == var31_9) {
                    return var31_9;
                }
                ** GOTO lbl255
            }
            case 8: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$3 = false;
                updateOB = $continuation.Z$0;
                currentDataDestinationConfig = (DataDestinationConfig)$continuation.L$6;
                pixelId = (String)$continuation.L$5;
                var9_12 = (Iterator)$continuation.L$4;
                dataDestinationConfigs = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v7 = $result;
lbl255:
                // 2 sources

                domainHost = (String)v7;
                var20_28 = this.clusterMetadata.getClusterType().getValue();
                var21_29 /* !! */  = this.clusterMetadata.getAppVersion();
                var22_30 = this.clusterMetadata.getInstanceId();
                var23_31 = domainHost;
                var24_32 = currentDataDestinationConfig.getId();
                var25_33 = pixelId;
                var26_34 = tenant.getId();
                var27_35 = this.openBridgeClient;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipelineConfig;
                $continuation.L$3 = dataDestinationConfigs;
                $continuation.L$4 = var9_12;
                $continuation.L$5 = var20_28;
                $continuation.L$6 = var21_29 /* !! */ ;
                $continuation.L$7 = var22_30;
                $continuation.L$8 = var23_31;
                $continuation.L$9 = var24_32;
                $continuation.L$10 = var25_33;
                $continuation.L$11 = var26_34;
                $continuation.L$12 = var27_35;
                $continuation.Z$0 = updateOB;
                $continuation.label = 9;
                v8 = this.domainHelper.getFallbackHostDomain((Continuation)$continuation);
                if (v8 == var31_9) {
                    return var31_9;
                }
                ** GOTO lbl302
            }
            case 9: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$3 = false;
                updateOB = $continuation.Z$0;
                var27_35 = (OpenBridgeClient)$continuation.L$12;
                var26_34 = (String)$continuation.L$11;
                var25_33 = (String)$continuation.L$10;
                var24_32 = (String)$continuation.L$9;
                var23_31 = (String)$continuation.L$8;
                var22_30 = (String)$continuation.L$7;
                var21_29 /* !! */  = (String)$continuation.L$6;
                var20_28 = (String)$continuation.L$5;
                var9_12 = (Iterator<T>)$continuation.L$4;
                dataDestinationConfigs = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl302:
                // 2 sources

                var28_36 = v8;
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pipelineConfig;
                $continuation.L$3 = dataDestinationConfigs;
                $continuation.L$4 = var9_12;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.L$9 = null;
                $continuation.L$10 = null;
                $continuation.L$11 = null;
                $continuation.L$12 = null;
                $continuation.Z$0 = updateOB;
                $continuation.label = 10;
                v9 = OpenBridgeClient.DefaultImpls.onboardOpenBridgeForDestination$default((OpenBridgeClient)var27_35, (String)var26_34, (String)var25_33, (String)var24_32, (String)var23_31, (String)var22_30, (String)var21_29 /* !! */ , (String)var20_28, (String)((String)var28_36), null, (Continuation)$continuation, (int)256, null);
                if (v9 != var31_9) ** GOTO lbl134
                return var31_9;
            }
            case 10: {
                $i$f$forEach = false;
                $i$a$-forEach-CapigDataMigrationServiceImpl$restorePipeline$3 = false;
                updateOB = $continuation.Z$0;
                var9_12 = (Iterator)$continuation.L$4;
                dataDestinationConfigs = (List)$continuation.L$3;
                pipelineConfig = (PipelineConfig)$continuation.L$2;
                tenant = (com.facebook.business.cloudbridge.datamodel.tenant.Tenant)$continuation.L$1;
                this = (CapigDataMigrationServiceImpl)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v9 = $result;
                ** GOTO lbl134
            }
        }
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final DataSetType convertDataSourceToDataSetType(DataSourceType dataSourceType) {
        if (dataSourceType == DataSourceType.META_PIXEL) {
            return DataSetType.PIXEL;
        }
        if (dataSourceType == DataSourceType.ADVERTISER_HOSTED_PIXEL) {
            return DataSetType.INDEPENDENT_PIXEL;
        }
        if (dataSourceType == DataSourceType.ADVERTISER_HOSTED_SDK) {
            return DataSetType.ADVERTISER_HOSTED_SDK;
        }
        return DataSetType.UNKNOWN;
    }

    private final <T> T nullConfigMerge(T existingVal, T incomingVal) {
        T t;
        if (existingVal == null && incomingVal == null) {
            t = null;
        } else {
            t = incomingVal;
            if (t == null) {
                t = existingVal;
            }
        }
        return t;
    }

    private final boolean boolMergeConfig(boolean existingVal, boolean incomingVal) {
        return incomingVal || existingVal;
    }

    public static final /* synthetic */ Object access$restoreCAPIConfigData(CapigDataMigrationServiceImpl $this, String tenantId, CapigTenantData capigTenantData, Continuation $completion) {
        return $this.restoreCAPIConfigData(tenantId, capigTenantData, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$restoreEventBridgeData(CapigDataMigrationServiceImpl $this, String tenantId, CapigTenantData capigTenantData, Continuation $completion) {
        return $this.restoreEventBridgeData(tenantId, capigTenantData, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$getCoreTenant(CapigDataMigrationServiceImpl $this, String tenantId, Continuation $completion) {
        return $this.getCoreTenant(tenantId, (Continuation<? super Tenant>)$completion);
    }

    public static final /* synthetic */ Object access$updateNonMetaPipelineConfigs(CapigDataMigrationServiceImpl $this, com.facebook.business.cloudbridge.datamodel.tenant.Tenant tenant, List dataSourceConfig, List dataDestinationConfigs, List pipelineConfigs, Continuation $completion) {
        return $this.updateNonMetaPipelineConfigs(tenant, dataSourceConfig, dataDestinationConfigs, pipelineConfigs, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$restorePipeline(CapigDataMigrationServiceImpl $this, com.facebook.business.cloudbridge.datamodel.tenant.Tenant tenant, PipelineConfig pipelineConfig, List dataSourceConfig, List dataDestinationConfigs, boolean updateOB, Continuation $completion) {
        return $this.restorePipeline(tenant, pipelineConfig, dataSourceConfig, dataDestinationConfigs, updateOB, (Continuation<? super Unit>)$completion);
    }
}

