/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.MetersTimer
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.datamodels.tenant.Tenant
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService$CloudStorageProvider
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.UsageTracker
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdValidationResult
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventSourceTenantAwareConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventTaskState
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.JobStatus
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.vos.PipelineDataRequestVO
 *  com.google.gson.Gson
 *  io.micrometer.core.instrument.Timer$Sample
 *  io.micrometer.core.instrument.config.InvalidConfigurationException
 *  io.vertx.core.Future
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.ext.web.client.WebClient
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  javax.inject.Inject
 *  javax.inject.Named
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
 *  kotlin.random.Random
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Job
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.apache.commons.text.StringEscapeUtils
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.capig.extension.service.meters.MetersTimer;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.datamodels.tenant.Tenant;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlagSet;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.UsageTracker;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdValidationResult;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventSourceTenantAwareConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.FileEventTaskState;
import com.facebook.business.cloudbridge.storage.config.dataobjects.JobStatus;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.vos.PipelineDataRequestVO;
import com.google.gson.Gson;
import io.micrometer.core.instrument.Timer;
import io.micrometer.core.instrument.config.InvalidConfigurationException;
import io.vertx.core.Future;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.ext.web.client.WebClient;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.time.Duration;
import java.time.Instant;
import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import javax.inject.Inject;
import javax.inject.Named;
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
import kotlin.random.Random;
import kotlin.text.StringsKt;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Job;
import mu.KLogger;
import mu.KotlinLogging;
import org.apache.commons.text.StringEscapeUtils;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00de\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0007\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0002\b\b\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010$\n\u0000\n\u0002\u0010#\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0010 \n\u0002\b\u0006\u0018\u0000 j2\u00020\u0001:\u0001jB\u0081\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\b\b\u0001\u0010\u001e\u001a\u00020\u001f\u00a2\u0006\u0002\u0010 J&\u00102\u001a\u0002032\u0006\u00104\u001a\u0002052\u0006\u00106\u001a\u00020(2\u0006\u00107\u001a\u00020(H\u0082@\u00a2\u0006\u0002\u00108J\u001a\u00109\u001a\u0004\u0018\u00010(2\b\u0010:\u001a\u0004\u0018\u00010(H\u0082@\u00a2\u0006\u0002\u0010;J\u0010\u0010<\u001a\u00020=H\u0080@\u00a2\u0006\u0004\b>\u0010?J\"\u0010@\u001a\u0004\u0018\u00010(2\u0006\u0010A\u001a\u00020B2\u0006\u0010C\u001a\u00020(H\u0080@\u00a2\u0006\u0004\bD\u0010EJ\u0018\u0010F\u001a\u00020G2\u0006\u00107\u001a\u00020(2\b\b\u0002\u0010H\u001a\u00020=J\"\u0010I\u001a\u00020J2\u0006\u00107\u001a\u00020(2\b\b\u0002\u0010H\u001a\u00020=H\u0080@\u00a2\u0006\u0004\bK\u0010LJ\u0006\u0010M\u001a\u00020GJ(\u0010N\u001a\u00020J2\u0006\u00107\u001a\u00020(2\u0006\u0010C\u001a\u00020(2\b\b\u0002\u0010H\u001a\u00020=H\u0082@\u00a2\u0006\u0002\u0010OJ8\u0010P\u001a\u00020J2\u0006\u0010Q\u001a\u00020(2\u0006\u0010R\u001a\u00020S2\u0006\u0010T\u001a\u00020(2\u0006\u0010C\u001a\u00020(2\b\b\u0002\u0010H\u001a\u00020=H\u0082@\u00a2\u0006\u0002\u0010UJ>\u0010V\u001a\u00020J2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0X2\u0006\u0010Q\u001a\u00020(2\u0010\b\u0002\u0010Y\u001a\n\u0012\u0004\u0012\u00020(\u0018\u00010ZH\u0080@\u00a2\u0006\u0004\b[\u0010\\J.\u0010]\u001a\u0004\u0018\u00010^2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0X2\u0006\u0010Q\u001a\u00020(H\u0080@\u00a2\u0006\u0004\b_\u0010`J,\u0010a\u001a\u00020J2\u0012\u0010W\u001a\u000e\u0012\u0004\u0012\u00020(\u0012\u0004\u0012\u00020(0X2\u0006\u0010Q\u001a\u00020(H\u0080@\u00a2\u0006\u0004\bb\u0010`J&\u0010c\u001a\u00020J2\f\u0010d\u001a\b\u0012\u0004\u0012\u0002050e2\u0006\u0010f\u001a\u00020(H\u0080@\u00a2\u0006\u0004\bg\u0010hJ\u0010\u0010i\u001a\u0002052\u0006\u00104\u001a\u000205H\u0002R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020$X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010'\u001a\u00020(X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0016\u0010)\u001a\n +*\u0004\u0018\u00010*0*X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010/R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006k"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/FileEventsHandler;", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configAccessor", "Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "tenantDbDao", "Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;", "dataSourceIdHelper", "Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;", "dispatcher", "Lcom/facebook/business/pipeline/api/PipelineDispatcher;", "eventConverter", "Lcom/facebook/business/cloudbridge/dataplane/StandardCsvEventConverter;", "storageServiceFactory", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageServiceFactory;", "metrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "cloudbridgeFlags", "Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;", "domainHelper", "Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;", "infraTelemetryPublisher", "Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;", "userDataFieldProcessor", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;", "secretService", "Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;Lcom/facebook/business/cloudbridge/dao/tenant/TenantDbDao;Lcom/facebook/business/cloudbridge/pipeline/source/util/DataSourceIdHelper;Lcom/facebook/business/pipeline/api/PipelineDispatcher;Lcom/facebook/business/cloudbridge/dataplane/StandardCsvEventConverter;Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageServiceFactory;Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/flags/CloudbridgeFlags;Lcom/facebook/business/cloudbridge/domainmanagement/DomainHelper;Lcom/facebook/business/cloudbridge/telemetry/InfraTelemetryPublisher;Lcom/facebook/business/cloudbridge/service/eventbridge/data/textprocessors/UserDataFieldProcessor;Lcom/facebook/business/cloudbridge/infra/core/ClusterSecretService;Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;)V", "getConfigAccessor", "()Lcom/facebook/business/cloudbridge/storage/config/TenantAwareConfigDao;", "deleteFileTracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "fileEventProcessTracker", "fileTracker", "host", "", "jobTTL", "Ljava/time/Duration;", "kotlin.jvm.PlatformType", "logger", "Lmu/KLogger;", "getScopes", "()Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "webClient", "Lio/vertx/ext/web/client/WebClient;", "buildPipelineDataRequest", "Lcom/facebook/business/pipeline/api/vos/PipelineDataRequestVO;", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "dataSourceId", "requestId", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "checkPixelToUse", "pixelInFile", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "featureEnabled", "", "featureEnabled$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "generateCredString", "config", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/FileEventSourceTenantAwareConfig;", "tenantId", "generateCredString$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/FileEventSourceTenantAwareConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handle", "Lkotlinx/coroutines/Job;", "sendBatchedServerEvents", "handleAllTenants", "", "handleAllTenants$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17", "(Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "handleOnce", "handleSuspend", "(Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processFile", "taskId", "fetcher", "Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService;", "fileToProcess", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/infra/core/storage/CloudStorageService;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "processRow", "row", "", "invalidPixels", "", "processRow$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17", "(Ljava/util/Map;Ljava/lang/String;Ljava/util/Set;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "rowToProcessableEvent", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "rowToProcessableEvent$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17", "(Ljava/util/Map;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "sendRowsAsServerEvents", "sendRowsAsServerEvents$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17", "sendServerSideEvents", "events", "", "datasetId", "sendServerSideEvents$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17", "(Ljava/util/List;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateEvent", "Companion", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
@SourceDebugExtension(value={"SMAP\nFileEventsHandler.kt\nKotlin\n*S Kotlin\n*F\n+ 1 FileEventsHandler.kt\ncom/facebook/business/cloudbridge/dataplane/FileEventsHandler\n+ 2 CloudbridgeMetricsTracker.kt\ncom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker\n+ 3 MetersTimer.kt\ncom/facebook/business/capig/extension/service/meters/MetersTimer\n+ 4 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 5 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,498:1\n59#2,2:499\n61#2:504\n62#2,2:513\n66#2:516\n59#2,2:522\n61#2:527\n62#2,2:529\n66#2:532\n59#2,2:534\n61#2:539\n62#2,2:541\n66#2:544\n55#3,3:501\n59#3:515\n55#3,3:524\n59#3:531\n55#3,3:536\n59#3:543\n1#4:505\n1#4:512\n1#4:528\n1#4:533\n1#4:540\n1#4:545\n774#5:506\n865#5:507\n2632#5,3:508\n866#5:511\n865#5:517\n2632#5,3:518\n866#5:521\n295#5,2:546\n1557#5:548\n1628#5,3:549\n*S KotlinDebug\n*F\n+ 1 FileEventsHandler.kt\ncom/facebook/business/cloudbridge/dataplane/FileEventsHandler\n*L\n131#1:499,2\n131#1:504\n131#1:513,2\n131#1:516\n177#1:522,2\n177#1:527\n177#1:529,2\n177#1:532\n213#1:534,2\n213#1:539\n213#1:541,2\n213#1:544\n131#1:501,3\n131#1:515\n177#1:524,3\n177#1:531\n213#1:536,3\n213#1:543\n131#1:505\n177#1:528\n213#1:540\n134#1:506\n134#1:507\n134#1:508,3\n134#1:511\n134#1:517\n134#1:518,3\n134#1:521\n367#1:546,2\n434#1:548\n434#1:549,3\n*E\n"})
public final class FileEventsHandler {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudBridgeScopes scopes;
    @NotNull
    private final TenantAwareConfigDao configAccessor;
    @NotNull
    private final TenantDbDao tenantDbDao;
    @NotNull
    private final DataSourceIdHelper dataSourceIdHelper;
    @NotNull
    private final PipelineDispatcher dispatcher;
    @NotNull
    private final StandardCsvEventConverter eventConverter;
    @NotNull
    private final CloudStorageServiceFactory storageServiceFactory;
    @NotNull
    private final CloudbridgeMetrics metrics;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeFlags cloudbridgeFlags;
    @NotNull
    private final DomainHelper domainHelper;
    @NotNull
    private final InfraTelemetryPublisher infraTelemetryPublisher;
    @NotNull
    private final UserDataFieldProcessor userDataFieldProcessor;
    @NotNull
    private final ClusterSecretService secretService;
    @NotNull
    private final WebClientFactory webClientFactory;
    @NotNull
    private final KLogger logger;
    @NotNull
    private String host;
    private final Duration jobTTL;
    @NotNull
    private final WebClient webClient;
    @NotNull
    private final CloudbridgeMetricsTracker fileEventProcessTracker;
    @NotNull
    private final CloudbridgeMetricsTracker fileTracker;
    @NotNull
    private final CloudbridgeMetricsTracker deleteFileTracker;
    @NotNull
    public static final String FILE_SOURCE = "file_source";
    @NotNull
    private static final List<String> IGNORE_FILE_PREFIXES;

    @Inject
    public FileEventsHandler(@NotNull CloudBridgeScopes scopes, @NotNull TenantAwareConfigDao configAccessor, @NotNull TenantDbDao tenantDbDao, @NotNull DataSourceIdHelper dataSourceIdHelper, @NotNull PipelineDispatcher dispatcher, @NotNull StandardCsvEventConverter eventConverter, @NotNull CloudStorageServiceFactory storageServiceFactory, @NotNull CloudbridgeMetrics metrics, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeFlags cloudbridgeFlags, @NotNull DomainHelper domainHelper, @NotNull InfraTelemetryPublisher infraTelemetryPublisher, @NotNull UserDataFieldProcessor userDataFieldProcessor, @NotNull ClusterSecretService secretService, @Named(value="WebClientFactory Default") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configAccessor, (String)"configAccessor");
        Intrinsics.checkNotNullParameter((Object)tenantDbDao, (String)"tenantDbDao");
        Intrinsics.checkNotNullParameter((Object)dataSourceIdHelper, (String)"dataSourceIdHelper");
        Intrinsics.checkNotNullParameter((Object)dispatcher, (String)"dispatcher");
        Intrinsics.checkNotNullParameter((Object)eventConverter, (String)"eventConverter");
        Intrinsics.checkNotNullParameter((Object)storageServiceFactory, (String)"storageServiceFactory");
        Intrinsics.checkNotNullParameter((Object)metrics, (String)"metrics");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)cloudbridgeFlags, (String)"cloudbridgeFlags");
        Intrinsics.checkNotNullParameter((Object)domainHelper, (String)"domainHelper");
        Intrinsics.checkNotNullParameter((Object)infraTelemetryPublisher, (String)"infraTelemetryPublisher");
        Intrinsics.checkNotNullParameter((Object)userDataFieldProcessor, (String)"userDataFieldProcessor");
        Intrinsics.checkNotNullParameter((Object)secretService, (String)"secretService");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        this.scopes = scopes;
        this.configAccessor = configAccessor;
        this.tenantDbDao = tenantDbDao;
        this.dataSourceIdHelper = dataSourceIdHelper;
        this.dispatcher = dispatcher;
        this.eventConverter = eventConverter;
        this.storageServiceFactory = storageServiceFactory;
        this.metrics = metrics;
        this.clusterMetadata = clusterMetadata;
        this.cloudbridgeFlags = cloudbridgeFlags;
        this.domainHelper = domainHelper;
        this.infraTelemetryPublisher = infraTelemetryPublisher;
        this.userDataFieldProcessor = userDataFieldProcessor;
        this.secretService = secretService;
        this.webClientFactory = webClientFactory;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
        this.host = "";
        this.jobTTL = Duration.ofHours(8L);
        this.webClient = WebClientFactory.build$default((WebClientFactory)this.webClientFactory, null, (Function1)webClient.1.INSTANCE, (int)1, null);
        this.fileEventProcessTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"file_event_process", (boolean)false, (int)2, null);
        this.fileTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"file_handler_list_file", (boolean)false, (int)2, null);
        this.deleteFileTracker = CloudbridgeMetrics.DefaultImpls.tracker$default((CloudbridgeMetrics)this.metrics, (String)"file_handler_delete_file", (boolean)false, (int)2, null);
    }

    @NotNull
    public final CloudBridgeScopes getScopes() {
        return this.scopes;
    }

    @NotNull
    public final TenantAwareConfigDao getConfigAccessor() {
        return this.configAccessor;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object featureEnabled$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(@NotNull Continuation<? super Boolean> $completion) {
        if (!($completion instanceof featureEnabled.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.featureEnabled$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17((Continuation<? super Boolean>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = this.cloudbridgeFlags.get("Offline", (Continuation)$continuation);
                if (v0 == var4_4) {
                    return var4_4;
                }
                ** GOTO lbl20
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl20:
                // 2 sources

                v1 = ((CloudbridgeFlagSet)v0).getBool("offlineBeta");
                return Boxing.boxBoolean((boolean)(v1 != null ? v1 : true));
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     * Unable to fully structure code
     */
    private final Object handleSuspend(String var1_1, String var2_2, boolean var3_3, Continuation<? super Unit> $completion) {
        if (!($completion instanceof handleSuspend.1)) ** GOTO lbl-1000
        var43_5 = $completion;
        if ((var43_5.label & -2147483648) != 0) {
            var43_5.label -= -2147483648;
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
                boolean Z$0;
                /* synthetic */ Object result;
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FileEventsHandler.access$handleSuspend(this.this$0, null, null, false, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var44_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = requestId;
                $continuation.L$2 = tenantId;
                $continuation.Z$0 = sendBatchedServerEvents;
                $continuation.label = 1;
                v0 = this.configAccessor.forTenant(tenantId).readConfigFast(Reflection.getOrCreateKotlinClass(FileEventSourceTenantAwareConfig.class), (Continuation)$continuation);
                if (v0 == var44_7) {
                    return var44_7;
                }
                ** GOTO lbl28
            }
            case 1: {
                sendBatchedServerEvents = $continuation.Z$0;
                tenantId = (String)$continuation.L$2;
                requestId = (String)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl28:
                // 2 sources

                if (!(config = (FileEventSourceTenantAwareConfig)v0).getEnabled()) {
                    this.logger.debug((Function0)handleSuspend.2.INSTANCE);
                    return Unit.INSTANCE;
                }
                $continuation.L$0 = this;
                $continuation.L$1 = requestId;
                $continuation.L$2 = tenantId;
                $continuation.L$3 = config;
                $continuation.Z$0 = sendBatchedServerEvents;
                $continuation.label = 2;
                v1 = this.configAccessor.readConfig(Reflection.getOrCreateKotlinClass(FileEventTaskState.class), (Continuation)$continuation);
                if (v1 == var44_7) {
                    return var44_7;
                }
                ** GOTO lbl49
            }
            case 2: {
                sendBatchedServerEvents = $continuation.Z$0;
                config = (FileEventSourceTenantAwareConfig)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                requestId = (String)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl49:
                // 2 sources

                if (Intrinsics.areEqual((Object)(jobState = (FileEventTaskState)v1).getStatus(), (Object)"Running")) {
                    this.logger.info((Function0)new Function0<Object>(jobState){
                        final /* synthetic */ FileEventTaskState $jobState;
                        {
                            this.$jobState = $jobState;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Job: " + this.$jobState.getTaskId() + " still running, startAt:" + this.$jobState.getStartTime() + ", skipping process file";
                        }
                    });
                    return Unit.INSTANCE;
                }
                v2 = config.getCloudStorageProvider();
                v3 = config.getCustomizedS3Config().getBucket();
                Intrinsics.checkNotNull((Object)v3);
                var40_10 = this.scopes;
                var39_11 = v3;
                var38_12 = v2;
                var37_13 = this.storageServiceFactory;
                $continuation.L$0 = this;
                $continuation.L$1 = requestId;
                $continuation.L$2 = tenantId;
                $continuation.L$3 = var37_13;
                $continuation.L$4 = var38_12;
                $continuation.L$5 = var39_11;
                $continuation.L$6 = var40_10;
                $continuation.Z$0 = sendBatchedServerEvents;
                $continuation.label = 3;
                v4 = this.generateCredString$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(config, tenantId, (Continuation<? super String>)$continuation);
                if (v4 == var44_7) {
                    return var44_7;
                }
                ** GOTO lbl83
            }
            case 3: {
                sendBatchedServerEvents = $continuation.Z$0;
                var40_10 = (CloudBridgeScopes)$continuation.L$6;
                var39_11 = (String)$continuation.L$5;
                var38_12 = (CloudStorageService.CloudStorageProvider)$continuation.L$4;
                var37_13 = (CloudStorageServiceFactory)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                requestId = (String)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v4 = $result;
lbl83:
                // 2 sources

                var41_14 = v4;
                fetcher = var37_13.createCloudStorageService(var38_12, var39_11, var40_10, (String)var41_14);
                this_$iv = this.fileTracker;
                $i$f$track = false;
                if (!((Boolean)this_$iv.isEnabled().invoke()).booleanValue()) break;
                this_$iv$iv = this_$iv.getMeters().timer();
                $i$f$record = false;
                sample$iv$iv = this_$iv$iv.start();
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                var15_23 = this_$iv;
                $this$track_u24lambda_u242_u24lambda_u240$iv = var15_23;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                markCount = UsageTracker.constructor-impl((CloudbridgeMetricsTracker)$this$track_u24lambda_u242_u24lambda_u240$iv);
                $i$a$-track-FileEventsHandler$handleSuspend$files$1 = false;
                $continuation.L$0 = this;
                $continuation.L$1 = requestId;
                $continuation.L$2 = tenantId;
                $continuation.L$3 = fetcher;
                $continuation.L$4 = this_$iv;
                $continuation.L$5 = this_$iv$iv;
                $continuation.L$6 = sample$iv$iv;
                $continuation.L$7 = markCount;
                $continuation.Z$0 = sendBatchedServerEvents;
                $continuation.label = 4;
                v5 = fetcher.listDirectory((Continuation)$continuation);
                ** if (v5 != var44_7) goto lbl115
lbl114:
                // 1 sources

                return var44_7;
lbl115:
                // 1 sources

                ** GOTO lbl136
            }
            case 4: {
                $i$f$track = false;
                $i$f$record = false;
                $i$a$-record-CloudbridgeMetricsTracker$track$1$iv = false;
                $i$a$-runCatching-CloudbridgeMetricsTracker$track$1$1$iv = false;
                $i$a$-track-FileEventsHandler$handleSuspend$files$1 = false;
                sendBatchedServerEvents = $continuation.Z$0;
                markCount = (CloudbridgeMetricsTracker)$continuation.L$7;
                sample$iv$iv = (Timer.Sample)$continuation.L$6;
                this_$iv$iv = (MetersTimer)$continuation.L$5;
                this_$iv = (CloudbridgeMetricsTracker)$continuation.L$4;
                fetcher = (CloudStorageService)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                requestId = (String)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
lbl136:
                    // 2 sources

                    $this$filter$iv = (Iterable)v5;
                    $i$f$filter = false;
                    var22_37 = $this$filter$iv;
                    destination$iv$iv = new ArrayList<E>();
                    $i$f$filterTo = false;
                    for (T element$iv$iv : $this$filterTo$iv$iv) {
                        f = (String)element$iv$iv;
                        $i$a$-filter-FileEventsHandler$handleSuspend$files$1$1 = false;
                        $this$none$iv = FileEventsHandler.IGNORE_FILE_PREFIXES;
                        $i$f$none = false;
                        if (!($this$none$iv instanceof Collection) || !((Collection)$this$none$iv).isEmpty()) ** GOTO lbl149
                        v6 = true;
                        ** GOTO lbl157
lbl149:
                        // 2 sources

                        for (T element$iv : $this$none$iv) {
                            i = (String)element$iv;
                            $i$a$-none-FileEventsHandler$handleSuspend$files$1$1$1 = false;
                            if (!StringsKt.startsWith$default((String)f, (String)i, (boolean)false, (int)2, null)) continue;
                            v6 = false;
                            ** GOTO lbl157
                        }
                        v6 = true;
lbl157:
                        // 3 sources

                        if (!v6) continue;
                        destination$iv$iv.add(element$iv$iv);
                    }
                    it = $this$filter$iv = (List)destination$iv$iv;
                    $i$a$-also-FileEventsHandler$handleSuspend$files$1$2 = false;
                    UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markCount, (double)it.size());
                    var16_24 = Result.constructor-impl((Object)$this$filter$iv);
                    {
                        catch (Throwable var17_26) {
                            var16_24 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)var17_26));
                        }
                    }
                    var15_23 = var16_24;
                    if (Result.exceptionOrNull-impl((Object)var15_23) != null) {
                        $i$a$-onFailure-CloudbridgeMetricsTracker$track$1$2$iv = false;
                        this_$iv.getMeters().errorCounter().increment();
                    }
                    ResultKt.throwOnFailure((Object)var15_23);
                    var36_66 = var15_23;
                    v7 = var36_66;
                    ** GOTO lbl241
                }
                catch (Throwable var36_67) {
                    throw var36_67;
                }
                finally {
                    this_$iv$iv.stop(sample$iv$iv);
                }
            }
        }
        markCount = CloudbridgeMetricsTracker.Companion.getNULL_USAGE-0FyfaWo();
        $i$a$-track-FileEventsHandler$handleSuspend$files$1 = false;
        $continuation.L$0 = this;
        $continuation.L$1 = requestId;
        $continuation.L$2 = tenantId;
        $continuation.L$3 = fetcher;
        $continuation.L$4 = markCount;
        $continuation.L$5 = null;
        $continuation.L$6 = null;
        $continuation.Z$0 = sendBatchedServerEvents;
        $continuation.label = 5;
        v8 = fetcher.listDirectory((Continuation)$continuation);
        if (v8 == var44_7) {
            return var44_7;
        }
        ** GOTO lbl210
        {
            case 5: {
                $i$f$track = false;
                $i$a$-track-FileEventsHandler$handleSuspend$files$1 = false;
                sendBatchedServerEvents = $continuation.Z$0;
                markCount = (CloudbridgeMetricsTracker)$continuation.L$4;
                fetcher = (CloudStorageService)$continuation.L$3;
                tenantId = (String)$continuation.L$2;
                requestId = (String)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v8 = $result;
lbl210:
                // 2 sources

                $this$filter$iv = (Iterable)v8;
                $i$f$filter = false;
                $i$a$-also-FileEventsHandler$handleSuspend$files$1$2 = $this$filter$iv;
                destination$iv$iv = new ArrayList<E>();
                $i$f$filterTo = false;
                for (T element$iv$iv : $this$filterTo$iv$iv) {
                    f = (String)element$iv$iv;
                    $i$a$-filter-FileEventsHandler$handleSuspend$files$1$1 = false;
                    $this$none$iv = FileEventsHandler.IGNORE_FILE_PREFIXES;
                    $i$f$none = false;
                    if (!($this$none$iv instanceof Collection) || !((Collection)$this$none$iv).isEmpty()) ** GOTO lbl223
                    v9 = true;
                    ** GOTO lbl231
lbl223:
                    // 2 sources

                    for (T element$iv : $this$none$iv) {
                        i = (String)element$iv;
                        $i$a$-none-FileEventsHandler$handleSuspend$files$1$1$1 = false;
                        if (!StringsKt.startsWith$default((String)f, (String)i, (boolean)false, (int)2, null)) continue;
                        v9 = false;
                        ** GOTO lbl231
                    }
                    v9 = true;
lbl231:
                    // 3 sources

                    if (!v9) continue;
                    destination$iv$iv.add(element$iv$iv);
                }
                it = var20_32 = (List)destination$iv$iv;
                $i$a$-also-FileEventsHandler$handleSuspend$files$1$2 = false;
                UsageTracker.invoke-impl((CloudbridgeMetricsTracker)markCount, (double)it.size());
                v7 = var20_32;
lbl241:
                // 2 sources

                files = v7;
                if (files.isEmpty()) {
                    this.logger.info((Function0)handleSuspend.4.INSTANCE);
                    return Unit.INSTANCE;
                }
                fileToProcess = (String)CollectionsKt.random((Collection)files, (Random)((Random)Random.Default));
                this.logger.debug((Function0)new Function0<Object>((List<String>)files, fileToProcess){
                    final /* synthetic */ List<String> $files;
                    final /* synthetic */ String $fileToProcess;
                    {
                        this.$files = $files;
                        this.$fileToProcess = $fileToProcess;
                        super(0);
                    }

                    public final Object invoke() {
                        return this.$files.size() + " files found, try processing  " + this.$fileToProcess;
                    }
                });
                taskId = fileToProcess + "-" + requestId;
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.L$5 = null;
                $continuation.L$6 = null;
                $continuation.L$7 = null;
                $continuation.label = 6;
                v10 = this.processFile(taskId, fetcher, fileToProcess, var2_2, sendBatchedServerEvents != false, (Continuation<? super Unit>)$continuation);
                if (v10 == var44_7) {
                    return var44_7;
                }
                ** GOTO lbl264
            }
            case 6: {
                ResultKt.throwOnFailure((Object)$result);
                v10 = $result;
lbl264:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    static /* synthetic */ Object handleSuspend$default(FileEventsHandler fileEventsHandler, String string, String string2, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            bl = false;
        }
        return fileEventsHandler.handleSuspend(string, string2, bl, (Continuation<? super Unit>)continuation);
    }

    /*
     * Exception decompiling
     */
    private final Object processFile(String var1_1, CloudStorageService var2_2, String var3_3, String var4_4, boolean var5_5, Continuation<? super Unit> $completion) {
        /*
         * This method has failed to decompile.  When submitting a bug report, please provide this stack trace, and (if you hold appropriate legal rights) the relevant class file.
         * 
         * org.benf.cfr.reader.util.ConfusedCFRException: Started 3 blocks at once
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.getStartingBlocks(Op04StructuredStatement.java:412)
         *     at org.benf.cfr.reader.bytecode.analysis.opgraph.Op04StructuredStatement.buildNestedBlocks(Op04StructuredStatement.java:487)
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

    static /* synthetic */ Object processFile$default(FileEventsHandler fileEventsHandler, String string, CloudStorageService cloudStorageService, String string2, String string3, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 0x10) != 0) {
            bl = false;
        }
        return fileEventsHandler.processFile(string, cloudStorageService, string2, string3, bl, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object processRow$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(@NotNull Map<String, String> var1_1, @NotNull String var2_2, @Nullable Set<String> var3_3, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof processRow.1)) ** GOTO lbl-1000
        var13_5 = $completion;
        if ((var13_5.label & -2147483648) != 0) {
            var13_5.label -= -2147483648;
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
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.processRow$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(null, null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var14_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                dataSourceId = this.eventConverter.getDataSetIdFromRow(row);
                $continuation.L$0 = this;
                $continuation.L$1 = row;
                $continuation.L$2 = taskId;
                $continuation.L$3 = invalidPixels;
                $continuation.L$4 = dataSourceId;
                $continuation.label = 1;
                v0 = this.checkPixelToUse(dataSourceId, (Continuation<? super String>)$continuation);
                if (v0 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl31
            }
            case 1: {
                dataSourceId = (String)$continuation.L$4;
                invalidPixels = (Set)$continuation.L$3;
                taskId = (String)$continuation.L$2;
                row = (Map)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl31:
                // 2 sources

                if ((pixelToUse = (String)v0) == null) {
                    v1 = invalidPixels;
                    if (v1 != null) {
                        v2 = dataSourceId;
                        if (v2 == null) {
                            v2 = "Null";
                        }
                        Boxing.boxBoolean((boolean)v1.add(v2));
                    }
                    this.logger.debug((Function0)new Function0<Object>(taskId){
                        final /* synthetic */ String $taskId;
                        {
                            this.$taskId = $taskId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[" + this.$taskId + "] Skip process row: invalid pixel id";
                        }
                    });
                    return Unit.INSTANCE;
                }
                var8_10 = this;
                $this$processRow_u24lambda_u248 = (FileEventsHandler)var8_10;
                $i$a$-runCatching-FileEventsHandler$processRow$requestVO$1 = false;
                event = $this$processRow_u24lambda_u248.eventConverter.convertRowToEvent(row);
                $continuation.L$0 = this;
                $continuation.L$1 = taskId;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 2;
                v3 = super.buildPipelineDataRequest(event, pixelToUse, taskId, (Continuation<? super PipelineDataRequestVO>)$continuation);
                ** if (v3 != var14_7) goto lbl57
lbl56:
                // 1 sources

                return var14_7;
lbl57:
                // 1 sources

                ** GOTO lbl66
            }
            case 2: {
                $i$a$-runCatching-FileEventsHandler$processRow$requestVO$1 = false;
                taskId = (String)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v3 = $result;
lbl66:
                    // 2 sources

                    $this$processRow_u24lambda_u248 = Result.constructor-impl((Object)((PipelineDataRequestVO)v3));
                }
                catch (Throwable $i$a$-runCatching-FileEventsHandler$processRow$requestVO$1) {
                    $this$processRow_u24lambda_u248 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-FileEventsHandler$processRow$requestVO$1));
                }
                var8_10 = $this$processRow_u24lambda_u248;
                v4 = Result.exceptionOrNull-impl((Object)var8_10);
                if (v4 != null) {
                    it = v4;
                    $i$a$-getOrElse-FileEventsHandler$processRow$requestVO$2 = false;
                    this.logger.error(it, (Function0)new Function0<Object>(taskId){
                        final /* synthetic */ String $taskId;
                        {
                            this.$taskId = $taskId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[" + this.$taskId + "] Row was not able to convert to event, ignoring it";
                        }
                    });
                    this.fileEventProcessTracker.getMeters().errorCounter().increment();
                    return Unit.INSTANCE;
                }
                requestVO = (PipelineDataRequestVO)var8_10;
                this.fileEventProcessTracker.getMeters().usageCounter().increment();
                $continuation.L$0 = null;
                $continuation.L$1 = null;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.L$4 = null;
                $continuation.label = 3;
                v5 = this.dispatcher.dispatch(requestVO, (Continuation)$continuation);
                if (v5 == var14_7) {
                    return var14_7;
                }
                ** GOTO lbl94
            }
            case 3: {
                ResultKt.throwOnFailure((Object)$result);
                v5 = $result;
lbl94:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object processRow$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17$default(FileEventsHandler fileEventsHandler, Map map, String string, Set set, Continuation continuation, int n, Object object) {
        if ((n & 4) != 0) {
            set = null;
        }
        return fileEventsHandler.processRow$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(map, string, set, (Continuation<? super Unit>)continuation);
    }

    /*
     * Unable to fully structure code
     */
    private final Object checkPixelToUse(String var1_1, Continuation<? super String> $completion) {
        if (!($completion instanceof checkPixelToUse.1)) ** GOTO lbl-1000
        var4_3 = $completion;
        if ((var4_3.label & -2147483648) != 0) {
            var4_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FileEventsHandler.access$checkPixelToUse(this.this$0, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var5_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = pixelInFile;
                $continuation.label = 1;
                v0 = DataSourceIdHelper.validateId$default((DataSourceIdHelper)this.dataSourceIdHelper, (String)pixelInFile, (boolean)false, (Continuation)$continuation, (int)2, null);
                if (v0 == var5_5) {
                    return var5_5;
                }
                ** GOTO lbl22
            }
            case 1: {
                pixelInFile = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                return v0 == DataSourceIdValidationResult.OK ? pixelInFile : null;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object buildPipelineDataRequest(ServerSideEvent var1_1, String var2_2, String var3_3, Continuation<? super PipelineDataRequestVO> $completion) {
        if (!($completion instanceof buildPipelineDataRequest.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return FileEventsHandler.access$buildPipelineDataRequest(this.this$0, null, null, null, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var13_7 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                processedEvent = this.updateEvent((ServerSideEvent)event);
                $continuation.L$0 = this;
                $continuation.L$1 = dataSourceId;
                $continuation.L$2 = requestId;
                $continuation.L$3 = processedEvent;
                $continuation.label = 1;
                v0 = this.dataSourceIdHelper.getTenantId(dataSourceId, (Continuation)$continuation);
                if (v0 == var13_7) {
                    return var13_7;
                }
                ** GOTO lbl29
            }
            case 1: {
                processedEvent = (ServerSideEvent)$continuation.L$3;
                requestId = (String)$continuation.L$2;
                dataSourceId = (String)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl29:
                // 2 sources

                Intrinsics.checkNotNull((Object)v0);
                var6_9 = (String)v0;
                var7_10 = CollectionsKt.listOf((Object)processedEvent);
                var8_11 = this.metrics.start().getValue();
                var10_12 = this.clusterMetadata.getInstanceId();
                return new PipelineDataRequestVO(requestId, dataSourceId, var6_9, null, null, var7_10, "file_source", var8_11, var10_12, null, null, null, 3584, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final ServerSideEvent updateEvent(ServerSideEvent event) {
        ServerSideEvent.UserData userData = event.getUserData();
        if (userData == null) {
            userData = new ServerSideEvent.UserData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFFF, null);
        }
        ServerSideEvent.UserData userData2 = userData;
        ServerSideEvent.UserData hashedUserData = this.userDataFieldProcessor.normalizeAndValidation(userData2);
        return ServerSideEvent.copy$default((ServerSideEvent)event, null, (ServerSideEvent.UserData)hashedUserData, null, null, null, null, null, null, null, null, null, null, null, null, null, null, (String)this.clusterMetadata.getInstanceId(), null, null, null, null, null, (boolean)false, null, (int)0xFEFFFD, null);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object sendRowsAsServerEvents$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(@NotNull Map<String, String> var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof sendRowsAsServerEvents.1)) ** GOTO lbl-1000
        var6_4 = $completion;
        if ((var6_4.label & -2147483648) != 0) {
            var6_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.sendRowsAsServerEvents$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var7_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.rowToProcessableEvent$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17((Map<String, String>)row, (String)taskId, (Continuation<? super ProcessableEvent>)$continuation);
                if (v0 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (FileEventsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                if ((event = (ProcessableEvent)v0) == null) break;
                $continuation.L$0 = null;
                $continuation.label = 2;
                v1 = this.sendServerSideEvents$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(CollectionsKt.listOf((Object)event.getServerSideEvent()), event.getSourceId(), (Continuation<? super Unit>)$continuation);
                if (v1 == var7_6) {
                    return var7_6;
                }
                ** GOTO lbl32
            }
            case 2: {
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl32:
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
    @Nullable
    public final Object generateCredString$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(@NotNull FileEventSourceTenantAwareConfig var1_1, @NotNull String var2_2, @NotNull Continuation<? super String> $completion) {
        if (!($completion instanceof generateCredString.1)) ** GOTO lbl-1000
        var7_4 = $completion;
        if ((var7_4.label & -2147483648) != 0) {
            var7_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.generateCredString$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(null, null, (Continuation<? super String>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var8_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                if (config.isHostManaged()) {
                    return null;
                }
                if (config.getCloudStorageProvider() != CloudStorageService.CloudStorageProvider.GCS) break;
                $continuation.label = 1;
                v0 = this.secretService.getSecretValue((String)tenantId + "-file-event-secret", "file-key", (Continuation)$continuation);
                if (v0 == var8_6) {
                    return var8_6;
                }
                ** GOTO lbl23
            }
            case 1: {
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl23:
                // 2 sources

                unescapedStr = StringEscapeUtils.unescapeHtml4((String)((String)v0));
                unescapedJson = StringEscapeUtils.unescapeJson((String)unescapedStr);
                return unescapedJson;
            }
        }
        var5_10 = new Pair[]{TuplesKt.to((Object)"region", (Object)config.getCustomizedS3Config().getRegion()), TuplesKt.to((Object)"accessKey", (Object)config.getCustomizedS3Config().getAccessKey()), TuplesKt.to((Object)"secretKey", (Object)config.getCustomizedS3Config().getSecretKey())};
        awsCred = new Gson().toJson((Object)MapsKt.mapOf((Pair[])var5_10));
        return awsCred.toString();
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object rowToProcessableEvent$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(@NotNull Map<String, String> var1_1, @NotNull String var2_2, @NotNull Continuation<? super ProcessableEvent> $completion) {
        if (!($completion instanceof rowToProcessableEvent.1)) ** GOTO lbl-1000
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
                /* synthetic */ Object result;
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.rowToProcessableEvent$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(null, null, (Continuation<? super ProcessableEvent>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var15_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                var5_7 = this;
                try {
                    $this$rowToProcessableEvent_u24lambda_u2410 = var5_7;
                    $i$a$-runCatching-FileEventsHandler$rowToProcessableEvent$serverSideEvent$1 = false;
                    $this$rowToProcessableEvent_u24lambda_u2410 = Result.constructor-impl((Object)$this$rowToProcessableEvent_u24lambda_u2410.eventConverter.convertRowToServerSideEvent((Map<String, String>)row));
                }
                catch (Throwable $i$a$-runCatching-FileEventsHandler$rowToProcessableEvent$serverSideEvent$1) {
                    $this$rowToProcessableEvent_u24lambda_u2410 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-FileEventsHandler$rowToProcessableEvent$serverSideEvent$1));
                }
                var5_7 = $this$rowToProcessableEvent_u24lambda_u2410;
                v0 = Result.exceptionOrNull-impl((Object)var5_7);
                if (v0 != null) {
                    it = v0;
                    $i$a$-getOrElse-FileEventsHandler$rowToProcessableEvent$serverSideEvent$2 = false;
                    this.logger.error((Throwable)it, (Function0)new Function0<Object>(taskId){
                        final /* synthetic */ String $taskId;
                        {
                            this.$taskId = $taskId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[" + this.$taskId + "] Row was not able to convert to event, ignoring it";
                        }
                    });
                    this.fileEventProcessTracker.getMeters().errorCounter().increment();
                    return null;
                }
                serverSideEvent = (ServerSideEvent)var5_7;
                $this$firstOrNull$iv = row.entrySet();
                $i$f$firstOrNull = false;
                for (T element$iv : $this$firstOrNull$iv) {
                    it = (Map.Entry)element$iv;
                    $i$a$-firstOrNull-FileEventsHandler$rowToProcessableEvent$dataSetId$1 = false;
                    v1 = StringsKt.trim((CharSequence)((String)it.getKey())).toString().toUpperCase(Locale.ROOT);
                    Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"toUpperCase(...)");
                    if (!Intrinsics.areEqual((Object)v1, (Object)StandardCsvEventConverter.Companion.getHeaders().getDataSetId())) continue;
                    v2 = element$iv;
                    ** GOTO lbl43
                }
                v2 = null;
lbl43:
                // 2 sources

                it = v2;
                dataSetId = it != null && (var7_11 = (String)it.getValue()) != null ? StringsKt.trim((CharSequence)var7_11).toString() : null;
                $continuation.L$0 = this;
                $continuation.L$1 = taskId;
                $continuation.L$2 = serverSideEvent;
                $continuation.label = 1;
                v3 = this.checkPixelToUse(dataSetId, (Continuation<? super String>)$continuation);
                if (v3 == var15_6) {
                    return var15_6;
                }
                ** GOTO lbl59
            }
            case 1: {
                serverSideEvent = (ServerSideEvent)$continuation.L$2;
                taskId = (String)$continuation.L$1;
                this = (FileEventsHandler)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl59:
                // 2 sources

                if ((dataSetId = (String)v3) == null) {
                    this.logger.debug((Function0)new Function0<Object>(taskId){
                        final /* synthetic */ String $taskId;
                        {
                            this.$taskId = $taskId;
                            super(0);
                        }

                        public final Object invoke() {
                            return "[" + this.$taskId + "] Skip process row: invalid pixel id";
                        }
                    });
                    return null;
                }
                processedEvent = new ProcessableEvent(null, 1, null);
                processedEvent.setSourceId(dataSetId);
                processedEvent.setServerSideEvent(serverSideEvent);
                return processedEvent;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object sendServerSideEvents$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(@NotNull List<ServerSideEvent> var1_1, @NotNull String var2_2, @NotNull Continuation<? super Unit> $completion) {
        if (!($completion instanceof sendServerSideEvents.1)) ** GOTO lbl-1000
        var10_4 = $completion;
        if ((var10_4.label & -2147483648) != 0) {
            var10_4.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ FileEventsHandler this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.sendServerSideEvents$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(null, null, (Continuation<? super Unit>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                payload = new JsonObject();
                payload.put("data", (Object)events);
                var5_8 = this;
                $this$sendServerSideEvents_u24lambda_u2413 = (FileEventsHandler)var5_8;
                $i$a$-runCatching-FileEventsHandler$sendServerSideEvents$2 = false;
                var8_12 = $this$sendServerSideEvents_u24lambda_u2413.webClient.postAbs("https://" + $this$sendServerSideEvents_u24lambda_u2413.host + "/capi/" + (String)datasetId + "/events").timeout(120000L).sendJson((Object)payload);
                Intrinsics.checkNotNullExpressionValue((Object)var8_12, (String)"sendJson(...)");
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)var8_12, (Continuation)$continuation);
                ** if (v0 != var11_6) goto lbl28
lbl27:
                // 1 sources

                return var11_6;
lbl28:
                // 1 sources

                ** GOTO lbl36
            }
            case 1: {
                $i$a$-runCatching-FileEventsHandler$sendServerSideEvents$2 = false;
                this = (FileEventsHandler)$continuation.L$0;
                try {
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl36:
                    // 2 sources

                    $this$sendServerSideEvents_u24lambda_u2413 = Result.constructor-impl((Object)((HttpResponse)v0));
                }
                catch (Throwable $i$a$-runCatching-FileEventsHandler$sendServerSideEvents$2) {
                    $this$sendServerSideEvents_u24lambda_u2413 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-FileEventsHandler$sendServerSideEvents$2));
                }
                var5_8 = $this$sendServerSideEvents_u24lambda_u2413;
                v1 = Result.exceptionOrNull-impl((Object)var5_8);
                if (v1 != null) {
                    it = v1;
                    $i$a$-getOrElse-FileEventsHandler$sendServerSideEvents$3 = false;
                    this.logger.error(it, (Function0)new Function0<Object>(it){
                        final /* synthetic */ Throwable $it;
                        {
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Error sending server side events: " + this.$it.getMessage();
                        }
                    });
                    this.fileEventProcessTracker.getMeters().errorCounter().increment();
                    return Unit.INSTANCE;
                }
                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object handleAllTenants$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(@NotNull String var1_1, boolean var2_2, @NotNull Continuation<? super Unit> $completion) {
        block22: {
            if (!($completion instanceof handleAllTenants.1)) ** GOTO lbl-1000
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
                    boolean Z$0;
                    /* synthetic */ Object result;
                    final /* synthetic */ FileEventsHandler this$0;
                    int label;
                    {
                        this.this$0 = this$0;
                        super($completion);
                    }

                    @Nullable
                    public final Object invokeSuspend(@NotNull Object $result) {
                        this.result = $result;
                        this.label |= Integer.MIN_VALUE;
                        return this.this$0.handleAllTenants$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(null, false, (Continuation<? super Unit>)((Continuation)this));
                    }
                };
            }
            $result = $continuation.result;
            var18_6 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
            switch ($continuation.label) {
                case 0: {
                    ResultKt.throwOnFailure((Object)$result);
                    $continuation.L$0 = this;
                    $continuation.L$1 = requestId;
                    $continuation.Z$0 = sendBatchedServerEvents;
                    $continuation.label = 1;
                    v0 = this.configAccessor.readConfig(Reflection.getOrCreateKotlinClass(FileEventTaskState.class), (Continuation)$continuation);
                    if (v0 == var18_6) {
                        return var18_6;
                    }
                    ** GOTO lbl26
                }
                case 1: {
                    sendBatchedServerEvents = $continuation.Z$0;
                    requestId = (String)$continuation.L$1;
                    this = (FileEventsHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v0 = $result;
lbl26:
                    // 2 sources

                    if (Intrinsics.areEqual((Object)(jobState = (FileEventTaskState)v0).getStatus(), (Object)"Running")) {
                        if (jobState.getStartTime() != null) {
                            v1 = jobState.getStartTime();
                            Intrinsics.checkNotNull((Object)v1);
                            if (Duration.between(Instant.ofEpochSecond(v1), Instant.now()).compareTo(this.jobTTL) > 0) {
                                throw new InvalidConfigurationException("Start time exceeding ttl: " + jobState.getStartTime());
                            }
                        }
                        this.logger.info((Function0)new Function0<Object>(jobState){
                            final /* synthetic */ FileEventTaskState $jobState;
                            {
                                this.$jobState = $jobState;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Job: " + this.$jobState.getTaskId() + " still running, startAt:" + this.$jobState.getStartTime() + ", skipping list file";
                            }
                        });
                        return Unit.INSTANCE;
                    }
                    $continuation.L$0 = this;
                    $continuation.L$1 = requestId;
                    $continuation.Z$0 = sendBatchedServerEvents;
                    $continuation.label = 2;
                    v2 = this.tenantDbDao.getAllFast((Continuation)$continuation);
                    if (v2 == var18_6) {
                        return var18_6;
                    }
                    ** GOTO lbl48
                }
                case 2: {
                    sendBatchedServerEvents = $continuation.Z$0;
                    requestId = (String)$continuation.L$1;
                    this = (FileEventsHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v2 = $result;
lbl48:
                    // 2 sources

                    $this$map$iv = (Iterable)v2;
                    $i$f$map = false;
                    var8_11 = $this$map$iv;
                    destination$iv$iv = new ArrayList<E>(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                    $i$f$mapTo = false;
                    for (T item$iv$iv : $this$mapTo$iv$iv) {
                        var13_19 = (Tenant)item$iv$iv;
                        var15_21 = destination$iv$iv;
                        $i$a$-map-FileEventsHandler$handleAllTenants$3 = false;
                        var15_21.add(it.getId());
                    }
                    var5_22 = ((List)destination$iv$iv).iterator();
lbl61:
                    // 4 sources

                    while (var5_22.hasNext()) {
                        tenantId = (String)var5_22.next();
                        var7_10 = this;
                        $this$handleAllTenants_u24lambda_u2416 = (FileEventsHandler)var7_10;
                        $i$a$-runCatching-FileEventsHandler$handleAllTenants$4 = false;
                        Intrinsics.checkNotNull((Object)tenantId);
                        $continuation.L$0 = this;
                        $continuation.L$1 = requestId;
                        $continuation.L$2 = var5_22;
                        $continuation.L$3 = tenantId;
                        $continuation.Z$0 = sendBatchedServerEvents;
                        $continuation.label = 3;
                        v3 = $this$handleAllTenants_u24lambda_u2416.handleSuspend(requestId, tenantId, sendBatchedServerEvents != false, (Continuation<? super Unit>)$continuation);
                        ** if (v3 != var18_6) goto lbl79
lbl78:
                        // 1 sources

                        return var18_6;
lbl79:
                        // 1 sources

                        ** GOTO lbl92
                    }
                    break block22;
                }
                case 3: {
                    $i$a$-runCatching-FileEventsHandler$handleAllTenants$4 = false;
                    sendBatchedServerEvents = $continuation.Z$0;
                    tenantId = (String)$continuation.L$3;
                    var5_22 = (Iterator)$continuation.L$2;
                    requestId = (String)$continuation.L$1;
                    this = (FileEventsHandler)$continuation.L$0;
                    try {
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl92:
                        // 2 sources

                        var8_11 = Result.constructor-impl((Object)Unit.INSTANCE);
                    }
                    catch (Throwable $i$a$-runCatching-FileEventsHandler$handleAllTenants$4) {
                        var8_11 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-FileEventsHandler$handleAllTenants$4));
                    }
                    var7_10 = var8_11;
                    v4 = Result.exceptionOrNull-impl((Object)var7_10);
                    if (v4 == null) break;
                    it = var8_11 = v4;
                    $i$a$-onFailure-FileEventsHandler$handleAllTenants$5 = false;
                    this.logger.error((Throwable)it, (Function0)new Function0<Object>(requestId, (Throwable)it){
                        final /* synthetic */ String $requestId;
                        final /* synthetic */ Throwable $it;
                        {
                            this.$requestId = $requestId;
                            this.$it = $it;
                            super(0);
                        }

                        public final Object invoke() {
                            return "Exception in file processing for requestID: " + this.$requestId + ", " + this.$it.getMessage();
                        }
                    });
                    Intrinsics.checkNotNull((Object)tenantId);
                    $continuation.L$0 = this;
                    $continuation.L$1 = requestId;
                    $continuation.L$2 = var5_22;
                    $continuation.L$3 = var7_10;
                    $continuation.Z$0 = sendBatchedServerEvents;
                    $continuation.label = 4;
                    v5 = this.configAccessor.forTenant(tenantId).mutateConfig(Reflection.getOrCreateKotlinClass(FileEventSourceTenantAwareConfig.class), (Function1)new Function1<FileEventSourceTenantAwareConfig, FileEventSourceTenantAwareConfig>(requestId){
                        final /* synthetic */ String $requestId;
                        {
                            this.$requestId = $requestId;
                            super(1);
                        }

                        public final FileEventSourceTenantAwareConfig invoke(FileEventSourceTenantAwareConfig it) {
                            Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                            long l = Instant.now().getEpochSecond();
                            return FileEventSourceTenantAwareConfig.copy$default((FileEventSourceTenantAwareConfig)it, (boolean)false, null, null, null, (JobStatus)new JobStatus(this.$requestId, "Failed", Long.valueOf(l)), null, (boolean)false, null, (int)239, null);
                        }
                    }, (Continuation)$continuation);
                    if (v5 != var18_6) ** GOTO lbl61
                    return var18_6;
                }
                case 4: {
                    $i$a$-onFailure-FileEventsHandler$handleAllTenants$5 = false;
                    sendBatchedServerEvents = $continuation.Z$0;
                    var7_10 = $continuation.L$3;
                    var5_22 = (Iterator<E>)$continuation.L$2;
                    requestId = (String)$continuation.L$1;
                    this = (FileEventsHandler)$continuation.L$0;
                    ResultKt.throwOnFailure((Object)$result);
                    v5 = $result;
                    ** GOTO lbl61
                }
            }
            ** GOTO lbl61
        }
        $continuation.L$0 = null;
        $continuation.L$1 = null;
        $continuation.L$2 = null;
        $continuation.L$3 = null;
        $continuation.label = 5;
        v6 = this.configAccessor.mutateConfig(Reflection.getOrCreateKotlinClass(FileEventTaskState.class), (Function1)handleAllTenants.6.INSTANCE, (Continuation)$continuation);
        if (v6 == var18_6) {
            return var18_6;
        }
        ** GOTO lbl137
        {
            case 5: {
                ResultKt.throwOnFailure((Object)$result);
                v6 = $result;
lbl137:
                // 2 sources

                return Unit.INSTANCE;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object handleAllTenants$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17$default(FileEventsHandler fileEventsHandler, String string, boolean bl, Continuation continuation, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return fileEventsHandler.handleAllTenants$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(string, bl, (Continuation<? super Unit>)continuation);
    }

    @NotNull
    public final Job handleOnce() {
        String string = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        return BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, null){
            int label;
            final /* synthetic */ FileEventsHandler this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var3_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = this.this$0.getConfigAccessor().readConfig(Reflection.getOrCreateKotlinClass(FileEventTaskState.class), (Continuation)this);
                        if (v0 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        if (!(needRunOnce = ((FileEventTaskState)v0).getRunOnce())) ** GOTO lbl39
                        this.label = 2;
                        v1 = this.this$0.getConfigAccessor().mutateConfig(Reflection.getOrCreateKotlinClass(FileEventTaskState.class), (Function1)handleOnce.1.INSTANCE, (Continuation)this);
                        if (v1 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl22
                    }
                    case 2: {
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl22:
                        // 2 sources

                        this.label = 3;
                        v2 = this.this$0.featureEnabled$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17((Continuation<? super Boolean>)((Continuation)this));
                        if (v2 == var3_2) {
                            return var3_2;
                        }
                        ** GOTO lbl30
                    }
                    case 3: {
                        ResultKt.throwOnFailure((Object)$result);
                        v2 = $result;
lbl30:
                        // 2 sources

                        if (((Boolean)v2).booleanValue()) {
                            this.label = 4;
                            v3 = FileEventsHandler.handle$default(this.this$0, "RunOnce-" + Instant.now().getEpochSecond(), false, 2, null).join((Continuation)this);
                            if (v3 == var3_2) {
                                return var3_2;
                            }
                        }
                        ** GOTO lbl39
                    }
                    case 4: {
                        ResultKt.throwOnFailure((Object)$result);
                        v3 = $result;
lbl39:
                        // 3 sources

                        return Unit.INSTANCE;
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    @NotNull
    public final Job handle(@NotNull String requestId, boolean sendBatchedServerEvents) {
        Intrinsics.checkNotNullParameter((Object)requestId, (String)"requestId");
        String string = this.getClass().getSimpleName();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getSimpleName(...)");
        return BuildersKt.launch$default((CoroutineScope)this.scopes.newScope(string), null, null, (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super Unit>, Object>(this, requestId, sendBatchedServerEvents, null){
            Object L$1;
            Object L$2;
            boolean Z$0;
            int label;
            private /* synthetic */ Object L$0;
            final /* synthetic */ FileEventsHandler this$0;
            final /* synthetic */ String $requestId;
            final /* synthetic */ boolean $sendBatchedServerEvents;
            {
                this.this$0 = $receiver;
                this.$requestId = $requestId;
                this.$sendBatchedServerEvents = $sendBatchedServerEvents;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             * Could not resolve type clashes
             */
            public final Object invokeSuspend(Object var1_1) {
                var10_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        var3_4 /* !! */  = $this$launch = (CoroutineScope)this.L$0;
                        var4_6 = this.this$0;
                        var5_7 = this.$requestId;
                        var6_8 = this.$sendBatchedServerEvents;
                        $i$a$-runCatching-FileEventsHandler$handle$1$1 = false;
                        this.L$0 = var4_6;
                        this.L$1 = var5_7;
                        this.Z$0 = var6_8;
                        this.label = 1;
                        v0 = var4_6.featureEnabled$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17((Continuation<? super Boolean>)this);
                        ** if (v0 != var10_2) goto lbl20
lbl19:
                        // 1 sources

                        return var10_2;
lbl20:
                        // 1 sources

                        ** GOTO lbl30
                    }
                    case 1: {
                        $i$a$-runCatching-FileEventsHandler$handle$1$1 = false;
                        var6_8 = this.Z$0;
                        var5_7 = (String)this.L$1;
                        var4_6 = (FileEventsHandler)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl30:
                        // 2 sources

                        if (!((Boolean)v0).booleanValue()) ** GOTO lbl66
                        var9_13 = var4_6;
                        this.L$0 = var4_6;
                        this.L$1 = var5_7;
                        this.L$2 = var9_13;
                        this.Z$0 = var6_8;
                        this.label = 2;
                        v1 = FileEventsHandler.access$getDomainHelper$p(var4_6).getOptimalHostDomain((Continuation)this);
                        ** if (v1 != var10_2) goto lbl40
lbl39:
                        // 1 sources

                        return var10_2;
lbl40:
                        // 1 sources

                        ** GOTO lbl51
                    }
                    case 2: {
                        $i$a$-runCatching-FileEventsHandler$handle$1$1 = false;
                        var6_8 = this.Z$0;
                        var9_13 = (FileEventsHandler)this.L$2;
                        var5_7 = (String)this.L$1;
                        var4_6 = (FileEventsHandler)this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v1 = $result;
lbl51:
                        // 2 sources

                        FileEventsHandler.access$setHost$p(var9_13, (String)v1);
                        this.L$0 = null;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 3;
                        v2 = var4_6.handleAllTenants$signals_cloudbridge_v2_pipeline_sources_file_event_source_jar_java17(var5_7, var6_8 != false, (Continuation<? super Unit>)this);
                        ** if (v2 != var10_2) goto lbl59
lbl58:
                        // 1 sources

                        return var10_2;
lbl59:
                        // 1 sources

                        ** GOTO lbl66
                    }
                    case 3: {
                        $i$a$-runCatching-FileEventsHandler$handle$1$1 = false;
                        try {
                            ResultKt.throwOnFailure((Object)$result);
                            v2 = $result;
lbl66:
                            // 3 sources

                            var7_14 = Result.constructor-impl((Object)Unit.INSTANCE);
                        }
                        catch (Throwable $i$a$-runCatching-FileEventsHandler$handle$1$1) {
                            var7_14 = Result.constructor-impl((Object)ResultKt.createFailure((Throwable)$i$a$-runCatching-FileEventsHandler$handle$1$1));
                        }
                        var3_4 /* !! */  = var7_14;
                        var4_6 = this.this$0;
                        var5_7 = this.$requestId;
                        v3 = Result.exceptionOrNull-impl((Object)var3_4 /* !! */ );
                        if (v3 == null) break;
                        it = var6_9 = v3;
                        $i$a$-onFailure-FileEventsHandler$handle$1$2 = false;
                        FileEventsHandler.access$getLogger$p(var4_6).error(it, (Function0)new Function0<Object>(var5_7, it){
                            final /* synthetic */ String $requestId;
                            final /* synthetic */ Throwable $it;
                            {
                                this.$requestId = $requestId;
                                this.$it = $it;
                                super(0);
                            }

                            public final Object invoke() {
                                return "Exception in file processing for requestID: " + this.$requestId + ", " + this.$it.getMessage();
                            }
                        });
                        this.L$0 = var3_4 /* !! */ ;
                        this.L$1 = null;
                        this.L$2 = null;
                        this.label = 4;
                        v4 = var4_6.getConfigAccessor().mutateConfig(Reflection.getOrCreateKotlinClass(FileEventTaskState.class), (Function1)handle.2.2.INSTANCE, (Continuation)this);
                        if (v4 == var10_2) {
                            return var10_2;
                        }
                        break;
                    }
                    case 4: {
                        $i$a$-onFailure-FileEventsHandler$handle$1$2 = false;
                        var3_5 = this.L$0;
                        ResultKt.throwOnFailure((Object)$result);
                        v4 = $result;
                        break;
                    }
                }
                return Unit.INSTANCE;
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                var var3_3 = new /* invalid duplicate definition of identical inner class */;
                var3_3.L$0 = value;
                return (Continuation)var3_3;
            }

            public final Object invoke(CoroutineScope p1, Continuation<? super Unit> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }), (int)3, null);
    }

    public static /* synthetic */ Job handle$default(FileEventsHandler fileEventsHandler, String string, boolean bl, int n, Object object) {
        if ((n & 2) != 0) {
            bl = false;
        }
        return fileEventsHandler.handle(string, bl);
    }

    public static final /* synthetic */ Object access$handleSuspend(FileEventsHandler $this, String requestId, String tenantId, boolean sendBatchedServerEvents, Continuation $completion) {
        return $this.handleSuspend(requestId, tenantId, sendBatchedServerEvents, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$processFile(FileEventsHandler $this, String taskId, CloudStorageService fetcher, String fileToProcess, String tenantId, boolean sendBatchedServerEvents, Continuation $completion) {
        return $this.processFile(taskId, fetcher, fileToProcess, tenantId, sendBatchedServerEvents, (Continuation<? super Unit>)$completion);
    }

    public static final /* synthetic */ Object access$checkPixelToUse(FileEventsHandler $this, String pixelInFile, Continuation $completion) {
        return $this.checkPixelToUse(pixelInFile, (Continuation<? super String>)$completion);
    }

    public static final /* synthetic */ Object access$buildPipelineDataRequest(FileEventsHandler $this, ServerSideEvent event, String dataSourceId, String requestId, Continuation $completion) {
        return $this.buildPipelineDataRequest(event, dataSourceId, requestId, (Continuation<? super PipelineDataRequestVO>)$completion);
    }

    public static final /* synthetic */ void access$setHost$p(FileEventsHandler $this, String string) {
        $this.host = string;
    }

    public static final /* synthetic */ DomainHelper access$getDomainHelper$p(FileEventsHandler $this) {
        return $this.domainHelper;
    }

    public static final /* synthetic */ KLogger access$getLogger$p(FileEventsHandler $this) {
        return $this.logger;
    }

    public static final /* synthetic */ String access$getHost$p(FileEventsHandler $this) {
        return $this.host;
    }

    public static final /* synthetic */ CloudbridgeMetricsTracker access$getDeleteFileTracker$p(FileEventsHandler $this) {
        return $this.deleteFileTracker;
    }

    public static final /* synthetic */ InfraTelemetryPublisher access$getInfraTelemetryPublisher$p(FileEventsHandler $this) {
        return $this.infraTelemetryPublisher;
    }

    static {
        Object[] objectArray = new String[]{"capig-restore-key", "capig-backup"};
        IGNORE_FILE_PREFIXES = CollectionsKt.listOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00040\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/FileEventsHandler$Companion;", "", "()V", "FILE_SOURCE", "", "IGNORE_FILE_PREFIXES", "", "getIGNORE_FILE_PREFIXES", "()Ljava/util/List;", "signals.cloudbridge.v2.pipeline.sources.file-event-source.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final List<String> getIGNORE_FILE_PREFIXES() {
            return IGNORE_FILE_PREFIXES;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

