/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.email.SMTPEmailService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.email.SMTPEmailService;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantQuery;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.TenantMutations;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantMutations_Factory
implements Factory<TenantMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<TenantQuery> tenantQueryProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<AccountUtils> accountUtilsProvider;
    private final Provider<TenantAwareConfigDao> configDaoProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<OpenBridgeClient> openBridgeConfigurationClientProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<SMTPEmailService> smtpEmailServiceProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<PipelineDbDao> pipelineDbDaoProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;

    public TenantMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantManager> tenantManagerProvider, Provider<TenantQuery> tenantQueryProvider, Provider<AuthzEngine> authzEngineProvider, Provider<UserManager> userManagerProvider, Provider<AccountUtils> accountUtilsProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<OpenBridgeClient> openBridgeConfigurationClientProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<SMTPEmailService> smtpEmailServiceProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.tenantQueryProvider = tenantQueryProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.userManagerProvider = userManagerProvider;
        this.accountUtilsProvider = accountUtilsProvider;
        this.configDaoProvider = configDaoProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.openBridgeConfigurationClientProvider = openBridgeConfigurationClientProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.smtpEmailServiceProvider = smtpEmailServiceProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.pipelineDbDaoProvider = pipelineDbDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
    }

    public TenantMutations get() {
        return TenantMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (TenantQuery)this.tenantQueryProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (UserManager)this.userManagerProvider.get(), (AccountUtils)this.accountUtilsProvider.get(), (TenantAwareConfigDao)this.configDaoProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (OpenBridgeClient)this.openBridgeConfigurationClientProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (SMTPEmailService)this.smtpEmailServiceProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (PipelineDbDao)this.pipelineDbDaoProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get());
    }

    public static TenantMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantManager> tenantManagerProvider, Provider<TenantQuery> tenantQueryProvider, Provider<AuthzEngine> authzEngineProvider, Provider<UserManager> userManagerProvider, Provider<AccountUtils> accountUtilsProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<OpenBridgeClient> openBridgeConfigurationClientProvider, Provider<IngressDomainService> ingressDomainServiceProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<SMTPEmailService> smtpEmailServiceProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<PipelineDbDao> pipelineDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider) {
        return new TenantMutations_Factory(scopesProvider, tenantManagerProvider, tenantQueryProvider, authzEngineProvider, userManagerProvider, accountUtilsProvider, configDaoProvider, tenantDbDaoProvider, openBridgeConfigurationClientProvider, ingressDomainServiceProvider, metricsAggregatorProvider, clusterMetadataProvider, smtpEmailServiceProvider, telemetryLoggerProvider, pipelineDbDaoProvider, dataSourceDbDaoProvider, dataDestinationDbDaoProvider);
    }

    public static TenantMutations newInstance(CloudBridgeScopes scopes, TenantManager tenantManager, TenantQuery tenantQuery, AuthzEngine authzEngine, UserManager userManager, AccountUtils accountUtils, TenantAwareConfigDao configDao, TenantDbDao tenantDbDao, OpenBridgeClient openBridgeConfigurationClient, IngressDomainService ingressDomainService, MetricsAggregator metricsAggregator, ClusterMetadata clusterMetadata, SMTPEmailService smtpEmailService, InfraTelemetryPublisher telemetryLogger, PipelineDbDao pipelineDbDao, DataSourceDbDao dataSourceDbDao, DataDestinationDbDao dataDestinationDbDao) {
        return new TenantMutations(scopes, tenantManager, tenantQuery, authzEngine, userManager, accountUtils, configDao, tenantDbDao, openBridgeConfigurationClient, ingressDomainService, metricsAggregator, clusterMetadata, smtpEmailService, telemetryLogger, pipelineDbDao, dataSourceDbDao, dataDestinationDbDao);
    }
}

