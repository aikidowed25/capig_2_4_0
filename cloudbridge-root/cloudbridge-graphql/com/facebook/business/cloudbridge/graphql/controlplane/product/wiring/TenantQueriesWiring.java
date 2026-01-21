/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AHSDKDataSourceConfigQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountSignalConfigPaginatedQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountStatusQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingPreviewQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DomainFiltersQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventEnrichmentQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventFiltersQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventMetricsSnapshotQueries
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FBLoginIDFlagQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FileEventSetupStatusQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.GatewayPixelQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PermissionQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineHealthMetricsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineHealthQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineMetricsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineTotalMetricsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PluginsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PrepareWebsiteLauncherQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TenantPipelineMetricsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TenantPipelineTotalMetricsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TestEventsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TrackMetricsStatusQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.UiRefreshQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WebDetectionQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WebhookDataSourceConfigQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WhatsAppDataSourceConfigQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.AudienceQueries
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationActivityQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationEventMetricsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationQueries
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationsFetcher
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourceActivityQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourceEventMetricsQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourcePixelConfigQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourcesQuery
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.pipeline.PipelinesQuery
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  graphql.schema.idl.RuntimeWiring$Builder
 *  graphql.schema.idl.TypeRuntimeWiring$Builder
 *  io.vertx.core.json.JsonObject
 *  javax.inject.Inject
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.graphql.controlplane.product.wiring;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AHSDKDataSourceConfigQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountSignalConfigPaginatedQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountStatusQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingPreviewQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.CustomEventMappingsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.DomainFiltersQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventEnrichmentQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventFiltersQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.EventMetricsSnapshotQueries;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FBLoginIDFlagQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FileEventSetupStatusQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.GatewayPixelQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PermissionQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineHealthMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineHealthQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PipelineTotalMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PluginsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PrepareWebsiteLauncherQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TenantPipelineMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TenantPipelineTotalMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TestEventsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.TrackMetricsStatusQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.UiRefreshQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WebDetectionQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WebhookDataSourceConfigQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.WhatsAppDataSourceConfigQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.AudienceQueries;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationActivityQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationEventMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationQueries;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datadestination.DataDestinationsFetcher;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourceActivityQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourceEventMetricsQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourcePixelConfigQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.datasource.DataSourcesQuery;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.pipeline.PipelinesQuery;
import com.facebook.business.cloudbridge.graphql.controlplane.GraphQLWiring;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import graphql.schema.idl.RuntimeWiring;
import graphql.schema.idl.TypeRuntimeWiring;
import io.vertx.core.json.JsonObject;
import javax.inject.Inject;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Singleton
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u008e\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u00cf\u0002\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\r\u0012\u0006\u0010\u000e\u001a\u00020\u000f\u0012\u0006\u0010\u0010\u001a\u00020\u0011\u0012\u0006\u0010\u0012\u001a\u00020\u0013\u0012\u0006\u0010\u0014\u001a\u00020\u0015\u0012\u0006\u0010\u0016\u001a\u00020\u0017\u0012\u0006\u0010\u0018\u001a\u00020\u0019\u0012\u0006\u0010\u001a\u001a\u00020\u001b\u0012\u0006\u0010\u001c\u001a\u00020\u001d\u0012\u0006\u0010\u001e\u001a\u00020\u001f\u0012\u0006\u0010 \u001a\u00020!\u0012\u0006\u0010\"\u001a\u00020#\u0012\u0006\u0010$\u001a\u00020%\u0012\u0006\u0010&\u001a\u00020'\u0012\u0006\u0010(\u001a\u00020)\u0012\u0006\u0010*\u001a\u00020+\u0012\u0006\u0010,\u001a\u00020-\u0012\u0006\u0010.\u001a\u00020/\u0012\u0006\u00100\u001a\u000201\u0012\u0006\u00102\u001a\u000203\u0012\u0006\u00104\u001a\u000205\u0012\u0006\u00106\u001a\u000207\u0012\u0006\u00108\u001a\u000209\u0012\u0006\u0010:\u001a\u00020;\u0012\u0006\u0010<\u001a\u00020=\u0012\u0006\u0010>\u001a\u00020?\u0012\u0006\u0010@\u001a\u00020A\u0012\u0006\u0010B\u001a\u00020C\u0012\u0006\u0010D\u001a\u00020E\u0012\u0006\u0010F\u001a\u00020G\u0012\u0006\u0010H\u001a\u00020I\u0012\u0006\u0010J\u001a\u00020K\u0012\u0006\u0010L\u001a\u00020M\u0012\u0006\u0010N\u001a\u00020O\u0012\u0006\u0010P\u001a\u00020Q\u0012\u0006\u0010R\u001a\u00020S\u00a2\u0006\u0002\u0010TJ\u0010\u0010U\u001a\u00020V2\u0006\u0010W\u001a\u00020XH\u0016R\u000e\u0010:\u001a\u00020;X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010L\u001a\u00020MX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010J\u001a\u00020KX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u000fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020!X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010P\u001a\u00020QX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010N\u001a\u00020OX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010R\u001a\u00020SX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u001dX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001e\u001a\u00020\u001fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u001bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0019X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010F\u001a\u00020GX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0013X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0015X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0017X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010D\u001a\u00020EX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010.\u001a\u00020/X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010,\u001a\u00020-X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\rX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00104\u001a\u000205X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010B\u001a\u00020CX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00100\u001a\u000201X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00102\u001a\u000203X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010H\u001a\u00020IX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020'X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010*\u001a\u00020+X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00106\u001a\u000207X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u00108\u001a\u000209X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020%X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020#X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010(\u001a\u00020)X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010>\u001a\u00020?X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010@\u001a\u00020AX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010<\u001a\u00020=X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006Y"}, d2={"Lcom/facebook/business/cloudbridge/graphql/controlplane/product/wiring/TenantQueriesWiring;", "Lcom/facebook/business/cloudbridge/graphql/controlplane/GraphQLWiring;", "eventFilters", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventFiltersQuery;", "domainFilters", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DomainFiltersQuery;", "eventEnrichment", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventEnrichmentQuery;", "permission", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PermissionQuery;", "fbLoginIDFlag", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/FBLoginIDFlagQuery;", "gatewayPixelQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/GatewayPixelQuery;", "ahSdkDataSourceConfigQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AHSDKDataSourceConfigQuery;", "pipelineQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineQuery;", "dataSourceActivityQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datasource/DataSourceActivityQuery;", "dataSourceEventMetricsQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datasource/DataSourceEventMetricsQuery;", "dataSourcePixelConfigQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datasource/DataSourcePixelConfigQuery;", "dataDestinationQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationQuery;", "dataDestinationQueries", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationQueries;", "dataDestinationActivityQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationActivityQuery;", "dataDestinationEventMetricsQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationEventMetricsQuery;", "audienceQueries", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/AudienceQueries;", "trackMetricsStatusQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TrackMetricsStatusQuery;", "testEventsQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TestEventsQuery;", "plugins", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PluginsQuery;", "uiRefreshQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/UiRefreshQuery;", "prepareWebsiteLauncherQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PrepareWebsiteLauncherQuery;", "fileEventSetupStatusQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/FileEventSetupStatusQuery;", "eventMetricsSnapshotQueries", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventMetricsSnapshotQueries;", "pipelineMetricsQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineMetricsQuery;", "pipelineTotalMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineTotalMetricsQuery;", "pipelineHealthMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineHealthMetricsQuery;", "tenantPipelineMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineMetricsQuery;", "tenantPipelineTotalMetrics", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineTotalMetricsQuery;", "accountQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountQuery;", "whatsAppDataSourceConfigQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WhatsAppDataSourceConfigQuery;", "webDetectionQuerier", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WebDetectionQuery;", "webhookDataSourceConfigQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WebhookDataSourceConfigQuery;", "pipelineHealthQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineHealthQuery;", "dataSources", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datasource/DataSourcesQuery;", "dataDestinations", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationsFetcher;", "pipelinesQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/pipeline/PipelinesQuery;", "accountStatusQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountStatusQuery;", "accountSignalConfigPaginatedQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountSignalConfigPaginatedQuery;", "customEventMappingQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/CustomEventMappingQuery;", "customEventMappingPreviewQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/CustomEventMappingPreviewQuery;", "customEventMappingsQuery", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/CustomEventMappingsQuery;", "(Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventFiltersQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/DomainFiltersQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventEnrichmentQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PermissionQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/FBLoginIDFlagQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/GatewayPixelQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AHSDKDataSourceConfigQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datasource/DataSourceActivityQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datasource/DataSourceEventMetricsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datasource/DataSourcePixelConfigQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationQueries;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationActivityQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationEventMetricsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/AudienceQueries;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TrackMetricsStatusQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TestEventsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PluginsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/UiRefreshQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PrepareWebsiteLauncherQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/FileEventSetupStatusQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/EventMetricsSnapshotQueries;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineMetricsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineTotalMetricsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineHealthMetricsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineMetricsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/TenantPipelineTotalMetricsQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WhatsAppDataSourceConfigQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WebDetectionQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/WebhookDataSourceConfigQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/PipelineHealthQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datasource/DataSourcesQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/datadestination/DataDestinationsFetcher;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/pipeline/PipelinesQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountStatusQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/AccountSignalConfigPaginatedQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/CustomEventMappingQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/CustomEventMappingPreviewQuery;Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/fetchers/CustomEventMappingsQuery;)V", "configure", "", "wiringBuilder", "Lgraphql/schema/idl/RuntimeWiring$Builder;", "signals.cloudbridge.cloudbridge-root.cloudbridge-graphql.jar-java17"})
public final class TenantQueriesWiring
implements GraphQLWiring {
    @NotNull
    private final EventFiltersQuery eventFilters;
    @NotNull
    private final DomainFiltersQuery domainFilters;
    @NotNull
    private final EventEnrichmentQuery eventEnrichment;
    @NotNull
    private final PermissionQuery permission;
    @NotNull
    private final FBLoginIDFlagQuery fbLoginIDFlag;
    @NotNull
    private final GatewayPixelQuery gatewayPixelQuery;
    @NotNull
    private final AHSDKDataSourceConfigQuery ahSdkDataSourceConfigQuery;
    @NotNull
    private final PipelineQuery pipelineQuery;
    @NotNull
    private final DataSourceActivityQuery dataSourceActivityQuery;
    @NotNull
    private final DataSourceEventMetricsQuery dataSourceEventMetricsQuery;
    @NotNull
    private final DataSourcePixelConfigQuery dataSourcePixelConfigQuery;
    @NotNull
    private final DataDestinationQuery dataDestinationQuery;
    @NotNull
    private final DataDestinationQueries dataDestinationQueries;
    @NotNull
    private final DataDestinationActivityQuery dataDestinationActivityQuery;
    @NotNull
    private final DataDestinationEventMetricsQuery dataDestinationEventMetricsQuery;
    @NotNull
    private final AudienceQueries audienceQueries;
    @NotNull
    private final TrackMetricsStatusQuery trackMetricsStatusQuery;
    @NotNull
    private final TestEventsQuery testEventsQuery;
    @NotNull
    private final PluginsQuery plugins;
    @NotNull
    private final UiRefreshQuery uiRefreshQuery;
    @NotNull
    private final PrepareWebsiteLauncherQuery prepareWebsiteLauncherQuery;
    @NotNull
    private final FileEventSetupStatusQuery fileEventSetupStatusQuery;
    @NotNull
    private final EventMetricsSnapshotQueries eventMetricsSnapshotQueries;
    @NotNull
    private final PipelineMetricsQuery pipelineMetricsQuery;
    @NotNull
    private final PipelineTotalMetricsQuery pipelineTotalMetrics;
    @NotNull
    private final PipelineHealthMetricsQuery pipelineHealthMetrics;
    @NotNull
    private final TenantPipelineMetricsQuery tenantPipelineMetrics;
    @NotNull
    private final TenantPipelineTotalMetricsQuery tenantPipelineTotalMetrics;
    @NotNull
    private final AccountQuery accountQuery;
    @NotNull
    private final WhatsAppDataSourceConfigQuery whatsAppDataSourceConfigQuery;
    @NotNull
    private final WebDetectionQuery webDetectionQuerier;
    @NotNull
    private final WebhookDataSourceConfigQuery webhookDataSourceConfigQuery;
    @NotNull
    private final PipelineHealthQuery pipelineHealthQuery;
    @NotNull
    private final DataSourcesQuery dataSources;
    @NotNull
    private final DataDestinationsFetcher dataDestinations;
    @NotNull
    private final PipelinesQuery pipelinesQuery;
    @NotNull
    private final AccountStatusQuery accountStatusQuery;
    @NotNull
    private final AccountSignalConfigPaginatedQuery accountSignalConfigPaginatedQuery;
    @NotNull
    private final CustomEventMappingQuery customEventMappingQuery;
    @NotNull
    private final CustomEventMappingPreviewQuery customEventMappingPreviewQuery;
    @NotNull
    private final CustomEventMappingsQuery customEventMappingsQuery;

    @Inject
    public TenantQueriesWiring(@NotNull EventFiltersQuery eventFilters, @NotNull DomainFiltersQuery domainFilters, @NotNull EventEnrichmentQuery eventEnrichment, @NotNull PermissionQuery permission, @NotNull FBLoginIDFlagQuery fbLoginIDFlag, @NotNull GatewayPixelQuery gatewayPixelQuery, @NotNull AHSDKDataSourceConfigQuery ahSdkDataSourceConfigQuery, @NotNull PipelineQuery pipelineQuery, @NotNull DataSourceActivityQuery dataSourceActivityQuery, @NotNull DataSourceEventMetricsQuery dataSourceEventMetricsQuery, @NotNull DataSourcePixelConfigQuery dataSourcePixelConfigQuery, @NotNull DataDestinationQuery dataDestinationQuery, @NotNull DataDestinationQueries dataDestinationQueries, @NotNull DataDestinationActivityQuery dataDestinationActivityQuery, @NotNull DataDestinationEventMetricsQuery dataDestinationEventMetricsQuery, @NotNull AudienceQueries audienceQueries, @NotNull TrackMetricsStatusQuery trackMetricsStatusQuery, @NotNull TestEventsQuery testEventsQuery, @NotNull PluginsQuery plugins, @NotNull UiRefreshQuery uiRefreshQuery, @NotNull PrepareWebsiteLauncherQuery prepareWebsiteLauncherQuery, @NotNull FileEventSetupStatusQuery fileEventSetupStatusQuery, @NotNull EventMetricsSnapshotQueries eventMetricsSnapshotQueries, @NotNull PipelineMetricsQuery pipelineMetricsQuery, @NotNull PipelineTotalMetricsQuery pipelineTotalMetrics, @NotNull PipelineHealthMetricsQuery pipelineHealthMetrics, @NotNull TenantPipelineMetricsQuery tenantPipelineMetrics, @NotNull TenantPipelineTotalMetricsQuery tenantPipelineTotalMetrics, @NotNull AccountQuery accountQuery, @NotNull WhatsAppDataSourceConfigQuery whatsAppDataSourceConfigQuery, @NotNull WebDetectionQuery webDetectionQuerier, @NotNull WebhookDataSourceConfigQuery webhookDataSourceConfigQuery, @NotNull PipelineHealthQuery pipelineHealthQuery, @NotNull DataSourcesQuery dataSources, @NotNull DataDestinationsFetcher dataDestinations, @NotNull PipelinesQuery pipelinesQuery, @NotNull AccountStatusQuery accountStatusQuery, @NotNull AccountSignalConfigPaginatedQuery accountSignalConfigPaginatedQuery, @NotNull CustomEventMappingQuery customEventMappingQuery, @NotNull CustomEventMappingPreviewQuery customEventMappingPreviewQuery, @NotNull CustomEventMappingsQuery customEventMappingsQuery) {
        Intrinsics.checkNotNullParameter((Object)eventFilters, (String)"eventFilters");
        Intrinsics.checkNotNullParameter((Object)domainFilters, (String)"domainFilters");
        Intrinsics.checkNotNullParameter((Object)eventEnrichment, (String)"eventEnrichment");
        Intrinsics.checkNotNullParameter((Object)permission, (String)"permission");
        Intrinsics.checkNotNullParameter((Object)fbLoginIDFlag, (String)"fbLoginIDFlag");
        Intrinsics.checkNotNullParameter((Object)gatewayPixelQuery, (String)"gatewayPixelQuery");
        Intrinsics.checkNotNullParameter((Object)ahSdkDataSourceConfigQuery, (String)"ahSdkDataSourceConfigQuery");
        Intrinsics.checkNotNullParameter((Object)pipelineQuery, (String)"pipelineQuery");
        Intrinsics.checkNotNullParameter((Object)dataSourceActivityQuery, (String)"dataSourceActivityQuery");
        Intrinsics.checkNotNullParameter((Object)dataSourceEventMetricsQuery, (String)"dataSourceEventMetricsQuery");
        Intrinsics.checkNotNullParameter((Object)dataSourcePixelConfigQuery, (String)"dataSourcePixelConfigQuery");
        Intrinsics.checkNotNullParameter((Object)dataDestinationQuery, (String)"dataDestinationQuery");
        Intrinsics.checkNotNullParameter((Object)dataDestinationQueries, (String)"dataDestinationQueries");
        Intrinsics.checkNotNullParameter((Object)dataDestinationActivityQuery, (String)"dataDestinationActivityQuery");
        Intrinsics.checkNotNullParameter((Object)dataDestinationEventMetricsQuery, (String)"dataDestinationEventMetricsQuery");
        Intrinsics.checkNotNullParameter((Object)audienceQueries, (String)"audienceQueries");
        Intrinsics.checkNotNullParameter((Object)trackMetricsStatusQuery, (String)"trackMetricsStatusQuery");
        Intrinsics.checkNotNullParameter((Object)testEventsQuery, (String)"testEventsQuery");
        Intrinsics.checkNotNullParameter((Object)plugins, (String)"plugins");
        Intrinsics.checkNotNullParameter((Object)uiRefreshQuery, (String)"uiRefreshQuery");
        Intrinsics.checkNotNullParameter((Object)prepareWebsiteLauncherQuery, (String)"prepareWebsiteLauncherQuery");
        Intrinsics.checkNotNullParameter((Object)fileEventSetupStatusQuery, (String)"fileEventSetupStatusQuery");
        Intrinsics.checkNotNullParameter((Object)eventMetricsSnapshotQueries, (String)"eventMetricsSnapshotQueries");
        Intrinsics.checkNotNullParameter((Object)pipelineMetricsQuery, (String)"pipelineMetricsQuery");
        Intrinsics.checkNotNullParameter((Object)pipelineTotalMetrics, (String)"pipelineTotalMetrics");
        Intrinsics.checkNotNullParameter((Object)pipelineHealthMetrics, (String)"pipelineHealthMetrics");
        Intrinsics.checkNotNullParameter((Object)tenantPipelineMetrics, (String)"tenantPipelineMetrics");
        Intrinsics.checkNotNullParameter((Object)tenantPipelineTotalMetrics, (String)"tenantPipelineTotalMetrics");
        Intrinsics.checkNotNullParameter((Object)accountQuery, (String)"accountQuery");
        Intrinsics.checkNotNullParameter((Object)whatsAppDataSourceConfigQuery, (String)"whatsAppDataSourceConfigQuery");
        Intrinsics.checkNotNullParameter((Object)webDetectionQuerier, (String)"webDetectionQuerier");
        Intrinsics.checkNotNullParameter((Object)webhookDataSourceConfigQuery, (String)"webhookDataSourceConfigQuery");
        Intrinsics.checkNotNullParameter((Object)pipelineHealthQuery, (String)"pipelineHealthQuery");
        Intrinsics.checkNotNullParameter((Object)dataSources, (String)"dataSources");
        Intrinsics.checkNotNullParameter((Object)dataDestinations, (String)"dataDestinations");
        Intrinsics.checkNotNullParameter((Object)pipelinesQuery, (String)"pipelinesQuery");
        Intrinsics.checkNotNullParameter((Object)accountStatusQuery, (String)"accountStatusQuery");
        Intrinsics.checkNotNullParameter((Object)accountSignalConfigPaginatedQuery, (String)"accountSignalConfigPaginatedQuery");
        Intrinsics.checkNotNullParameter((Object)customEventMappingQuery, (String)"customEventMappingQuery");
        Intrinsics.checkNotNullParameter((Object)customEventMappingPreviewQuery, (String)"customEventMappingPreviewQuery");
        Intrinsics.checkNotNullParameter((Object)customEventMappingsQuery, (String)"customEventMappingsQuery");
        this.eventFilters = eventFilters;
        this.domainFilters = domainFilters;
        this.eventEnrichment = eventEnrichment;
        this.permission = permission;
        this.fbLoginIDFlag = fbLoginIDFlag;
        this.gatewayPixelQuery = gatewayPixelQuery;
        this.ahSdkDataSourceConfigQuery = ahSdkDataSourceConfigQuery;
        this.pipelineQuery = pipelineQuery;
        this.dataSourceActivityQuery = dataSourceActivityQuery;
        this.dataSourceEventMetricsQuery = dataSourceEventMetricsQuery;
        this.dataSourcePixelConfigQuery = dataSourcePixelConfigQuery;
        this.dataDestinationQuery = dataDestinationQuery;
        this.dataDestinationQueries = dataDestinationQueries;
        this.dataDestinationActivityQuery = dataDestinationActivityQuery;
        this.dataDestinationEventMetricsQuery = dataDestinationEventMetricsQuery;
        this.audienceQueries = audienceQueries;
        this.trackMetricsStatusQuery = trackMetricsStatusQuery;
        this.testEventsQuery = testEventsQuery;
        this.plugins = plugins;
        this.uiRefreshQuery = uiRefreshQuery;
        this.prepareWebsiteLauncherQuery = prepareWebsiteLauncherQuery;
        this.fileEventSetupStatusQuery = fileEventSetupStatusQuery;
        this.eventMetricsSnapshotQueries = eventMetricsSnapshotQueries;
        this.pipelineMetricsQuery = pipelineMetricsQuery;
        this.pipelineTotalMetrics = pipelineTotalMetrics;
        this.pipelineHealthMetrics = pipelineHealthMetrics;
        this.tenantPipelineMetrics = tenantPipelineMetrics;
        this.tenantPipelineTotalMetrics = tenantPipelineTotalMetrics;
        this.accountQuery = accountQuery;
        this.whatsAppDataSourceConfigQuery = whatsAppDataSourceConfigQuery;
        this.webDetectionQuerier = webDetectionQuerier;
        this.webhookDataSourceConfigQuery = webhookDataSourceConfigQuery;
        this.pipelineHealthQuery = pipelineHealthQuery;
        this.dataSources = dataSources;
        this.dataDestinations = dataDestinations;
        this.pipelinesQuery = pipelinesQuery;
        this.accountStatusQuery = accountStatusQuery;
        this.accountSignalConfigPaginatedQuery = accountSignalConfigPaginatedQuery;
        this.customEventMappingQuery = customEventMappingQuery;
        this.customEventMappingPreviewQuery = customEventMappingPreviewQuery;
        this.customEventMappingsQuery = customEventMappingsQuery;
    }

    @Override
    public void configure(@NotNull RuntimeWiring.Builder wiringBuilder) {
        Intrinsics.checkNotNullParameter((Object)wiringBuilder, (String)"wiringBuilder");
        wiringBuilder.type("TenantQueries", arg_0 -> TenantQueriesWiring.configure$lambda$1(this, arg_0));
    }

    private static final Object configure$lambda$1$lambda$0(DataFetchingEnvironment it) {
        return new JsonObject();
    }

    private static final TypeRuntimeWiring.Builder configure$lambda$1(TenantQueriesWiring this$0, TypeRuntimeWiring.Builder typeWiring) {
        return typeWiring.defaultDataFetcher(TenantQueriesWiring::configure$lambda$1$lambda$0).dataFetcher("eventFilters", (DataFetcher)this$0.eventFilters).dataFetcher("domainFilters", (DataFetcher)this$0.domainFilters).dataFetcher("account", this$0.accountQuery.get()).dataFetcher("eventEnrichment", (DataFetcher)this$0.eventEnrichment).dataFetcher("permission", (DataFetcher)this$0.permission).dataFetcher("fbLoginIDFlag", (DataFetcher)this$0.fbLoginIDFlag).dataFetcher("gatewayPixelQuery", (DataFetcher)this$0.gatewayPixelQuery).dataFetcher("ahSdkDataSourceConfig", (DataFetcher)this$0.ahSdkDataSourceConfigQuery).dataFetcher("pipeline", (DataFetcher)this$0.pipelineQuery).dataFetcher("eventMetrics", (DataFetcher)this$0.eventMetricsSnapshotQueries).dataFetcher("pipelineMetrics", (DataFetcher)this$0.pipelineMetricsQuery).dataFetcher("pipelineTotalMetrics", (DataFetcher)this$0.pipelineTotalMetrics).dataFetcher("pipelineHealthMetrics", (DataFetcher)this$0.pipelineHealthMetrics).dataFetcher("tenantPipelineMetrics", (DataFetcher)this$0.tenantPipelineMetrics).dataFetcher("tenantPipelineTotalMetrics", (DataFetcher)this$0.tenantPipelineTotalMetrics).dataFetcher("dataSourceActivity", (DataFetcher)this$0.dataSourceActivityQuery).dataFetcher("dataSourceEventsQuery", (DataFetcher)this$0.dataSourceEventMetricsQuery).dataFetcher("dataSourcePixelConfigQuery", (DataFetcher)this$0.dataSourcePixelConfigQuery).dataFetcher("dataDestinationsQuery", (DataFetcher)this$0.dataDestinationQuery).dataFetcher("singleDataDestinationQuery", this$0.dataDestinationQueries.getDataDestination()).dataFetcher("dataDestinationCAPIConfigQuery", this$0.dataDestinationQueries.getDataDestinationCapiConfig()).dataFetcher("dataDestinationAudienceStorageConfig", this$0.dataDestinationQueries.getDataDestinationAudienceStorageConfig()).dataFetcher("dataDestinationActivity", (DataFetcher)this$0.dataDestinationActivityQuery).dataFetcher("dataDestinationEventsQuery", (DataFetcher)this$0.dataDestinationEventMetricsQuery).dataFetcher("audiences", this$0.audienceQueries.getAudiences()).dataFetcher("audienceConsumerMetaConfig", this$0.audienceQueries.getAudienceConsumerMetaConfig()).dataFetcher("audienceConsumerCustomConfig", this$0.audienceQueries.getAudienceConsumerCustomConfig()).dataFetcher("trackMetricsStatusQuery", (DataFetcher)this$0.trackMetricsStatusQuery).dataFetcher("testEventsQuery", (DataFetcher)this$0.testEventsQuery).dataFetcher("plugins", (DataFetcher)this$0.plugins).dataFetcher("uiRefreshQuery", (DataFetcher)this$0.uiRefreshQuery).dataFetcher("prepareWebsiteLauncher", (DataFetcher)this$0.prepareWebsiteLauncherQuery).dataFetcher("fileEventSetupStatusQuery", (DataFetcher)this$0.fileEventSetupStatusQuery).dataFetcher("whatsAppDataSourceConfig", (DataFetcher)this$0.whatsAppDataSourceConfigQuery).dataFetcher("webhookDataSourceConfig", (DataFetcher)this$0.webhookDataSourceConfigQuery).dataFetcher("pipelineHealth", (DataFetcher)this$0.pipelineHealthQuery).dataFetcher("dataSources", (DataFetcher)this$0.dataSources).dataFetcher("dataDestinations", (DataFetcher)this$0.dataDestinations).dataFetcher("pipelines", (DataFetcher)this$0.pipelinesQuery).dataFetcher("accountStatus", (DataFetcher)this$0.accountStatusQuery).dataFetcher("accountSignalConfigs", (DataFetcher)this$0.accountSignalConfigPaginatedQuery).dataFetcher("customEventMappingQuery", (DataFetcher)this$0.customEventMappingQuery).dataFetcher("customEventMappingPreviewQuery", (DataFetcher)this$0.customEventMappingPreviewQuery).dataFetcher("customEventMappingsQuery", (DataFetcher)this$0.customEventMappingsQuery).dataFetcher("webDetectionQuery", (DataFetcher)this$0.webDetectionQuerier);
    }
}

