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
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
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
import com.facebook.business.cloudbridge.graphql.controlplane.product.wiring.TenantQueriesWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class TenantQueriesWiring_Factory
implements Factory<TenantQueriesWiring> {
    private final Provider<EventFiltersQuery> eventFiltersProvider;
    private final Provider<DomainFiltersQuery> domainFiltersProvider;
    private final Provider<EventEnrichmentQuery> eventEnrichmentProvider;
    private final Provider<PermissionQuery> permissionProvider;
    private final Provider<FBLoginIDFlagQuery> fbLoginIDFlagProvider;
    private final Provider<GatewayPixelQuery> gatewayPixelQueryProvider;
    private final Provider<AHSDKDataSourceConfigQuery> ahSdkDataSourceConfigQueryProvider;
    private final Provider<PipelineQuery> pipelineQueryProvider;
    private final Provider<DataSourceActivityQuery> dataSourceActivityQueryProvider;
    private final Provider<DataSourceEventMetricsQuery> dataSourceEventMetricsQueryProvider;
    private final Provider<DataSourcePixelConfigQuery> dataSourcePixelConfigQueryProvider;
    private final Provider<DataDestinationQuery> dataDestinationQueryProvider;
    private final Provider<DataDestinationQueries> dataDestinationQueriesProvider;
    private final Provider<DataDestinationActivityQuery> dataDestinationActivityQueryProvider;
    private final Provider<DataDestinationEventMetricsQuery> dataDestinationEventMetricsQueryProvider;
    private final Provider<AudienceQueries> audienceQueriesProvider;
    private final Provider<TrackMetricsStatusQuery> trackMetricsStatusQueryProvider;
    private final Provider<TestEventsQuery> testEventsQueryProvider;
    private final Provider<PluginsQuery> pluginsProvider;
    private final Provider<UiRefreshQuery> uiRefreshQueryProvider;
    private final Provider<PrepareWebsiteLauncherQuery> prepareWebsiteLauncherQueryProvider;
    private final Provider<FileEventSetupStatusQuery> fileEventSetupStatusQueryProvider;
    private final Provider<EventMetricsSnapshotQueries> eventMetricsSnapshotQueriesProvider;
    private final Provider<PipelineMetricsQuery> pipelineMetricsQueryProvider;
    private final Provider<PipelineTotalMetricsQuery> pipelineTotalMetricsProvider;
    private final Provider<PipelineHealthMetricsQuery> pipelineHealthMetricsProvider;
    private final Provider<TenantPipelineMetricsQuery> tenantPipelineMetricsProvider;
    private final Provider<TenantPipelineTotalMetricsQuery> tenantPipelineTotalMetricsProvider;
    private final Provider<AccountQuery> accountQueryProvider;
    private final Provider<WhatsAppDataSourceConfigQuery> whatsAppDataSourceConfigQueryProvider;
    private final Provider<WebDetectionQuery> webDetectionQuerierProvider;
    private final Provider<WebhookDataSourceConfigQuery> webhookDataSourceConfigQueryProvider;
    private final Provider<PipelineHealthQuery> pipelineHealthQueryProvider;
    private final Provider<DataSourcesQuery> dataSourcesProvider;
    private final Provider<DataDestinationsFetcher> dataDestinationsProvider;
    private final Provider<PipelinesQuery> pipelinesQueryProvider;
    private final Provider<AccountStatusQuery> accountStatusQueryProvider;
    private final Provider<AccountSignalConfigPaginatedQuery> accountSignalConfigPaginatedQueryProvider;
    private final Provider<CustomEventMappingQuery> customEventMappingQueryProvider;
    private final Provider<CustomEventMappingPreviewQuery> customEventMappingPreviewQueryProvider;
    private final Provider<CustomEventMappingsQuery> customEventMappingsQueryProvider;

    public TenantQueriesWiring_Factory(Provider<EventFiltersQuery> eventFiltersProvider, Provider<DomainFiltersQuery> domainFiltersProvider, Provider<EventEnrichmentQuery> eventEnrichmentProvider, Provider<PermissionQuery> permissionProvider, Provider<FBLoginIDFlagQuery> fbLoginIDFlagProvider, Provider<GatewayPixelQuery> gatewayPixelQueryProvider, Provider<AHSDKDataSourceConfigQuery> ahSdkDataSourceConfigQueryProvider, Provider<PipelineQuery> pipelineQueryProvider, Provider<DataSourceActivityQuery> dataSourceActivityQueryProvider, Provider<DataSourceEventMetricsQuery> dataSourceEventMetricsQueryProvider, Provider<DataSourcePixelConfigQuery> dataSourcePixelConfigQueryProvider, Provider<DataDestinationQuery> dataDestinationQueryProvider, Provider<DataDestinationQueries> dataDestinationQueriesProvider, Provider<DataDestinationActivityQuery> dataDestinationActivityQueryProvider, Provider<DataDestinationEventMetricsQuery> dataDestinationEventMetricsQueryProvider, Provider<AudienceQueries> audienceQueriesProvider, Provider<TrackMetricsStatusQuery> trackMetricsStatusQueryProvider, Provider<TestEventsQuery> testEventsQueryProvider, Provider<PluginsQuery> pluginsProvider, Provider<UiRefreshQuery> uiRefreshQueryProvider, Provider<PrepareWebsiteLauncherQuery> prepareWebsiteLauncherQueryProvider, Provider<FileEventSetupStatusQuery> fileEventSetupStatusQueryProvider, Provider<EventMetricsSnapshotQueries> eventMetricsSnapshotQueriesProvider, Provider<PipelineMetricsQuery> pipelineMetricsQueryProvider, Provider<PipelineTotalMetricsQuery> pipelineTotalMetricsProvider, Provider<PipelineHealthMetricsQuery> pipelineHealthMetricsProvider, Provider<TenantPipelineMetricsQuery> tenantPipelineMetricsProvider, Provider<TenantPipelineTotalMetricsQuery> tenantPipelineTotalMetricsProvider, Provider<AccountQuery> accountQueryProvider, Provider<WhatsAppDataSourceConfigQuery> whatsAppDataSourceConfigQueryProvider, Provider<WebDetectionQuery> webDetectionQuerierProvider, Provider<WebhookDataSourceConfigQuery> webhookDataSourceConfigQueryProvider, Provider<PipelineHealthQuery> pipelineHealthQueryProvider, Provider<DataSourcesQuery> dataSourcesProvider, Provider<DataDestinationsFetcher> dataDestinationsProvider, Provider<PipelinesQuery> pipelinesQueryProvider, Provider<AccountStatusQuery> accountStatusQueryProvider, Provider<AccountSignalConfigPaginatedQuery> accountSignalConfigPaginatedQueryProvider, Provider<CustomEventMappingQuery> customEventMappingQueryProvider, Provider<CustomEventMappingPreviewQuery> customEventMappingPreviewQueryProvider, Provider<CustomEventMappingsQuery> customEventMappingsQueryProvider) {
        this.eventFiltersProvider = eventFiltersProvider;
        this.domainFiltersProvider = domainFiltersProvider;
        this.eventEnrichmentProvider = eventEnrichmentProvider;
        this.permissionProvider = permissionProvider;
        this.fbLoginIDFlagProvider = fbLoginIDFlagProvider;
        this.gatewayPixelQueryProvider = gatewayPixelQueryProvider;
        this.ahSdkDataSourceConfigQueryProvider = ahSdkDataSourceConfigQueryProvider;
        this.pipelineQueryProvider = pipelineQueryProvider;
        this.dataSourceActivityQueryProvider = dataSourceActivityQueryProvider;
        this.dataSourceEventMetricsQueryProvider = dataSourceEventMetricsQueryProvider;
        this.dataSourcePixelConfigQueryProvider = dataSourcePixelConfigQueryProvider;
        this.dataDestinationQueryProvider = dataDestinationQueryProvider;
        this.dataDestinationQueriesProvider = dataDestinationQueriesProvider;
        this.dataDestinationActivityQueryProvider = dataDestinationActivityQueryProvider;
        this.dataDestinationEventMetricsQueryProvider = dataDestinationEventMetricsQueryProvider;
        this.audienceQueriesProvider = audienceQueriesProvider;
        this.trackMetricsStatusQueryProvider = trackMetricsStatusQueryProvider;
        this.testEventsQueryProvider = testEventsQueryProvider;
        this.pluginsProvider = pluginsProvider;
        this.uiRefreshQueryProvider = uiRefreshQueryProvider;
        this.prepareWebsiteLauncherQueryProvider = prepareWebsiteLauncherQueryProvider;
        this.fileEventSetupStatusQueryProvider = fileEventSetupStatusQueryProvider;
        this.eventMetricsSnapshotQueriesProvider = eventMetricsSnapshotQueriesProvider;
        this.pipelineMetricsQueryProvider = pipelineMetricsQueryProvider;
        this.pipelineTotalMetricsProvider = pipelineTotalMetricsProvider;
        this.pipelineHealthMetricsProvider = pipelineHealthMetricsProvider;
        this.tenantPipelineMetricsProvider = tenantPipelineMetricsProvider;
        this.tenantPipelineTotalMetricsProvider = tenantPipelineTotalMetricsProvider;
        this.accountQueryProvider = accountQueryProvider;
        this.whatsAppDataSourceConfigQueryProvider = whatsAppDataSourceConfigQueryProvider;
        this.webDetectionQuerierProvider = webDetectionQuerierProvider;
        this.webhookDataSourceConfigQueryProvider = webhookDataSourceConfigQueryProvider;
        this.pipelineHealthQueryProvider = pipelineHealthQueryProvider;
        this.dataSourcesProvider = dataSourcesProvider;
        this.dataDestinationsProvider = dataDestinationsProvider;
        this.pipelinesQueryProvider = pipelinesQueryProvider;
        this.accountStatusQueryProvider = accountStatusQueryProvider;
        this.accountSignalConfigPaginatedQueryProvider = accountSignalConfigPaginatedQueryProvider;
        this.customEventMappingQueryProvider = customEventMappingQueryProvider;
        this.customEventMappingPreviewQueryProvider = customEventMappingPreviewQueryProvider;
        this.customEventMappingsQueryProvider = customEventMappingsQueryProvider;
    }

    public TenantQueriesWiring get() {
        return TenantQueriesWiring_Factory.newInstance((EventFiltersQuery)this.eventFiltersProvider.get(), (DomainFiltersQuery)this.domainFiltersProvider.get(), (EventEnrichmentQuery)this.eventEnrichmentProvider.get(), (PermissionQuery)this.permissionProvider.get(), (FBLoginIDFlagQuery)this.fbLoginIDFlagProvider.get(), (GatewayPixelQuery)this.gatewayPixelQueryProvider.get(), (AHSDKDataSourceConfigQuery)this.ahSdkDataSourceConfigQueryProvider.get(), (PipelineQuery)this.pipelineQueryProvider.get(), (DataSourceActivityQuery)this.dataSourceActivityQueryProvider.get(), (DataSourceEventMetricsQuery)this.dataSourceEventMetricsQueryProvider.get(), (DataSourcePixelConfigQuery)this.dataSourcePixelConfigQueryProvider.get(), (DataDestinationQuery)this.dataDestinationQueryProvider.get(), (DataDestinationQueries)this.dataDestinationQueriesProvider.get(), (DataDestinationActivityQuery)this.dataDestinationActivityQueryProvider.get(), (DataDestinationEventMetricsQuery)this.dataDestinationEventMetricsQueryProvider.get(), (AudienceQueries)this.audienceQueriesProvider.get(), (TrackMetricsStatusQuery)this.trackMetricsStatusQueryProvider.get(), (TestEventsQuery)this.testEventsQueryProvider.get(), (PluginsQuery)this.pluginsProvider.get(), (UiRefreshQuery)this.uiRefreshQueryProvider.get(), (PrepareWebsiteLauncherQuery)this.prepareWebsiteLauncherQueryProvider.get(), (FileEventSetupStatusQuery)this.fileEventSetupStatusQueryProvider.get(), (EventMetricsSnapshotQueries)this.eventMetricsSnapshotQueriesProvider.get(), (PipelineMetricsQuery)this.pipelineMetricsQueryProvider.get(), (PipelineTotalMetricsQuery)this.pipelineTotalMetricsProvider.get(), (PipelineHealthMetricsQuery)this.pipelineHealthMetricsProvider.get(), (TenantPipelineMetricsQuery)this.tenantPipelineMetricsProvider.get(), (TenantPipelineTotalMetricsQuery)this.tenantPipelineTotalMetricsProvider.get(), (AccountQuery)this.accountQueryProvider.get(), (WhatsAppDataSourceConfigQuery)this.whatsAppDataSourceConfigQueryProvider.get(), (WebDetectionQuery)this.webDetectionQuerierProvider.get(), (WebhookDataSourceConfigQuery)this.webhookDataSourceConfigQueryProvider.get(), (PipelineHealthQuery)this.pipelineHealthQueryProvider.get(), (DataSourcesQuery)this.dataSourcesProvider.get(), (DataDestinationsFetcher)this.dataDestinationsProvider.get(), (PipelinesQuery)this.pipelinesQueryProvider.get(), (AccountStatusQuery)this.accountStatusQueryProvider.get(), (AccountSignalConfigPaginatedQuery)this.accountSignalConfigPaginatedQueryProvider.get(), (CustomEventMappingQuery)this.customEventMappingQueryProvider.get(), (CustomEventMappingPreviewQuery)this.customEventMappingPreviewQueryProvider.get(), (CustomEventMappingsQuery)this.customEventMappingsQueryProvider.get());
    }

    public static TenantQueriesWiring_Factory create(Provider<EventFiltersQuery> eventFiltersProvider, Provider<DomainFiltersQuery> domainFiltersProvider, Provider<EventEnrichmentQuery> eventEnrichmentProvider, Provider<PermissionQuery> permissionProvider, Provider<FBLoginIDFlagQuery> fbLoginIDFlagProvider, Provider<GatewayPixelQuery> gatewayPixelQueryProvider, Provider<AHSDKDataSourceConfigQuery> ahSdkDataSourceConfigQueryProvider, Provider<PipelineQuery> pipelineQueryProvider, Provider<DataSourceActivityQuery> dataSourceActivityQueryProvider, Provider<DataSourceEventMetricsQuery> dataSourceEventMetricsQueryProvider, Provider<DataSourcePixelConfigQuery> dataSourcePixelConfigQueryProvider, Provider<DataDestinationQuery> dataDestinationQueryProvider, Provider<DataDestinationQueries> dataDestinationQueriesProvider, Provider<DataDestinationActivityQuery> dataDestinationActivityQueryProvider, Provider<DataDestinationEventMetricsQuery> dataDestinationEventMetricsQueryProvider, Provider<AudienceQueries> audienceQueriesProvider, Provider<TrackMetricsStatusQuery> trackMetricsStatusQueryProvider, Provider<TestEventsQuery> testEventsQueryProvider, Provider<PluginsQuery> pluginsProvider, Provider<UiRefreshQuery> uiRefreshQueryProvider, Provider<PrepareWebsiteLauncherQuery> prepareWebsiteLauncherQueryProvider, Provider<FileEventSetupStatusQuery> fileEventSetupStatusQueryProvider, Provider<EventMetricsSnapshotQueries> eventMetricsSnapshotQueriesProvider, Provider<PipelineMetricsQuery> pipelineMetricsQueryProvider, Provider<PipelineTotalMetricsQuery> pipelineTotalMetricsProvider, Provider<PipelineHealthMetricsQuery> pipelineHealthMetricsProvider, Provider<TenantPipelineMetricsQuery> tenantPipelineMetricsProvider, Provider<TenantPipelineTotalMetricsQuery> tenantPipelineTotalMetricsProvider, Provider<AccountQuery> accountQueryProvider, Provider<WhatsAppDataSourceConfigQuery> whatsAppDataSourceConfigQueryProvider, Provider<WebDetectionQuery> webDetectionQuerierProvider, Provider<WebhookDataSourceConfigQuery> webhookDataSourceConfigQueryProvider, Provider<PipelineHealthQuery> pipelineHealthQueryProvider, Provider<DataSourcesQuery> dataSourcesProvider, Provider<DataDestinationsFetcher> dataDestinationsProvider, Provider<PipelinesQuery> pipelinesQueryProvider, Provider<AccountStatusQuery> accountStatusQueryProvider, Provider<AccountSignalConfigPaginatedQuery> accountSignalConfigPaginatedQueryProvider, Provider<CustomEventMappingQuery> customEventMappingQueryProvider, Provider<CustomEventMappingPreviewQuery> customEventMappingPreviewQueryProvider, Provider<CustomEventMappingsQuery> customEventMappingsQueryProvider) {
        return new TenantQueriesWiring_Factory(eventFiltersProvider, domainFiltersProvider, eventEnrichmentProvider, permissionProvider, fbLoginIDFlagProvider, gatewayPixelQueryProvider, ahSdkDataSourceConfigQueryProvider, pipelineQueryProvider, dataSourceActivityQueryProvider, dataSourceEventMetricsQueryProvider, dataSourcePixelConfigQueryProvider, dataDestinationQueryProvider, dataDestinationQueriesProvider, dataDestinationActivityQueryProvider, dataDestinationEventMetricsQueryProvider, audienceQueriesProvider, trackMetricsStatusQueryProvider, testEventsQueryProvider, pluginsProvider, uiRefreshQueryProvider, prepareWebsiteLauncherQueryProvider, fileEventSetupStatusQueryProvider, eventMetricsSnapshotQueriesProvider, pipelineMetricsQueryProvider, pipelineTotalMetricsProvider, pipelineHealthMetricsProvider, tenantPipelineMetricsProvider, tenantPipelineTotalMetricsProvider, accountQueryProvider, whatsAppDataSourceConfigQueryProvider, webDetectionQuerierProvider, webhookDataSourceConfigQueryProvider, pipelineHealthQueryProvider, dataSourcesProvider, dataDestinationsProvider, pipelinesQueryProvider, accountStatusQueryProvider, accountSignalConfigPaginatedQueryProvider, customEventMappingQueryProvider, customEventMappingPreviewQueryProvider, customEventMappingsQueryProvider);
    }

    public static TenantQueriesWiring newInstance(EventFiltersQuery eventFilters, DomainFiltersQuery domainFilters, EventEnrichmentQuery eventEnrichment, PermissionQuery permission, FBLoginIDFlagQuery fbLoginIDFlag, GatewayPixelQuery gatewayPixelQuery, AHSDKDataSourceConfigQuery ahSdkDataSourceConfigQuery, PipelineQuery pipelineQuery, DataSourceActivityQuery dataSourceActivityQuery, DataSourceEventMetricsQuery dataSourceEventMetricsQuery, DataSourcePixelConfigQuery dataSourcePixelConfigQuery, DataDestinationQuery dataDestinationQuery, DataDestinationQueries dataDestinationQueries, DataDestinationActivityQuery dataDestinationActivityQuery, DataDestinationEventMetricsQuery dataDestinationEventMetricsQuery, AudienceQueries audienceQueries, TrackMetricsStatusQuery trackMetricsStatusQuery, TestEventsQuery testEventsQuery, PluginsQuery plugins, UiRefreshQuery uiRefreshQuery, PrepareWebsiteLauncherQuery prepareWebsiteLauncherQuery, FileEventSetupStatusQuery fileEventSetupStatusQuery, EventMetricsSnapshotQueries eventMetricsSnapshotQueries, PipelineMetricsQuery pipelineMetricsQuery, PipelineTotalMetricsQuery pipelineTotalMetrics, PipelineHealthMetricsQuery pipelineHealthMetrics, TenantPipelineMetricsQuery tenantPipelineMetrics, TenantPipelineTotalMetricsQuery tenantPipelineTotalMetrics, AccountQuery accountQuery, WhatsAppDataSourceConfigQuery whatsAppDataSourceConfigQuery, WebDetectionQuery webDetectionQuerier, WebhookDataSourceConfigQuery webhookDataSourceConfigQuery, PipelineHealthQuery pipelineHealthQuery, DataSourcesQuery dataSources, DataDestinationsFetcher dataDestinations, PipelinesQuery pipelinesQuery, AccountStatusQuery accountStatusQuery, AccountSignalConfigPaginatedQuery accountSignalConfigPaginatedQuery, CustomEventMappingQuery customEventMappingQuery, CustomEventMappingPreviewQuery customEventMappingPreviewQuery, CustomEventMappingsQuery customEventMappingsQuery) {
        return new TenantQueriesWiring(eventFilters, domainFilters, eventEnrichment, permission, fbLoginIDFlag, gatewayPixelQuery, ahSdkDataSourceConfigQuery, pipelineQuery, dataSourceActivityQuery, dataSourceEventMetricsQuery, dataSourcePixelConfigQuery, dataDestinationQuery, dataDestinationQueries, dataDestinationActivityQuery, dataDestinationEventMetricsQuery, audienceQueries, trackMetricsStatusQuery, testEventsQuery, plugins, uiRefreshQuery, prepareWebsiteLauncherQuery, fileEventSetupStatusQuery, eventMetricsSnapshotQueries, pipelineMetricsQuery, pipelineTotalMetrics, pipelineHealthMetrics, tenantPipelineMetrics, tenantPipelineTotalMetrics, accountQuery, whatsAppDataSourceConfigQuery, webDetectionQuerier, webhookDataSourceConfigQuery, pipelineHealthQuery, dataSources, dataDestinations, pipelinesQuery, accountStatusQuery, accountSignalConfigPaginatedQuery, customEventMappingQuery, customEventMappingPreviewQuery, customEventMappingsQuery);
    }
}

