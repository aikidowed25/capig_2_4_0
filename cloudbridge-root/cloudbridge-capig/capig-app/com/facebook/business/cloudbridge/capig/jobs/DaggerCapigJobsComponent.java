/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.capig.extension.service.meters.MetersModule
 *  com.facebook.business.capig.extension.service.meters.MetersModule_ProvideMetersFactory
 *  com.facebook.business.cloudbridge.DbDaoModule
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideConfigImageDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideDataSourceDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideMetricsDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvidePipelineDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvidePipelineHealthMetricsDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantCacheWrapperFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantDbDaoFactory
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule_CoroutineScopesFactory
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.MetricsConfigAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository
 *  com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.PipelineHealthMetricsAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl
 *  com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl
 *  com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl
 *  com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.config.watch.ChangelogWatcher
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl_Factory
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl_Factory
 *  com.facebook.business.cloudbridge.dataplane.FileEventsHandler
 *  com.facebook.business.cloudbridge.dataplane.FileEventsHandlerModule
 *  com.facebook.business.cloudbridge.dataplane.FileEventsHandlerModule_ProvideAsyncJobFileEventsHandlerFactory
 *  com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule
 *  com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule_ProvideDomainHelperFactory
 *  com.facebook.business.cloudbridge.domainmanagement.eks.alb.ALBDomainServiceImpl
 *  com.facebook.business.cloudbridge.domainmanagement.eks.alb.ALBDomainServiceImpl_Factory
 *  com.facebook.business.cloudbridge.domainmanagement.eks.nlb.NLBDomainServiceImpl
 *  com.facebook.business.cloudbridge.domainmanagement.eks.nlb.NLBDomainServiceImpl_Factory
 *  com.facebook.business.cloudbridge.domainmanagement.gcp.GCPDomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.gcp.GCPDomainHelper_Factory
 *  com.facebook.business.cloudbridge.domainmanagement.lcs.LCSDomainServiceImpl
 *  com.facebook.business.cloudbridge.domainmanagement.lcs.LCSDomainServiceImpl_Factory
 *  com.facebook.business.cloudbridge.domainmanagement.noop.NoOpDomainHelper
 *  com.facebook.business.cloudbridge.domainmanagement.noop.NoOpDomainHelper_Factory
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceImpl
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceImpl_Factory
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule_ProvideEventMetricsServiceFactory
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule
 *  com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule_ProvideCloudStorageFactoryFactory
 *  com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule
 *  com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule_ProvideClusterEncryptionServiceFactory
 *  com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule_ProvideClusterSecretServiceFactory
 *  com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule_ProvideIngressDomainServiceFactory
 *  com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule_ProvideKubeClientFactory
 *  com.facebook.business.cloudbridge.infra.core.impl.db.AWSClusterEncryptionService
 *  com.facebook.business.cloudbridge.infra.core.impl.db.AWSClusterEncryptionService_Factory
 *  com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService
 *  com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterSecretService_Factory
 *  com.facebook.business.cloudbridge.infra.core.impl.db.GCPClusterEncryptionService
 *  com.facebook.business.cloudbridge.infra.core.impl.db.GCPClusterEncryptionService_Factory
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.GKEIngressDomainService
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.GKEIngressDomainService_Factory
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.K8sIngressDomainService
 *  com.facebook.business.cloudbridge.infra.core.impl.k8s.K8sIngressDomainService_Factory
 *  com.facebook.business.cloudbridge.infra.core.impl.lcs.LcsIngressDomainService
 *  com.facebook.business.cloudbridge.infra.core.impl.lcs.LcsIngressDomainService_Factory
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory
 *  com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule
 *  com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule_ProvideMeterRegistryFactory
 *  com.facebook.business.cloudbridge.meters.MeterModule
 *  com.facebook.business.cloudbridge.meters.MeterModule_ProvideMetricsOptionsFactory
 *  com.facebook.business.cloudbridge.meters.MeterOptionsProvider
 *  com.facebook.business.cloudbridge.meters.otlp.OtlpMetricsOptions_Factory
 *  com.facebook.business.cloudbridge.meters.prometheus.PromethuesMetricsOptions_Factory
 *  com.facebook.business.cloudbridge.meters.simple.SimpleMetricsOptions_Factory
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule_ProvideCountersFactory
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCounters
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCounters_Factory
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.LiteInMemoryCounters
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.LiteInMemoryCounters_Factory
 *  com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsEnabledChecker
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImpl
 *  com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule_ProvideMetricsAggregatorFactory
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule_ProvidePrometheusClientFactory
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule_ProvidePrometheusQueryFactory
 *  com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientCacheWrapper
 *  com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries.PrometheusQueries
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ClockFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterMetadataFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideMeterConfigFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideSessionFactoryFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideVertxFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideChangelogWatcherFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigDaoFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideCoreAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideDataSourceAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideMetricsConfigAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvidePipelineHealthMetricsAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryDefaultFactory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryHttp2Factory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryInternalFactory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebRequestScreenerFactory
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsModule
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsModule_ProvidePipelineHealthMetricsServiceFactory
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.DoubleCheck
 *  dagger.internal.Preconditions
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 *  org.hibernate.SessionFactory
 */
package com.facebook.business.cloudbridge.capig.jobs;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.capig.extension.service.meters.MetersModule;
import com.facebook.business.capig.extension.service.meters.MetersModule_ProvideMetersFactory;
import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideConfigImageDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideDataSourceDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideMetricsDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvidePipelineDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvidePipelineHealthMetricsDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantCacheWrapperFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantDbDaoFactory;
import com.facebook.business.cloudbridge.capig.jobs.CapigJobExecutionService;
import com.facebook.business.cloudbridge.capig.jobs.CapigJobsComponent;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule_CoroutineScopesFactory;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns;
import com.facebook.business.cloudbridge.config.access.MetricsConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository;
import com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns;
import com.facebook.business.cloudbridge.config.access.PipelineHealthMetricsAccessPatterns;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns;
import com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl;
import com.facebook.business.cloudbridge.config.access.metrics.MetricsDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl;
import com.facebook.business.cloudbridge.config.access.pipelinehealth.PipelineHealthMetricsDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl_Factory;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures_Factory;
import com.facebook.business.cloudbridge.config.watch.ChangelogWatcher;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper_Factory;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper_Factory;
import com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.pipelinehealth.PipelineHealthMetricsDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl_Factory;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl_Factory;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandlerModule;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandlerModule_ProvideAsyncJobFileEventsHandlerFactory;
import com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule;
import com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule_ProvideDomainHelperFactory;
import com.facebook.business.cloudbridge.domainmanagement.eks.alb.ALBDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.eks.alb.ALBDomainServiceImpl_Factory;
import com.facebook.business.cloudbridge.domainmanagement.eks.nlb.NLBDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.eks.nlb.NLBDomainServiceImpl_Factory;
import com.facebook.business.cloudbridge.domainmanagement.gcp.GCPDomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.gcp.GCPDomainHelper_Factory;
import com.facebook.business.cloudbridge.domainmanagement.lcs.LCSDomainServiceImpl;
import com.facebook.business.cloudbridge.domainmanagement.lcs.LCSDomainServiceImpl_Factory;
import com.facebook.business.cloudbridge.domainmanagement.noop.NoOpDomainHelper;
import com.facebook.business.cloudbridge.domainmanagement.noop.NoOpDomainHelper_Factory;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceImpl;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceImpl_Factory;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule_ProvideEventMetricsServiceFactory;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags;
import com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags_Factory;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule;
import com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule_ProvideCloudStorageFactoryFactory;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule_ProvideClusterEncryptionServiceFactory;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule_ProvideClusterSecretServiceFactory;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule_ProvideIngressDomainServiceFactory;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule_ProvideKubeClientFactory;
import com.facebook.business.cloudbridge.infra.core.impl.db.AWSClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.AWSClusterEncryptionService_Factory;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.impl.db.DbClusterSecretService_Factory;
import com.facebook.business.cloudbridge.infra.core.impl.db.GCPClusterEncryptionService;
import com.facebook.business.cloudbridge.infra.core.impl.db.GCPClusterEncryptionService_Factory;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.GKEIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.GKEIngressDomainService_Factory;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.K8sIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.impl.k8s.K8sIngressDomainService_Factory;
import com.facebook.business.cloudbridge.infra.core.impl.lcs.LcsIngressDomainService;
import com.facebook.business.cloudbridge.infra.core.impl.lcs.LcsIngressDomainService_Factory;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory;
import com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule;
import com.facebook.business.cloudbridge.meterRegistries.MeterRegistryModule_ProvideMeterRegistryFactory;
import com.facebook.business.cloudbridge.meters.MeterModule;
import com.facebook.business.cloudbridge.meters.MeterModule_ProvideMetricsOptionsFactory;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import com.facebook.business.cloudbridge.meters.otlp.OtlpMetricsOptions_Factory;
import com.facebook.business.cloudbridge.meters.prometheus.PromethuesMetricsOptions_Factory;
import com.facebook.business.cloudbridge.meters.simple.SimpleMetricsOptions_Factory;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule;
import com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule_ProvideCountersFactory;
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCounters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.InMemoryCounters_Factory;
import com.facebook.business.cloudbridge.metrics.eventmetrics.LiteInMemoryCounters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.LiteInMemoryCounters_Factory;
import com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters_Factory;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImpl;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImpl_Factory;
import com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker_Factory;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule_ProvideMetricsAggregatorFactory;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule_ProvidePrometheusClientFactory;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule_ProvidePrometheusQueryFactory;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientCacheWrapper;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries.PrometheusQueries;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher_Factory;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher_Factory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ClockFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterMetadataFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideMeterConfigFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideSessionFactoryFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideVertxFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideChangelogWatcherFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigDaoFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideCoreAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideDataSourceAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideMetricsConfigAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvidePipelineHealthMetricsAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryDefaultFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryHttp2Factory;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryInternalFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebRequestScreenerFactory;
import com.facebook.business.pipeline.health.PipelineHealthMetricsModule;
import com.facebook.business.pipeline.health.PipelineHealthMetricsModule_ProvidePipelineHealthMetricsServiceFactory;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.micrometer.core.instrument.MeterRegistry;
import io.vertx.core.Vertx;
import io.vertx.ext.web.client.WebClient;
import java.time.Clock;
import javax.inject.Provider;
import org.hibernate.SessionFactory;

@DaggerGenerated
public final class DaggerCapigJobsComponent {
    private DaggerCapigJobsComponent() {
    }

    public static CapigJobsComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder
    implements CapigJobsComponent.Builder {
        private CloudbridgeAppSupportModule cloudbridgeAppSupportModule;
        private MetricsAggregatorsModule metricsAggregatorsModule;

        private Builder() {
        }

        @Override
        public Builder cloudbridgeAppSupportModule(CloudbridgeAppSupportModule appSupportModule) {
            this.cloudbridgeAppSupportModule = (CloudbridgeAppSupportModule)Preconditions.checkNotNull((Object)appSupportModule);
            return this;
        }

        @Override
        public Builder metricsAggregatorsModule(MetricsAggregatorsModule metricsAggregatorsModule) {
            this.metricsAggregatorsModule = (MetricsAggregatorsModule)Preconditions.checkNotNull((Object)metricsAggregatorsModule);
            return this;
        }

        @Override
        public CapigJobsComponent build() {
            Preconditions.checkBuilderRequirement((Object)this.cloudbridgeAppSupportModule, CloudbridgeAppSupportModule.class);
            Preconditions.checkBuilderRequirement((Object)this.metricsAggregatorsModule, MetricsAggregatorsModule.class);
            return new CapigJobsComponentImpl(new PipelineHealthMetricsModule(), this.metricsAggregatorsModule, new CountersModule(), new MetersModule(), this.cloudbridgeAppSupportModule, new CloudBridgeScopesModule(), new ConfigAccessPatternsModule(), new MeterRegistryModule(), new MeterModule(), new DbDaoModule(), new InfraCoreModule(), new FileEventsHandlerModule(), new DomainManagementModule(), new WebClientModule(), new CloudStorageModule(), new EventMetricsServiceModule());
        }
    }

    private static final class CapigJobsComponentImpl
    implements CapigJobsComponent {
        private final WebClientModule webClientModule;
        private final CloudBridgeScopesModule cloudBridgeScopesModule;
        private final FileEventsHandlerModule fileEventsHandlerModule;
        private final CloudStorageModule cloudStorageModule;
        private final InfraCoreModule infraCoreModule;
        private final CapigJobsComponentImpl capigJobsComponentImpl = this;
        private Provider<MeterConfig> provideMeterConfigProvider;
        private Provider<MeterOptionsProvider> provideMetricsOptionsProvider;
        private Provider<Vertx> provideVertxProvider;
        private Provider<SessionFactory> provideSessionFactoryProvider;
        private Provider<TenantAwareConfigDao> provideMariadbConfigDaoProvider;
        private Provider<ConfigRepository> provideConfigRepositoryProvider;
        private Provider<CoreAccessPatterns> provideCoreAccessPatternsProvider;
        private Provider<Clock> clockProvider;
        private Provider<MeterRegistry> provideMeterRegistryProvider;
        private Provider<Meters> provideMetersProvider;
        private Provider<CachingCloudbridgeMetricsMeters> cachingCloudbridgeMetricsMetersProvider;
        private Provider<LateBindingCloudbridgeMetricsEnabledChecker> lateBindingCloudbridgeMetricsEnabledCheckerProvider;
        private Provider<CloudbridgeMetricsImpl> cloudbridgeMetricsImplProvider;
        private Provider<ChangelogWatcher> provideChangelogWatcherProvider;
        private Provider<CloudBridgeScopes> coroutineScopesProvider;
        private Provider<TenantAwareConfigDao> provideAccessDbConfigDaoProvider;
        private Provider<DatabaseProviders> provideDatabaseProvider;
        private Provider<TenantAwareConfigDao> provideConfigDaoProvider;
        private Provider<ClusterMetadata> provideClusterMetadataProvider;
        private Provider<KubernetesClient> provideKubeClientProvider;
        private Provider<K8sIngressDomainService> k8sIngressDomainServiceProvider;
        private Provider<GKEIngressDomainService> gKEIngressDomainServiceProvider;
        private Provider<LcsIngressDomainService> lcsIngressDomainServiceProvider;
        private Provider<IngressDomainService> provideIngressDomainServiceProvider;
        private Provider<TenantAccessDaoImpl> tenantAccessDaoImplProvider;
        private Provider<TenantDbDaoImpl> tenantDbDaoImplProvider;
        private Provider<TenantDbDao> provideTenantDbDaoProvider;
        private Provider<ALBDomainServiceImpl> aLBDomainServiceImplProvider;
        private Provider<NLBDomainServiceImpl> nLBDomainServiceImplProvider;
        private Provider<GCPDomainHelper> gCPDomainHelperProvider;
        private Provider<LCSDomainServiceImpl> lCSDomainServiceImplProvider;
        private Provider<NoOpDomainHelper> noOpDomainHelperProvider;
        private Provider<DomainHelper> provideDomainHelperProvider;
        private Provider<TenantAccessDaoCacheWrapperImpl> tenantAccessDaoCacheWrapperImplProvider;
        private Provider<TenantDbDaoCacheWrapperImpl> tenantDbDaoCacheWrapperImplProvider;
        private Provider<TenantDbDaoCacheWrapper> provideTenantCacheWrapperProvider;
        private Provider<ConfigImageAccessPatterns> provideConfigImageAccessPatternsProvider;
        private Provider<ConfigImageDaoImpl> configImageDaoImplProvider;
        private Provider<ConfigImageDao> provideConfigImageDaoProvider;
        private Provider<ConfigImageCacheWrapper> configImageCacheWrapperProvider;
        private Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheWrapperProvider;
        private Provider<ClusterDataService> provideClusterDataServiceProvider;
        private Provider<AWSClusterEncryptionService> aWSClusterEncryptionServiceProvider;
        private Provider<GCPClusterEncryptionService> gCPClusterEncryptionServiceProvider;
        private Provider<ClusterEncryptionService> provideClusterEncryptionServiceProvider;
        private Provider<DbClusterSecretService> dbClusterSecretServiceProvider;
        private Provider<ConfigBasedCloudbridgeFlags> configBasedCloudbridgeFlagsProvider;
        private Provider<AHPConfigFeatures> aHPConfigFeaturesProvider;
        private Provider<LiteInMemoryCounters> liteInMemoryCountersProvider;
        private Provider<InMemoryCounters> inMemoryCountersProvider;
        private Provider<Counters> provideCountersProvider;
        private Provider<WebClientFactory> provideWebClientFactoryInternalProvider;
        private Provider<PrometheusClientCacheWrapper> providePrometheusClientProvider;
        private Provider<PrometheusQueries> providePrometheusQueryProvider;
        private Provider<MetricsConfigAccessPatterns> provideMetricsConfigAccessPatternsProvider;
        private Provider<MetricsDaoImpl> metricsDaoImplProvider;
        private Provider<MetricsDbDao> provideMetricsDbDaoProvider;
        private Provider<PaginatedConfigRepository> providePaginatedConfigRepositoryProvider;
        private Provider<PipelineAccessPatterns> providePipelineAccessPatternsProvider;
        private Provider<DataSourceAccessPatterns> provideDataSourceAccessPatternsProvider;
        private Provider<DataSourceAccessDaoImpl> dataSourceAccessDaoImplProvider;
        private Provider<DataSourceDbDao> provideDataSourceDbDaoProvider;
        private Provider<WebRequestScreener> provideWebRequestScreenerProvider;
        private Provider<WebClientFactory> provideWebClientFactoryHttp2Provider;
        private Provider<WebClient> provideWebClientProvider;
        private Provider<TelemetryPublisher> telemetryPublisherProvider;
        private Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;
        private Provider<EventMetricsServiceImpl> eventMetricsServiceImplProvider;
        private Provider<EventMetricsService> provideEventMetricsServiceProvider;
        private Provider<MetricsAggregator> provideMetricsAggregatorProvider;
        private Provider<PipelineAccessDaoImpl> pipelineAccessDaoImplProvider;
        private Provider<PipelineDbDao> providePipelineDbDaoProvider;
        private Provider<PipelineHealthMetricsAccessPatterns> providePipelineHealthMetricsAccessPatternsProvider;
        private Provider<PipelineHealthMetricsDaoImpl> pipelineHealthMetricsDaoImplProvider;
        private Provider<PipelineHealthMetricsDbDao> providePipelineHealthMetricsDbDaoProvider;
        private Provider<PipelineHealthMetricsService> providePipelineHealthMetricsServiceProvider;

        private CapigJobsComponentImpl(PipelineHealthMetricsModule pipelineHealthMetricsModuleParam, MetricsAggregatorsModule metricsAggregatorsModuleParam, CountersModule countersModuleParam, MetersModule metersModuleParam, CloudbridgeAppSupportModule cloudbridgeAppSupportModuleParam, CloudBridgeScopesModule cloudBridgeScopesModuleParam, ConfigAccessPatternsModule configAccessPatternsModuleParam, MeterRegistryModule meterRegistryModuleParam, MeterModule meterModuleParam, DbDaoModule dbDaoModuleParam, InfraCoreModule infraCoreModuleParam, FileEventsHandlerModule fileEventsHandlerModuleParam, DomainManagementModule domainManagementModuleParam, WebClientModule webClientModuleParam, CloudStorageModule cloudStorageModuleParam, EventMetricsServiceModule eventMetricsServiceModuleParam) {
            this.webClientModule = webClientModuleParam;
            this.cloudBridgeScopesModule = cloudBridgeScopesModuleParam;
            this.fileEventsHandlerModule = fileEventsHandlerModuleParam;
            this.cloudStorageModule = cloudStorageModuleParam;
            this.infraCoreModule = infraCoreModuleParam;
            this.initialize(pipelineHealthMetricsModuleParam, metricsAggregatorsModuleParam, countersModuleParam, metersModuleParam, cloudbridgeAppSupportModuleParam, cloudBridgeScopesModuleParam, configAccessPatternsModuleParam, meterRegistryModuleParam, meterModuleParam, dbDaoModuleParam, infraCoreModuleParam, fileEventsHandlerModuleParam, domainManagementModuleParam, webClientModuleParam, cloudStorageModuleParam, eventMetricsServiceModuleParam);
        }

        private CloudBridgeScopes cloudBridgeScopes() {
            return CloudBridgeScopesModule_CoroutineScopesFactory.coroutineScopes((CloudBridgeScopesModule)this.cloudBridgeScopesModule, (Vertx)((Vertx)this.provideVertxProvider.get()));
        }

        private ConfigBasedCloudbridgeFlags configBasedCloudbridgeFlags() {
            return new ConfigBasedCloudbridgeFlags((ConfigAccessor)this.provideConfigDaoProvider.get(), this.cloudBridgeScopes());
        }

        private WebRequestScreener webRequestScreener() {
            return WebClientModule_ProvideWebRequestScreenerFactory.provideWebRequestScreener((WebClientModule)this.webClientModule, (CloudbridgeFlags)this.configBasedCloudbridgeFlags(), (CloudBridgeScopes)this.cloudBridgeScopes(), (ClusterMetadata)((ClusterMetadata)this.provideClusterMetadataProvider.get()));
        }

        private WebClientFactory namedWebClientFactory() {
            return WebClientModule_ProvideWebClientFactoryHttp2Factory.provideWebClientFactoryHttp2((WebClientModule)this.webClientModule, (Vertx)((Vertx)this.provideVertxProvider.get()), (WebRequestScreener)this.webRequestScreener());
        }

        private WebClient webClient() {
            return WebClientModule_ProvideWebClientFactory.provideWebClient((WebClientModule)this.webClientModule, (WebClientFactory)this.namedWebClientFactory());
        }

        private TelemetryPublisher telemetryPublisher() {
            return new TelemetryPublisher(this.webClient(), (ConfigAccessor)this.provideConfigDaoProvider.get(), (ClusterMetadata)this.provideClusterMetadataProvider.get(), (DomainHelper)this.provideDomainHelperProvider.get(), this.cloudBridgeScopes());
        }

        private InfraTelemetryPublisher infraTelemetryPublisher() {
            return new InfraTelemetryPublisher(this.telemetryPublisher(), (ConfigAccessor)this.provideConfigDaoProvider.get(), (ClusterMetadata)this.provideClusterMetadataProvider.get());
        }

        private CloudbridgeMetricsImpl cloudbridgeMetricsImpl() {
            return new CloudbridgeMetricsImpl((CachingCloudbridgeMetricsMeters)this.cachingCloudbridgeMetricsMetersProvider.get(), (CloudbridgeMetricsEnabledChecker)this.lateBindingCloudbridgeMetricsEnabledCheckerProvider.get());
        }

        private DataSourceIdHelper dataSourceIdHelper() {
            return new DataSourceIdHelper((TenantDbDaoCacheWrapper)this.provideTenantCacheWrapperProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoCacheWrapperProvider.get(), (CloudbridgeMetrics)this.cloudbridgeMetricsImpl());
        }

        private CloudStorageServiceFactory cloudStorageServiceFactory() {
            return CloudStorageModule_ProvideCloudStorageFactoryFactory.provideCloudStorageFactory((CloudStorageModule)this.cloudStorageModule, (ClusterMetadata)((ClusterMetadata)this.provideClusterMetadataProvider.get()));
        }

        private UserDataFieldProcessor userDataFieldProcessor() {
            return new UserDataFieldProcessor(new TextHasher());
        }

        private ClusterSecretService clusterSecretService() {
            return InfraCoreModule_ProvideClusterSecretServiceFactory.provideClusterSecretService((InfraCoreModule)this.infraCoreModule, this.dbClusterSecretServiceProvider);
        }

        private WebClientFactory namedWebClientFactory2() {
            return WebClientModule_ProvideWebClientFactoryDefaultFactory.provideWebClientFactoryDefault((WebClientModule)this.webClientModule, (Vertx)((Vertx)this.provideVertxProvider.get()), (WebRequestScreener)this.webRequestScreener());
        }

        private FileEventsHandler fileEventsHandler() {
            return FileEventsHandlerModule_ProvideAsyncJobFileEventsHandlerFactory.provideAsyncJobFileEventsHandler((FileEventsHandlerModule)this.fileEventsHandlerModule, (CloudBridgeScopes)this.cloudBridgeScopes(), (TenantAwareConfigDao)((TenantAwareConfigDao)this.provideConfigDaoProvider.get()), (TenantDbDao)((TenantDbDao)this.provideTenantDbDaoProvider.get()), (DataSourceIdHelper)this.dataSourceIdHelper(), (StandardCsvEventConverter)new StandardCsvEventConverter(), (CloudStorageServiceFactory)this.cloudStorageServiceFactory(), (CloudbridgeMetrics)this.cloudbridgeMetricsImpl(), (ClusterMetadata)((ClusterMetadata)this.provideClusterMetadataProvider.get()), (CloudbridgeFlags)this.configBasedCloudbridgeFlags(), (DomainHelper)((DomainHelper)this.provideDomainHelperProvider.get()), (InfraTelemetryPublisher)this.infraTelemetryPublisher(), (UserDataFieldProcessor)this.userDataFieldProcessor(), (ClusterSecretService)this.clusterSecretService(), (WebClientFactory)this.namedWebClientFactory2());
        }

        private void initialize(PipelineHealthMetricsModule pipelineHealthMetricsModuleParam, MetricsAggregatorsModule metricsAggregatorsModuleParam, CountersModule countersModuleParam, MetersModule metersModuleParam, CloudbridgeAppSupportModule cloudbridgeAppSupportModuleParam, CloudBridgeScopesModule cloudBridgeScopesModuleParam, ConfigAccessPatternsModule configAccessPatternsModuleParam, MeterRegistryModule meterRegistryModuleParam, MeterModule meterModuleParam, DbDaoModule dbDaoModuleParam, InfraCoreModule infraCoreModuleParam, FileEventsHandlerModule fileEventsHandlerModuleParam, DomainManagementModule domainManagementModuleParam, WebClientModule webClientModuleParam, CloudStorageModule cloudStorageModuleParam, EventMetricsServiceModule eventMetricsServiceModuleParam) {
            this.provideMeterConfigProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideMeterConfigFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideMetricsOptionsProvider = MeterModule_ProvideMetricsOptionsFactory.create((MeterModule)meterModuleParam, (Provider)PromethuesMetricsOptions_Factory.create(), (Provider)SimpleMetricsOptions_Factory.create(), (Provider)OtlpMetricsOptions_Factory.create(), this.provideMeterConfigProvider);
            this.provideVertxProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideVertxFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam, this.provideMetricsOptionsProvider, this.provideMeterConfigProvider));
            this.provideSessionFactoryProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideSessionFactoryFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideMariadbConfigDaoProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideVertxProvider, this.provideSessionFactoryProvider));
            this.provideConfigRepositoryProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideCoreAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideCoreAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.clockProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ClockFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideMeterRegistryProvider = DoubleCheck.provider((Provider)MeterRegistryModule_ProvideMeterRegistryFactory.create((MeterRegistryModule)meterRegistryModuleParam, this.provideMetricsOptionsProvider, this.provideMeterConfigProvider));
            this.provideMetersProvider = MetersModule_ProvideMetersFactory.create((MetersModule)metersModuleParam, this.provideMeterRegistryProvider);
            this.cachingCloudbridgeMetricsMetersProvider = DoubleCheck.provider((Provider)CachingCloudbridgeMetricsMeters_Factory.create(this.provideMetersProvider));
            this.lateBindingCloudbridgeMetricsEnabledCheckerProvider = DoubleCheck.provider((Provider)LateBindingCloudbridgeMetricsEnabledChecker_Factory.create());
            this.cloudbridgeMetricsImplProvider = CloudbridgeMetricsImpl_Factory.create(this.cachingCloudbridgeMetricsMetersProvider, this.lateBindingCloudbridgeMetricsEnabledCheckerProvider);
            this.provideChangelogWatcherProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideChangelogWatcherFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideVertxProvider, this.clockProvider, this.provideConfigRepositoryProvider, this.cloudbridgeMetricsImplProvider));
            this.coroutineScopesProvider = CloudBridgeScopesModule_CoroutineScopesFactory.create((CloudBridgeScopesModule)cloudBridgeScopesModuleParam, this.provideVertxProvider);
            this.provideAccessDbConfigDaoProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideCoreAccessPatternsProvider, this.provideChangelogWatcherProvider, this.coroutineScopesProvider));
            this.provideDatabaseProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideConfigDaoProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideConfigDaoFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideMariadbConfigDaoProvider, this.provideAccessDbConfigDaoProvider, this.provideDatabaseProvider));
            this.provideClusterMetadataProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideClusterMetadataFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideKubeClientProvider = DoubleCheck.provider((Provider)InfraCoreModule_ProvideKubeClientFactory.create((InfraCoreModule)infraCoreModuleParam));
            this.k8sIngressDomainServiceProvider = K8sIngressDomainService_Factory.create(this.provideKubeClientProvider);
            this.gKEIngressDomainServiceProvider = GKEIngressDomainService_Factory.create(this.provideKubeClientProvider, this.provideClusterMetadataProvider);
            this.lcsIngressDomainServiceProvider = LcsIngressDomainService_Factory.create(this.provideConfigDaoProvider);
            this.provideIngressDomainServiceProvider = InfraCoreModule_ProvideIngressDomainServiceFactory.create((InfraCoreModule)infraCoreModuleParam, this.k8sIngressDomainServiceProvider, this.gKEIngressDomainServiceProvider, this.lcsIngressDomainServiceProvider, this.provideClusterMetadataProvider);
            this.tenantAccessDaoImplProvider = TenantAccessDaoImpl_Factory.create(this.provideCoreAccessPatternsProvider, this.cloudbridgeMetricsImplProvider, this.coroutineScopesProvider);
            this.tenantDbDaoImplProvider = TenantDbDaoImpl_Factory.create(this.provideSessionFactoryProvider, this.cloudbridgeMetricsImplProvider, this.coroutineScopesProvider);
            this.provideTenantDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideTenantDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.tenantAccessDaoImplProvider, this.tenantDbDaoImplProvider, this.provideDatabaseProvider));
            this.aLBDomainServiceImplProvider = ALBDomainServiceImpl_Factory.create(this.provideConfigDaoProvider, this.provideIngressDomainServiceProvider, this.provideTenantDbDaoProvider);
            this.nLBDomainServiceImplProvider = NLBDomainServiceImpl_Factory.create(this.provideIngressDomainServiceProvider, this.provideTenantDbDaoProvider);
            this.gCPDomainHelperProvider = GCPDomainHelper_Factory.create(this.provideConfigDaoProvider, this.provideIngressDomainServiceProvider, this.provideTenantDbDaoProvider);
            this.lCSDomainServiceImplProvider = LCSDomainServiceImpl_Factory.create(this.provideConfigDaoProvider, this.provideIngressDomainServiceProvider, this.provideTenantDbDaoProvider);
            this.noOpDomainHelperProvider = NoOpDomainHelper_Factory.create(this.provideConfigDaoProvider);
            this.provideDomainHelperProvider = DoubleCheck.provider((Provider)DomainManagementModule_ProvideDomainHelperFactory.create((DomainManagementModule)domainManagementModuleParam, this.aLBDomainServiceImplProvider, this.nLBDomainServiceImplProvider, this.gCPDomainHelperProvider, this.lCSDomainServiceImplProvider, this.noOpDomainHelperProvider, this.provideClusterMetadataProvider, this.provideIngressDomainServiceProvider));
            this.tenantAccessDaoCacheWrapperImplProvider = DoubleCheck.provider((Provider)TenantAccessDaoCacheWrapperImpl_Factory.create(this.provideTenantDbDaoProvider));
            this.tenantDbDaoCacheWrapperImplProvider = DoubleCheck.provider((Provider)TenantDbDaoCacheWrapperImpl_Factory.create(this.provideTenantDbDaoProvider));
            this.provideTenantCacheWrapperProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideTenantCacheWrapperFactory.create((DbDaoModule)dbDaoModuleParam, this.tenantAccessDaoCacheWrapperImplProvider, this.tenantDbDaoCacheWrapperImplProvider, this.provideDatabaseProvider, this.provideChangelogWatcherProvider, this.coroutineScopesProvider));
            this.provideConfigImageAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.configImageDaoImplProvider = DoubleCheck.provider((Provider)ConfigImageDaoImpl_Factory.create(this.provideConfigImageAccessPatternsProvider, this.cloudbridgeMetricsImplProvider, this.coroutineScopesProvider));
            this.provideConfigImageDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideConfigImageDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.configImageDaoImplProvider, this.coroutineScopesProvider, this.provideChangelogWatcherProvider));
            this.configImageCacheWrapperProvider = DoubleCheck.provider((Provider)ConfigImageCacheWrapper_Factory.create(this.provideConfigImageDaoProvider));
            this.dataSourceDbDaoCacheWrapperProvider = DoubleCheck.provider((Provider)DataSourceDbDaoCacheWrapper_Factory.create(this.configImageCacheWrapperProvider));
            this.provideClusterDataServiceProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.aWSClusterEncryptionServiceProvider = AWSClusterEncryptionService_Factory.create(this.provideClusterMetadataProvider);
            this.gCPClusterEncryptionServiceProvider = GCPClusterEncryptionService_Factory.create(this.provideClusterMetadataProvider);
            this.provideClusterEncryptionServiceProvider = InfraCoreModule_ProvideClusterEncryptionServiceFactory.create((InfraCoreModule)infraCoreModuleParam, this.provideClusterMetadataProvider, this.aWSClusterEncryptionServiceProvider, this.gCPClusterEncryptionServiceProvider);
            this.dbClusterSecretServiceProvider = DbClusterSecretService_Factory.create(this.provideClusterDataServiceProvider, this.provideClusterEncryptionServiceProvider);
            this.configBasedCloudbridgeFlagsProvider = ConfigBasedCloudbridgeFlags_Factory.create(this.provideConfigDaoProvider, this.coroutineScopesProvider);
            this.aHPConfigFeaturesProvider = AHPConfigFeatures_Factory.create(this.provideConfigDaoProvider, this.configBasedCloudbridgeFlagsProvider, this.provideClusterMetadataProvider);
            this.liteInMemoryCountersProvider = LiteInMemoryCounters_Factory.create(this.provideMetersProvider);
            this.inMemoryCountersProvider = InMemoryCounters_Factory.create(this.provideMetersProvider);
            this.provideCountersProvider = DoubleCheck.provider((Provider)CountersModule_ProvideCountersFactory.create((CountersModule)countersModuleParam, this.liteInMemoryCountersProvider, this.inMemoryCountersProvider, this.provideClusterMetadataProvider));
            this.provideWebClientFactoryInternalProvider = WebClientModule_ProvideWebClientFactoryInternalFactory.create((WebClientModule)webClientModuleParam, this.provideVertxProvider);
            this.providePrometheusClientProvider = DoubleCheck.provider((Provider)MetricsAggregatorsModule_ProvidePrometheusClientFactory.create((MetricsAggregatorsModule)metricsAggregatorsModuleParam, this.provideClusterMetadataProvider, this.provideWebClientFactoryInternalProvider));
            this.providePrometheusQueryProvider = DoubleCheck.provider((Provider)MetricsAggregatorsModule_ProvidePrometheusQueryFactory.create((MetricsAggregatorsModule)metricsAggregatorsModuleParam, this.providePrometheusClientProvider, this.provideClusterMetadataProvider));
            this.provideMetricsConfigAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideMetricsConfigAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.metricsDaoImplProvider = MetricsDaoImpl_Factory.create(this.provideMetricsConfigAccessPatternsProvider);
            this.provideMetricsDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideMetricsDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.metricsDaoImplProvider));
            this.providePaginatedConfigRepositoryProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.providePipelineAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.providePaginatedConfigRepositoryProvider));
            this.provideDataSourceAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideDataSourceAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.providePaginatedConfigRepositoryProvider, this.providePipelineAccessPatternsProvider));
            this.dataSourceAccessDaoImplProvider = DataSourceAccessDaoImpl_Factory.create(this.provideDataSourceAccessPatternsProvider);
            this.provideDataSourceDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideDataSourceDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.dataSourceAccessDaoImplProvider));
            this.provideWebRequestScreenerProvider = WebClientModule_ProvideWebRequestScreenerFactory.create((WebClientModule)webClientModuleParam, this.configBasedCloudbridgeFlagsProvider, this.coroutineScopesProvider, this.provideClusterMetadataProvider);
            this.provideWebClientFactoryHttp2Provider = WebClientModule_ProvideWebClientFactoryHttp2Factory.create((WebClientModule)webClientModuleParam, this.provideVertxProvider, this.provideWebRequestScreenerProvider);
            this.provideWebClientProvider = WebClientModule_ProvideWebClientFactory.create((WebClientModule)webClientModuleParam, this.provideWebClientFactoryHttp2Provider);
            this.telemetryPublisherProvider = TelemetryPublisher_Factory.create(this.provideWebClientProvider, this.provideConfigDaoProvider, this.provideClusterMetadataProvider, this.provideDomainHelperProvider, this.coroutineScopesProvider);
            this.infraTelemetryPublisherProvider = InfraTelemetryPublisher_Factory.create(this.telemetryPublisherProvider, this.provideConfigDaoProvider, this.provideClusterMetadataProvider);
            this.eventMetricsServiceImplProvider = EventMetricsServiceImpl_Factory.create(this.provideCountersProvider, this.provideMetricsDbDaoProvider, this.provideDataSourceDbDaoProvider, this.infraTelemetryPublisherProvider);
            this.provideEventMetricsServiceProvider = DoubleCheck.provider((Provider)EventMetricsServiceModule_ProvideEventMetricsServiceFactory.create((EventMetricsServiceModule)eventMetricsServiceModuleParam, this.eventMetricsServiceImplProvider));
            this.provideMetricsAggregatorProvider = DoubleCheck.provider((Provider)MetricsAggregatorsModule_ProvideMetricsAggregatorFactory.create((MetricsAggregatorsModule)metricsAggregatorsModuleParam, this.provideCountersProvider, this.providePrometheusQueryProvider, this.provideClusterMetadataProvider, this.provideEventMetricsServiceProvider));
            this.pipelineAccessDaoImplProvider = PipelineAccessDaoImpl_Factory.create(this.providePipelineAccessPatternsProvider);
            this.providePipelineDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvidePipelineDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.pipelineAccessDaoImplProvider));
            this.providePipelineHealthMetricsAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvidePipelineHealthMetricsAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.pipelineHealthMetricsDaoImplProvider = PipelineHealthMetricsDaoImpl_Factory.create(this.providePipelineHealthMetricsAccessPatternsProvider, this.clockProvider);
            this.providePipelineHealthMetricsDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvidePipelineHealthMetricsDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.pipelineHealthMetricsDaoImplProvider));
            this.providePipelineHealthMetricsServiceProvider = DoubleCheck.provider((Provider)PipelineHealthMetricsModule_ProvidePipelineHealthMetricsServiceFactory.create((PipelineHealthMetricsModule)pipelineHealthMetricsModuleParam, this.coroutineScopesProvider, this.clockProvider, this.aHPConfigFeaturesProvider, this.provideMetricsAggregatorProvider, this.provideTenantDbDaoProvider, this.providePipelineDbDaoProvider, this.providePipelineHealthMetricsDbDaoProvider));
        }

        @Override
        public CapigJobExecutionService jobExecutionService() {
            return new CapigJobExecutionService(this.infraTelemetryPublisher(), this.fileEventsHandler(), (PipelineHealthMetricsService)this.providePipelineHealthMetricsServiceProvider.get());
        }
    }
}

