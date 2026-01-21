/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.common.vertx.IpAddressKt
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreenerImpl
 *  com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException
 *  com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig
 *  com.facebook.business.cloudbridge.telemetry.FunnelEvent
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventError
 *  com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt
 *  com.google.gson.Gson
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.impl.NoStackTraceTimeoutException
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpRequest
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.core.json.Json
 *  io.vertx.kotlin.core.json.JsonKt
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.Result
 *  kotlin.ResultKt
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.reflect.KClass
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 *  org.snakeyaml.engine.v2.common.UriEncoder
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.capig.common.vertx.IpAddressKt;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.PipelineBasicInfoDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationAudienceStorageConfigDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationSchemaValidationDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.DataDestinationTestConnectionDTO;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataDestinationMutations;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataDestinationMutationsKt;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.utils.PluginUtilKt;
import com.facebook.business.cloudbridge.capig.controlplane.web.dataDestination.DataDestinationAuthHandler;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreenerImpl;
import com.facebook.business.cloudbridge.commons.web.error.BadRequestSGException;
import com.facebook.business.cloudbridge.commons.web.error.IllegalArgumentSGException;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.AuthType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.ConversionKt;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CustomSchema;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataDestinationType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DataSourceType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.DestinationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HttpMethod;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PipelineType;
import com.facebook.business.cloudbridge.storage.config.dataobjects.SourceConfig;
import com.facebook.business.cloudbridge.telemetry.FunnelEvent;
import com.facebook.business.cloudbridge.telemetry.FunnelEventError;
import com.facebook.business.cloudbridge.telemetry.FunnelEventPipelineData;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.facebook.business.cloudbridge.vertx.VertxRoutingContextKt;
import com.google.gson.Gson;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.impl.NoStackTraceTimeoutException;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpRequest;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.core.json.Json;
import io.vertx.kotlin.core.json.JsonKt;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.Result;
import kotlin.ResultKt;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.reflect.KClass;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.snakeyaml.engine.v2.common.UriEncoder;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00d6\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010%\n\u0000\n\u0002\u0010 \n\u0000\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0010\u0002\n\u0002\b\n\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 Y2\u00020\u0001:\u0001YBo\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u00a2\u0006\u0002\u0010\u001cJ\u0012\u0010\u001d\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eJ6\u0010!\u001a\u00020\"2\u0006\u0010#\u001a\u00020$2\u0006\u0010%\u001a\u00020$2\u0006\u0010&\u001a\u00020'2\u0006\u0010(\u001a\u00020)2\u0006\u0010*\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010+J\u0012\u0010,\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001f0\u001eJ\u0012\u0010-\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001f0\u001eJ\u0017\u0010.\u001a\u0013\u0012\u000f\u0012\r\u0012\t\u0012\u00070$\u00a2\u0006\u0002\b/0\u001f0\u001eJ\u0012\u00100\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eJ.\u00101\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$022\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$0204H\u0002J\u001c\u00105\u001a\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u0001062\u0006\u00107\u001a\u000208H\u0002J(\u00109\u001a\b\u0012\u0004\u0012\u00020:042\u0018\u00103\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u00010204H\u0002J\u0016\u0010;\u001a\b\u0012\u0004\u0012\u00020<042\u0006\u0010=\u001a\u00020\"H\u0002J\u0010\u0010>\u001a\u00020<2\u0006\u0010=\u001a\u00020\"H\u0002J\u0010\u0010?\u001a\u00020$2\u0006\u0010=\u001a\u00020\"H\u0002J\u0010\u0010@\u001a\u00020$2\u0006\u00107\u001a\u000208H\u0002J2\u0010A\u001a\u0010\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020$\u0018\u0001062\u001a\u0010B\u001a\u0016\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020$\u0012\u0004\u0012\u00020\u000106\u0018\u000104H\u0002J\u001c\u0010C\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020D0\u001f0\u001e2\b\b\u0002\u0010E\u001a\u00020FJ\u001e\u0010G\u001a\u00020H2\u0006\u0010(\u001a\u00020)2\u0006\u0010#\u001a\u00020$H\u0086@\u00a2\u0006\u0002\u0010IJP\u0010J\u001a\u00020H2\u0006\u0010#\u001a\u00020$2\u0006\u0010K\u001a\u00020$2\u0006\u0010L\u001a\u00020$2\u0006\u0010M\u001a\u00020$2\u0006\u0010N\u001a\u00020$2\u0006\u0010O\u001a\u00020$2\u0006\u0010=\u001a\u00020\"2\b\b\u0002\u0010P\u001a\u00020 H\u0082@\u00a2\u0006\u0002\u0010QJ\u0012\u0010R\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020S0\u001f0\u001eJ\u0012\u0010T\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eJ\u0012\u0010U\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\"0\u001f0\u001eJ\u0012\u0010V\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020 0\u001f0\u001eJ\u0012\u0010W\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020X0\u001f0\u001eR\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006Z"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataDestinationMutations;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "pipelineManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;", "dataDestinationManager", "Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;", "idGenerator", "Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;", "dataSourceDbDao", "Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "telemetryLogger", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "ahpConfigFeatures", "Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;", "ahSdkManager", "Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;", "schemaParser", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParser;", "authHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/web/dataDestination/DataDestinationAuthHandler;", "webRequestScreener", "Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreenerImpl;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/PipelineManager;Lcom/facebook/business/cloudbridge/capig/controlplane/manager/DataDestinationManager;Lcom/meta/business/cloudbridge/idgenerator/PipelineServiceIdGenerator;Lcom/facebook/business/cloudbridge/dao/datasource/DataSourceDbDao;Lio/vertx/ext/web/client/WebClient;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/config/features/AHPConfigFeatures;Lcom/facebook/business/cloudbridge/pipeline/source/ahSdk/AhSdkService;Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventCustomSchemaParser;Lcom/facebook/business/cloudbridge/capig/controlplane/web/dataDestination/DataDestinationAuthHandler;Lcom/facebook/business/cloudbridge/commons/web/WebRequestScreenerImpl;)V", "connectDataDestinationToPipelineHandler", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "createBasicDataDestination", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;", "tenantId", "", "name", "type", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;", "pipelineConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;", "sessionId", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/DataDestinationType;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createDataDestinationFromExistingDestinationHandler", "createDataDestinationHandler", "deleteDataDestinationHandler", "Lorg/jspecify/annotations/Nullable;", "disconnectDataDestinationFromPipeline", "getCustomHeadersFromMap", "", "input", "", "getInputFromEnv", "", "env", "Lgraphql/schema/DataFetchingEnvironment;", "getMockEventsFromMap", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "getPayload", "Lio/vertx/core/json/JsonObject;", "destination", "getRequestBody", "getRequestBodyParamName", "getTenantIdFromEnv", "mapToCustomHeaders", "customHeadersList", "testHttpDataDestinationConnectionHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationTestConnectionDTO;", "timeout", "", "updateAppConfigSKANAndAEM", "", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PipelineConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateCapiConfigAndAssociatedPipelines", "id", "metaDatasetId", "accessToken", "apiVersion", "businessId", "updateOB", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationDTO;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateDataDestinationAudienceStorageConfigHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationAudienceStorageConfigDTO;", "updateDataDestinationCapiConfigHandler", "updateDataDestinationHandler", "updateDataDestinationHttpConfigHandler", "validateHttpSchemaHandler", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/DataDestinationSchemaValidationDTO;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
@SourceDebugExtension(value={"SMAP\nDataDestinationMutations.kt\nKotlin\n*S Kotlin\n*F\n+ 1 DataDestinationMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataDestinationMutations\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 3 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 4 json.kt\nio/vertx/kotlin/core/json/JsonKt\n*L\n1#1,806:1\n1611#2,9:807\n1863#2:816\n1864#2:818\n1620#2:819\n1863#2,2:821\n1557#2:823\n1628#2,3:824\n774#2:827\n865#2,2:828\n295#2,2:830\n1557#2:832\n1628#2,2:833\n295#2,2:835\n1630#2:837\n295#2,2:838\n1#3:817\n62#4:820\n*S KotlinDebug\n*F\n+ 1 DataDestinationMutations.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataDestinationMutations\n*L\n462#1:807,9\n462#1:816\n462#1:818\n462#1:819\n512#1:821,2\n648#1:823\n648#1:824,3\n677#1:827\n677#1:828,2\n679#1:830,2\n695#1:832\n695#1:833,2\n702#1:835,2\n695#1:837\n789#1:838,2\n462#1:817\n504#1:820\n*E\n"})
public final class DataDestinationMutations {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final PipelineManager pipelineManager;
    @NotNull
    private final DataDestinationManager dataDestinationManager;
    @NotNull
    private final PipelineServiceIdGenerator idGenerator;
    @NotNull
    private final DataSourceDbDao dataSourceDbDao;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final InfraTelemetryPublisher telemetryLogger;
    @NotNull
    private final AHPConfigFeatures ahpConfigFeatures;
    @NotNull
    private final AhSdkService ahSdkManager;
    @NotNull
    private final EventCustomSchemaParser schemaParser;
    @NotNull
    private final DataDestinationAuthHandler authHandler;
    @NotNull
    private final WebRequestScreenerImpl webRequestScreener;
    private static final int OPEN_CONNECTOR_COUNT_LIMIT = 5;
    @NotNull
    private static final String TENANT_ID = "tenantId";
    @NotNull
    private static final String INPUT = "input";
    @NotNull
    private static final Gson gson = new Gson();

    @Inject
    public DataDestinationMutations(@NotNull CloudBridgeScopes scopes, @NotNull PipelineManager pipelineManager, @NotNull DataDestinationManager dataDestinationManager, @NotNull PipelineServiceIdGenerator idGenerator, @NotNull DataSourceDbDao dataSourceDbDao, @NotNull WebClient webClient, @NotNull ConfigDao configDao, @NotNull InfraTelemetryPublisher telemetryLogger, @NotNull AHPConfigFeatures ahpConfigFeatures, @NotNull AhSdkService ahSdkManager, @NotNull EventCustomSchemaParser schemaParser, @NotNull DataDestinationAuthHandler authHandler, @NotNull WebRequestScreenerImpl webRequestScreener) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)pipelineManager, (String)"pipelineManager");
        Intrinsics.checkNotNullParameter((Object)dataDestinationManager, (String)"dataDestinationManager");
        Intrinsics.checkNotNullParameter((Object)idGenerator, (String)"idGenerator");
        Intrinsics.checkNotNullParameter((Object)dataSourceDbDao, (String)"dataSourceDbDao");
        Intrinsics.checkNotNullParameter((Object)webClient, (String)"webClient");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)telemetryLogger, (String)"telemetryLogger");
        Intrinsics.checkNotNullParameter((Object)ahpConfigFeatures, (String)"ahpConfigFeatures");
        Intrinsics.checkNotNullParameter((Object)ahSdkManager, (String)"ahSdkManager");
        Intrinsics.checkNotNullParameter((Object)schemaParser, (String)"schemaParser");
        Intrinsics.checkNotNullParameter((Object)authHandler, (String)"authHandler");
        Intrinsics.checkNotNullParameter((Object)webRequestScreener, (String)"webRequestScreener");
        this.scopes = scopes;
        this.pipelineManager = pipelineManager;
        this.dataDestinationManager = dataDestinationManager;
        this.idGenerator = idGenerator;
        this.dataSourceDbDao = dataSourceDbDao;
        this.webClient = webClient;
        this.configDao = configDao;
        this.telemetryLogger = telemetryLogger;
        this.ahpConfigFeatures = ahpConfigFeatures;
        this.ahSdkManager = ahSdkManager;
        this.schemaParser = schemaParser;
        this.authHandler = authHandler;
        this.webRequestScreener = webRequestScreener;
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataDestinationDTO>> createDataDestinationHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataDestinationDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var19_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        inputAsMap = DataDestinationMutations.access$getInputFromEnv(this.this$0, env);
                        v0 = inputAsMap.get("pipelineId");
                        Intrinsics.checkNotNull(v0, (String)"null cannot be cast to non-null type kotlin.String");
                        pipelineId = (String)v0;
                        v1 = inputAsMap.get("type");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        pipelineType = (String)v1;
                        type = DataDestinationType.valueOf((String)pipelineType);
                        vertxSessionId = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        var10_10 = inputAsMap.get("name");
                        Intrinsics.checkNotNull(var10_10, (String)"null cannot be cast to non-null type kotlin.String");
                        name = (String)var10_10;
                        if (StringsKt.isBlank((CharSequence)name)) {
                            throw new IllegalArgumentSGException("Cannot create data destination with empty name", null, 2, null);
                        }
                        if (type != DataDestinationType.META_CONVERSIONS_API) ** GOTO lbl48
                        this.L$0 = tenantId;
                        this.L$1 = pipelineId;
                        this.L$2 = pipelineType;
                        this.L$3 = type;
                        this.L$4 = vertxSessionId;
                        this.L$5 = name;
                        this.label = 1;
                        v2 = PluginUtilKt.isMetaCapiPluginEnabled(DataDestinationMutations.access$getConfigDao$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                        ** if (v2 != var19_2) goto lbl34
lbl33:
                        // 1 sources

                        return var19_2;
lbl34:
                        // 1 sources

                        ** GOTO lbl46
                    }
                    case 1: {
                        name = (String)this.L$5;
                        vertxSessionId = (String)this.L$4;
                        type = (DataDestinationType)this.L$3;
                        pipelineType = (String)this.L$2;
                        pipelineId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl46:
                        // 2 sources

                        if (!((Boolean)v2).booleanValue()) {
                            throw new BadRequestSGException("Cannot create META_CONVERSIONS_API data destination when Meta Conversions API plugin is not enabled", null, 2, null);
                        }
lbl48:
                        // 3 sources

                        if (type != DataDestinationType.GOOGLE_BIGQUERY_API) ** GOTO lbl73
                        this.L$0 = tenantId;
                        this.L$1 = pipelineId;
                        this.L$2 = pipelineType;
                        this.L$3 = type;
                        this.L$4 = vertxSessionId;
                        this.L$5 = name;
                        this.label = 2;
                        v3 = PluginUtilKt.isGoogleBigQueryPluginEnabled(DataDestinationMutations.access$getConfigDao$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                        ** if (v3 != var19_2) goto lbl59
lbl58:
                        // 1 sources

                        return var19_2;
lbl59:
                        // 1 sources

                        ** GOTO lbl71
                    }
                    case 2: {
                        name = (String)this.L$5;
                        vertxSessionId = (String)this.L$4;
                        type = (DataDestinationType)this.L$3;
                        pipelineType = (String)this.L$2;
                        pipelineId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl71:
                        // 2 sources

                        if (!((Boolean)v3).booleanValue()) {
                            throw new BadRequestSGException("Cannot create GOOGLE_BIGQUERY_API data destination when Google Big Query plugin is not enabled", null, 2, null);
                        }
lbl73:
                        // 3 sources

                        if (type != DataDestinationType.AUDIENCE_STORAGE) ** GOTO lbl98
                        this.L$0 = tenantId;
                        this.L$1 = pipelineId;
                        this.L$2 = pipelineType;
                        this.L$3 = type;
                        this.L$4 = vertxSessionId;
                        this.L$5 = name;
                        this.label = 3;
                        v4 = DataDestinationMutations.access$getAhpConfigFeatures$p(this.this$0).isAudiencesEnabled((Continuation)this);
                        ** if (v4 != var19_2) goto lbl84
lbl83:
                        // 1 sources

                        return var19_2;
lbl84:
                        // 1 sources

                        ** GOTO lbl96
                    }
                    case 3: {
                        name = (String)this.L$5;
                        vertxSessionId = (String)this.L$4;
                        type = (DataDestinationType)this.L$3;
                        pipelineType = (String)this.L$2;
                        pipelineId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl96:
                        // 2 sources

                        if (!((Boolean)v4).booleanValue()) {
                            throw new BadRequestSGException("Cannot create Audience Storage data destination when Audiences feature is disabled", null, 2, null);
                        }
lbl98:
                        // 3 sources

                        this.L$0 = tenantId;
                        this.L$1 = pipelineId;
                        this.L$2 = pipelineType;
                        this.L$3 = type;
                        this.L$4 = vertxSessionId;
                        this.L$5 = name;
                        this.label = 4;
                        v5 = DataDestinationMutations.access$getPipelineManager$p(this.this$0).getPipelineConfig(tenantId, pipelineId, (Continuation<? super PipelineConfig>)((Continuation)this));
                        ** if (v5 != var19_2) goto lbl108
lbl107:
                        // 1 sources

                        return var19_2;
lbl108:
                        // 1 sources

                        ** GOTO lbl120
                    }
                    case 4: {
                        name = (String)this.L$5;
                        vertxSessionId = (String)this.L$4;
                        type = (DataDestinationType)this.L$3;
                        pipelineType = (String)this.L$2;
                        pipelineId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl120:
                        // 2 sources

                        pipelineConfig = (PipelineConfig)v5;
                        if (type == DataDestinationType.CUSTOM_HTTP_API) {
                            $this$count$iv = pipelineConfig.getDestinationConfig();
                            $i$f$count = false;
                            if ($this$count$iv instanceof Collection && ((Collection)$this$count$iv).isEmpty()) {
                                v6 = 0;
                            } else {
                                count$iv = 0;
                                for (T element$iv : $this$count$iv) {
                                    it = (DestinationConfig)element$iv;
                                    $i$a$-count-DataDestinationMutations$createDataDestinationHandler$1$openConnectorCount$1 = false;
                                    if (!Intrinsics.areEqual((Object)it.getType(), (Object)DataDestinationType.CUSTOM_HTTP_API.toString()) || ++count$iv >= 0) continue;
                                    CollectionsKt.throwCountOverflow();
                                }
                                v6 = openConnectorCount = count$iv;
                            }
                            if (openConnectorCount >= 5) {
                                throw new BadRequestSGException("The pipeline already reaches the maximum number of open destination connectors, cannot create more data destination.", null, 2, null);
                            }
                        }
                        if (type != DataDestinationType.META_CONVERSIONS_API && type != DataDestinationType.GOOGLE_BIGQUERY_API && type != DataDestinationType.AUDIENCE_STORAGE) ** GOTO lbl156
                        $this$any$iv = pipelineConfig.getDestinationConfig();
                        $i$f$any = false;
                        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl143
                        v7 = false;
                        ** GOTO lbl150
lbl143:
                        // 2 sources

                        for (T element$iv : $this$any$iv) {
                            it = (DestinationConfig)element$iv;
                            $i$a$-any-DataDestinationMutations$createDataDestinationHandler$1$1 = false;
                            if (!Intrinsics.areEqual((Object)it.getType(), (Object)type.toString())) continue;
                            v7 = true;
                            ** GOTO lbl150
                        }
                        v7 = false;
lbl150:
                        // 3 sources

                        if (v7) {
                            var11_29 = "The pipeline already has a data destination with %s type.";
                            var12_16 = new Object[]{type};
                            v8 = String.format(var11_29, Arrays.copyOf(var12_16, var12_16.length));
                            Intrinsics.checkNotNullExpressionValue((Object)v8, (String)"format(...)");
                            throw new BadRequestSGException(v8, null, 2, null);
                        }
lbl156:
                        // 3 sources

                        Intrinsics.checkNotNull((Object)vertxSessionId);
                        this.L$0 = tenantId;
                        this.L$1 = pipelineId;
                        this.L$2 = pipelineType;
                        this.L$3 = type;
                        this.L$4 = vertxSessionId;
                        this.L$5 = null;
                        this.label = 5;
                        v9 = this.this$0.createBasicDataDestination(tenantId, name, type, pipelineConfig, vertxSessionId, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                        ** if (v9 != var19_2) goto lbl167
lbl166:
                        // 1 sources

                        return var19_2;
lbl167:
                        // 1 sources

                        ** GOTO lbl178
                    }
                    case 5: {
                        vertxSessionId = (String)this.L$4;
                        type = (DataDestinationType)this.L$3;
                        pipelineType = (String)this.L$2;
                        pipelineId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v9 = $result;
lbl178:
                            // 2 sources

                            var9_13 = (DataDestinationDTO)v9;
                            break;
                        }
                        catch (Exception ex) {
                            v10 = DataDestinationMutations.access$getTelemetryLogger$p(this.this$0);
                            var11_30 = new FunnelEventError(ex);
                            var13_20 = type.toString();
                            var12_17 = new FunnelEventPipelineData(null, null, null, var13_20, pipelineId, pipelineType, null, null, 199, null);
                            Intrinsics.checkNotNull((Object)vertxSessionId);
                            this.L$0 = ex;
                            this.L$1 = null;
                            this.L$2 = null;
                            this.L$3 = null;
                            this.L$4 = null;
                            this.L$5 = null;
                            this.label = 6;
                            v11 = v10.logFunnelEvent(new FunnelEvent("destination_create", vertxSessionId, (String)var3_4, var11_30, var12_17, null, 32, null), (Continuation)this);
                            if (v11 == var19_2) {
                                return var19_2;
                            }
                            ** GOTO lbl201
                        }
                    }
                    case 6: {
                        ex = (Exception)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v11 = $result;
lbl201:
                        // 2 sources

                        throw ex;
                    }
                }
                return var9_13;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataDestinationDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updateDataDestinationCapiConfigHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            boolean Z$0;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var12_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        inputAsMap = DataDestinationMutations.access$getInputFromEnv(this.this$0, env);
                        v0 = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v0, (String)"null cannot be cast to non-null type kotlin.String");
                        id = (String)v0;
                        updateOB = Intrinsics.areEqual((Object)((Boolean)inputAsMap.get("updateOB")), (Object)Boxing.boxBoolean((boolean)true));
                        v1 = inputAsMap.get("metaDatasetId");
                        Intrinsics.checkNotNull(v1, (String)"null cannot be cast to non-null type kotlin.String");
                        metaDatasetId = (String)v1;
                        v2 = inputAsMap.get("accessToken");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        accessToken = (String)v2;
                        v3 = inputAsMap.get("businessId");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        businessId = (String)v3;
                        apiVersion = (String)inputAsMap.get("apiVersion");
                        var11_12 = apiVersion;
                        if (var11_12 == null || var11_12.length() == 0) {
                            apiVersion = "v21.0";
                        }
                        this.L$0 = tenantId;
                        this.L$1 = id;
                        this.L$2 = metaDatasetId;
                        this.L$3 = accessToken;
                        this.L$4 = businessId;
                        this.L$5 = apiVersion;
                        this.Z$0 = updateOB;
                        this.label = 1;
                        v4 = PluginUtilKt.isMetaCapiPluginEnabled(DataDestinationMutations.access$getConfigDao$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                        if (v4 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl47
                    }
                    case 1: {
                        updateOB = this.Z$0;
                        apiVersion = (String)this.L$5;
                        businessId = (String)this.L$4;
                        accessToken = (String)this.L$3;
                        metaDatasetId = (String)this.L$2;
                        id = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl47:
                        // 2 sources

                        if (!((Boolean)v4).booleanValue()) {
                            throw new BadRequestSGException("Cannot configure META_CONVERSIONS_API data destination when Meta Conversions API plugin is not enabled", null, 2, null);
                        }
                        this.L$0 = tenantId;
                        this.L$1 = id;
                        this.L$2 = metaDatasetId;
                        this.L$3 = accessToken;
                        this.L$4 = businessId;
                        this.L$5 = apiVersion;
                        this.Z$0 = updateOB;
                        this.label = 2;
                        v5 = DataDestinationManager.getDataDestination$default(DataDestinationMutations.access$getDataDestinationManager$p(this.this$0), tenantId, id, false, null, (Continuation)this, 12, null);
                        if (v5 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl71
                    }
                    case 2: {
                        updateOB = this.Z$0;
                        apiVersion = (String)this.L$5;
                        businessId = (String)this.L$4;
                        accessToken = (String)this.L$3;
                        metaDatasetId = (String)this.L$2;
                        id = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl71:
                        // 2 sources

                        if ((destination = (DataDestinationDTO)v5).getType() != DataDestinationType.META_CONVERSIONS_API) {
                            throw new BadRequestSGException("Cannot configure this data destination because it's not a META_CONVERSIONS_API data destination", null, 2, null);
                        }
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 3;
                        v6 = DataDestinationMutations.access$updateCapiConfigAndAssociatedPipelines(this.this$0, (String)var3_4, id, metaDatasetId, accessToken, apiVersion, businessId, destination, updateOB != false, (Continuation)this);
                        if (v6 == var12_2) {
                            return var12_2;
                        }
                        ** GOTO lbl87
                    }
                    case 3: {
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl87:
                        // 2 sources

                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> connectDataDestinationToPipelineHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            Object L$1;
            Object L$2;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var13_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        this.L$0 = env;
                        this.label = 1;
                        v0 = PluginUtilKt.isMetaCapiPluginEnabled(DataDestinationMutations.access$getConfigDao$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                        if (v0 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl16
                    }
                    case 1: {
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl16:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) {
                            throw new BadRequestSGException("Cannot add META_CONVERSIONS_API data destination when Meta Conversions API plugin is disabled", null, 2, null);
                        }
                        tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        v1 = env.getArgument("pipelineId");
                        Intrinsics.checkNotNull((Object)v1);
                        pipelineId = (String)v1;
                        v2 = env.getArgument("dataDestinationId");
                        Intrinsics.checkNotNull((Object)v2);
                        reusedDestinationId = (String)v2;
                        this.L$0 = tenantId;
                        this.L$1 = pipelineId;
                        this.L$2 = reusedDestinationId;
                        this.label = 2;
                        v3 = DataDestinationMutations.access$getPipelineManager$p(this.this$0).addDataDestination(tenantId, pipelineId, reusedDestinationId, DataDestinationType.META_CONVERSIONS_API.toString(), (Continuation<? super Unit>)((Continuation)this));
                        if (v3 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl39
                    }
                    case 2: {
                        reusedDestinationId = (String)this.L$2;
                        pipelineId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl39:
                        // 2 sources

                        var12_7 = this.this$0;
                        this.L$0 = tenantId;
                        this.L$1 = reusedDestinationId;
                        this.L$2 = var12_7;
                        this.label = 3;
                        v4 = DataDestinationMutations.access$getPipelineManager$p(this.this$0).getPipelineConfig(tenantId, pipelineId, (Continuation<? super PipelineConfig>)((Continuation)this));
                        if (v4 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl54
                    }
                    case 3: {
                        var12_7 = (DataDestinationMutations)this.L$2;
                        reusedDestinationId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl54:
                        // 2 sources

                        this.L$0 = tenantId;
                        this.L$1 = reusedDestinationId;
                        this.L$2 = null;
                        this.label = 4;
                        v5 = var12_7.updateAppConfigSKANAndAEM((PipelineConfig)v4, tenantId, (Continuation<? super Unit>)((Continuation)this));
                        if (v5 == var13_2) {
                            return var13_2;
                        }
                        ** GOTO lbl67
                    }
                    case 4: {
                        reusedDestinationId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl67:
                        // 2 sources

                        var6_8 = this.this$0;
                        $this$invokeSuspend_u24lambda_u240 = var6_8;
                        $i$a$-runCatching-DataDestinationMutations$connectDataDestinationToPipelineHandler$1$1 = false;
                        var9_13 = tenantId;
                        var10_14 = DataDestinationMutations.access$getDataDestinationManager$p($this$invokeSuspend_u24lambda_u240);
                        this.L$0 = var9_13;
                        this.L$1 = var10_14;
                        this.label = 5;
                        v6 = DataDestinationMutations.access$getDataDestinationManager$p($this$invokeSuspend_u24lambda_u240).getDataDestinationConfig(tenantId, reusedDestinationId, (Continuation<? super DataDestinationConfig>)this);
                        ** if (v6 != var13_2) goto lbl81
lbl80:
                        // 1 sources

                        return var13_2;
lbl81:
                        // 1 sources

                        ** GOTO lbl90
                    }
                    case 5: {
                        $i$a$-runCatching-DataDestinationMutations$connectDataDestinationToPipelineHandler$1$1 = false;
                        var10_14 = (DataDestinationManager)this.L$1;
                        var9_13 = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v6 = $result;
lbl90:
                        // 2 sources

                        var11_15 = v6;
                        this.L$0 = null;
                        this.L$1 = null;
                        this.label = 6;
                        v7 = DataDestinationManager.updateOBIfNeeded$default(var10_14, var9_13, (DataDestinationConfig)var11_15, null, (Continuation)this, 4, null);
                        ** if (v7 != var13_2) goto lbl97
lbl96:
                        // 1 sources

                        return var13_2;
lbl97:
                        // 1 sources

                        ** GOTO lbl105
                    }
                    case 6: {
                        $i$a$-runCatching-DataDestinationMutations$connectDataDestinationToPipelineHandler$1$1 = false;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v7 = $result;
lbl105:
                            // 2 sources

                            var7_9 = Result.constructor-impl((Object)Boxing.boxBoolean((boolean)((Boolean)v7)));
                        }
                        catch (Throwable var8_12) {
                            var7_10 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var8_12));
                        }
                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> disconnectDataDestinationFromPipeline() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var3_4;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        Map inputAsMap = DataDestinationMutations.access$getInputFromEnv(this.this$0, env);
                        V v = inputAsMap.get("pipelineId");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String pipelineId = (String)v;
                        V v2 = inputAsMap.get("dataDestinationId");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        String destinationId = (String)v2;
                        V v3 = inputAsMap.get("destinationType");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        DataDestinationType type = DataDestinationType.valueOf((String)((String)v3));
                        if (type != DataDestinationType.META_CONVERSIONS_API) {
                            throw new BadRequestSGException("Currently only meta destinations support disconnection.", null, 2, null);
                        }
                        this.label = 1;
                        Object object3 = DataDestinationMutations.access$getPipelineManager$p(this.this$0).disconnectOrDeleteDataDestination((String)var3_4, pipelineId, destinationId, PipelineType.GATEWAY_PIPELINE, (Continuation<? super Unit>)((Continuation)this));
                        if (object3 != object2) return Boxing.boxBoolean((boolean)true);
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataDestinationDTO>> createDataDestinationFromExistingDestinationHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataDestinationDTO>, Object>(this, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            Object L$5;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var15_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        v0 = env.getArgument("pipelineId");
                        Intrinsics.checkNotNull((Object)v0);
                        pipelineId = (String)v0;
                        v1 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v1);
                        existingDataDestinationId = (String)v1;
                        v2 = env.getArgument("type");
                        Intrinsics.checkNotNull((Object)v2);
                        type = DataDestinationType.valueOf((String)((String)v2));
                        if (type != DataDestinationType.META_CONVERSIONS_API) {
                            var7_8 = "Unsupported data destination type: %s";
                            var8_10 = new Object[]{type};
                            v3 = String.format(var7_8, Arrays.copyOf(var8_10, var8_10.length));
                            Intrinsics.checkNotNullExpressionValue((Object)v3, (String)"format(...)");
                            throw new BadRequestSGException(v3, null, 2, null);
                        }
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.L$2 = pipelineId;
                        this.L$3 = existingDataDestinationId;
                        this.L$4 = type;
                        this.label = 1;
                        v4 = PluginUtilKt.isMetaCapiPluginEnabled(DataDestinationMutations.access$getConfigDao$p(this.this$0), (Continuation<? super Boolean>)((Continuation)this));
                        if (v4 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl40
                    }
                    case 1: {
                        type = (DataDestinationType)this.L$4;
                        existingDataDestinationId = (String)this.L$3;
                        pipelineId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl40:
                        // 2 sources

                        if (!((Boolean)v4).booleanValue()) {
                            throw new BadRequestSGException("Cannot create META_CONVERSIONS_API data destination when Meta Conversions API plugin is not enabled", null, 2, null);
                        }
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.L$2 = existingDataDestinationId;
                        this.L$3 = type;
                        this.L$4 = null;
                        this.label = 2;
                        v5 = DataDestinationMutations.access$getPipelineManager$p(this.this$0).getPipelineConfig(tenantId, pipelineId, (Continuation<? super PipelineConfig>)((Continuation)this));
                        if (v5 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl59
                    }
                    case 2: {
                        type = (DataDestinationType)this.L$3;
                        existingDataDestinationId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v5 = $result;
lbl59:
                        // 2 sources

                        pipelineConfig = (PipelineConfig)v5;
                        $this$any$iv = pipelineConfig.getDestinationConfig();
                        $i$f$any = false;
                        if (!($this$any$iv instanceof Collection) || !((Collection)$this$any$iv).isEmpty()) ** GOTO lbl65
                        v6 = false;
                        ** GOTO lbl74
lbl65:
                        // 1 sources

                        var10_16 = $this$any$iv.iterator();
                        while (var10_16.hasNext()) {
                            element$iv /* !! */  = var10_16.next();
                            it = (DestinationConfig)element$iv /* !! */ ;
                            $i$a$-any-DataDestinationMutations$createDataDestinationFromExistingDestinationHandler$1$1 = false;
                            if (!Intrinsics.areEqual((Object)it.getType(), (Object)type.toString())) continue;
                            v6 = true;
                            ** GOTO lbl74
                        }
                        v6 = false;
lbl74:
                        // 3 sources

                        if (v6) {
                            $this$any$iv = "The pipeline already has a data destination with %s type.";
                            $i$f$any = new Object[]{type};
                            v7 = String.format((String)$this$any$iv, Arrays.copyOf($i$f$any, $i$f$any.length));
                            Intrinsics.checkNotNullExpressionValue((Object)v7, (String)"format(...)");
                            throw new BadRequestSGException(v7, null, 2, null);
                        }
                        this.L$0 = env;
                        this.L$1 = tenantId;
                        this.L$2 = existingDataDestinationId;
                        this.L$3 = type;
                        this.L$4 = pipelineConfig;
                        this.label = 3;
                        v8 = DataDestinationMutations.access$getDataDestinationManager$p(this.this$0).getDataDestinationConfig(tenantId, existingDataDestinationId, (Continuation<? super DataDestinationConfig>)((Continuation)this));
                        if (v8 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl98
                    }
                    case 3: {
                        pipelineConfig = (PipelineConfig)this.L$4;
                        type = (DataDestinationType)this.L$3;
                        existingDataDestinationId = (String)this.L$2;
                        tenantId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v8 = $result;
lbl98:
                        // 2 sources

                        if (!Intrinsics.areEqual((Object)(existingDataDestination = (DataDestinationConfig)v8).getType(), (Object)DataDestinationType.META_CONVERSIONS_API.toString())) {
                            $i$f$any = "Unsupported data destination type: %s";
                            var10_16 = new MetaCAPIConfig[]{type};
                            v9 = String.format($i$f$any, Arrays.copyOf(var10_16, ((MetaCAPIConfig)var10_16).length));
                            Intrinsics.checkNotNullExpressionValue((Object)v9, (String)"format(...)");
                            throw new BadRequestSGException(v9, null, 2, null);
                        }
                        var10_16 = (MetaCAPIConfig)ConversionKt.readConfig((Map)existingDataDestination.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                        metaDestinationId = var10_16 != null ? var10_16.getDestinationId() : null;
                        element$iv /* !! */  = (MetaCAPIConfig)ConversionKt.readConfig((Map)existingDataDestination.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                        accessToken = element$iv /* !! */  != null ? element$iv /* !! */ .getAccessToken() : null;
                        it = (MetaCAPIConfig)ConversionKt.readConfig((Map)existingDataDestination.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                        apiVersion = it != null ? it.getApiVersion() : null;
                        $i$a$-any-DataDestinationMutations$createDataDestinationFromExistingDestinationHandler$1$1 = (MetaCAPIConfig)ConversionKt.readConfig((Map)existingDataDestination.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (KClass)Reflection.getOrCreateKotlinClass(MetaCAPIConfig.class));
                        v10 = businessId = $i$a$-any-DataDestinationMutations$createDataDestinationFromExistingDestinationHandler$1$1 != null ? $i$a$-any-DataDestinationMutations$createDataDestinationFromExistingDestinationHandler$1$1.getBusinessId() : null;
                        if (metaDestinationId == null || accessToken == null || apiVersion == null || businessId == null) {
                            throw new BadRequestSGException("Invalid config on existing data destination " + existingDataDestinationId + ": " + metaDestinationId + ", " + accessToken + ", " + apiVersion + ", " + businessId, null, 2, null);
                        }
                        v11 = existingDataDestination.getName();
                        var14_21 = VertxRoutingContextKt.getVertxRoutingContext((DataFetchingEnvironment)env).session().id();
                        Intrinsics.checkNotNullExpressionValue((Object)var14_21, (String)"id(...)");
                        this.L$0 = tenantId;
                        this.L$1 = existingDataDestinationId;
                        this.L$2 = metaDestinationId;
                        this.L$3 = accessToken;
                        this.L$4 = apiVersion;
                        this.L$5 = businessId;
                        this.label = 4;
                        v12 = this.this$0.createBasicDataDestination(tenantId, v11, type, pipelineConfig, var14_21, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                        if (v12 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl137
                    }
                    case 4: {
                        businessId = (String)this.L$5;
                        apiVersion = (String)this.L$4;
                        accessToken = (String)this.L$3;
                        metaDestinationId = (String)this.L$2;
                        existingDataDestinationId = (String)this.L$1;
                        tenantId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v12 = $result;
lbl137:
                        // 2 sources

                        destinationDto = (DataDestinationDTO)v12;
                        newDestinationId = destinationDto.getId();
                        this.L$0 = existingDataDestinationId;
                        this.L$1 = destinationDto;
                        this.L$2 = newDestinationId;
                        this.L$3 = null;
                        this.L$4 = null;
                        this.L$5 = null;
                        this.label = 5;
                        v13 = DataDestinationMutations.updateCapiConfigAndAssociatedPipelines$default(this.this$0, (String)var3_4, newDestinationId, metaDestinationId, accessToken, apiVersion, businessId, destinationDto, false, (Continuation)this, 128, null);
                        if (v13 == var15_2) {
                            return var15_2;
                        }
                        ** GOTO lbl156
                    }
                    case 5: {
                        newDestinationId = (String)this.L$2;
                        destinationDto = (DataDestinationDTO)this.L$1;
                        existingDataDestinationId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v13 = $result;
lbl156:
                        // 2 sources

                        DataDestinationMutationsKt.access$getLogger$p().info("Updated destination " + newDestinationId + " with config from existing data destination " + existingDataDestinationId);
                        return destinationDto;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataDestinationDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataDestinationAudienceStorageConfigDTO>> updateDataDestinationAudienceStorageConfigHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataDestinationAudienceStorageConfigDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var3_4;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        Map inputAsMap = DataDestinationMutations.access$getInputFromEnv(this.this$0, env);
                        V v = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String destId = (String)v;
                        V v2 = inputAsMap.get("eventRetentionDays");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.Int");
                        int eventRetentionDays = (Integer)v2;
                        this.label = 1;
                        Object object3 = DataDestinationMutations.access$getDataDestinationManager$p(this.this$0).updateDataDestinationAudienceStorageConfig((String)var3_4, destId, eventRetentionDays, (Continuation<? super DataDestinationAudienceStorageConfigDTO>)((Continuation)this));
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataDestinationAudienceStorageConfigDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataDestinationDTO>> updateDataDestinationHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataDestinationDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var3_4;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        Map inputAsMap = DataDestinationMutations.access$getInputFromEnv(this.this$0, env);
                        V v = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        String id = (String)v;
                        String name = (String)inputAsMap.get("name");
                        Boolean active = (Boolean)inputAsMap.get("active");
                        this.label = 1;
                        Object object3 = DataDestinationMutations.access$getDataDestinationManager$p(this.this$0).updateDataDestination((String)var3_4, id, name, active, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                        if (object3 != object2) return object3;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return object3;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataDestinationDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    @NotNull
    public final DataFetcher<CompletionStage<Boolean>> updateDataDestinationHttpConfigHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super Boolean>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        void var3_4;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        Map inputAsMap = DataDestinationMutations.access$getInputFromEnv(this.this$0, env);
                        V v = inputAsMap.get("authType");
                        Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
                        AuthType authType = AuthType.valueOf((String)((String)v));
                        V v2 = inputAsMap.get("payloadSchema");
                        Intrinsics.checkNotNull(v2, (String)"null cannot be cast to non-null type kotlin.String");
                        String payloadSchema = (String)v2;
                        V v3 = inputAsMap.get("schemaEngine");
                        Intrinsics.checkNotNull(v3, (String)"null cannot be cast to non-null type kotlin.String");
                        String schemaEngine = (String)v3;
                        Map apiKeyAuthMap = (Map)inputAsMap.get("apiKeyAuth");
                        Map basicAuthMap = (Map)inputAsMap.get("basicAuth");
                        Map clientCredentialsAuth = (Map)inputAsMap.get("clientCredentialsAuth");
                        Map jsonWebTokenAuthMap = (Map)inputAsMap.get("jsonWebTokenAuth");
                        Map customHeaders = DataDestinationMutations.access$mapToCustomHeaders(this.this$0, (List)inputAsMap.get("customHeaders"));
                        DataDestinationManager dataDestinationManager = DataDestinationMutations.access$getDataDestinationManager$p(this.this$0);
                        V v4 = inputAsMap.get("id");
                        Intrinsics.checkNotNull(v4, (String)"null cannot be cast to non-null type kotlin.String");
                        String string = (String)v4;
                        V v5 = inputAsMap.get("endpoint");
                        Intrinsics.checkNotNull(v5, (String)"null cannot be cast to non-null type kotlin.String");
                        String string2 = (String)v5;
                        V v6 = inputAsMap.get("httpMethod");
                        Intrinsics.checkNotNull(v6, (String)"null cannot be cast to non-null type kotlin.String");
                        this.label = 1;
                        Object object3 = dataDestinationManager.updateDataDestinationHttpConfig((String)var3_4, string, string2, HttpMethod.valueOf((String)((String)v6)), authType, new CustomSchema(payloadSchema, schemaEngine), DataDestinationMutations.access$getAuthHandler$p(this.this$0).getApiKeyAuth(apiKeyAuthMap), DataDestinationMutations.access$getAuthHandler$p(this.this$0).getBasicAuth(basicAuthMap), DataDestinationMutations.access$getAuthHandler$p(this.this$0).getClientCredentialsAuth(clientCredentialsAuth), DataDestinationMutations.access$getAuthHandler$p(this.this$0).getJsonWebTokenAuth(jsonWebTokenAuthMap), customHeaders, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                        if (object3 != object2) return Boxing.boxBoolean((boolean)true);
                        return object2;
                    }
                    case 1: {
                        void $result;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object3 = $result;
                        return Boxing.boxBoolean((boolean)true);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super Boolean> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    private final Map<String, String> mapToCustomHeaders(List<? extends Map<String, ? extends Object>> customHeadersList) {
        void $this$mapNotNullTo$iv$iv;
        if (customHeadersList == null || customHeadersList.isEmpty()) {
            return null;
        }
        Iterable $this$mapNotNull$iv = customHeadersList;
        boolean $i$f$mapNotNull = false;
        Iterable iterable = $this$mapNotNull$iv;
        Collection destination$iv$iv = new ArrayList();
        boolean $i$f$mapNotNullTo = false;
        void $this$forEach$iv$iv$iv = $this$mapNotNullTo$iv$iv;
        boolean $i$f$forEach = false;
        Iterator iterator = $this$forEach$iv$iv$iv.iterator();
        while (iterator.hasNext()) {
            Pair it$iv$iv;
            Object element$iv$iv$iv;
            Object element$iv$iv = element$iv$iv$iv = iterator.next();
            boolean bl = false;
            Map entry = (Map)element$iv$iv;
            boolean bl2 = false;
            Object v = entry.get("key");
            String key = v instanceof String ? (String)v : null;
            Object object = entry.get("value");
            String value = object instanceof String ? (String)object : null;
            object = key;
            if ((!(object == null || StringsKt.isBlank(object)) && !((object = (CharSequence)value) == null || StringsKt.isBlank(object)) ? TuplesKt.to((Object)key, (Object)value) : null) == null) continue;
            it$iv$iv = it$iv$iv;
            boolean bl3 = false;
            destination$iv$iv.add(it$iv$iv);
        }
        Map stringMap = MapsKt.toMap((Iterable)((List)destination$iv$iv));
        return stringMap;
    }

    private final String getRequestBodyParamName(DataDestinationDTO destination) {
        return switch (WhenMappings.$EnumSwitchMapping$0[destination.getType().ordinal()]) {
            case 1 -> "rows";
            case 2 -> "data";
            default -> "data";
        };
    }

    private final List<JsonObject> getPayload(DataDestinationDTO destination) {
        List list;
        String payload = "\n         {\n            \"event_name\": \"Test\",\n            \"event_time\": " + Instant.now().getEpochSecond() + ",\n            \"action_source\": \"website\",\n            \"user_data\": {\n            \"em\": [\n              \"9f86d081884c7d659a2feaa0c55ad015a3bf4f1b2b0b822cd15d6c15b0f00a08\"\n            ]\n          }\n         }\n        ";
        if (destination.getType() == DataDestinationType.GOOGLE_BIGQUERY_API) {
            Pair[] pairArray = new Pair[1];
            Pair[] pairArray2 = new Pair[]{new Pair((Object)"data", (Object)payload)};
            pairArray[0] = new Pair((Object)"json", (Object)JsonKt.jsonObjectOf((Pair[])pairArray2));
            list = CollectionsKt.listOf((Object)JsonKt.jsonObjectOf((Pair[])pairArray));
        } else {
            list = CollectionsKt.listOf((Object)new JsonObject(payload));
        }
        return list;
    }

    private final JsonObject getRequestBody(DataDestinationDTO destination) {
        boolean $i$f$json = false;
        Json $this$getRequestBody_u24lambda_u241 = Json.INSTANCE;
        boolean bl = false;
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)this.getRequestBodyParamName(destination), (Object)JsonKt.array((Json)$this$getRequestBody_u24lambda_u241, (Iterable)this.getPayload(destination)))};
        return JsonKt.obj((Json)$this$getRequestBody_u24lambda_u241, (Pair[])pairArray);
    }

    private final Map<String, String> getCustomHeadersFromMap(List<? extends Map<String, String>> input) {
        if (input.isEmpty()) {
            return MapsKt.toMutableMap((Map)MapsKt.emptyMap());
        }
        Map customHeadersMap = new LinkedHashMap();
        Iterable $this$forEach$iv = input;
        boolean $i$f$forEach = false;
        for (Object element$iv : $this$forEach$iv) {
            Map header = (Map)element$iv;
            boolean bl = false;
            String headerKey = (String)header.get("key");
            String headerValue = (String)header.get("value");
            if (headerKey == null || headerValue == null) continue;
            customHeadersMap.put(headerKey, headerValue);
        }
        return customHeadersMap;
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataDestinationTestConnectionDTO>> testHttpDataDestinationConnectionHandler(long timeout) {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataDestinationTestConnectionDTO>, Object>(this, timeout, null){
            Object L$1;
            Object L$2;
            Object L$3;
            Object L$4;
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            final /* synthetic */ long $timeout;
            {
                this.this$0 = $receiver;
                this.$timeout = $timeout;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var24_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        env = (DataFetchingEnvironment)this.L$0;
                        tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        v0 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)v0);
                        dataDestId = (String)v0;
                        v1 = env.getArgument("authType");
                        Intrinsics.checkNotNull((Object)v1);
                        authType = AuthType.valueOf((String)((String)v1));
                        v2 = env.getArgument("endpoint");
                        Intrinsics.checkNotNull((Object)v2);
                        endpoint = (String)v2;
                        v3 = (List)env.getArgument("customHeaders");
                        if (v3 == null) {
                            v3 = CollectionsKt.emptyList();
                        }
                        customHeaders = DataDestinationMutations.access$getCustomHeadersFromMap(this.this$0, v3);
                        this.L$0 = env;
                        this.L$1 = dataDestId;
                        this.L$2 = authType;
                        this.L$3 = endpoint;
                        this.L$4 = customHeaders;
                        this.label = 1;
                        v4 = DataDestinationManager.getDataDestination$default(DataDestinationMutations.access$getDataDestinationManager$p(this.this$0), tenantId, dataDestId, false, null, (Continuation)this, 12, null);
                        if (v4 == var24_2) {
                            return var24_2;
                        }
                        ** GOTO lbl38
                    }
                    case 1: {
                        customHeaders = (Map)this.L$4;
                        endpoint = (String)this.L$3;
                        authType = (AuthType)this.L$2;
                        dataDestId = (String)this.L$1;
                        env = (DataFetchingEnvironment)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
lbl38:
                        // 2 sources

                        destination = (DataDestinationDTO)v4;
                        if (!StringsKt.startsWith$default((String)endpoint, (String)"https://", (boolean)false, (int)2, null)) {
                            return new DataDestinationTestConnectionDTO(HttpResponseStatus.BAD_REQUEST.code(), "Invalid URL: Destination endpoint must start with 'https://'.", null, 4, null);
                        }
                        if (IpAddressKt.isUrlHostRestricted((String)endpoint)) {
                            return new DataDestinationTestConnectionDTO(HttpResponseStatus.BAD_REQUEST.code(), "Invalid URL: Destination endpoint must not be a IP address.", null, 4, null);
                        }
                        var9_10 = customHeaders;
                        var10_11 = this.this$0;
                        $i$f$map = false;
                        var12_18 = $this$map$iv;
                        destination$iv$iv = new ArrayList<E>($this$map$iv.size());
                        $i$f$mapTo = false;
                        var15_21 = $this$mapTo$iv$iv.entrySet().iterator();
                        while (var15_21.hasNext()) {
                            var17_23 = item$iv$iv = var15_21.next();
                            var23_27 = destination$iv$iv;
                            $i$a$-map-DataDestinationMutations$testHttpDataDestinationConnectionHandler$1$1 = false;
                            key = (String)it.getKey();
                            if (DataDestinationMutations.access$getWebRequestScreener$p((DataDestinationMutations)var10_11).isHeaderRestricted(key)) {
                                v5 = HttpResponseStatus.BAD_REQUEST.code();
                                var20_26 = "Restricted Header: Header %s is restricted.";
                                var21_28 = new Object[]{key};
                                v6 = String.format(var20_26, Arrays.copyOf(var21_28, var21_28.length));
                                Intrinsics.checkNotNullExpressionValue((Object)v6, (String)"format(...)");
                                return new DataDestinationTestConnectionDTO(v5, v6, null, 4, null);
                            }
                            if (!DataDestinationMutations.access$getWebRequestScreener$p((DataDestinationMutations)var10_11).isValidHeaderName(key)) {
                                v7 = HttpResponseStatus.BAD_REQUEST.code();
                                var20_26 = "Invalid Header: Header name %s is invalid.";
                                var21_29 = new Object[]{key};
                                v8 = String.format(var20_26, Arrays.copyOf(var21_29, var21_29.length));
                                Intrinsics.checkNotNullExpressionValue((Object)v8, (String)"format(...)");
                                return new DataDestinationTestConnectionDTO(v7, v8, null, 4, null);
                            }
                            value = (String)it.getValue();
                            if (!DataDestinationMutations.access$getWebRequestScreener$p((DataDestinationMutations)var10_11).isValidHeaderValue(value)) {
                                v9 = HttpResponseStatus.BAD_REQUEST.code();
                                var21_30 = "Invalid Header: Header value %s is invalid.";
                                var22_31 = new Object[]{value};
                                v10 = String.format(var21_30, Arrays.copyOf(var22_31, var22_31.length));
                                Intrinsics.checkNotNullExpressionValue((Object)v10, (String)"format(...)");
                                return new DataDestinationTestConnectionDTO(v9, v10, null, 4, null);
                            }
                            var23_27.add(Unit.INSTANCE);
                        }
                        (List)destination$iv$iv;
                        if (env.containsArgument("schema") && env.getArgument("schema") != null) {
                            v11 = env.getArgument("schema");
                            Intrinsics.checkNotNull((Object)v11);
                            schema = (String)v11;
                            schemaEngine = (String)env.getArgument("schemaEngine");
                            v12 = env.getArgument("mockEvents");
                            Intrinsics.checkNotNull((Object)v12);
                            mockEvents = DataDestinationMutations.access$getMockEventsFromMap(this.this$0, (List)v12);
                            v13 = DataDestinationMutations.access$getSchemaParser$p(this.this$0).traverseAndReplace(schema, schemaEngine, mockEvents);
                        } else {
                            v13 = DataDestinationMutations.access$getRequestBody(this.this$0, destination);
                        }
                        body = v13;
                        req = DataDestinationMutations.access$getWebClient$p(this.this$0).postAbs(UriEncoder.encode((String)endpoint)).timeout(this.$timeout);
                        v14 = DataDestinationMutations.access$getAuthHandler$p(this.this$0);
                        Intrinsics.checkNotNull((Object)req);
                        this.L$0 = dataDestId;
                        this.L$1 = endpoint;
                        this.L$2 = body;
                        this.L$3 = req;
                        this.L$4 = null;
                        this.label = 2;
                        v15 = v14.addAuth((DataFetchingEnvironment)var2_3, authType, (HttpRequest<Buffer>)req, (Continuation<? super Unit>)((Continuation)this));
                        ** if (v15 != var24_2) goto lbl111
lbl110:
                        // 1 sources

                        return var24_2;
lbl111:
                        // 1 sources

                        ** GOTO lbl126
                    }
                    case 2: {
                        req = (HttpRequest)this.L$3;
                        body = (JsonObject)this.L$2;
                        endpoint = (String)this.L$1;
                        dataDestId = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v15 = $result;
                        {
                            catch (Exception ex) {
                                DataDestinationMutationsKt.access$getLogger$p().error((Throwable)ex, (Function0)testHttpDataDestinationConnectionHandler.2.INSTANCE);
                                return new DataDestinationTestConnectionDTO(HttpResponseStatus.BAD_REQUEST.code(), "Error in the Auth parameters", ex.getMessage());
                            }
                        }
lbl126:
                        // 2 sources

                        var12_18 = req.sendJson((Object)body);
                        Intrinsics.checkNotNullExpressionValue((Object)var12_18, (String)"sendJson(...)");
                        this.L$0 = dataDestId;
                        this.L$1 = endpoint;
                        this.L$2 = null;
                        this.L$3 = null;
                        this.label = 3;
                        v16 = VertxCoroutineKt.coAwait((Future)var12_18, (Continuation)((Continuation)this));
                        ** if (v16 != var24_2) goto lbl136
lbl135:
                        // 1 sources

                        return var24_2;
lbl136:
                        // 1 sources

                        ** GOTO lbl144
                    }
                    case 3: {
                        endpoint = (String)this.L$1;
                        dataDestId = (String)this.L$0;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v16 = $result;
lbl144:
                            // 2 sources

                            response = (HttpResponse)v16;
                            DataDestinationMutationsKt.access$getLogger$p().info((Function0)new Function0<Object>(dataDestId, (HttpResponse<Buffer>)response){
                                final /* synthetic */ String $dataDestId;
                                final /* synthetic */ HttpResponse<Buffer> $response;
                                {
                                    this.$dataDestId = $dataDestId;
                                    this.$response = $response;
                                    super(0);
                                }

                                public final Object invoke() {
                                    return "Data destination Test connection response for " + this.$dataDestId + " with response code " + this.$response.statusCode() + " and message " + this.$response.statusMessage();
                                }
                            });
                            var10_11 = new DataDestinationTestConnectionDTO(response.statusCode(), "success", null, 4, null);
                        }
                        catch (NoStackTraceTimeoutException ex) {
                            DataDestinationMutationsKt.access$getLogger$p().error((Throwable)ex, (Function0)testHttpDataDestinationConnectionHandler.4.INSTANCE);
                            v17 = HttpResponseStatus.INTERNAL_SERVER_ERROR.code();
                            var12_18 = "Error connecting Signal Gateway server with custom destination: %s";
                            var13_19 = new Object[]{endpoint};
                            v18 = String.format(var12_18, Arrays.copyOf(var13_19, var13_19.length));
                            Intrinsics.checkNotNullExpressionValue((Object)v18, (String)"format(...)");
                            var10_11 = new DataDestinationTestConnectionDTO(v17, v18, ex.getMessage());
                        }
                        catch (Exception ex) {
                            DataDestinationMutationsKt.access$getLogger$p().error((Throwable)ex, (Function0)testHttpDataDestinationConnectionHandler.5.INSTANCE);
                            v19 = HttpResponseStatus.INTERNAL_SERVER_ERROR.code();
                            var12_18 = "Error connecting Signal Gateway server with custom destination: %s";
                            var13_19 = new Object[]{endpoint};
                            v20 = String.format(var12_18, Arrays.copyOf(var13_19, var13_19.length));
                            Intrinsics.checkNotNullExpressionValue((Object)v20, (String)"format(...)");
                            var10_11 = new DataDestinationTestConnectionDTO(v19, v20, null, 4, null);
                        }
                        return var10_11;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataDestinationTestConnectionDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    public static /* synthetic */ DataFetcher testHttpDataDestinationConnectionHandler$default(DataDestinationMutations dataDestinationMutations, long l, int n, Object object) {
        if ((n & 1) != 0) {
            l = 5000L;
        }
        return dataDestinationMutations.testHttpDataDestinationConnectionHandler(l);
    }

    @NotNull
    public final DataFetcher<CompletionStage<DataDestinationSchemaValidationDTO>> validateHttpSchemaHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super DataDestinationSchemaValidationDTO>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            public final Object invokeSuspend(Object object) {
                IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        DataDestinationSchemaValidationDTO dataDestinationSchemaValidationDTO;
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        Object object2 = env.getArgument("schema");
                        Intrinsics.checkNotNull((Object)object2);
                        String schema = (String)object2;
                        String schemaEngine = (String)env.getArgument("schemaEngine");
                        Object object3 = env.getArgument("mockEvents");
                        Intrinsics.checkNotNull((Object)object3);
                        List mockEvents = DataDestinationMutations.access$getMockEventsFromMap(this.this$0, (List)object3);
                        try {
                            JsonObject payload = DataDestinationMutations.access$getSchemaParser$p(this.this$0).traverseAndReplace(schema, schemaEngine, mockEvents);
                            dataDestinationSchemaValidationDTO = new DataDestinationSchemaValidationDTO(payload.toString(), null, 2, null);
                        }
                        catch (Exception ex) {
                            dataDestinationSchemaValidationDTO = new DataDestinationSchemaValidationDTO(null, ex.getMessage());
                        }
                        return dataDestinationSchemaValidationDTO;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super DataDestinationSchemaValidationDTO> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    private final List<ServerSideEvent> getMockEventsFromMap(List<? extends Map<String, Object>> input) {
        void $this$mapTo$iv$iv;
        Iterable $this$map$iv = input;
        boolean $i$f$map = false;
        Iterable iterable = $this$map$iv;
        Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
        boolean $i$f$mapTo = false;
        for (Object item$iv$iv : $this$mapTo$iv$iv) {
            void it;
            Map map = (Map)item$iv$iv;
            Collection collection = destination$iv$iv;
            boolean bl = false;
            void var11_11 = it;
            String string = "_eventTime";
            Object v = it.get("eventTime");
            Intrinsics.checkNotNull(v, (String)"null cannot be cast to non-null type kotlin.String");
            String string2 = (String)v;
            var11_11.put(string, string2);
            String json = gson.toJson((Object)it);
            collection.add((ServerSideEvent)gson.fromJson(json, ServerSideEvent.class));
        }
        return (List)destination$iv$iv;
    }

    @NotNull
    public final DataFetcher<CompletionStage<String>> deleteDataDestinationHandler() {
        return CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)this.scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super String>, Object>(this, null){
            int label;
            /* synthetic */ Object L$0;
            final /* synthetic */ DataDestinationMutations this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * WARNING - void declaration
             * Enabled force condition propagation
             * Lifted jumps to return sites
             */
            public final Object invokeSuspend(Object object) {
                Object object2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)object);
                        DataFetchingEnvironment env = (DataFetchingEnvironment)this.L$0;
                        String tenantId = DataDestinationMutations.access$getTenantIdFromEnv(this.this$0, env);
                        Object object3 = env.getArgument("id");
                        Intrinsics.checkNotNull((Object)object3);
                        String id = (String)object3;
                        this.L$0 = id;
                        this.label = 1;
                        Object object4 = DataDestinationMutations.access$getDataDestinationManager$p(this.this$0).deleteDataDestination(tenantId, id, (Continuation<? super Unit>)((Continuation)this));
                        if (object4 != object2) return id;
                        return object2;
                    }
                    case 1: {
                        void $result;
                        String id = (String)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        Object object4 = $result;
                        return id;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super String> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * Unable to fully structure code
     */
    private final Object updateCapiConfigAndAssociatedPipelines(String var1_1, String var2_2, String var3_3, String var4_4, String var5_5, String var6_6, DataDestinationDTO var7_7, boolean var8_8, Continuation<? super Unit> $completion) {
        block22: {
            if (!($completion instanceof updateCapiConfigAndAssociatedPipelines.1)) ** GOTO lbl-1000
            var31_10 = $completion;
            if ((var31_10.label & -2147483648) != 0) {
                var31_10.label -= -2147483648;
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
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ DataDestinationMutations this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return DataDestinationMutations.access$updateCapiConfigAndAssociatedPipelines(this.this$0, null, null, null, null, null, null, null, false, (Continuation)this);
                    }
                };
            }
            $result = $continuation.result;
            var32_12 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $this$filter$iv = destination.getAssociatedPipelines();
                    $i$f$filter = false;
                    var14_17 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (Object element$iv$iv : $this$filterTo$iv$iv) {
                        it = (PipelineBasicInfoDTO)element$iv$iv;
                        $i$a$-filter-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$sgwPixelId$1 = false;
                        if (!(it.getType() == PipelineType.GATEWAY_PIPELINE)) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    $i$f$filter = ((Iterable)((List)destination$iv$iv)).iterator();
lbl25:
                    // 2 sources

                    while ($i$f$filter.hasNext()) {
                        pipeline = (PipelineBasicInfoDTO)$i$f$filter.next();
                        $i$a$-firstNotNullOfOrNull-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$sgwPixelId$2 = false;
                        $continuation.L$0 = this;
                        $continuation.L$1 = tenantId;
                        $continuation.L$2 = id;
                        $continuation.L$3 = metaDatasetId;
                        $continuation.L$4 = accessToken;
                        $continuation.L$5 = apiVersion;
                        $continuation.L$6 = businessId;
                        $continuation.L$7 = destination;
                        $continuation.L$8 = $i$f$filter;
                        $continuation.Z$0 = updateOB;
                        $continuation.label = 1;
                        v0 = this.pipelineManager.getPipelineConfig(tenantId, pipeline.getId(), (Continuation<? super PipelineConfig>)$continuation);
                        if (v0 == var32_12) {
                            return var32_12;
                        }
                        ** GOTO lbl58
                    }
                    break;
                }
                case 1: {
                    $i$a$-firstNotNullOfOrNull-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$sgwPixelId$2 = false;
                    updateOB = $continuation.Z$0;
                    $i$f$filter = (Iterator<T>)$continuation.L$8;
                    destination = (DataDestinationDTO)$continuation.L$7;
                    businessId = (String)$continuation.L$6;
                    apiVersion = (String)$continuation.L$5;
                    accessToken = (String)$continuation.L$4;
                    metaDatasetId = (String)$continuation.L$3;
                    id = (String)$continuation.L$2;
                    tenantId = (String)$continuation.L$1;
                    this = (DataDestinationMutations)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl58:
                    // 2 sources

                    $this$firstOrNull$iv = ((PipelineConfig)v0).getSourceConfig();
                    $i$f$firstOrNull = false;
                    for (E element$iv : $this$firstOrNull$iv) {
                        it = (SourceConfig)element$iv;
                        $i$a$-firstOrNull-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$sgwPixelId$2$1 = false;
                        if (!Intrinsics.areEqual((Object)it.getType(), (Object)DataSourceType.ADVERTISER_HOSTED_PIXEL.toString())) continue;
                        v1 = element$iv;
                        ** GOTO lbl68
                    }
                    v1 = null;
lbl68:
                    // 2 sources

                    if ((pipeline = (SourceConfig)v1) == null) ** GOTO lbl25
                    v2 = pipeline;
                    break block22;
                }
            }
            v2 = null;
        }
        var11_35 = v2;
        sgwPixelId = var11_35 != null ? var11_35.getId() : null;
        $continuation.L$0 = this;
        $continuation.L$1 = tenantId;
        $continuation.L$2 = metaDatasetId;
        $continuation.L$3 = accessToken;
        $continuation.L$4 = apiVersion;
        $continuation.L$5 = businessId;
        $continuation.L$6 = destination;
        $continuation.L$7 = null;
        $continuation.L$8 = null;
        $continuation.label = 2;
        v3 = this.dataDestinationManager.updateDataDestinationCapiConfig(tenantId, var2_2, metaDatasetId, accessToken, apiVersion, businessId, updateOB != false, sgwPixelId, (Continuation<? super DataDestinationDTO>)$continuation);
        if (v3 == var32_12) {
            return var32_12;
        }
        ** GOTO lbl99
        {
            case 2: {
                destination = (DataDestinationDTO)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl99:
                // 2 sources

                $this$map$iv = destination.getAssociatedPipelines();
                $i$f$map = false;
                $i$f$filter = $this$map$iv;
                destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                $i$f$mapTo = false;
                var16_23 = $this$mapTo$iv$iv.iterator();
lbl105:
                // 2 sources

                while (var16_23.hasNext()) {
                    item$iv$iv = var16_23.next();
                    element$iv$iv = (PipelineBasicInfoDTO)item$iv$iv;
                    var29_44 = destination$iv$iv;
                    $i$a$-map-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$2 = false;
                    $continuation.L$0 = this;
                    $continuation.L$1 = tenantId;
                    $continuation.L$2 = metaDatasetId;
                    $continuation.L$3 = accessToken;
                    $continuation.L$4 = apiVersion;
                    $continuation.L$5 = businessId;
                    $continuation.L$6 = destination$iv$iv;
                    $continuation.L$7 = var16_23;
                    $continuation.L$8 = var29_44;
                    $continuation.L$9 = null;
                    $continuation.label = 3;
                    v4 = this.pipelineManager.getPipelineConfig(tenantId, it.getId(), (Continuation<? super PipelineConfig>)$continuation);
                    if (v4 == var32_12) {
                        return var32_12;
                    }
                    ** GOTO lbl141
                }
                break;
            }
            case 3: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$2 = false;
                var29_44 = (Collection)$continuation.L$8;
                var16_23 = (Iterator<T>)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl141:
                // 2 sources

                pipelineConfig = (PipelineConfig)v4;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = metaDatasetId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = destination$iv$iv;
                $continuation.L$7 = var16_23;
                $continuation.L$8 = pipelineConfig;
                $continuation.L$9 = var29_44;
                $continuation.label = 4;
                v5 = this.updateAppConfigSKANAndAEM(pipelineConfig, tenantId, (Continuation<? super Unit>)$continuation);
                if (v5 == var32_12) {
                    return var32_12;
                }
                ** GOTO lbl173
            }
            case 4: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$2 = false;
                var29_44 = (Collection)$continuation.L$9;
                pipelineConfig = (PipelineConfig)$continuation.L$8;
                var16_23 = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl173:
                // 2 sources

                $this$firstOrNull$iv = pipelineConfig.getSourceConfig();
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    source = (SourceConfig)element$iv;
                    $i$a$-firstOrNull-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$2$sourceId$1 = false;
                    if (!Intrinsics.areEqual((Object)source.getType(), (Object)DataSourceType.META_PIXEL.toString())) continue;
                    v6 = element$iv;
                    ** GOTO lbl182
                }
                v6 = null;
lbl182:
                // 2 sources

                var27_42 = v6;
                v7 = sourceId = var27_42 != null ? var27_42.getId() : null;
                if (sourceId == null) ** GOTO lbl247
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = metaDatasetId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = destination$iv$iv;
                $continuation.L$7 = var16_23;
                $continuation.L$8 = var29_44;
                $continuation.L$9 = null;
                $continuation.label = 5;
                v8 = this.dataSourceDbDao.getById(tenantId, sourceId, (Continuation)$continuation);
                if (v8 == var32_12) {
                    return var32_12;
                }
                ** GOTO lbl215
            }
            case 5: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$2 = false;
                var29_44 = (Collection)$continuation.L$8;
                var16_23 = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl215:
                // 2 sources

                v9 = source = (DataSourceConfig)v8;
                Intrinsics.checkNotNull((Object)v9);
                ConversionKt.writeConfig((Map)v9.getCustomConfigs(), (String)MetaCAPIConfig.Companion.getKey(), (Object)new MetaCAPIConfig(accessToken, metaDatasetId, apiVersion, businessId, null, 16, null));
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = metaDatasetId;
                $continuation.L$3 = accessToken;
                $continuation.L$4 = apiVersion;
                $continuation.L$5 = businessId;
                $continuation.L$6 = destination$iv$iv;
                $continuation.L$7 = var16_23;
                $continuation.L$8 = var29_44;
                $continuation.label = 6;
                v10 = this.dataSourceDbDao.update(tenantId, source, (Continuation)$continuation);
                if (v10 == var32_12) {
                    return var32_12;
                }
                ** GOTO lbl247
            }
            case 6: {
                $i$f$map = false;
                $i$f$mapTo = false;
                $i$a$-map-DataDestinationMutations$updateCapiConfigAndAssociatedPipelines$2 = false;
                var29_44 = (Collection)$continuation.L$8;
                var16_23 = (Iterator)$continuation.L$7;
                destination$iv$iv = (Collection)$continuation.L$6;
                businessId = (String)$continuation.L$5;
                apiVersion = (String)$continuation.L$4;
                accessToken = (String)$continuation.L$3;
                metaDatasetId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl247:
                // 3 sources

                var29_44.add(Unit.INSTANCE);
                ** GOTO lbl105
            }
        }
        (List)destination$iv$iv;
        return Unit.INSTANCE;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object updateCapiConfigAndAssociatedPipelines$default(DataDestinationMutations dataDestinationMutations, String string, String string2, String string3, String string4, String string5, String string6, DataDestinationDTO dataDestinationDTO, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 0x80) != 0) {
            bl = false;
        }
        return dataDestinationMutations.updateCapiConfigAndAssociatedPipelines(string, string2, string3, string4, string5, string6, dataDestinationDTO, bl, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object createBasicDataDestination(@NotNull String var1_1, @NotNull String var2_2, @NotNull DataDestinationType var3_3, @NotNull PipelineConfig var4_4, @NotNull String var5_5, @NotNull Continuation<? super DataDestinationDTO> $completion) {
        if (!($completion instanceof createBasicDataDestination.1)) ** GOTO lbl-1000
        var17_7 = $completion;
        if ((var17_7.label & -2147483648) != 0) {
            var17_7.label -= -2147483648;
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
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.createBasicDataDestination(null, null, null, null, null, (Continuation<? super DataDestinationDTO>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var18_9 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                id = this.idGenerator.generateIdForDataDestination();
                pipelineId = pipelineConfig.getId();
                dataDestinationConfig = new DataDestinationConfig(id, name, type.name(), true, null, 16, null);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = name;
                $continuation.L$3 = type;
                $continuation.L$4 = pipelineConfig;
                $continuation.L$5 = sessionId;
                $continuation.L$6 = id;
                $continuation.L$7 = pipelineId;
                $continuation.L$8 = dataDestinationConfig;
                $continuation.label = 1;
                v0 = this.dataDestinationManager.createDataDestination(tenantId, dataDestinationConfig, (Continuation<? super Unit>)$continuation);
                if (v0 == var18_9) {
                    return var18_9;
                }
                ** GOTO lbl41
            }
            case 1: {
                dataDestinationConfig = (DataDestinationConfig)$continuation.L$8;
                pipelineId = (String)$continuation.L$7;
                id = (String)$continuation.L$6;
                sessionId = (String)$continuation.L$5;
                pipelineConfig = (PipelineConfig)$continuation.L$4;
                type = (DataDestinationType)$continuation.L$3;
                name = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl41:
                // 2 sources

                DataDestinationMutationsKt.access$getLogger$p().info("Created destination [name: " + name + ", type: " + type + ", id: " + id + "]");
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = type;
                $continuation.L$3 = pipelineConfig;
                $continuation.L$4 = sessionId;
                $continuation.L$5 = id;
                $continuation.L$6 = dataDestinationConfig;
                $continuation.L$7 = null;
                $continuation.L$8 = null;
                $continuation.label = 2;
                v1 = this.pipelineManager.addDataDestination(tenantId, pipelineId, dataDestinationConfig.getId(), dataDestinationConfig.getType(), (Continuation<? super Unit>)$continuation);
                if (v1 == var18_9) {
                    return var18_9;
                }
                ** GOTO lbl66
            }
            case 2: {
                dataDestinationConfig = (DataDestinationConfig)$continuation.L$6;
                id = (String)$continuation.L$5;
                sessionId = (String)$continuation.L$4;
                pipelineConfig = (PipelineConfig)$continuation.L$3;
                type = (DataDestinationType)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl66:
                // 2 sources

                var11_13 = pipelineConfig.getId();
                var12_14 = pipelineConfig.getType();
                var13_15 = type.toString();
                var10_16 = new FunnelEventPipelineData(null, null, id, var13_15, var11_13, var12_14, null, null, 195, null);
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = type;
                $continuation.L$3 = pipelineConfig;
                $continuation.L$4 = sessionId;
                $continuation.L$5 = id;
                $continuation.L$6 = dataDestinationConfig;
                $continuation.label = 3;
                v2 = this.telemetryLogger.logFunnelEvent(new FunnelEvent("destination_create", sessionId, tenantId, null, var10_16, null, 40, null), (Continuation)$continuation);
                if (v2 == var18_9) {
                    return var18_9;
                }
                ** GOTO lbl92
            }
            case 3: {
                dataDestinationConfig = (DataDestinationConfig)$continuation.L$6;
                id = (String)$continuation.L$5;
                sessionId = (String)$continuation.L$4;
                pipelineConfig = (PipelineConfig)$continuation.L$3;
                type = (DataDestinationType)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl92:
                // 2 sources

                if (((Collection)pipelineConfig.getSourceConfig()).isEmpty() == false) {
                    var11_13 = pipelineConfig.getId();
                    var12_14 = pipelineConfig.getType();
                    var13_15 = type.toString();
                    var14_17 = CollectionsKt.joinToString$default((Iterable)pipelineConfig.getSourceConfig(), (CharSequence)",", null, null, (int)0, null, (Function1)createBasicDataDestination.2.INSTANCE, (int)30, null);
                    var15_18 = CollectionsKt.joinToString$default((Iterable)pipelineConfig.getSourceConfig(), (CharSequence)",", null, null, (int)0, null, (Function1)createBasicDataDestination.3.INSTANCE, (int)30, null);
                    var10_16 = new FunnelEventPipelineData(var15_18, var14_17, id, var13_15, var11_13, var12_14, null, null, 192, null);
                    $continuation.L$0 = dataDestinationConfig;
                    $continuation.L$1 = null;
                    $continuation.L$2 = null;
                    $continuation.L$3 = null;
                    $continuation.L$4 = null;
                    $continuation.L$5 = null;
                    $continuation.L$6 = null;
                    $continuation.label = 4;
                    v3 = this.telemetryLogger.logFunnelEvent(new FunnelEvent("pipeline_complete_setup", sessionId, var1_1, null, var10_16, null, 40, null), (Continuation)$continuation);
                    if (v3 == var18_9) {
                        return var18_9;
                    }
                }
                ** GOTO lbl115
            }
            case 4: {
                dataDestinationConfig = (DataDestinationConfig)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl115:
                // 2 sources

                return new DataDestinationDTO(dataDestinationConfig.getId(), dataDestinationConfig.getName(), DataDestinationType.valueOf((String)dataDestinationConfig.getType()), dataDestinationConfig.getEnabled(), null, null, null, 112, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateAppConfigSKANAndAEM(@NotNull PipelineConfig var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof updateAppConfigSKANAndAEM.1)) ** GOTO lbl-1000
        var13_4 = $completion;
        if ((var13_4.label & -2147483648) != 0) {
            var13_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                /* synthetic */ Object result;
                final /* synthetic */ DataDestinationMutations this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateAppConfigSKANAndAEM(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $this$firstOrNull$iv = pipelineConfig.getSourceConfig();
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    it = (SourceConfig)element$iv;
                    $i$a$-firstOrNull-DataDestinationMutations$updateAppConfigSKANAndAEM$sdkSourceId$1 = false;
                    if (!Intrinsics.areEqual((Object)it.getType(), (Object)DataSourceType.ADVERTISER_HOSTED_SDK.toString())) continue;
                    v0 = element$iv;
                    ** GOTO lbl21
                }
                v0 = null;
lbl21:
                // 2 sources

                var5_13 = v0;
                if (var5_13 == null || (var6_7 = var5_13.getId()) == null) {
                    return Unit.INSTANCE;
                }
                sdkSourceId = var6_7;
                $continuation.L$0 = this;
                $continuation.L$1 = tenantId;
                $continuation.L$2 = sdkSourceId;
                $continuation.label = 1;
                v1 = this.pipelineManager.getCAPIConfigFromPipelineConfig(tenantId, (PipelineConfig)pipelineConfig, (Continuation<? super MetaCAPIConfig>)$continuation);
                if (v1 == var14_6) {
                    return var14_6;
                }
                ** GOTO lbl39
            }
            case 1: {
                sdkSourceId = (String)$continuation.L$2;
                tenantId = (String)$continuation.L$1;
                this = (DataDestinationMutations)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl39:
                // 2 sources

                v2 = (MetaCAPIConfig)v1;
                if (v2 == null) {
                    return Unit.INSTANCE;
                }
                capiConfig = v2;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.label = 2;
                v3 = this.ahSdkManager.refreshConfig(tenantId, sdkSourceId, capiConfig, (Continuation)$continuation);
                if (v3 == var14_6) {
                    return var14_6;
                }
                ** GOTO lbl54
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl54:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final String getTenantIdFromEnv(DataFetchingEnvironment env) {
        Object object = env.getGraphQlContext().get((Object)TENANT_ID);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (String)object;
    }

    private final Map<String, Object> getInputFromEnv(DataFetchingEnvironment env) {
        Object object = env.getArgument(INPUT);
        Intrinsics.checkNotNull((Object)object);
        return (Map)object;
    }

    public static final /* synthetic */ String access$getTenantIdFromEnv(DataDestinationMutations $this, DataFetchingEnvironment env) {
        return $this.getTenantIdFromEnv(env);
    }

    public static final /* synthetic */ Map access$getInputFromEnv(DataDestinationMutations $this, DataFetchingEnvironment env) {
        return $this.getInputFromEnv(env);
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(DataDestinationMutations $this) {
        return $this.configDao;
    }

    public static final /* synthetic */ AHPConfigFeatures access$getAhpConfigFeatures$p(DataDestinationMutations $this) {
        return $this.ahpConfigFeatures;
    }

    public static final /* synthetic */ PipelineManager access$getPipelineManager$p(DataDestinationMutations $this) {
        return $this.pipelineManager;
    }

    public static final /* synthetic */ InfraTelemetryPublisher access$getTelemetryLogger$p(DataDestinationMutations $this) {
        return $this.telemetryLogger;
    }

    public static final /* synthetic */ DataDestinationManager access$getDataDestinationManager$p(DataDestinationMutations $this) {
        return $this.dataDestinationManager;
    }

    public static final /* synthetic */ Object access$updateCapiConfigAndAssociatedPipelines(DataDestinationMutations $this, String tenantId, String id, String metaDatasetId, String accessToken, String apiVersion, String businessId, DataDestinationDTO destination, boolean updateOB, Continuation $completion) {
        return $this.updateCapiConfigAndAssociatedPipelines(tenantId, id, metaDatasetId, accessToken, apiVersion, businessId, destination, updateOB, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Map access$mapToCustomHeaders(DataDestinationMutations $this, List customHeadersList) {
        return $this.mapToCustomHeaders(customHeadersList);
    }

    public static final /* synthetic */ DataDestinationAuthHandler access$getAuthHandler$p(DataDestinationMutations $this) {
        return $this.authHandler;
    }

    public static final /* synthetic */ Map access$getCustomHeadersFromMap(DataDestinationMutations $this, List input) {
        return $this.getCustomHeadersFromMap(input);
    }

    public static final /* synthetic */ List access$getMockEventsFromMap(DataDestinationMutations $this, List input) {
        return $this.getMockEventsFromMap(input);
    }

    public static final /* synthetic */ EventCustomSchemaParser access$getSchemaParser$p(DataDestinationMutations $this) {
        return $this.schemaParser;
    }

    public static final /* synthetic */ JsonObject access$getRequestBody(DataDestinationMutations $this, DataDestinationDTO destination) {
        return $this.getRequestBody(destination);
    }

    public static final /* synthetic */ WebClient access$getWebClient$p(DataDestinationMutations $this) {
        return $this.webClient;
    }

    public static final /* synthetic */ WebRequestScreenerImpl access$getWebRequestScreener$p(DataDestinationMutations $this) {
        return $this.webRequestScreener;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/mutators/DataDestinationMutations$Companion;", "", "()V", "INPUT", "", "OPEN_CONNECTOR_COUNT_LIMIT", "", "TENANT_ID", "gson", "Lcom/google/gson/Gson;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[DataDestinationType.values().length];
            try {
                nArray[DataDestinationType.GOOGLE_BIGQUERY_API.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[DataDestinationType.CUSTOM_HTTP_API.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

