/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FeaturesConfigFetcher
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.graphql.fetchers.FeatureFlagQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.notification.NotificationQueries
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.FeaturesConfigFetcher;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.graphql.controlplane.ControlPlaneGraphQL;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.AuthDirectiveWiring;
import com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.metrics.CloudbridgeQueryMetricsInstrumentation;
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
import com.facebook.business.cloudbridge.hub.graphql.fetchers.notification.NotificationQueries;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class ControlPlaneGraphQL_Factory
implements Factory<ControlPlaneGraphQL> {
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<Meters> metersProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeQueryMetricsInstrumentation> metricsInstrumentationProvider;
    private final Provider<Queries> queriesProvider;
    private final Provider<Mutations> mutationsProvider;
    private final Provider<CapigQueries> capigQueriesProvider;
    private final Provider<AutomaticSubscriptionWiring> automaticSubscriptionWiringProvider;
    private final Provider<ActiveTelemetryWiring> activeTelemetryWiringProvider;
    private final Provider<BackupWiring> backupWiringProvider;
    private final Provider<ClientSecretWiring> clientSecretWiringProvider;
    private final Provider<ConfigObjectWiring> configObjectWiringProvider;
    private final Provider<TenantMutationsWiring> tenantMutationsWiringProvider;
    private final Provider<GatewaySDKWiring> gatewaySDKWiringProvider;
    private final Provider<PartnerMetadataWiring> partnerMetadataWiringProvider;
    private final Provider<AuthDirectiveWiring> authDirectiveWiringProvider;
    private final Provider<TenantQueriesWiring> tenantQueriesWiringProvider;
    private final Provider<PipelineMutationsWiring> pipelineMutationsWiringProvider;
    private final Provider<DataDestinationMutationsWiring> dataDestinationMutationsWiringProvider;
    private final Provider<SignalConfigMutationsWiring> signalConfigMutationsProvider;
    private final Provider<DataSourceMutationsWiring> dataSourceMutationsWiringProvider;
    private final Provider<AudienceQueriesWiring> audienceQueriesWiringProvider;
    private final Provider<AudienceMutationsWiring> audienceMutationsWiringProvider;
    private final Provider<TestEventsMutationsWiring> testEventsMutationsWiringProvider;
    private final Provider<DiagnosticWiring> diagnosticWiringProvider;
    private final Provider<FeaturesWiring> featuresWiringProvider;
    private final Provider<CustomEventMappingMutationsWiring> customEventMappingMutationsWiringProvider;
    private final Provider<FeaturesConfigFetcher> featuresConfigFetcherProvider;
    private final Provider<FeatureFlagQuery> featureFlagQueryProvider;
    private final Provider<NotificationQueries> notificationQueriesProvider;

    public ControlPlaneGraphQL_Factory(Provider<AuthzEngine> authzEngineProvider, Provider<Meters> metersProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeQueryMetricsInstrumentation> metricsInstrumentationProvider, Provider<Queries> queriesProvider, Provider<Mutations> mutationsProvider, Provider<CapigQueries> capigQueriesProvider, Provider<AutomaticSubscriptionWiring> automaticSubscriptionWiringProvider, Provider<ActiveTelemetryWiring> activeTelemetryWiringProvider, Provider<BackupWiring> backupWiringProvider, Provider<ClientSecretWiring> clientSecretWiringProvider, Provider<ConfigObjectWiring> configObjectWiringProvider, Provider<TenantMutationsWiring> tenantMutationsWiringProvider, Provider<GatewaySDKWiring> gatewaySDKWiringProvider, Provider<PartnerMetadataWiring> partnerMetadataWiringProvider, Provider<AuthDirectiveWiring> authDirectiveWiringProvider, Provider<TenantQueriesWiring> tenantQueriesWiringProvider, Provider<PipelineMutationsWiring> pipelineMutationsWiringProvider, Provider<DataDestinationMutationsWiring> dataDestinationMutationsWiringProvider, Provider<SignalConfigMutationsWiring> signalConfigMutationsProvider, Provider<DataSourceMutationsWiring> dataSourceMutationsWiringProvider, Provider<AudienceQueriesWiring> audienceQueriesWiringProvider, Provider<AudienceMutationsWiring> audienceMutationsWiringProvider, Provider<TestEventsMutationsWiring> testEventsMutationsWiringProvider, Provider<DiagnosticWiring> diagnosticWiringProvider, Provider<FeaturesWiring> featuresWiringProvider, Provider<CustomEventMappingMutationsWiring> customEventMappingMutationsWiringProvider, Provider<FeaturesConfigFetcher> featuresConfigFetcherProvider, Provider<FeatureFlagQuery> featureFlagQueryProvider, Provider<NotificationQueries> notificationQueriesProvider) {
        this.authzEngineProvider = authzEngineProvider;
        this.metersProvider = metersProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.metricsInstrumentationProvider = metricsInstrumentationProvider;
        this.queriesProvider = queriesProvider;
        this.mutationsProvider = mutationsProvider;
        this.capigQueriesProvider = capigQueriesProvider;
        this.automaticSubscriptionWiringProvider = automaticSubscriptionWiringProvider;
        this.activeTelemetryWiringProvider = activeTelemetryWiringProvider;
        this.backupWiringProvider = backupWiringProvider;
        this.clientSecretWiringProvider = clientSecretWiringProvider;
        this.configObjectWiringProvider = configObjectWiringProvider;
        this.tenantMutationsWiringProvider = tenantMutationsWiringProvider;
        this.gatewaySDKWiringProvider = gatewaySDKWiringProvider;
        this.partnerMetadataWiringProvider = partnerMetadataWiringProvider;
        this.authDirectiveWiringProvider = authDirectiveWiringProvider;
        this.tenantQueriesWiringProvider = tenantQueriesWiringProvider;
        this.pipelineMutationsWiringProvider = pipelineMutationsWiringProvider;
        this.dataDestinationMutationsWiringProvider = dataDestinationMutationsWiringProvider;
        this.signalConfigMutationsProvider = signalConfigMutationsProvider;
        this.dataSourceMutationsWiringProvider = dataSourceMutationsWiringProvider;
        this.audienceQueriesWiringProvider = audienceQueriesWiringProvider;
        this.audienceMutationsWiringProvider = audienceMutationsWiringProvider;
        this.testEventsMutationsWiringProvider = testEventsMutationsWiringProvider;
        this.diagnosticWiringProvider = diagnosticWiringProvider;
        this.featuresWiringProvider = featuresWiringProvider;
        this.customEventMappingMutationsWiringProvider = customEventMappingMutationsWiringProvider;
        this.featuresConfigFetcherProvider = featuresConfigFetcherProvider;
        this.featureFlagQueryProvider = featureFlagQueryProvider;
        this.notificationQueriesProvider = notificationQueriesProvider;
    }

    public ControlPlaneGraphQL get() {
        return ControlPlaneGraphQL_Factory.newInstance((AuthzEngine)this.authzEngineProvider.get(), (Meters)this.metersProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeQueryMetricsInstrumentation)((Object)this.metricsInstrumentationProvider.get()), (Queries)this.queriesProvider.get(), (Mutations)this.mutationsProvider.get(), (CapigQueries)this.capigQueriesProvider.get(), (AutomaticSubscriptionWiring)this.automaticSubscriptionWiringProvider.get(), (ActiveTelemetryWiring)this.activeTelemetryWiringProvider.get(), (BackupWiring)this.backupWiringProvider.get(), (ClientSecretWiring)this.clientSecretWiringProvider.get(), (ConfigObjectWiring)this.configObjectWiringProvider.get(), (TenantMutationsWiring)this.tenantMutationsWiringProvider.get(), (GatewaySDKWiring)this.gatewaySDKWiringProvider.get(), (PartnerMetadataWiring)this.partnerMetadataWiringProvider.get(), (AuthDirectiveWiring)this.authDirectiveWiringProvider.get(), (TenantQueriesWiring)this.tenantQueriesWiringProvider.get(), (PipelineMutationsWiring)this.pipelineMutationsWiringProvider.get(), (DataDestinationMutationsWiring)this.dataDestinationMutationsWiringProvider.get(), (SignalConfigMutationsWiring)this.signalConfigMutationsProvider.get(), (DataSourceMutationsWiring)this.dataSourceMutationsWiringProvider.get(), (AudienceQueriesWiring)this.audienceQueriesWiringProvider.get(), (AudienceMutationsWiring)this.audienceMutationsWiringProvider.get(), (TestEventsMutationsWiring)this.testEventsMutationsWiringProvider.get(), (DiagnosticWiring)this.diagnosticWiringProvider.get(), (FeaturesWiring)this.featuresWiringProvider.get(), (CustomEventMappingMutationsWiring)this.customEventMappingMutationsWiringProvider.get(), (FeaturesConfigFetcher)this.featuresConfigFetcherProvider.get(), (FeatureFlagQuery)this.featureFlagQueryProvider.get(), (NotificationQueries)this.notificationQueriesProvider.get());
    }

    public static ControlPlaneGraphQL_Factory create(Provider<AuthzEngine> authzEngineProvider, Provider<Meters> metersProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeQueryMetricsInstrumentation> metricsInstrumentationProvider, Provider<Queries> queriesProvider, Provider<Mutations> mutationsProvider, Provider<CapigQueries> capigQueriesProvider, Provider<AutomaticSubscriptionWiring> automaticSubscriptionWiringProvider, Provider<ActiveTelemetryWiring> activeTelemetryWiringProvider, Provider<BackupWiring> backupWiringProvider, Provider<ClientSecretWiring> clientSecretWiringProvider, Provider<ConfigObjectWiring> configObjectWiringProvider, Provider<TenantMutationsWiring> tenantMutationsWiringProvider, Provider<GatewaySDKWiring> gatewaySDKWiringProvider, Provider<PartnerMetadataWiring> partnerMetadataWiringProvider, Provider<AuthDirectiveWiring> authDirectiveWiringProvider, Provider<TenantQueriesWiring> tenantQueriesWiringProvider, Provider<PipelineMutationsWiring> pipelineMutationsWiringProvider, Provider<DataDestinationMutationsWiring> dataDestinationMutationsWiringProvider, Provider<SignalConfigMutationsWiring> signalConfigMutationsProvider, Provider<DataSourceMutationsWiring> dataSourceMutationsWiringProvider, Provider<AudienceQueriesWiring> audienceQueriesWiringProvider, Provider<AudienceMutationsWiring> audienceMutationsWiringProvider, Provider<TestEventsMutationsWiring> testEventsMutationsWiringProvider, Provider<DiagnosticWiring> diagnosticWiringProvider, Provider<FeaturesWiring> featuresWiringProvider, Provider<CustomEventMappingMutationsWiring> customEventMappingMutationsWiringProvider, Provider<FeaturesConfigFetcher> featuresConfigFetcherProvider, Provider<FeatureFlagQuery> featureFlagQueryProvider, Provider<NotificationQueries> notificationQueriesProvider) {
        return new ControlPlaneGraphQL_Factory(authzEngineProvider, metersProvider, clusterMetadataProvider, metricsInstrumentationProvider, queriesProvider, mutationsProvider, capigQueriesProvider, automaticSubscriptionWiringProvider, activeTelemetryWiringProvider, backupWiringProvider, clientSecretWiringProvider, configObjectWiringProvider, tenantMutationsWiringProvider, gatewaySDKWiringProvider, partnerMetadataWiringProvider, authDirectiveWiringProvider, tenantQueriesWiringProvider, pipelineMutationsWiringProvider, dataDestinationMutationsWiringProvider, signalConfigMutationsProvider, dataSourceMutationsWiringProvider, audienceQueriesWiringProvider, audienceMutationsWiringProvider, testEventsMutationsWiringProvider, diagnosticWiringProvider, featuresWiringProvider, customEventMappingMutationsWiringProvider, featuresConfigFetcherProvider, featureFlagQueryProvider, notificationQueriesProvider);
    }

    public static ControlPlaneGraphQL newInstance(AuthzEngine authzEngine, Meters meters, ClusterMetadata clusterMetadata, CloudbridgeQueryMetricsInstrumentation metricsInstrumentation, Queries queries, Mutations mutations, CapigQueries capigQueries, AutomaticSubscriptionWiring automaticSubscriptionWiring, ActiveTelemetryWiring activeTelemetryWiring, BackupWiring backupWiring, ClientSecretWiring clientSecretWiring, ConfigObjectWiring configObjectWiring, TenantMutationsWiring tenantMutationsWiring, GatewaySDKWiring gatewaySDKWiring, PartnerMetadataWiring partnerMetadataWiring, AuthDirectiveWiring authDirectiveWiring, TenantQueriesWiring tenantQueriesWiring, PipelineMutationsWiring pipelineMutationsWiring, DataDestinationMutationsWiring dataDestinationMutationsWiring, SignalConfigMutationsWiring signalConfigMutations, DataSourceMutationsWiring dataSourceMutationsWiring, AudienceQueriesWiring audienceQueriesWiring, AudienceMutationsWiring audienceMutationsWiring, TestEventsMutationsWiring testEventsMutationsWiring, DiagnosticWiring diagnosticWiring, FeaturesWiring featuresWiring, CustomEventMappingMutationsWiring customEventMappingMutationsWiring, FeaturesConfigFetcher featuresConfigFetcher, FeatureFlagQuery featureFlagQuery, NotificationQueries notificationQueries) {
        return new ControlPlaneGraphQL(authzEngine, meters, clusterMetadata, metricsInstrumentation, queries, mutations, capigQueries, automaticSubscriptionWiring, activeTelemetryWiring, backupWiring, clientSecretWiring, configObjectWiring, tenantMutationsWiring, gatewaySDKWiring, partnerMetadataWiring, authDirectiveWiring, tenantQueriesWiring, pipelineMutationsWiring, dataDestinationMutationsWiring, signalConfigMutations, dataSourceMutationsWiring, audienceQueriesWiring, audienceMutationsWiring, testEventsMutationsWiring, diagnosticWiring, featuresWiring, customEventMappingMutationsWiring, featuresConfigFetcher, featureFlagQuery, notificationQueries);
    }
}

