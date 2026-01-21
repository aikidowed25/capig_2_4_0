/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FeaturesConfigFetcher
 *  com.facebook.business.cloudbridge.commons.web.error.CloudBridgeGraphQLExceptionHandler
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.graphql.fetchers.FeatureFlagQuery
 *  com.facebook.business.cloudbridge.hub.graphql.data.DownloadSystemLogsStatusDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.updates.PreviousVersionUpdateDTO
 *  com.facebook.business.cloudbridge.hub.graphql.data.updates.StartSolutionUpdatePayloadDTO
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.notification.NotificationQueries
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.ClusterTypeUtilKt
 *  graphql.GraphQL
 *  graphql.execution.AsyncExecutionStrategy
 *  graphql.execution.DataFetcherExceptionHandler
 *  graphql.execution.ExecutionStrategy
 *  graphql.execution.instrumentation.ChainedInstrumentation
 *  graphql.execution.instrumentation.Instrumentation
 *  graphql.introspection.Introspection
 *  graphql.scalars.ExtendedScalars
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  graphql.schema.GraphQLSchema
 *  graphql.schema.idl.RuntimeWiring
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.SchemaDirectiveWiring
 *  graphql.schema.idl.SchemaGenerator
 *  graphql.schema.idl.SchemaParser
 *  graphql.schema.idl.TypeDefinitionRegistry
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.io.TextStreamsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.Charsets
 *  kotlinx.coroutines.BuildersKt
 *  kotlinx.coroutines.CoroutineScope
 *  kotlinx.coroutines.Dispatchers
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.graphql.controlplane;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FeaturesConfigFetcher;
import com.facebook.business.cloudbridge.commons.web.error.CloudBridgeGraphQLExceptionHandler;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.graphql.controlplane.ControlPlaneGraphQL;
import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.AuthDirectiveWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.HeadlessInstrumentation;
import com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.metrics.CloudbridgeQueryMetricsInstrumentation;
import com.facebook.business.cloudbridge.graphql.controlplane.common.scalars.SanitizedString;
import com.facebook.business.cloudbridge.graphql.controlplane.common.wiring.PartnerMetadataWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.common.wiring.TenantMutationsWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.Mutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.Queries;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.ActiveTelemetryWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.AudienceQueriesWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.AutomaticSubscriptionWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.BackupWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.ClientSecretWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.ConfigObjectWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.FeaturesWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.wiring.GatewaySDKWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.CapigQueries;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.DiagnosticWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.TenantQueriesWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.AudienceMutationsWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.CustomEventMappingMutationsWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.DataDestinationMutationsWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.DataSourceMutationsWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.PipelineMutationsWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.SignalConfigMutationsWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.tenantMutations.TestEventsMutationsWiring;
import com.facebook.business.cloudbridge.graphql.fetchers.FeatureFlagQuery;
import com.facebook.business.cloudbridge.hub.graphql.data.DownloadSystemLogsStatusDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.PreviousVersionUpdateDTO;
import com.facebook.business.cloudbridge.hub.graphql.data.updates.StartSolutionUpdatePayloadDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.notification.NotificationQueries;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.ClusterTypeUtilKt;
import graphql.GraphQL;
import graphql.execution.AsyncExecutionStrategy;
import graphql.execution.DataFetcherExceptionHandler;
import graphql.execution.ExecutionStrategy;
import graphql.execution.instrumentation.ChainedInstrumentation;
import graphql.execution.instrumentation.Instrumentation;
import graphql.introspection.Introspection;
import graphql.scalars.ExtendedScalars;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.GraphQLSchema;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.SchemaDirectiveWiring;
import graphql.schema.idl.SchemaGenerator;
import graphql.schema.idl.SchemaParser;
import graphql.schema.idl.TypeDefinitionRegistry;
import graphql.schema.idl.TypeRuntimeWiring;
import io.vertx.core.json.JsonObject;
import java.net.URL;
import java.nio.charset.Charset;
import java.time.Instant;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.CoroutineContext;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.io.TextStreamsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.Charsets;
import kotlinx.coroutines.BuildersKt;
import kotlinx.coroutines.CoroutineScope;
import kotlinx.coroutines.Dispatchers;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u00e8\u0001\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\b\u0007\u0018\u00002\u00020\u0001B\u00f7\u0001\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u0012\u0006\u0010*\u001a\u00020+\u0012\u0006\u0010,\u001a\u00020-\u0012\u0006\u0010.\u001a\u00020/\u0012\u0006\u00100\u001a\u000201\u0012\u0006\u00102\u001a\u000203\u0012\u0006\u00104\u001a\u000205\u0012\u0006\u00106\u001a\u000207\u0012\u0006\u00108\u001a\u000209\u0012\u0006\u0010:\u001a\u00020;\u0012\u0006\u0010<\u001a\u00020=\u00a2\u0006\u0002\u0010>J\u000e\u0010A\u001a\u00020BH\u0086@\u00a2\u0006\u0002\u0010CJ\b\u0010D\u001a\u00020EH\u0002J\u000e\u0010F\u001a\u00020GH\u0082@\u00a2\u0006\u0002\u0010CJ\u0010\u0010H\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010L\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010M\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010N\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010O\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0002J\u0010\u0010P\u001a\u00020I2\u0006\u0010J\u001a\u00020KH\u0002R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010:\u001a\u00020;X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010?\u001a\u00020@X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006Q"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/ControlPlaneGraphQL;", "", "authzEngine", "Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;", "meters", "Lcom/facebook/business/capig/extension/service/meters/Meters;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "metricsInstrumentation", "Lcom/facebook/business/cloudbridge/graphql/controlplane/common/instrumentation/metrics/CloudbridgeQueryMetricsInstrumentation;", "queries", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/Queries;", "mutations", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/Mutations;", "capigQueries", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/CapigQueries;", "automaticSubscriptionWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/AutomaticSubscriptionWiring;", "activeTelemetryWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/ActiveTelemetryWiring;", "backupWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/BackupWiring;", "clientSecretWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/ClientSecretWiring;", "configObjectWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/ConfigObjectWiring;", "tenantMutationsWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/common/wiring/TenantMutationsWiring;", "gatewaySDKWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/GatewaySDKWiring;", "partnerMetadataWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/common/wiring/PartnerMetadataWiring;", "authDirectiveWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDirectiveWiring;", "tenantQueriesWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/TenantQueriesWiring;", "pipelineMutationsWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/PipelineMutationsWiring;", "dataDestinationMutationsWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/DataDestinationMutationsWiring;", "signalConfigMutations", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/SignalConfigMutationsWiring;", "dataSourceMutationsWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/DataSourceMutationsWiring;", "audienceQueriesWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/AudienceQueriesWiring;", "audienceMutationsWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/AudienceMutationsWiring;", "testEventsMutationsWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/TestEventsMutationsWiring;", "diagnosticWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/DiagnosticWiring;", "featuresWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/FeaturesWiring;", "customEventMappingMutationsWiring", "Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/CustomEventMappingMutationsWiring;", "featuresConfigFetcher", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/FeaturesConfigFetcher;", "featureFlagQuery", "Lcom/facebook/business/cloudbridge/graphql/fetchers/FeatureFlagQuery;", "notificationQueries", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/notification/NotificationQueries;", "(Lcom/facebook/business/cloudbridge/controlplane/account/AuthzEngine;Lcom/facebook/business/capig/extension/service/meters/Meters;Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;Lcom/facebook/business/cloudbridge/graphql/controlplane/common/instrumentation/metrics/CloudbridgeQueryMetricsInstrumentation;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/Queries;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/Mutations;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/CapigQueries;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/AutomaticSubscriptionWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/ActiveTelemetryWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/BackupWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/ClientSecretWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/ConfigObjectWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/common/wiring/TenantMutationsWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/GatewaySDKWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/common/wiring/PartnerMetadataWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/auth/AuthDirectiveWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/TenantQueriesWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/PipelineMutationsWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/DataDestinationMutationsWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/SignalConfigMutationsWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/DataSourceMutationsWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/AudienceQueriesWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/AudienceMutationsWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/TestEventsMutationsWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/DiagnosticWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/platform/wiring/FeaturesWiring;Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/tenantMutations/CustomEventMappingMutationsWiring;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/FeaturesConfigFetcher;Lcom/facebook/business/cloudbridge/graphql/fetchers/FeatureFlagQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/notification/NotificationQueries;)V", "logger", "Lmu/KLogger;", "build", "Lgraphql/GraphQL;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "buildRuntimeWiring", "Lgraphql/schema/idl/RuntimeWiring;", "buildTypeRegistry", "Lgraphql/schema/idl/TypeDefinitionRegistry;", "configureInfraMigrationQueries", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "configurePartnerMutations", "configureTopLevelMutation", "configureTopLevelQuery", "configureUserMutations", "configureWiring", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
@SourceDebugExtension(value={"SMAP\nControlPlaneGraphQL.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ControlPlaneGraphQL.kt\ncom/facebook/business/cloudbridge/graphql/controlplane/ControlPlaneGraphQL\n+ 2 _Arrays.kt\nkotlin/collections/ArraysKt___ArraysKt\n*L\n1#1,531:1\n13346#2,2:532\n*S KotlinDebug\n*F\n+ 1 ControlPlaneGraphQL.kt\ncom/facebook/business/cloudbridge/graphql/controlplane/ControlPlaneGraphQL\n*L\n528#1:532,2\n*E\n"})
public final class ControlPlaneGraphQL {
    @NotNull
    private final AuthzEngine authzEngine;
    @NotNull
    private final Meters meters;
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private final CloudbridgeQueryMetricsInstrumentation metricsInstrumentation;
    @NotNull
    private final Queries queries;
    @NotNull
    private final Mutations mutations;
    @NotNull
    private final CapigQueries capigQueries;
    @NotNull
    private final AutomaticSubscriptionWiring automaticSubscriptionWiring;
    @NotNull
    private final ActiveTelemetryWiring activeTelemetryWiring;
    @NotNull
    private final BackupWiring backupWiring;
    @NotNull
    private final ClientSecretWiring clientSecretWiring;
    @NotNull
    private final ConfigObjectWiring configObjectWiring;
    @NotNull
    private final TenantMutationsWiring tenantMutationsWiring;
    @NotNull
    private final GatewaySDKWiring gatewaySDKWiring;
    @NotNull
    private final PartnerMetadataWiring partnerMetadataWiring;
    @NotNull
    private final AuthDirectiveWiring authDirectiveWiring;
    @NotNull
    private final TenantQueriesWiring tenantQueriesWiring;
    @NotNull
    private final PipelineMutationsWiring pipelineMutationsWiring;
    @NotNull
    private final DataDestinationMutationsWiring dataDestinationMutationsWiring;
    @NotNull
    private final SignalConfigMutationsWiring signalConfigMutations;
    @NotNull
    private final DataSourceMutationsWiring dataSourceMutationsWiring;
    @NotNull
    private final AudienceQueriesWiring audienceQueriesWiring;
    @NotNull
    private final AudienceMutationsWiring audienceMutationsWiring;
    @NotNull
    private final TestEventsMutationsWiring testEventsMutationsWiring;
    @NotNull
    private final DiagnosticWiring diagnosticWiring;
    @NotNull
    private final FeaturesWiring featuresWiring;
    @NotNull
    private final CustomEventMappingMutationsWiring customEventMappingMutationsWiring;
    @NotNull
    private final FeaturesConfigFetcher featuresConfigFetcher;
    @NotNull
    private final FeatureFlagQuery featureFlagQuery;
    @NotNull
    private final NotificationQueries notificationQueries;
    @NotNull
    private final KLogger logger;

    @Inject
    public ControlPlaneGraphQL(@NotNull AuthzEngine authzEngine, @NotNull Meters meters, @NotNull ClusterMetadata clusterMetadata, @NotNull CloudbridgeQueryMetricsInstrumentation metricsInstrumentation, @NotNull Queries queries, @NotNull Mutations mutations, @NotNull CapigQueries capigQueries, @NotNull AutomaticSubscriptionWiring automaticSubscriptionWiring, @NotNull ActiveTelemetryWiring activeTelemetryWiring, @NotNull BackupWiring backupWiring, @NotNull ClientSecretWiring clientSecretWiring, @NotNull ConfigObjectWiring configObjectWiring, @NotNull TenantMutationsWiring tenantMutationsWiring, @NotNull GatewaySDKWiring gatewaySDKWiring, @NotNull PartnerMetadataWiring partnerMetadataWiring, @NotNull AuthDirectiveWiring authDirectiveWiring, @NotNull TenantQueriesWiring tenantQueriesWiring, @NotNull PipelineMutationsWiring pipelineMutationsWiring, @NotNull DataDestinationMutationsWiring dataDestinationMutationsWiring, @NotNull SignalConfigMutationsWiring signalConfigMutations, @NotNull DataSourceMutationsWiring dataSourceMutationsWiring, @NotNull AudienceQueriesWiring audienceQueriesWiring, @NotNull AudienceMutationsWiring audienceMutationsWiring, @NotNull TestEventsMutationsWiring testEventsMutationsWiring, @NotNull DiagnosticWiring diagnosticWiring, @NotNull FeaturesWiring featuresWiring, @NotNull CustomEventMappingMutationsWiring customEventMappingMutationsWiring, @NotNull FeaturesConfigFetcher featuresConfigFetcher, @NotNull FeatureFlagQuery featureFlagQuery, @NotNull NotificationQueries notificationQueries) {
        Intrinsics.checkNotNullParameter((Object)authzEngine, (String)"authzEngine");
        Intrinsics.checkNotNullParameter((Object)meters, (String)"meters");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)((Object)metricsInstrumentation), (String)"metricsInstrumentation");
        Intrinsics.checkNotNullParameter((Object)queries, (String)"queries");
        Intrinsics.checkNotNullParameter((Object)mutations, (String)"mutations");
        Intrinsics.checkNotNullParameter((Object)capigQueries, (String)"capigQueries");
        Intrinsics.checkNotNullParameter((Object)automaticSubscriptionWiring, (String)"automaticSubscriptionWiring");
        Intrinsics.checkNotNullParameter((Object)activeTelemetryWiring, (String)"activeTelemetryWiring");
        Intrinsics.checkNotNullParameter((Object)backupWiring, (String)"backupWiring");
        Intrinsics.checkNotNullParameter((Object)clientSecretWiring, (String)"clientSecretWiring");
        Intrinsics.checkNotNullParameter((Object)configObjectWiring, (String)"configObjectWiring");
        Intrinsics.checkNotNullParameter((Object)tenantMutationsWiring, (String)"tenantMutationsWiring");
        Intrinsics.checkNotNullParameter((Object)gatewaySDKWiring, (String)"gatewaySDKWiring");
        Intrinsics.checkNotNullParameter((Object)partnerMetadataWiring, (String)"partnerMetadataWiring");
        Intrinsics.checkNotNullParameter((Object)authDirectiveWiring, (String)"authDirectiveWiring");
        Intrinsics.checkNotNullParameter((Object)tenantQueriesWiring, (String)"tenantQueriesWiring");
        Intrinsics.checkNotNullParameter((Object)pipelineMutationsWiring, (String)"pipelineMutationsWiring");
        Intrinsics.checkNotNullParameter((Object)dataDestinationMutationsWiring, (String)"dataDestinationMutationsWiring");
        Intrinsics.checkNotNullParameter((Object)signalConfigMutations, (String)"signalConfigMutations");
        Intrinsics.checkNotNullParameter((Object)dataSourceMutationsWiring, (String)"dataSourceMutationsWiring");
        Intrinsics.checkNotNullParameter((Object)audienceQueriesWiring, (String)"audienceQueriesWiring");
        Intrinsics.checkNotNullParameter((Object)audienceMutationsWiring, (String)"audienceMutationsWiring");
        Intrinsics.checkNotNullParameter((Object)testEventsMutationsWiring, (String)"testEventsMutationsWiring");
        Intrinsics.checkNotNullParameter((Object)diagnosticWiring, (String)"diagnosticWiring");
        Intrinsics.checkNotNullParameter((Object)featuresWiring, (String)"featuresWiring");
        Intrinsics.checkNotNullParameter((Object)customEventMappingMutationsWiring, (String)"customEventMappingMutationsWiring");
        Intrinsics.checkNotNullParameter((Object)featuresConfigFetcher, (String)"featuresConfigFetcher");
        Intrinsics.checkNotNullParameter((Object)featureFlagQuery, (String)"featureFlagQuery");
        Intrinsics.checkNotNullParameter((Object)notificationQueries, (String)"notificationQueries");
        this.authzEngine = authzEngine;
        this.meters = meters;
        this.clusterMetadata = clusterMetadata;
        this.metricsInstrumentation = metricsInstrumentation;
        this.queries = queries;
        this.mutations = mutations;
        this.capigQueries = capigQueries;
        this.automaticSubscriptionWiring = automaticSubscriptionWiring;
        this.activeTelemetryWiring = activeTelemetryWiring;
        this.backupWiring = backupWiring;
        this.clientSecretWiring = clientSecretWiring;
        this.configObjectWiring = configObjectWiring;
        this.tenantMutationsWiring = tenantMutationsWiring;
        this.gatewaySDKWiring = gatewaySDKWiring;
        this.partnerMetadataWiring = partnerMetadataWiring;
        this.authDirectiveWiring = authDirectiveWiring;
        this.tenantQueriesWiring = tenantQueriesWiring;
        this.pipelineMutationsWiring = pipelineMutationsWiring;
        this.dataDestinationMutationsWiring = dataDestinationMutationsWiring;
        this.signalConfigMutations = signalConfigMutations;
        this.dataSourceMutationsWiring = dataSourceMutationsWiring;
        this.audienceQueriesWiring = audienceQueriesWiring;
        this.audienceMutationsWiring = audienceMutationsWiring;
        this.testEventsMutationsWiring = testEventsMutationsWiring;
        this.diagnosticWiring = diagnosticWiring;
        this.featuresWiring = featuresWiring;
        this.customEventMappingMutationsWiring = customEventMappingMutationsWiring;
        this.featuresConfigFetcher = featuresConfigFetcher;
        this.featureFlagQuery = featureFlagQuery;
        this.notificationQueries = notificationQueries;
        this.logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object build(@NotNull Continuation<? super GraphQL> $completion) {
        if (!($completion instanceof build.1)) ** GOTO lbl-1000
        var10_2 = $completion;
        if ((var10_2.label & -2147483648) != 0) {
            var10_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                /* synthetic */ Object result;
                final /* synthetic */ ControlPlaneGraphQL this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.build((Continuation<? super GraphQL>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.label = 1;
                v0 = this.buildTypeRegistry((Continuation<? super TypeDefinitionRegistry>)$continuation);
                if (v0 == var11_4) {
                    return var11_4;
                }
                ** GOTO lbl22
            }
            case 1: {
                this = (ControlPlaneGraphQL)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl22:
                // 2 sources

                typeRegistry = (TypeDefinitionRegistry)v0;
                wiring = this.buildRuntimeWiring();
                schema = new SchemaGenerator().makeExecutableSchema(typeRegistry, wiring);
                executionStrategy = new AsyncExecutionStrategy((DataFetcherExceptionHandler)new CloudBridgeGraphQLExceptionHandler());
                headlessInstrumentation = new HeadlessInstrumentation(this.authzEngine, this.meters);
                var8_10 = new Instrumentation[]{this.metricsInstrumentation, headlessInstrumentation};
                instrumentation = new ChainedInstrumentation(var8_10);
                v1 = GraphQL.newGraphQL((GraphQLSchema)schema).queryExecutionStrategy((ExecutionStrategy)executionStrategy).mutationExecutionStrategy((ExecutionStrategy)executionStrategy).instrumentation((Instrumentation)instrumentation).build();
                Intrinsics.checkNotNullExpressionValue((Object)v1, (String)"build(...)");
                return v1;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    /*
     * Unable to fully structure code
     */
    private final Object buildTypeRegistry(Continuation<? super TypeDefinitionRegistry> $completion) {
        if (!($completion instanceof buildTypeRegistry.1)) ** GOTO lbl-1000
        var3_2 = $completion;
        if ((var3_2.label & -2147483648) != 0) {
            var3_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                /* synthetic */ Object result;
                final /* synthetic */ ControlPlaneGraphQL this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return ControlPlaneGraphQL.access$buildTypeRegistry(this.this$0, (Continuation)this);
                }
            };
        }
        $result = $continuation.result;
        var4_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.label = 1;
                v0 = BuildersKt.withContext((CoroutineContext)((CoroutineContext)Dispatchers.getIO()), (Function2)((Function2)new Function2<CoroutineScope, Continuation<? super TypeDefinitionRegistry>, Object>(this, null){
                    int label;
                    private /* synthetic */ Object L$0;
                    final /* synthetic */ ControlPlaneGraphQL this$0;
                    {
                        this.this$0 = $receiver;
                        super(2, $completion);
                    }

                    public final Object invokeSuspend(Object object) {
                        IntrinsicsKt.getCOROUTINE_SUSPENDED();
                        switch (this.label) {
                            case 0: {
                                TypeDefinitionRegistry typeDefinitionRegistry;
                                ResultKt.throwOnFailure((Object)object);
                                CoroutineScope $this$withContext = (CoroutineScope)this.L$0;
                                try {
                                    String string;
                                    URL resourceUrl;
                                    URL uRL = resourceUrl = $this$withContext.getClass().getResource("/controlplane-schema.graphql");
                                    if (uRL != null) {
                                        URL uRL2 = uRL;
                                        Charset charset = Charsets.UTF_8;
                                        byte[] byArray = TextStreamsKt.readBytes((URL)uRL2);
                                        string = new String(byArray, charset);
                                    } else {
                                        string = null;
                                    }
                                    String text = string;
                                    ControlPlaneGraphQL.access$getLogger$p(this.this$0).info("loaded type registry from " + resourceUrl);
                                    SchemaParser schemaParser = new SchemaParser();
                                    String string2 = text;
                                    Intrinsics.checkNotNull((Object)string2);
                                    typeDefinitionRegistry = schemaParser.parse(string2);
                                }
                                catch (Exception e) {
                                    ControlPlaneGraphQL.access$getLogger$p(this.this$0).error("failed to load registry schema");
                                    throw e;
                                }
                                return typeDefinitionRegistry;
                            }
                        }
                        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                    }

                    public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                        var var3_3 = new /* invalid duplicate definition of identical inner class */;
                        var3_3.L$0 = value;
                        return (Continuation)var3_3;
                    }

                    public final Object invoke(CoroutineScope p1, Continuation<? super TypeDefinitionRegistry> p2) {
                        return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
                    }
                }), (Continuation)$continuation);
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

                Intrinsics.checkNotNullExpressionValue((Object)v0, (String)"withContext(...)");
                return v0;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    private final RuntimeWiring buildRuntimeWiring() {
        Introspection.enabledJvmWide((boolean)ClusterTypeUtilKt.isLocalCluster((ClusterType)this.clusterMetadata.getClusterType()));
        RuntimeWiring.Builder wiringBuilder = RuntimeWiring.newRuntimeWiring().scalar(ExtendedScalars.Date).scalar(new SanitizedString().getScalar()).directive("Auth", (SchemaDirectiveWiring)this.authDirectiveWiring);
        Intrinsics.checkNotNull((Object)wiringBuilder);
        this.configureTopLevelQuery(wiringBuilder);
        this.configureInfraMigrationQueries(wiringBuilder);
        this.configureTopLevelMutation(wiringBuilder);
        this.configurePartnerMutations(wiringBuilder);
        this.configureUserMutations(wiringBuilder);
        this.configureWiring(wiringBuilder);
        RuntimeWiring runtimeWiring = wiringBuilder.type("DomainDNSQuery", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$0(this, arg_0)).type("UserQuery", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$1(this, arg_0)).type("DomainManagementQuery", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$2(this, arg_0)).type("PreviousVersionUpdate", ControlPlaneGraphQL::buildRuntimeWiring$lambda$3).type("SolutionsVersionsMutations", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$4(this, arg_0)).type("StartSolutionUpdatePayload", ControlPlaneGraphQL::buildRuntimeWiring$lambda$5).type("CertificateMutations", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$6(this, arg_0)).type("AutomaticSystemOptimizationsMutations", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$7(this, arg_0)).type("InfraMigrationMutations", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$8(this, arg_0)).type("DownloadSystemLogsMutations", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$9(this, arg_0)).type("DownloadSystemLogsStatus", ControlPlaneGraphQL::buildRuntimeWiring$lambda$10).type("SchedulerTaskQueries", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$11(this, arg_0)).type("SchedulerTaskMutations", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$12(this, arg_0)).type("CostManagementMutations", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$13(this, arg_0)).type("SolutionsHubConfigMutations", arg_0 -> ControlPlaneGraphQL.buildRuntimeWiring$lambda$14(this, arg_0)).build();
        Intrinsics.checkNotNullExpressionValue((Object)runtimeWiring, (String)"build(...)");
        return runtimeWiring;
    }

    private final void configureTopLevelQuery(RuntimeWiring.Builder wiringBuilder) {
        wiringBuilder.type("Query", arg_0 -> ControlPlaneGraphQL.configureTopLevelQuery$lambda$18(this, arg_0));
    }

    private final void configureInfraMigrationQueries(RuntimeWiring.Builder wiringBuilder) {
        wiringBuilder.type("InfraMigrationQueries", arg_0 -> ControlPlaneGraphQL.configureInfraMigrationQueries$lambda$19(this, arg_0));
    }

    private final void configureTopLevelMutation(RuntimeWiring.Builder wiringBuilder) {
        wiringBuilder.type("Mutation", arg_0 -> ControlPlaneGraphQL.configureTopLevelMutation$lambda$23(this, arg_0));
    }

    private final void configurePartnerMutations(RuntimeWiring.Builder wiringBuilder) {
        wiringBuilder.type("PartnerMutations", arg_0 -> ControlPlaneGraphQL.configurePartnerMutations$lambda$24(this, arg_0));
    }

    private final void configureUserMutations(RuntimeWiring.Builder wiringBuilder) {
        wiringBuilder.type("UserMutations", arg_0 -> ControlPlaneGraphQL.configureUserMutations$lambda$25(this, arg_0));
    }

    private final void configureWiring(RuntimeWiring.Builder wiringBuilder) {
        GraphQLWiring[] graphQLWiringArray = new GraphQLWiring[]{this.activeTelemetryWiring, this.automaticSubscriptionWiring, this.backupWiring, this.clientSecretWiring, this.configObjectWiring, this.tenantQueriesWiring, this.tenantMutationsWiring, this.pipelineMutationsWiring, this.dataDestinationMutationsWiring, this.signalConfigMutations, this.dataSourceMutationsWiring, this.audienceQueriesWiring, this.audienceMutationsWiring, this.testEventsMutationsWiring, this.diagnosticWiring, this.gatewaySDKWiring, this.featuresWiring, this.customEventMappingMutationsWiring, this.partnerMetadataWiring};
        GraphQLWiring[] $this$forEach$iv = graphQLWiringArray;
        boolean $i$f$forEach = false;
        int n = $this$forEach$iv.length;
        for (int i = 0; i < n; ++i) {
            GraphQLWiring element$iv;
            GraphQLWiring it = element$iv = $this$forEach$iv[i];
            boolean bl = false;
            it.configure(wiringBuilder);
        }
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$0(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        it.dataFetcher("tenantDomainRecordInfo", this$0.queries.getDomainDNSQueries().getForTenant());
        return it.dataFetcher("partnerDomainRecordInfo", this$0.queries.getDomainDNSQueries().getForPartner());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$1(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("users", this$0.queries.getUserQuery().getAllUsers());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$2(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        it.dataFetcher("certStatusInfo", this$0.queries.getDomainManagementQueries().getCertStatus());
        it.dataFetcher("partnerDomainManageStatusInfo", this$0.queries.getDomainManagementQueries().getPartnerDomainManageStatus());
        it.dataFetcher("tenantDomainManageStatusInfo", this$0.queries.getDomainManagementQueries().getTenantDomainManageStatus());
        it.dataFetcher("domainsInfo", this$0.queries.getDomainManagementQueries().getDomains());
        return it.dataFetcher("domainSetupOption", this$0.queries.getDomainManagementQueries().getDomainSetupOption());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$3(TypeRuntimeWiring.Builder it) {
        return it.typeResolver(PreviousVersionUpdateDTO.Companion.getGraphQLResolver());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$4(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("startSolutionUpdate", this$0.mutations.getSolutionsVersionsMutations().startSolutionUpdate());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$5(TypeRuntimeWiring.Builder it) {
        return it.typeResolver(StartSolutionUpdatePayloadDTO.Companion.getGraphQLResolver());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$6(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        it.dataFetcher("requestNativeCertificate", this$0.mutations.getCertMutations().getRequestNativeCertificate());
        it.dataFetcher("requestWildcardCertificate", this$0.mutations.getCertMutations().getRequestWildcardCertificate());
        it.dataFetcher("deleteTenantCertificate", this$0.mutations.getCertMutations().getDeleteTenantCertificate());
        it.dataFetcher("deletePartnerCertificate", this$0.mutations.getCertMutations().getDeletePartnerCertificate());
        it.dataFetcher("changeDomainSetupOptions", this$0.mutations.getCertMutations().getChangeDomainSetupOptions());
        it.dataFetcher("requestTenantNativeCertificate", this$0.mutations.getCertMutations().getRequestTenantNativeCertificate());
        it.dataFetcher("requestHubCertificate", this$0.mutations.getCertMutations().getRequestHubCertificate());
        return it.dataFetcher("setIs1PCDNDomainNeededMutation", this$0.mutations.getCertMutations().getSetIs1PCDNDomainNeededMutation());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$7(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("updateAutomaticSystemOptimizations", this$0.mutations.getAutomaticSystemOptimizationsMutations().updateAutomaticSystemOptimizations());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$8(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        it.dataFetcher("storeClientCredentials", this$0.mutations.getInfraMigrationDataMutations().getStoreClientCredentials());
        it.dataFetcher("selectTenantsAndSettingsToMigrate", this$0.mutations.getInfraMigrationDataMutations().getSelectTenantsAndSettingsToMigrate());
        it.dataFetcher("handleDuplicateTenants", this$0.mutations.getInfraMigrationDataMutations().getHandleDuplicateTenants());
        it.dataFetcher("migrateInstance", this$0.mutations.getInfraMigrationDataMutations().getMigrateInstance());
        it.dataFetcher("setIsMigratingInstance", this$0.mutations.getInfraMigrationDataMutations().getSetIsMigratingInstance());
        it.dataFetcher("backupFromHost", this$0.mutations.getInfraMigrationDataMutations().getBackupFromHostMutations());
        it.dataFetcher("stopDomainManagementCronJobs", this$0.mutations.getInfraMigrationDataMutations().getStopDomainManagementCronJobsMutations());
        return it.dataFetcher("migratePartnerFeatures", this$0.mutations.getInfraMigrationDataMutations().getMigratePartnerFeaturesMutations());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$9(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("downloadLogs", this$0.mutations.getDownloadSystemLogsMutations().downloadLogs());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$10(TypeRuntimeWiring.Builder it) {
        return it.typeResolver(DownloadSystemLogsStatusDTO.Companion.getGraphQLResolver());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$11(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("getAllSchedulerTask", this$0.queries.getGetAllScheduledTaskQuery().get());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$12(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("changeTaskFrequency", this$0.mutations.getChangeSchedulerTaskFrequencyMutations().changeTriggerFrequency());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$13(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        it.dataFetcher("setBudgetLimit", this$0.mutations.getCostManagementMutations().setBudgetLimit());
        return it.dataFetcher("setAlertThresholds", this$0.mutations.getCostManagementMutations().setAlertThresholds());
    }

    private static final TypeRuntimeWiring.Builder buildRuntimeWiring$lambda$14(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("setIsSignalsGatewayInstance", this$0.mutations.getSignalsGatewayInstanceMutation().setIsSignalsGatewayInstance());
    }

    private static final Object configureTopLevelQuery$lambda$18$lambda$15(DataFetchingEnvironment it) {
        return new JsonObject();
    }

    private static final Object configureTopLevelQuery$lambda$18$lambda$16(ControlPlaneGraphQL this$0, DataFetchingEnvironment it) {
        return this$0.queries.getUserQuery().getAllUsers();
    }

    private static final Object configureTopLevelQuery$lambda$18$lambda$17(DataFetchingEnvironment it) {
        it.getGraphQlContext().put((Object)"tenantId", it.getArgument("tenantId"));
        return it.getGraphQlContext().put((Object)"queryTimestamp", (Object)Instant.now().getEpochSecond());
    }

    private static final TypeRuntimeWiring.Builder configureTopLevelQuery$lambda$18(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.defaultDataFetcher(ControlPlaneGraphQL::configureTopLevelQuery$lambda$18$lambda$15).dataFetcher("routes", this$0.queries.getSolutionsQueries().getRoutesQuery()).dataFetcher("solutionVersions", this$0.queries.getSolutionsQueries().getSolutionVersionsQuery()).dataFetcher("combinedSolutionVersions", this$0.queries.getSolutionsQueries().getCombinedSolutionVersionsQuery()).dataFetcher("partner", (DataFetcher)this$0.queries.getAccountQueries().getPartnerQuery()).dataFetcher("tenant", (DataFetcher)this$0.queries.getAccountQueries().getTenantQuery()).dataFetcher("tenantUsage", (DataFetcher)this$0.queries.getAccountQueries().getTenantUsageQuery()).dataFetcher("tenants", (DataFetcher)this$0.queries.getAccountQueries().getTenantsQuery()).dataFetcher("tenantsAccountStatus", (DataFetcher)this$0.queries.getAccountQueries().getTenantsAccountStatusQuery()).dataFetcher("tenantsAccountIssues", (DataFetcher)this$0.queries.getAccountQueries().getTenantsAccountIssuesQuery()).dataFetcher("tenantSearch", (DataFetcher)this$0.queries.getAccountQueries().getTenantSearchQuery()).dataFetcher("currentUser", (DataFetcher)this$0.queries.getAccountQueries().getCurrentUserQuery()).dataFetcher("fileEventSource", this$0.queries.getFileEventSourceQuery().sourceConfigFetcher()).dataFetcher("fileEventTaskState", this$0.queries.getFileEventSourceQuery().taskStateFetcher()).dataFetcher("ingressDomain", (DataFetcher)this$0.queries.getIngressDomainsQuery()).dataFetcher("partnerDomain", (DataFetcher)this$0.queries.getPartnerDomainNameQuery()).dataFetcher("autoscaleLimits", (DataFetcher)this$0.queries.getAutoscaleLimitsQueries().getAutoscaleLimitsQuery()).dataFetcher("nodeBasedAutoscaleLimits", (DataFetcher)this$0.queries.getAutoscaleLimitsQueries().getNodeBasedAutoscaleLimitsQuery()).dataFetcher("eventBasedAutoscaleLimits", (DataFetcher)this$0.queries.getAutoscaleLimitsQueries().getEventBasedAutoscaleLimitsQuery()).dataFetcher("partnerIntegrationPlugin", this$0.queries.getPartnerIntegrationPluginQuery().get()).dataFetcher("dataPipelineBasedAutoscaleLimits", (DataFetcher)this$0.queries.getAutoscaleLimitsQueries().getDataPipelineBasedAutoscaleLimitsQuery()).dataFetcher("userQuery", arg_0 -> ControlPlaneGraphQL.configureTopLevelQuery$lambda$18$lambda$16(this$0, arg_0)).dataFetcher("automaticSystemOptimizations", (DataFetcher)this$0.queries.getAutomaticSystemOptimizationsQuery()).dataFetcher("domainManagementStatus", (DataFetcher)this$0.queries.getDomainManagementStatusQuery()).dataFetcher("suggestedDomainsAssociatedWithToken", (DataFetcher)this$0.queries.getSuggestedDomainsQuery()).dataFetcher("setupDomainStatus", (DataFetcher)this$0.queries.getSetupDomainStatusQuery()).dataFetcher("skipCloudflare", this$0.queries.getSkipCloudflareQuery().get()).dataFetcher("isALBInUse", (DataFetcher)this$0.queries.getAlbUsageQuery()).dataFetcher("certificateCounts", this$0.queries.getDomainManagementQueries().getCertificateCounts()).dataFetcher("tenantDataRoutingEnabledStatus", this$0.queries.getDomainManagementQueries().isTenantDataRoutingEnabled()).dataFetcher("notifications", this$0.notificationQueries.getNotifications()).dataFetcher("clusterRegionSupported", this$0.queries.getClusterRegionSupportedQuery().get()).dataFetcher("costManagement", this$0.queries.getCostManagementQuery().get()).dataFetcher("tenantQueries", ControlPlaneGraphQL::configureTopLevelQuery$lambda$18$lambda$17).dataFetcher("dnsCNAMEResolver", (DataFetcher)this$0.capigQueries.getDnsCNameResolver()).dataFetcher("domainConfig", this$0.capigQueries.getDomainConfigQuery().get()).dataFetcher("partnerIntegrations", this$0.capigQueries.getPartnerIntegrationsQuery().get()).dataFetcher("featuresConfig", this$0.featuresConfigFetcher.get()).dataFetcher("featureFlagBoolean", this$0.featureFlagQuery.getBoolean()).dataFetcher("featureFlagString", this$0.featureFlagQuery.getString());
    }

    private static final TypeRuntimeWiring.Builder configureInfraMigrationQueries$lambda$19(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        it.dataFetcher("getAllTenants", this$0.queries.getInfraMigrationQueries().getGetAllTenants());
        it.dataFetcher("getAllMigratingTenantData", this$0.queries.getInfraMigrationQueries().getGetAllMigratingTenantData());
        it.dataFetcher("getDuplicateTenants", this$0.queries.getInfraMigrationQueries().getGetDuplicateTenants());
        it.dataFetcher("getMigrationStatus", this$0.queries.getInfraMigrationQueries().getGetMigrationStatus());
        it.dataFetcher("getTenantMigrationStatus", this$0.queries.getInfraMigrationQueries().getGetTenantMigrationStatus());
        it.dataFetcher("migrations", this$0.queries.getInfraMigrationQueries().getGetAllMigrations());
        it.dataFetcher("isMigratingInstance", this$0.queries.getInfraMigrationQueries().isMigratingInstance());
        it.dataFetcher("tenantBackups", this$0.queries.getInfraMigrationQueries().getTenantBackups());
        it.dataFetcher("migrationTenants", this$0.queries.getInfraMigrationQueries().getGetMigrationTenants());
        it.dataFetcher("fetchInstallationLink", this$0.queries.getInfraMigrationQueries().getFetchInstallationLink());
        it.dataFetcher("partnerFeaturesAvailability", this$0.queries.getInfraMigrationQueries().getPartnerFeaturesAvailability());
        it.dataFetcher("checkOnLatestVersion", this$0.queries.getInfraMigrationQueries().getCheckOnLatestVersionResult());
        it.dataFetcher("domainMigrationConfig", this$0.queries.getInfraMigrationQueries().getDomainMigrationConfigQuery());
        return it.dataFetcher("isAutomaticMigration", this$0.queries.getInfraMigrationQueries().isAutomaticMigration());
    }

    private static final Object configureTopLevelMutation$lambda$23$lambda$20(DataFetchingEnvironment it) {
        return new JsonObject();
    }

    private static final Object configureTopLevelMutation$lambda$23$lambda$21(ControlPlaneGraphQL this$0, DataFetchingEnvironment it) {
        return this$0.mutations.getCertMutations();
    }

    private static final Object configureTopLevelMutation$lambda$23$lambda$22(DataFetchingEnvironment it) {
        String tenantId = (String)it.getArgument("tenantId");
        if (tenantId != null) {
            it.getGraphQlContext().put((Object)"tenantId", (Object)tenantId);
        }
        return it.getGraphQlContext().put((Object)"queryTimestamp", (Object)Instant.now().getEpochSecond());
    }

    private static final TypeRuntimeWiring.Builder configureTopLevelMutation$lambda$23(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.defaultDataFetcher(ControlPlaneGraphQL::configureTopLevelMutation$lambda$23$lambda$20).dataFetcher("certificateMutations", arg_0 -> ControlPlaneGraphQL.configureTopLevelMutation$lambda$23$lambda$21(this$0, arg_0)).dataFetcher("logMetric", this$0.mutations.getMetricMutations().logMetric()).dataFetcher("upsertIngressDomain", (DataFetcher)this$0.mutations.getIngressDomainMutation()).dataFetcher("updateFileEventSource", this$0.mutations.getFileEventSourceMutator().updateFileEventSourceHandler()).dataFetcher("updateFileTaskRunOnce", this$0.mutations.getFileEventSourceMutator().updateRunOnceHandler()).dataFetcher("tenantMutations", ControlPlaneGraphQL::configureTopLevelMutation$lambda$23$lambda$22);
    }

    private static final TypeRuntimeWiring.Builder configurePartnerMutations$lambda$24(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("activatePartner", this$0.mutations.getPartnerMutations().activatePartner()).dataFetcher("acceptSignalsGatewayTerms", this$0.mutations.getPartnerMutations().acceptSignalsGatewayTerms()).dataFetcher("updatePlugin", this$0.mutations.getPartnerMutations().updatePlugin()).dataFetcher("updatePartnerName", this$0.mutations.getPartnerMutations().updatePartnerName()).dataFetcher("saveSMTPConfiguration", this$0.mutations.getPartnerMutations().saveSMTPConfiguration()).dataFetcher("updateSMTPEnabled", this$0.mutations.getPartnerMutations().updateSMTPEnabled()).dataFetcher("sendEmail", this$0.mutations.getPartnerMutations().sendEmail()).dataFetcher("cleanupEmailConfiguration", this$0.mutations.getPartnerMutations().cleanupEmailConfiguration()).dataFetcher("update2FAConfiguration", this$0.mutations.getPartnerMutations().update2FAConfiguration()).dataFetcher("updateNodeBasedAutoscaleLimits", this$0.mutations.getPartnerMutations().updateAutoscaleLimits()).dataFetcher("updateEventBasedAutoscaleLimits", this$0.mutations.getPartnerMutations().updateEventBasedAutoscaleLimits()).dataFetcher("confirmPluginState", this$0.mutations.getPartnerMutations().confirmPluginState()).dataFetcher("updateDataPipelineBasedAutoscaleLimits", this$0.mutations.getPartnerMutations().updateDataPipelineBasedAutoscaleLimits()).dataFetcher("updateCloudflareApiToken", this$0.mutations.getPartnerMutations().updateCloudflareApiToken()).dataFetcher("refreshCloudflareZoneId", this$0.mutations.getPartnerMutations().refreshCloudflareZoneId()).dataFetcher("saveDomain", this$0.mutations.getPartnerMutations().saveDomain());
    }

    private static final TypeRuntimeWiring.Builder configureUserMutations$lambda$25(ControlPlaneGraphQL this$0, TypeRuntimeWiring.Builder it) {
        return it.dataFetcher("addUserWithRole", this$0.mutations.getUserMutations().addUserWithRole()).dataFetcher("addEmptyUser", this$0.mutations.getUserMutations().addEmptyUser()).dataFetcher("changeRoleForUser", this$0.mutations.getUserMutations().changeRoleForUser()).dataFetcher("changePassword", this$0.mutations.getUserMutations().changePassword()).dataFetcher("checkPassword", this$0.mutations.getUserMutations().checkPassword()).dataFetcher("deleteUser", this$0.mutations.getUserMutations().deleteUser()).dataFetcher("sendUserVerificationEmail", this$0.mutations.getUserMutations().sendUserVerificationEmail()).dataFetcher("updateUserTwoFA", this$0.mutations.getUserMutations().updateUserTwoFA()).dataFetcher("changePasswordByEmail", this$0.mutations.getUserMutations().changePasswordByEmail()).dataFetcher("changePasswordByLink", this$0.mutations.getUserMutations().changePasswordByLink()).dataFetcher("sendInvitation", this$0.mutations.getUserMutations().sendInvitation()).dataFetcher("bulkRolesUpdateForUser", this$0.mutations.getUserMutations().bulkRolesUpdateForUser());
    }

    public static final /* synthetic */ Object access$buildTypeRegistry(ControlPlaneGraphQL $this, Continuation $completion) {
        return $this.buildTypeRegistry((Continuation<? super TypeDefinitionRegistry>)$completion);
    }

    public static final /* synthetic */ KLogger access$getLogger$p(ControlPlaneGraphQL $this) {
        return $this.logger;
    }
}

