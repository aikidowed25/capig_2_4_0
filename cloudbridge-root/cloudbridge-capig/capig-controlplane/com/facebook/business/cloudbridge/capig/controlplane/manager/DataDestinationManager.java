/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.services.interfaces.AudienceStoreService
 *  com.facebook.business.cloudbridge.common.EntityPage
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper$OptimalAndFallbackDomain
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AudienceStorageConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.manager;

import com.facebook.business.audience.services.interfaces.AudienceStoreService;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineBasicInfoDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ApiKeyAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.BasicAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.ClientCredentialsAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.CustomHeader;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationAudienceStorageConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationCAPIConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationHttpConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.JsonWebTokenAuth;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.MetaCAPIConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManagerKt;
import com.facebook.business.cloudbridge.common.EntityPage;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.NotFoundSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AudienceStorageConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import java.io.Serializable;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00ec\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\b\n\u0002\u0010\u000b\n\u0002\b\n\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\u0018\u00002\u00020\u0001BW\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u00a2\u0006\u0002\u0010\u0016J\u001e\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u001eH\u0086@\u00a2\u0006\u0002\u0010\u001fJn\u0010 \u001a\u00020!2\u0006\u0010\"\u001a\u00020\u001c2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001c2\u0006\u0010&\u001a\u00020\u001c2\u0006\u0010'\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\b\u0010*\u001a\u0004\u0018\u00010\u001c2\b\u0010+\u001a\u0004\u0018\u00010\u001c2\b\u0010,\u001a\u0004\u0018\u00010-2\b\b\u0002\u0010.\u001a\u00020-H\u0086@\u00a2\u0006\u0002\u0010/J\u001e\u00100\u001a\u00020\u001a2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00101J\u001e\u00102\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00104J:\u00105\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001c2\b\b\u0002\u00106\u001a\u00020-2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108H\u0086@\u00a2\u0006\u0002\u0010:J \u0010;\u001a\u0004\u0018\u00010<2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00104JD\u0010=\u001a\b\u0012\u0004\u0012\u00020\u001e0>2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010?\u001a\u00020@2\b\u0010A\u001a\u0004\u0018\u00010\u001c2\b\u0010B\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010C\u001a\u0004\u0018\u00010\u001cH\u0086@\u00a2\u0006\u0002\u0010DJ\u001e\u0010E\u001a\u00020F2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00104J\u001e\u0010G\u001a\u00020\u001e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00104J\u001c\u0010H\u001a\b\u0012\u0004\u0012\u00020\u001e082\u0006\u0010\u001b\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u0010IJ8\u0010J\u001a\b\u0012\u0004\u0012\u00020!082\u0006\u0010\u001b\u001a\u00020\u001c2\b\u0010'\u001a\u0004\u0018\u00010\u001c2\u0010\b\u0002\u00107\u001a\n\u0012\u0004\u0012\u000209\u0018\u000108H\u0086@\u00a2\u0006\u0002\u0010KJ\u0018\u0010L\u001a\u0004\u0018\u00010M2\u0006\u0010N\u001a\u00020\u001eH\u0082@\u00a2\u0006\u0002\u0010OJ \u0010P\u001a\u0004\u0018\u00010\u001e2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010Q\u001a\u00020\u001cH\u0086@\u00a2\u0006\u0002\u00104J\u0010\u0010R\u001a\u00020-2\u0006\u0010S\u001a\u00020TH\u0002J0\u0010U\u001a\u00020!2\u0006\u0010N\u001a\u00020\u001e2\b\b\u0002\u00106\u001a\u00020-2\u000e\b\u0002\u0010V\u001a\b\u0012\u0004\u0012\u00020908H\u0086@\u00a2\u0006\u0002\u0010WJ&\u0010X\u001a\n\u0012\u0004\u0012\u00020Y\u0018\u0001082\u0014\u0010Z\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0018\u00010[H\u0002J&\u0010\\\u001a\u00020\u001c2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010N\u001a\u00020\u001e2\u0006\u0010]\u001a\u00020@H\u0082@\u00a2\u0006\u0002\u0010^J6\u0010_\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001c2\n\b\u0002\u0010`\u001a\u0004\u0018\u00010\u001c2\n\b\u0002\u0010a\u001a\u0004\u0018\u00010-H\u0086@\u00a2\u0006\u0002\u0010bJ&\u0010c\u001a\u00020<2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010d\u001a\u00020\u001c2\u0006\u0010]\u001a\u00020@H\u0086@\u00a2\u0006\u0002\u0010eJT\u0010f\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010g\u001a\u00020\u001c2\u0006\u0010(\u001a\u00020\u001c2\u0006\u0010)\u001a\u00020\u001c2\u0006\u0010*\u001a\u00020\u001c2\b\b\u0002\u0010h\u001a\u00020-2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u001cH\u0086@\u00a2\u0006\u0002\u0010jJ\u0086\u0001\u0010k\u001a\u00020!2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u00103\u001a\u00020\u001c2\u0006\u0010l\u001a\u00020\u001c2\u0006\u0010m\u001a\u00020n2\u0006\u0010o\u001a\u00020p2\u0006\u0010q\u001a\u00020r2\n\b\u0002\u0010s\u001a\u0004\u0018\u00010t2\n\b\u0002\u0010u\u001a\u0004\u0018\u00010v2\n\b\u0002\u0010w\u001a\u0004\u0018\u00010x2\n\b\u0002\u0010y\u001a\u0004\u0018\u00010z2\u0016\b\u0002\u0010{\u001a\u0010\u0012\u0004\u0012\u00020\u001c\u0012\u0004\u0012\u00020\u001c\u0018\u00010[H\u0086@\u00a2\u0006\u0002\u0010|J*\u0010}\u001a\u00020-2\u0006\u0010\u001b\u001a\u00020\u001c2\u0006\u0010N\u001a\u00020\u001e2\n\b\u0002\u0010i\u001a\u0004\u0018\u00010\u001cH\u0086@\u00a2\u0006\u0002\u0010~J\u0010\u0010\u007f\u001a\u00020\u001a2\u0006\u0010N\u001a\u00020\u001eH\u0002J\u0011\u0010\u0080\u0001\u001a\u00020\u001a2\u0006\u0010]\u001a\u00020@H\u0002R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0018X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0081\u0001"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "", "dataDestinationDbDao", "Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;", "openBridgeClient", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "pipelineDbDao", "Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "audienceStoreService", "Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;", "(Lcom/facebook/business/cloudbridge/dao/datadestination/DataDestinationDbDao;Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/dao/pipeline/PipelineDbDao;Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;Lcom/facebook/business/audience/services/interfaces/AudienceStoreService;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreener;)V", "logger", "Lmu/KLogger;", "createDataDestination", "", "tenantId", "", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createMetaCAPIDataDestination", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "destinationId", "tenant", "Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;", "pixelId", "destinationName", "destinationType", "accessToken", "apiVersion", "businessId", "externalId", "createOB", "", "isFirstPartyPipeline", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createOBForPixel", "(Lcom/facebook/business/cloudbridge/datamodels/tenant/Tenant;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteDataDestination", "id", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataDestination", "includeHttpDestConfig", "loadedPipelines", "", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "(Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataDestinationAudienceStorageConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationAudienceStorageConfigDTO;", "getDataDestinationByPage", "Lcom/facebook/business/cloudbridge/common/EntityPage;", "limit", "", "lastEvaluatedKey", "idFilter", "typeFilter", "(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataDestinationCAPIConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationCAPIConfigDTO;", "getDataDestinationConfig", "getDataDestinationConfigsForTenant", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDataDestinationsForTenant", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHttpConfig", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationHttpConfigDTO;", "destinationConfig", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getMetaDestinationWithDataSetId", "dataSetId", "isCustomHttpConfigDestination", "dataDestinationType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "mapConfigToDTO", "pipelineConfigs", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;ZLjava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "mapFromCustomHeadersMap", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/CustomHeader;", "customHeadersMap", "", "savedOrUpdateAudienceStore", "eventRetentionDays", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDataDestination", "name", "active", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDataDestinationAudienceStorageConfig", "destId", "(Ljava/lang/String;Ljava/lang/String;ILkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDataDestinationCapiConfig", "metaDatasetId", "updateOB", "sgwPixelId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDataDestinationHttpConfig", "endpoint", "httpMethod", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;", "authType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;", "payloadSchemaConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;", "apiKeyAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;", "basicAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;", "clientCredentialsAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;", "jsonWebTokenAuth", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/JsonWebTokenAuth;", "customHeaders", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HttpMethod;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/AuthType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CustomSchema;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ApiKeyAuth;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/BasicAuth;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/ClientCredentialsAuth;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/JsonWebTokenAuth;Ljava/util/Map;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOBIfNeeded", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "validateDestinationTypeToAudienceStore", "validateEventRetentionDays", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataDestinationManager.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataDestinationManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,774:1\n774#2:775\n865#2,2:776\n295#2,2:778\n774#2:780\n865#2,2:781\n1557#2:783\n1628#2,3:784\n774#2:788\n865#2:789\n1755#2,3:790\n866#2:793\n1557#2:794\n1628#2,2:795\n774#2:797\n865#2,2:798\n1630#2:800\n1#3:787\n126#4:801\n153#4,3:802\n*S KotlinDebug\n*F\n+ 1 DataDestinationManager.kt\ncom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager\n*L\n115#1:775\n115#1:776,2\n151#1:778,2\n172#1:780\n172#1:781,2\n175#1:783\n175#1:784,3\n619#1:788\n619#1:789\n619#1:790,3\n619#1:793\n620#1:794\n620#1:795,2\n630#1:797\n630#1:798,2\n620#1:800\n672#1:801\n672#1:802,3\n*E\n"})
public final class DataDestinationManager {
    @NotNull
    private final DataDestinationDbDao dataDestinationDbDao;
    @NotNull
    private final OpenBridgeClient openBridgeClient;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final PipelineDbDao pipelineDbDao;
    @NotNull
    private final ClusterSecretService secretService;
    @NotNull
    private final AudienceStoreService audienceStoreService;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final WebRequestScreener webRequestScreener;
    @NotNull
    private final KLogger logger;

    @Inject
    public DataDestinationManager(@NotNull DataDestinationDbDao dataDestinationDbDao, @NotNull OpenBridgeClient openBridgeClient, @NotNull DomainHelper domainHelper, @NotNull PipelineDbDao pipelineDbDao, @NotNull ClusterSecretService secretService, @NotNull AudienceStoreService audienceStoreService, @NotNull ClusterMetadata clusterMetadata, @NotNull TenantDbDao tenantDbDao, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull WebRequestScreener webRequestScreener) {
        Intrinsics.checkNotNullParameter((Object)dataDestinationDbDao, (String)"dataDestinationDbDao");
        Intrinsics.checkNotNullParameter((Object)openBridgeClient, (String)"openBridgeClient");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)pipelineDbDao, (String)"pipelineDbDao");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        Intrinsics.checkNotNullParameter((Object)audienceStoreService, (String)"audienceStoreService");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        this.dataDestinationDbDao = dataDestinationDbDao;
        this.openBridgeClient = openBridgeClient;
        this.domainHelper = domainHelper;
        this.pipelineDbDao = pipelineDbDao;
        this.secretService = secretService;
        this.audienceStoreService = audienceStoreService;
        this.clusterMetadata = clusterMetadata;
        this.tenantDbDao = tenantDbDao;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.webRequestScreener = webRequestScreener;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataDestination(@NotNull String var1_1, @NotNull String var2_2, boolean var3_3, @Nullable List<PipelineConfig> var4_4, @NotNull Continuation<? super DataDestinationDTO> $completion) {
        if (!($completion instanceof getDataDestination.1)) ** GOTO lbl-1000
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataDestination(null, null, false, null, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = loadedPipelines;
                $continuation.Z$0 = includeHttpDestConfig;
                $continuation.label = 1;
                v0 = this.getDataDestinationConfig(tenantId, (String)id, (Continuation<? super DataDestinationConfig>)$continuation);
                if (v0 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                includeHttpDestConfig = $continuation.Z$0;
                loadedPipelines = (List)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                destinationConfig = (DataDestinationConfig)v0;
                v1 = loadedPipelines;
                if (v1 != null) ** GOTO lbl47
                $continuation.L$0 = this;
                $continuation.L$1 = destinationConfig;
                $continuation.L$2 = null;
                $continuation.Z$0 = includeHttpDestConfig;
                $continuation.label = 2;
                v2 = this.pipelineDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v2 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl46
            }
            case 2: {
                includeHttpDestConfig = $continuation.Z$0;
                destinationConfig = (DataDestinationConfig)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                v1 = (List)v2;
lbl47:
                // 2 sources

                pipelineConfigs = v1;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 3;
                v3 = this.mapConfigToDTO(destinationConfig, includeHttpDestConfig != false, pipelineConfigs, (Continuation<? super DataDestinationDTO>)$continuation);
                if (v3 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl59
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl59:
                // 2 sources

                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getDataDestination$default(DataDestinationManager dataDestinationManager, String string, String string2, boolean bl, List list, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        if ((n & 8) != 0) {
            list = null;
        }
        return dataDestinationManager.getDataDestination(string, string2, bl, list, (Continuation<? super DataDestinationDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataDestinationConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DataDestinationConfig> $completion) {
        if (!($completion instanceof getDataDestinationConfig.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataDestinationConfig(null, null, (Continuation<? super DataDestinationConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.dataDestinationDbDao.getById((String)tenantId, (String)id, (Continuation)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @Nullable
    public final Object getDataDestinationConfigsForTenant(@NotNull String tenantId, @NotNull Continuation<? super List<DataDestinationConfig>> $completion) {
        return this.dataDestinationDbDao.getAllForTenant(tenantId, $completion);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataDestinationCAPIConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DataDestinationCAPIConfigDTO> $completion) {
        if (!($completion instanceof getDataDestinationCAPIConfig.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataDestinationCAPIConfig(null, null, (Continuation<? super DataDestinationCAPIConfigDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.getDataDestinationConfig((String)tenantId, (String)id, (Continuation<? super DataDestinationConfig>)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                destinationConfig = (DataDestinationConfig)v0;
                v1 = customConfig = (MetaCAPIConfig)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                v2 = customConfig;
                return new DataDestinationCAPIConfigDTO(v1 != null ? v1.getDestinationId() : null, v2 != null ? v2.getBusinessId() : null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataDestinationByPage(@NotNull String var1_1, int var2_2, @Nullable String var3_3, @Nullable String var4_4, @Nullable String var5_5, @NotNull Continuation<? super EntityPage<DataDestinationConfig>> $completion) {
        if (!($completion instanceof getDataDestinationByPage.1)) ** GOTO lbl-1000
        var19_7 = $completion;
        if ((var19_7.label & -2147483648) != 0) {
            var19_7.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataDestinationByPage(null, 0, null, null, null, (Continuation<? super EntityPage<DataDestinationConfig>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = typeFilter;
                $continuation.label = 1;
                v0 = this.dataDestinationDbDao.getByPageForTenant((String)tenantId, (int)limit, (String)lastEvaluatedKey, (String)idFilter, (Continuation)$continuation);
                if (v0 == var20_9) {
                    return var20_9;
                }
                ** GOTO lbl22
            }
            case 1: {
                typeFilter = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                dataDestinationPaginated = (EntityPage)v0;
                if (typeFilter != null) {
                    $this$filter$iv = dataDestinationPaginated.getItems();
                    $i$f$filter = false;
                    var11_13 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        it = (DataDestinationConfig)element$iv$iv;
                        $i$a$-filter-DataDestinationManager$getDataDestinationByPage$filteredItems$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getType(), (Object)typeFilter)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    filteredItems = (List)destination$iv$iv;
                    return new EntityPage(filteredItems, dataDestinationPaginated.getLastEvaluatedKey());
                }
                return dataDestinationPaginated;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getDataDestinationByPage$default(DataDestinationManager dataDestinationManager, String string, int n, String string2, String string3, String string4, Continuation continuation, int n2, Object object) {
        if ((n2 & 0x10) != 0) {
            string4 = null;
        }
        return dataDestinationManager.getDataDestinationByPage(string, n, string2, string3, string4, (Continuation<? super EntityPage<DataDestinationConfig>>)continuation);
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    @Nullable
    public final Object getDataDestinationAudienceStorageConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DataDestinationAudienceStorageConfigDTO> $completion) {
        if (!($completion instanceof getDataDestinationAudienceStorageConfig.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataDestinationAudienceStorageConfig(null, null, (Continuation<? super DataDestinationAudienceStorageConfigDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = id;
                $continuation.label = 1;
                v0 = this.getDataDestinationConfig((String)tenantId, id, (Continuation<? super DataDestinationConfig>)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl24
            }
            case 1: {
                id = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                destinationConfig = (DataDestinationConfig)v0;
                this.validateDestinationTypeToAudienceStore(destinationConfig);
                customConfig = (AudienceStorageConfig)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)AudienceStorageConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(AudienceStorageConfig.class));
                v1 /* !! */  = customConfig;
                if (v1 /* !! */  == null || (v1 /* !! */  = v1 /* !! */ .getStoreId()) == null) {
                    return null;
                }
                storeId /* !! */  = v1 /* !! */ ;
                v2 = this.audienceStoreService.getStoreById((String)storeId /* !! */ );
                if (v2 == null) {
                    return null;
                }
                storeVO = v2;
                return DataDestinationAudienceStorageConfigDTO.Companion.create(id, storeVO.getId(), (int)storeVO.getRetention());
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getMetaDestinationWithDataSetId(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super DataDestinationConfig> $completion) {
        if (!($completion instanceof getMetaDestinationWithDataSetId.1)) ** GOTO lbl-1000
        var14_4 = $completion;
        if ((var14_4.label & -2147483648) != 0) {
            var14_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getMetaDestinationWithDataSetId(null, null, (Continuation<? super DataDestinationConfig>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = dataSetId;
                $continuation.label = 1;
                v0 = this.dataDestinationDbDao.getAllForTenant((String)tenantId, (Continuation)$continuation);
                if (v0 == var15_6) {
                    return var15_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                dataSetId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                destinationConfigs = (List)v0;
                $this$firstOrNull$iv = destinationConfigs;
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    config = (DataDestinationConfig)element$iv;
                    $i$a$-firstOrNull-DataDestinationManager$getMetaDestinationWithDataSetId$selectedDest$1 = false;
                    v1 = Intrinsics.areEqual((Object)config.getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString()) && Intrinsics.areEqual((Object)((var12_14 = (MetaCAPIConfig)ConversionKt.readConfig((Map)config.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class))) != null ? var12_14.getDestinationId() : null), (Object)dataSetId);
                    if (!v1) continue;
                    v2 = element$iv;
                    ** GOTO lbl33
                }
                v2 = null;
lbl33:
                // 2 sources

                selectedDest = v2;
                return selectedDest;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getDataDestinationsForTenant(@NotNull String var1_1, @Nullable String var2_2, @Nullable List<PipelineConfig> var3_3, @NotNull Continuation<? super List<DataDestinationDTO>> $completion) {
        if (!($completion instanceof getDataDestinationsForTenant.1)) ** GOTO lbl-1000
        var19_5 = $completion;
        if ((var19_5.label & -2147483648) != 0) {
            var19_5.label -= -2147483648;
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
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getDataDestinationsForTenant(null, null, null, (Continuation<? super List<DataDestinationDTO>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var20_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = destinationType;
                $continuation.L$3 = loadedPipelines;
                $continuation.label = 1;
                v0 = this.dataDestinationDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v0 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                loadedPipelines = (List)$continuation.L$3;
                destinationType = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                destinationConfigs = (List)v0;
                v1 = loadedPipelines;
                if (v1 != null) ** GOTO lbl47
                $continuation.L$0 = this;
                $continuation.L$1 = destinationType;
                $continuation.L$2 = destinationConfigs;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v2 = this.pipelineDbDao.getAllForTenant(tenantId, (Continuation)$continuation);
                if (v2 == var20_7) {
                    return var20_7;
                }
                ** GOTO lbl46
            }
            case 2: {
                destinationConfigs = (List)$continuation.L$2;
                destinationType = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl46:
                // 2 sources

                v1 = (List)v2;
lbl47:
                // 2 sources

                pipelineConfigs = v1;
                filteredDestinationConfigs = destinationConfigs;
                if (destinationType != null) {
                    $this$filter$iv = destinationConfigs;
                    $i$f$filter = false;
                    var10_13 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        config = (DataDestinationConfig)element$iv$iv;
                        $i$a$-filter-DataDestinationManager$getDataDestinationsForTenant$2 = false;
                        if (!Intrinsics.areEqual((Object)config.getType(), (Object)destinationType)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    filteredDestinationConfigs = (List)destination$iv$iv;
                }
                $this$map$iv = filteredDestinationConfigs;
                $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var13_16 = $this$mapTo$iv$iv.iterator();
lbl69:
                // 2 sources

                while (var13_16.hasNext()) {
                    item$iv$iv = var13_16.next();
                    config = (DataDestinationConfig)item$iv$iv;
                    var17_20 = destination$iv$iv;
                    $i$a$-map-DataDestinationManager$getDataDestinationsForTenant$3 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = pipelineConfigs;
                    $continuation.L$2 = destination$iv$iv;
                    $continuation.L$3 = var13_16;
                    $continuation.L$4 = var17_20;
                    $continuation.label = 3;
                    v3 = this.mapConfigToDTO((DataDestinationConfig)it, false, pipelineConfigs, (Continuation<? super DataDestinationDTO>)$continuation);
                    if (v3 == var20_7) {
                        return var20_7;
                    }
                    ** GOTO lbl96
                }
                break;
            }
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-DataDestinationManager$getDataDestinationsForTenant$3 = false;
                var17_20 = (Collection)$continuation.L$4;
                var13_16 = (Iterator<T>)$continuation.L$3;
                destination$iv$iv = (Collection)$continuation.L$2;
                pipelineConfigs = (List)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl96:
                // 2 sources

                var17_20.add((DataDestinationDTO)v3);
                ** GOTO lbl69
            }
        }
        return (List)destination$iv$iv;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object getDataDestinationsForTenant$default(DataDestinationManager dataDestinationManager, String string, String string2, List list, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            list = null;
        }
        return dataDestinationManager.getDataDestinationsForTenant(string, string2, list, (Continuation<? super List<DataDestinationDTO>>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createDataDestination(@NotNull String var1_1, @NotNull DataDestinationConfig var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createDataDestination.1)) ** GOTO lbl-1000
        var5_4 = $completion;
        if ((var5_4.label & -2147483648) != 0) {
            var5_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createDataDestination(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var6_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = config;
                $continuation.label = 1;
                v0 = this.dataDestinationDbDao.insert(tenantId, config, (Continuation)$continuation);
                if (v0 == var6_6) {
                    return var6_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                config = (DataDestinationConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                this.logger.info("Created destination id: " + config.getId() + " with type: " + config.getType() + " on tenant: " + tenantId);
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object createMetaCAPIDataDestination(@NotNull String var1_1, @NotNull Tenant var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, @NotNull String var7_7, @Nullable String var8_8, @Nullable String var9_9, @Nullable Boolean var10_10, boolean var11_11, @NotNull Continuation<? super DataDestinationDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [10[CASE], 5[SWITCH]], but top level block is 3[TRYBLOCK]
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

    public static /* synthetic */ Object createMetaCAPIDataDestination$default(DataDestinationManager dataDestinationManager, String string, Tenant tenant, String string2, String string3, String string4, String string5, String string6, String string7, String string8, Boolean bl, boolean bl2, Continuation continuation, int n, Object object) {
        if ((n & 0x400) != 0) {
            bl2 = false;
        }
        return dataDestinationManager.createMetaCAPIDataDestination(string, tenant, string2, string3, string4, string5, string6, string7, string8, bl, bl2, (Continuation<? super DataDestinationDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createOBForPixel(@NotNull Tenant var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof createOBForPixel.1)) ** GOTO lbl-1000
        var9_4 = $completion;
        if ((var9_4.label & -2147483648) != 0) {
            var9_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createOBForPixel(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenant;
                $continuation.L$2 = pixelId;
                $continuation.label = 1;
                v0 = this.domainHelper.getOptimalAndFallbackDomain(tenant, (Continuation)$continuation);
                if (v0 == var10_6) {
                    return var10_6;
                }
                ** GOTO lbl26
            }
            case 1: {
                pixelId = (String)$continuation.L$2;
                tenant = (Tenant)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl26:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v0;
                endpoint = "https://" + optimalAndFallbackDomain.getOptimalDomain();
                fallbackDomain = "https://" + optimalAndFallbackDomain.getFallbackDomain();
                var7_10 = tenant.getId();
                Intrinsics.checkNotNullExpressionValue((Object)var7_10, (String)"getId(...)");
                $continuation.L$0 = pixelId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v1 = this.openBridgeClient.onboardOpenBridgeForPixel(var7_10, pixelId, endpoint, this.clusterMetadata.getInstanceId(), this.clusterMetadata.getAppVersion(), this.clusterMetadata.getClusterType().getValue(), fallbackDomain, (Continuation)$continuation);
                ** if (v1 != var10_6) goto lbl40
lbl39:
                // 1 sources

                return var10_6;
lbl40:
                // 1 sources

                ** GOTO lbl50
            }
            case 2: {
                pixelId = (String)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v1 = $result;
                }
                catch (Exception e) {
                    throw new BadRequestSGException("Cannot onboard OpenBridge for pixel " + pixelId + " due to " + e.getMessage() + ".", null, 2, null);
                }
lbl50:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object deleteDataDestination(@NotNull String var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof deleteDataDestination.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.deleteDataDestination(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var4_7 = this;
                $this$deleteDataDestination_u24lambda_u245 = var4_7;
                $i$a$-runCatching-DataDestinationManager$deleteDataDestination$2 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = id;
                $continuation.L$3 = $this$deleteDataDestination_u24lambda_u245;
                $continuation.label = 1;
                v0 = $this$deleteDataDestination_u24lambda_u245.getDataDestinationConfig(tenantId, id, (Continuation<? super DataDestinationConfig>)$continuation);
                ** if (v0 != var11_6) goto lbl26
lbl25:
                // 1 sources

                return var11_6;
lbl26:
                // 1 sources

                ** GOTO lbl37
            }
            case 1: {
                $i$a$-runCatching-DataDestinationManager$deleteDataDestination$2 = false;
                $this$deleteDataDestination_u24lambda_u245 = (DataDestinationManager)$continuation.L$3;
                id = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl37:
                // 2 sources

                v1 = (var7_12 = (MetaCAPIConfig)ConversionKt.readConfig((Map)((DataDestinationConfig)v0).getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class))) != null ? var7_12.getDestinationId() : null;
                Intrinsics.checkNotNull((Object)v1);
                dataSetId = v1;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = id;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v2 = $this$deleteDataDestination_u24lambda_u245.openBridgeClient.offboardOpenBridgeForDestination(tenantId, dataSetId, id, $this$deleteDataDestination_u24lambda_u245.clusterMetadata.getInstanceId(), (Continuation)$continuation);
                ** if (v2 != var11_6) goto lbl48
lbl47:
                // 1 sources

                return var11_6;
lbl48:
                // 1 sources

                ** GOTO lbl59
            }
            case 2: {
                $i$a$-runCatching-DataDestinationManager$deleteDataDestination$2 = false;
                id = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl59:
                    // 2 sources

                    var5_8 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)((Boolean)v2)));
                }
                catch (Throwable var6_11) {
                    var5_8 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var6_11));
                }
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v3 = this.dataDestinationDbDao.delete(tenantId, id, (Continuation)$continuation);
                if (v3 == var11_6) {
                    return var11_6;
                }
                ** GOTO lbl76
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl76:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateDataDestination(@NotNull String var1_1, @NotNull String var2_2, @Nullable String var3_3, @Nullable Boolean var4_4, @NotNull Continuation<? super DataDestinationDTO> $completion) {
        if (!($completion instanceof updateDataDestination.1)) ** GOTO lbl-1000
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
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateDataDestination(null, null, null, null, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var10_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = name;
                $continuation.L$3 = active;
                $continuation.label = 1;
                v0 = this.getDataDestinationConfig(tenantId, (String)id, (Continuation<? super DataDestinationConfig>)$continuation);
                if (v0 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl28
            }
            case 1: {
                active = (Boolean)$continuation.L$3;
                name = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                destinationConfig = (DataDestinationConfig)v0;
                var7_10 = name;
                if (!(var7_10 == null || var7_10.length() == 0)) {
                    destinationConfig.setName(name);
                }
                if (active != null) {
                    destinationConfig.setEnabled(active.booleanValue());
                }
                $continuation.L$0 = this;
                $continuation.L$1 = destinationConfig;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 2;
                v1 = this.dataDestinationDbDao.update(tenantId, destinationConfig, (Continuation)$continuation);
                if (v1 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl48
            }
            case 2: {
                destinationConfig = (DataDestinationConfig)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl48:
                // 2 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.label = 3;
                v2 = DataDestinationManager.mapConfigToDTO$default(this, destinationConfig, false, null, (Continuation)$continuation, 6, null);
                if (v2 == var10_8) {
                    return var10_8;
                }
                ** GOTO lbl58
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl58:
                // 2 sources

                return v2;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object updateDataDestination$default(DataDestinationManager dataDestinationManager, String string, String string2, String string3, Boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            bl = null;
        }
        return dataDestinationManager.updateDataDestination(string, string2, string3, bl, (Continuation<? super DataDestinationDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateDataDestinationCapiConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull String var4_4, @NotNull String var5_5, @NotNull String var6_6, boolean var7_7, @Nullable String var8_8, @NotNull Continuation<? super DataDestinationDTO> $completion) {
        if (!($completion instanceof updateDataDestinationCapiConfig.1)) ** GOTO lbl-1000
        var17_10 = $completion;
        if ((var17_10.label & -2147483648) != 0) {
            var17_10.label -= -2147483648;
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateDataDestinationCapiConfig(null, null, null, null, null, null, false, null, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = metaDatasetId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = sgwPixelId;
                $continuation.Z$0 = updateOB;
                $continuation.label = 1;
                v0 = this.getDataDestinationConfig(tenantId, (String)id, (Continuation<? super DataDestinationConfig>)$continuation);
                if (v0 == var18_12) {
                    return var18_12;
                }
                ** GOTO lbl36
            }
            case 1: {
                updateOB = $continuation.Z$0;
                sgwPixelId = (String)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                v1 = storedMetaDestinationId = (var12_14 = (MetaCAPIConfig)ConversionKt.readConfig((Map)(destinationConfig = (DataDestinationConfig)v0).getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class))) != null ? var12_14.getDestinationId() : null;
                if (storedMetaDestinationId != null && !Intrinsics.areEqual((Object)storedMetaDestinationId, (Object)metaDatasetId)) {
                    this.logger.error((Function0)new Function0<Object>(metaDatasetId, storedMetaDestinationId){
                        final /* synthetic */ String $metaDatasetId;
                        final /* synthetic */ String $storedMetaDestinationId;
                        {
                            this.$metaDatasetId = $metaDatasetId;
                            this.$storedMetaDestinationId = $storedMetaDestinationId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Cannot refresh destination due to pixel id mismatch [input: " + this.$metaDatasetId + ", target: " + this.$storedMetaDestinationId + "]";
                        }
                    });
                    throw new NotFoundSGException("DataSet " + metaDatasetId + " is not the destination to refresh", null, 2, null);
                }
                it = var13_16 = (Map)new LinkedHashMap<K, V>();
                $i$a$-also-DataDestinationManager$updateDataDestinationCapiConfig$capiCustomConfig$1 = false;
                ConversionKt.writeConfig((Map)it, (String)MetaCAPIConfig.Companion.getKey(), (Object)new MetaCAPIConfig(accessToken, metaDatasetId, apiVersion, businessId, null, 16, null));
                capiCustomConfig = var13_16;
                destinationConfig.setCustomConfigs((Map)capiCustomConfig);
                this.logger.info((Function0)new Function0<Object>(metaDatasetId){
                    final /* synthetic */ String $metaDatasetId;
                    {
                        this.$metaDatasetId = $metaDatasetId;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Data destination " + this.$metaDatasetId + " accessToken refreshed";
                    }
                });
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sgwPixelId;
                $continuation.L$3 = destinationConfig;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.Z$0 = updateOB;
                $continuation.label = 2;
                v2 = this.dataDestinationDbDao.update(tenantId, destinationConfig, (Continuation)$continuation);
                if (v2 == var18_12) {
                    return var18_12;
                }
                ** GOTO lbl68
            }
            case 2: {
                updateOB = $continuation.Z$0;
                destinationConfig = (DataDestinationConfig)$continuation.L$3;
                sgwPixelId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl68:
                // 2 sources

                if (!updateOB) ** GOTO lbl96
                var12_14 = destinationConfig;
                $i$a$-runCatching-DataDestinationManager$updateDataDestinationCapiConfig$4 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = destinationConfig;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 3;
                v3 = this.updateOBIfNeeded(tenantId, destinationConfig, sgwPixelId, (Continuation<? super Boolean>)$continuation);
                ** if (v3 != var18_12) goto lbl82
lbl81:
                // 1 sources

                return var18_12;
lbl82:
                // 1 sources

                ** GOTO lbl91
            }
            case 3: {
                $i$a$-runCatching-DataDestinationManager$updateDataDestinationCapiConfig$4 = false;
                destinationConfig = (DataDestinationConfig)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl91:
                    // 2 sources

                    var13_16 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)((Boolean)v3)));
                }
                catch (Throwable var14_20) {
                    var13_16 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var14_20));
                }
lbl96:
                // 3 sources

                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v4 = DataDestinationManager.mapConfigToDTO$default(this, destinationConfig, false, null, (Continuation)$continuation, 6, null);
                if (v4 == var18_12) {
                    return var18_12;
                }
                ** GOTO lbl108
            }
            case 4: {
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl108:
                // 2 sources

                return v4;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object updateDataDestinationCapiConfig$default(DataDestinationManager dataDestinationManager, String string, String string2, String string3, String string4, String string5, String string6, boolean bl, String string7, Continuation continuation, int n, Object object) {
        if ((n & 0x40) != 0) {
            bl = false;
        }
        if ((n & 0x80) != 0) {
            string7 = null;
        }
        return dataDestinationManager.updateDataDestinationCapiConfig(string, string2, string3, string4, string5, string6, bl, string7, (Continuation<? super DataDestinationDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateDataDestinationAudienceStorageConfig(@NotNull String var1_1, @NotNull String var2_2, int var3_3, @NotNull Continuation<? super DataDestinationAudienceStorageConfigDTO> $completion) {
        if (!($completion instanceof updateDataDestinationAudienceStorageConfig.1)) ** GOTO lbl-1000
        var8_5 = $completion;
        if ((var8_5.label & -2147483648) != 0) {
            var8_5.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                int I$0;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateDataDestinationAudienceStorageConfig(null, null, 0, (Continuation<? super DataDestinationAudienceStorageConfigDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var9_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                this.validateEventRetentionDays(eventRetentionDays);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = destId;
                $continuation.I$0 = eventRetentionDays;
                $continuation.label = 1;
                v0 = this.getDataDestinationConfig(tenantId, destId, (Continuation<? super DataDestinationConfig>)$continuation);
                if (v0 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl29
            }
            case 1: {
                eventRetentionDays = $continuation.I$0;
                destId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                destinationConfig = (DataDestinationConfig)v0;
                this.validateDestinationTypeToAudienceStore(destinationConfig);
                $continuation.L$0 = destId;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.I$0 = eventRetentionDays;
                $continuation.label = 2;
                v1 = this.savedOrUpdateAudienceStore(tenantId, destinationConfig, eventRetentionDays, (Continuation<? super String>)$continuation);
                if (v1 == var9_7) {
                    return var9_7;
                }
                ** GOTO lbl45
            }
            case 2: {
                eventRetentionDays = $continuation.I$0;
                destId = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl45:
                // 2 sources

                storeId = (String)v1;
                return DataDestinationAudienceStorageConfigDTO.Companion.create(destId, storeId, eventRetentionDays);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     * Could not resolve type clashes
     */
    private final Object savedOrUpdateAudienceStore(String var1_1, DataDestinationConfig var2_2, int var3_3, Continuation<? super String> $completion) {
        block7: {
            if (!($completion instanceof savedOrUpdateAudienceStore.1)) ** GOTO lbl-1000
            var12_5 = $completion;
            if ((var12_5.label & -2147483648) != 0) {
                var12_5.label -= -2147483648;
            } else lbl-1000:
            // 2 sources

            {
                $continuation = new ContinuationImpl(this, $completion){
                    Object L$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ DataDestinationManager this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DataDestinationManager.access$savedOrUpdateAudienceStore(this.this$0, null, null, 0, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    var6_8 /* !! */  = (AudienceStorageConfig)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)AudienceStorageConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(AudienceStorageConfig.class));
                    storeId = var6_8 /* !! */  != null ? var6_8 /* !! */ .getStoreId() : null;
                    var6_8 /* !! */  = storeId;
                    if (!(var6_8 /* !! */  == null || StringsKt.isBlank((CharSequence)var6_8 /* !! */ ) != false)) break;
                    storeId = this.audienceStoreService.createStore((String)tenantId, destinationConfig.getId(), destinationConfig.getName(), (long)eventRetentionDays).getId();
                    audienceStorageConfig = new AudienceStorageConfig(storeId);
                    var8_11 = var7_10 = (Map)new LinkedHashMap<K, V>();
                    var10_12 = destinationConfig;
                    $i$a$-also-DataDestinationManager$savedOrUpdateAudienceStore$2 = false;
                    ConversionKt.writeConfig((Map)it, (String)AudienceStorageConfig.Companion.getKey(), (Object)audienceStorageConfig);
                    var10_12.setCustomConfigs(var7_10);
                    $continuation.L$0 = storeId;
                    $continuation.label = 1;
                    v0 = this.dataDestinationDbDao.update((String)tenantId, (DataDestinationConfig)destinationConfig, (Continuation)$continuation);
                    if (v0 == var13_7) {
                        return var13_7;
                    }
                    break block7;
                }
                case 1: {
                    storeId = (String)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
                    break block7;
                }
            }
            this.audienceStoreService.updateStore(storeId, destinationConfig.getName(), Boxing.boxLong((long)((long)eventRetentionDays)));
        }
        return storeId;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final void validateEventRetentionDays(int eventRetentionDays) {
        if (!DataDestinationManagerKt.access$getValidEventRetentionDays$p().contains(eventRetentionDays)) {
            throw new BadRequestSGException("Invalid event retention days received " + eventRetentionDays + ". The acceptable values are " + CollectionsKt.joinToString$default((Iterable)DataDestinationManagerKt.access$getValidEventRetentionDays$p(), (CharSequence)", ", null, null, (int)0, null, null, (int)62, null) + ".", null, 2, null);
        }
    }

    private final void validateDestinationTypeToAudienceStore(DataDestinationConfig destinationConfig) {
        if (!Intrinsics.areEqual((Object)destinationConfig.getType(), (Object)DataDestinationType.AUDIENCE_STORAGE.toString())) {
            throw new BadRequestSGException("Cannot configure this data destination because it's not an Audience Store", null, 2, null);
        }
    }

    /*
     * Exception decompiling
     */
    @Nullable
    public final Object updateDataDestinationHttpConfig(@NotNull String var1_1, @NotNull String var2_2, @NotNull String var3_3, @NotNull HttpMethod var4_4, @NotNull AuthType var5_5, @NotNull CustomSchema var6_6, @Nullable ApiKeyAuth var7_7, @Nullable BasicAuth var8_8, @Nullable ClientCredentialsAuth var9_9, @Nullable JsonWebTokenAuth var10_10, @Nullable Map<String, String> var11_11, @NotNull Continuation<? super DataDestinationDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Extractable last case doesn't follow previous, and can't clone.
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.examineSwitchContiguity(SwitchReplacer.java:611)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.op3rewriters.SwitchReplacer.replaceRawSwitches(SwitchReplacer.java:94)
         *     at org.benf.cfr.reader.bytecode.CodeAnalyser.getAnalysisInner(CodeAnalyser.java:517)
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

    public static /* synthetic */ Object updateDataDestinationHttpConfig$default(DataDestinationManager dataDestinationManager, String string, String string2, String string3, HttpMethod httpMethod, AuthType authType, CustomSchema customSchema, ApiKeyAuth apiKeyAuth, BasicAuth basicAuth, ClientCredentialsAuth clientCredentialsAuth, JsonWebTokenAuth jsonWebTokenAuth, Map map, Continuation continuation, int n, Object object) {
        if ((n & 0x40) != 0) {
            apiKeyAuth = null;
        }
        if ((n & 0x80) != 0) {
            basicAuth = null;
        }
        if ((n & 0x100) != 0) {
            clientCredentialsAuth = null;
        }
        if ((n & 0x200) != 0) {
            jsonWebTokenAuth = null;
        }
        if ((n & 0x400) != 0) {
            map = null;
        }
        return dataDestinationManager.updateDataDestinationHttpConfig(string, string2, string3, httpMethod, authType, customSchema, apiKeyAuth, basicAuth, clientCredentialsAuth, jsonWebTokenAuth, map, (Continuation<? super DataDestinationDTO>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateOBIfNeeded(@NotNull String var1_1, @NotNull DataDestinationConfig var2_2, @Nullable String var3_3, @NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof updateOBIfNeeded.1)) ** GOTO lbl-1000
        var17_5 = $completion;
        if ((var17_5.label & -2147483648) != 0) {
            var17_5.label -= -2147483648;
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
                final /* synthetic */ DataDestinationManager this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateOBIfNeeded(null, null, null, (Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                capiConfig = (MetaCAPIConfig)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                if (!Intrinsics.areEqual((Object)destinationConfig.getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString()) || capiConfig == null) {
                    return Boxing.boxBoolean((boolean)false);
                }
                var15_9 = this.domainHelper;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = destinationConfig;
                $continuation.L$3 = sgwPixelId;
                $continuation.L$4 = capiConfig;
                $continuation.L$5 = var15_9;
                $continuation.label = 1;
                v0 = this.tenantDbDao.getById((Serializable)tenantId, (Continuation)$continuation);
                if (v0 == var18_7) {
                    return var18_7;
                }
                ** GOTO lbl36
            }
            case 1: {
                var15_9 = (DomainHelper)$continuation.L$5;
                capiConfig = (MetaCAPIConfig)$continuation.L$4;
                sgwPixelId = (String)$continuation.L$3;
                destinationConfig = (DataDestinationConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl36:
                // 2 sources

                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = destinationConfig;
                $continuation.L$3 = sgwPixelId;
                $continuation.L$4 = capiConfig;
                $continuation.L$5 = null;
                $continuation.label = 2;
                v1 = var15_9.getOptimalAndFallbackDomain((Tenant)v0, (Continuation)$continuation);
                if (v1 == var18_7) {
                    return var18_7;
                }
                ** GOTO lbl55
            }
            case 2: {
                capiConfig = (MetaCAPIConfig)$continuation.L$4;
                sgwPixelId = (String)$continuation.L$3;
                destinationConfig = (DataDestinationConfig)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationManager)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl55:
                // 2 sources

                optimalAndFallbackDomain = (DomainHelper.OptimalAndFallbackDomain)v1;
                endpoint = "https://" + optimalAndFallbackDomain.getOptimalDomain();
                fallbackDomain = "https://" + optimalAndFallbackDomain.getFallbackDomain();
                var9_13 = this.openBridgeClient;
                v2 = capiConfig.getDestinationId();
                Intrinsics.checkNotNull((Object)v2);
                var10_14 = v2;
                var11_15 = this.clusterMetadata.getInstanceId();
                var12_16 = this.clusterMetadata.getAppVersion();
                var13_17 = this.clusterMetadata.getClusterType().getValue();
                var14_18 = destinationConfig.getId();
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v3 = var9_13.onboardOpenBridgeForDestination(var1_1, var10_14, var14_18, endpoint, var11_15, var12_16, var13_17, fallbackDomain, sgwPixelId, (Continuation)$continuation);
                if (v3 == var18_7) {
                    return var18_7;
                }
                ** GOTO lbl79
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl79:
                // 2 sources

                return v3;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object updateOBIfNeeded$default(DataDestinationManager dataDestinationManager, String string, DataDestinationConfig dataDestinationConfig, String string2, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            string2 = null;
        }
        return dataDestinationManager.updateOBIfNeeded(string, dataDestinationConfig, string2, (Continuation<? super Boolean>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object mapConfigToDTO(@NotNull DataDestinationConfig var1_1, boolean var2_2, @NotNull List<PipelineConfig> var3_3, @NotNull Continuation<? super DataDestinationDTO> $completion) {
        block19: {
            block18: {
                if (!($completion instanceof mapConfigToDTO.1)) ** GOTO lbl-1000
                var28_5 = $completion;
                if ((var28_5.label & -2147483648) != 0) {
                    var28_5.label -= -2147483648;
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
                        final /* synthetic */ DataDestinationManager this$0;
                        int label;
                        {
                            this.this$0 = this$0;
                            super($completion);
                        }

                        @Nullable
                        public final Object invokeSuspend(@NotNull Object $result) {
                            this.result = $result;
                            this.label |= Integer.MIN_VALUE;
                            return this.this$0.mapConfigToDTO(null, false, null, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                        }
                    };
                }
                $result = $continuation.result;
                var29_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch ($continuation.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)$result);
                        $this$filter$iv = (Iterable)pipelineConfigs;
                        $i$f$filter = false;
                        var8_11 = $this$filter$iv;
                        destination$iv$iv = new ArrayList<E>();
                        $i$f$filterTo = false;
                        for (E element$iv$iv : $this$filterTo$iv$iv) {
                            it = (PipelineConfig)element$iv$iv;
                            $i$a$-filter-DataDestinationManager$mapConfigToDTO$associatedPipelines$1 = false;
                            $this$any$iv = it.getDestinationConfig();
                            $i$f$any = false;
                            if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl25
                            v0 = false;
                            ** GOTO lbl33
lbl25:
                            // 2 sources

                            for (T element$iv : $this$any$iv) {
                                dest = (DestinationConfig)element$iv;
                                $i$a$-any-DataDestinationManager$mapConfigToDTO$associatedPipelines$1$1 = false;
                                if (!Intrinsics.areEqual((Object)dest.getId(), (Object)destinationConfig.getId())) continue;
                                v0 = true;
                                ** GOTO lbl33
                            }
                            v0 = false;
lbl33:
                            // 3 sources

                            if (!v0) continue;
                            destination$iv$iv.add(element$iv$iv);
                        }
                        $this$map$iv = (List)destination$iv$iv;
                        $i$f$map = false;
                        $this$filterTo$iv$iv = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                        $i$f$mapTo = false;
                        var11_16 = $this$mapTo$iv$iv.iterator();
lbl43:
                        // 2 sources

                        while (var11_16.hasNext()) {
                            item$iv$iv = var11_16.next();
                            it = (PipelineConfig)item$iv$iv;
                            var26_33 = destination$iv$iv;
                            $i$a$-map-DataDestinationManager$mapConfigToDTO$associatedPipelines$2 = false;
                            $continuation.L$0 = this;
                            $continuation.L$1 = destinationConfig;
                            $continuation.L$2 = destination$iv$iv;
                            $continuation.L$3 = var11_16;
                            $continuation.L$4 = pipelineConfig;
                            $continuation.L$5 = var26_33;
                            $continuation.Z$0 = includeHttpDestConfig;
                            $continuation.label = 1;
                            v1 = this.ahpConfigFeatures.isCapigDeprecated((Continuation)$continuation);
                            if (v1 == var29_7) {
                                return var29_7;
                            }
                            ** GOTO lbl74
                        }
                        break;
                    }
                    case 1: {
                        $i$f$map = false;
                        $i$f$mapTo = false;
                        $i$a$-map-DataDestinationManager$mapConfigToDTO$associatedPipelines$2 = false;
                        includeHttpDestConfig = $continuation.Z$0;
                        var26_33 = (Collection)$continuation.L$5;
                        pipelineConfig = (PipelineConfig)$continuation.L$4;
                        var11_16 = (Iterator)$continuation.L$3;
                        destination$iv$iv = (Collection)$continuation.L$2;
                        destinationConfig = (DataDestinationConfig)$continuation.L$1;
                        this = (DataDestinationManager)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl74:
                        // 2 sources

                        if (((Boolean)v1).booleanValue()) {
                            v2 = PipelineType.GATEWAY_PIPELINE;
                        } else if (pipelineConfig.getType() != null) {
                            v3 = pipelineConfig.getType();
                            Intrinsics.checkNotNull((Object)v3);
                            v2 = PipelineType.valueOf((String)v3);
                        } else {
                            $this$filter$iv = pipelineConfig.getSourceConfig();
                            $i$f$filter = false;
                            var17_22 = $this$filter$iv;
                            destination$iv$iv = new ArrayList<E>();
                            $i$f$filterTo = false;
                            for (T element$iv$iv : $this$filterTo$iv$iv) {
                                source = (SourceConfig)element$iv$iv;
                                $i$a$-filter-DataDestinationManager$mapConfigToDTO$associatedPipelines$2$type$metaDataSources$1 = false;
                                if (!Intrinsics.areEqual((Object)source.getType(), (Object)DataSourceType.META_PIXEL.toString())) continue;
                                destination$iv$iv.add(element$iv$iv);
                            }
                            metaDataSources = (List)destination$iv$iv;
                            v2 = ((Collection)metaDataSources).isEmpty() == false != false ? PipelineType.META_CAPI_PIPELINE : PipelineType.GATEWAY_PIPELINE;
                        }
                        type = v2;
                        v4 = pipelineConfig.getId();
                        v5 = pipelineConfig.getName();
                        if (v5 == null) {
                            v5 = "Pipeline (" + pipelineConfig.getId() + ")";
                        }
                        var26_33.add(new PipelineBasicInfoDTO(v4, (String)v5, type));
                        ** GOTO lbl43
                    }
                }
                associatedPipelines = (List)destination$iv$iv;
                var7_10 = (MetaCAPIConfig)ConversionKt.readConfig((Map)destinationConfig.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                dataSetId = var7_10 != null ? var7_10.getDestinationId() : null;
                var7_10 = destinationConfig.getId();
                var8_11 = destinationConfig.getName();
                var9_13 = destinationConfig.getEnabled();
                var10_15 = DataDestinationType.valueOf((String)destinationConfig.getType());
                if (!includeHttpDestConfig) break block18;
                $continuation.L$0 = associatedPipelines;
                $continuation.L$1 = dataSetId;
                $continuation.L$2 = var7_10;
                $continuation.L$3 = var8_11;
                $continuation.L$4 = var10_15;
                $continuation.L$5 = null;
                $continuation.Z$0 = var9_13;
                $continuation.label = 2;
                v6 = this.getHttpConfig(destinationConfig, (Continuation<? super DataDestinationHttpConfigDTO>)$continuation);
                if (v6 == var29_7) {
                    return var29_7;
                }
                ** GOTO lbl134
                {
                    case 2: {
                        var9_13 = $continuation.Z$0;
                        var10_15 = (DataDestinationType)$continuation.L$4;
                        var8_11 = (String)$continuation.L$3;
                        var7_10 = (String)$continuation.L$2;
                        dataSetId = (String)$continuation.L$1;
                        associatedPipelines = (List)$continuation.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl134:
                        // 2 sources

                        v7 = (DataDestinationHttpConfigDTO)v6;
                        break block19;
                    }
                }
            }
            v7 = null;
        }
        var11_16 = v7;
        var12_17 = dataSetId != null ? new MetaCAPIConfigDTO(dataSetId) : null;
        return new DataDestinationDTO(var7_10, (String)var8_11, var10_15, var9_13 != false, (DataDestinationHttpConfigDTO)var11_16, associatedPipelines, var12_17);
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object mapConfigToDTO$default(DataDestinationManager dataDestinationManager, DataDestinationConfig dataDestinationConfig, boolean bl, List list, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        if ((n & 4) != 0) {
            list = CollectionsKt.emptyList();
        }
        return dataDestinationManager.mapConfigToDTO(dataDestinationConfig, bl, list, (Continuation<? super DataDestinationDTO>)continuation);
    }

    private final boolean isCustomHttpConfigDestination(DataDestinationType dataDestinationType) {
        return DataDestinationManagerKt.access$getCustomHttpConfigDestinations$p().contains(dataDestinationType);
    }

    /*
     * WARNING - void declaration
     */
    private final List<CustomHeader> mapFromCustomHeadersMap(Map<String, String> customHeadersMap) {
        List list;
        Map<String, String> map = customHeadersMap;
        if (map != null) {
            void $this$mapTo$iv$iv;
            Map<String, String> $this$map$iv = map;
            boolean $i$f$map = false;
            Map<String, String> map2 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList($this$map$iv.size());
            boolean $i$f$mapTo = false;
            Iterator iterator = $this$mapTo$iv$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry item$iv$iv;
                Map.Entry entry = item$iv$iv = iterator.next();
                Collection collection = destination$iv$iv;
                boolean bl = false;
                String key = (String)entry.getKey();
                String value = (String)entry.getValue();
                collection.add(new CustomHeader(key, value));
            }
            list = (List)destination$iv$iv;
        } else {
            list = null;
        }
        return list;
    }

    /*
     * Exception decompiling
     */
    private final Object getHttpConfig(DataDestinationConfig var1_1, Continuation<? super DataDestinationHttpConfigDTO> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Tried to end blocks [1[CASE]], but top level block is 7[SWITCH]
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

    public static final /* synthetic */ Object access$savedOrUpdateAudienceStore(DataDestinationManager $this, String tenantId, DataDestinationConfig destinationConfig, int eventRetentionDays, Continuation $completion) {
        return $this.savedOrUpdateAudienceStore(tenantId, destinationConfig, eventRetentionDays, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$getHttpConfig(DataDestinationManager $this, DataDestinationConfig destinationConfig, Continuation $completion) {
        return $this.getHttpConfig(destinationConfig, (Continuation<? super DataDestinationHttpConfigDTO>)$completion);
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[AuthType.values().length];
            try {
                nArray[AuthType.API_KEY.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.BASIC.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.CLIENT_CREDENTIALS.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[AuthType.JSON_WEB_TOKEN.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

