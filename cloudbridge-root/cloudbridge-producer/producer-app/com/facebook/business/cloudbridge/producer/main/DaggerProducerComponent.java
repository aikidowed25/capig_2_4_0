/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.capig.extension.service.meters.MetersModule
 *  com.facebook.business.capig.extension.service.meters.MetersModule_ProvideMetersFactory
 *  com.facebook.business.cloudbridge.DbDaoModule
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideConfigImageDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantCacheWrapperFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantDbDaoFactory
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule_CoroutineScopesFactory
 *  com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl
 *  com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.watch.ChangelogWatcher
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl_Factory
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl_Factory
 *  com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler
 *  com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler
 *  com.facebook.business.cloudbridge.dataplane.RateLimitHandler
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.logging.CloudbridgeLogLevelVerticle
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
 *  com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper
 *  com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.queue.AwsSqsQueueService
 *  com.facebook.business.cloudbridge.queue.AwsSqsQueueService_Factory
 *  com.facebook.business.cloudbridge.queue.GcpPubSubQueueService
 *  com.facebook.business.cloudbridge.queue.GcpPubSubQueueService_Factory
 *  com.facebook.business.cloudbridge.queue.NoOpQueueService
 *  com.facebook.business.cloudbridge.queue.NoOpQueueService_Factory
 *  com.facebook.business.cloudbridge.queue.QueueService
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideAWSSqsAsyncClientFactory
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideGcpPubSubPublisherFactory
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideGcpPubSubSubscriberFactory
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideQueueServiceFactory
 *  com.facebook.business.cloudbridge.ratelimit.RateLimitModule
 *  com.facebook.business.cloudbridge.ratelimit.RateLimitModule_ProvideRateLimiterFactory
 *  com.facebook.business.cloudbridge.ratelimit.RateLimiter
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ClockFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterMetadataFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideMeterConfigFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideSessionFactoryFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideVertxFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeApplication
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideChangelogWatcherFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigDaoFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideCoreAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory
 *  com.google.cloud.pubsub.v1.Publisher
 *  com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.DoubleCheck
 *  dagger.internal.Preconditions
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.vertx.core.Verticle
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 *  org.hibernate.SessionFactory
 *  software.amazon.awssdk.services.sqs.SqsAsyncClient
 *  software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.capig.extension.service.meters.MetersModule;
import com.facebook.business.capig.extension.service.meters.MetersModule_ProvideMetersFactory;
import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideConfigImageDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantCacheWrapperFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantDbDaoFactory;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule_CoroutineScopesFactory;
import com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl_Factory;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.watch.ChangelogWatcher;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper_Factory;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper_Factory;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl_Factory;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl_Factory;
import com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler;
import com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler;
import com.facebook.business.cloudbridge.dataplane.RateLimitHandler;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterDataService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.DatabaseProviders;
import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.logging.CloudbridgeLogLevelVerticle;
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
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImplBootstrapper;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImpl_Factory;
import com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker_Factory;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.producer.ProducerHealthChecks;
import com.facebook.business.cloudbridge.producer.main.ProducerComponent;
import com.facebook.business.cloudbridge.producer.main.ProducerMainVerticle;
import com.facebook.business.cloudbridge.producer.main.ProducerOpenAPIRouteBuilder;
import com.facebook.business.cloudbridge.producer.main.ProducerPublicRoutes;
import com.facebook.business.cloudbridge.producer.main.ProducerRouteHandler;
import com.facebook.business.cloudbridge.queue.AwsSqsQueueService;
import com.facebook.business.cloudbridge.queue.AwsSqsQueueService_Factory;
import com.facebook.business.cloudbridge.queue.GcpPubSubQueueService;
import com.facebook.business.cloudbridge.queue.GcpPubSubQueueService_Factory;
import com.facebook.business.cloudbridge.queue.NoOpQueueService;
import com.facebook.business.cloudbridge.queue.NoOpQueueService_Factory;
import com.facebook.business.cloudbridge.queue.QueueService;
import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory;
import com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideAWSSqsAsyncClientFactory;
import com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideGcpPubSubPublisherFactory;
import com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideGcpPubSubSubscriberFactory;
import com.facebook.business.cloudbridge.queue.QueueServiceModule_ProvideQueueServiceFactory;
import com.facebook.business.cloudbridge.ratelimit.RateLimitModule;
import com.facebook.business.cloudbridge.ratelimit.RateLimitModule_ProvideRateLimiterFactory;
import com.facebook.business.cloudbridge.ratelimit.RateLimiter;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ClockFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterMetadataFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideMeterConfigFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideSessionFactoryFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideVertxFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeApplication;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideChangelogWatcherFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigDaoFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideCoreAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory;
import com.google.cloud.pubsub.v1.Publisher;
import com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.Preconditions;
import io.micrometer.core.instrument.MeterRegistry;
import io.vertx.core.Verticle;
import io.vertx.core.Vertx;
import java.time.Clock;
import javax.inject.Provider;
import org.hibernate.SessionFactory;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager;

@DaggerGenerated
public final class DaggerProducerComponent {
    private DaggerProducerComponent() {
    }

    public static ProducerComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder
    implements ProducerComponent.Builder {
        private CloudbridgeAppSupportModule cloudbridgeAppSupportModule;

        private Builder() {
        }

        public Builder cloudbridgeAppSupportModule(CloudbridgeAppSupportModule cloudbridgeAppSupportModule) {
            this.cloudbridgeAppSupportModule = (CloudbridgeAppSupportModule)Preconditions.checkNotNull((Object)cloudbridgeAppSupportModule);
            return this;
        }

        @Override
        @Deprecated
        public Builder metricsAggregatorsModule(MetricsAggregatorsModule metricsAggregatorsModule) {
            Preconditions.checkNotNull((Object)metricsAggregatorsModule);
            return this;
        }

        @Override
        public ProducerComponent build() {
            Preconditions.checkBuilderRequirement((Object)this.cloudbridgeAppSupportModule, CloudbridgeAppSupportModule.class);
            return new ProducerComponentImpl(this.cloudbridgeAppSupportModule, new CloudBridgeScopesModule(), new ConfigAccessPatternsModule(), new MeterRegistryModule(), new MetersModule(), new MeterModule(), new DbDaoModule(), new CountersModule(), new QueueServiceModule(), new RateLimitModule());
        }
    }

    private static final class ProducerComponentImpl
    implements ProducerComponent {
        private final MetersModule metersModule;
        private final QueueServiceModule queueServiceModule;
        private final RateLimitModule rateLimitModule;
        private final CloudBridgeScopesModule cloudBridgeScopesModule;
        private final ProducerComponentImpl producerComponentImpl = this;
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
        private Provider<TenantAccessDaoImpl> tenantAccessDaoImplProvider;
        private Provider<TenantDbDaoImpl> tenantDbDaoImplProvider;
        private Provider<TenantDbDao> provideTenantDbDaoProvider;
        private Provider<TenantAccessDaoCacheWrapperImpl> tenantAccessDaoCacheWrapperImplProvider;
        private Provider<TenantDbDaoCacheWrapperImpl> tenantDbDaoCacheWrapperImplProvider;
        private Provider<TenantDbDaoCacheWrapper> provideTenantCacheWrapperProvider;
        private Provider<ConfigImageAccessPatterns> provideConfigImageAccessPatternsProvider;
        private Provider<ConfigImageDaoImpl> configImageDaoImplProvider;
        private Provider<ConfigImageDao> provideConfigImageDaoProvider;
        private Provider<ConfigImageCacheWrapper> configImageCacheWrapperProvider;
        private Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheWrapperProvider;
        private Provider<ClusterMetadata> provideClusterMetadataProvider;
        private Provider<Publisher> provideGcpPubSubPublisherProvider;
        private Provider<LiteInMemoryCounters> liteInMemoryCountersProvider;
        private Provider<InMemoryCounters> inMemoryCountersProvider;
        private Provider<Counters> provideCountersProvider;
        private Provider<GrpcSubscriberStub> provideGcpPubSubSubscriberProvider;
        private Provider<GcpPubSubQueueService> gcpPubSubQueueServiceProvider;
        private Provider<SqsAsyncClient> provideAWSSqsAsyncClientProvider;
        private Provider<SqsAsyncBatchManager> provideAWSSqsAsyncBatchManagerProvider;
        private Provider<AwsSqsQueueService> awsSqsQueueServiceProvider;
        private Provider<NoOpQueueService> noOpQueueServiceProvider;
        private Provider<ClusterDataService> provideClusterDataServiceProvider;

        private ProducerComponentImpl(CloudbridgeAppSupportModule cloudbridgeAppSupportModuleParam, CloudBridgeScopesModule cloudBridgeScopesModuleParam, ConfigAccessPatternsModule configAccessPatternsModuleParam, MeterRegistryModule meterRegistryModuleParam, MetersModule metersModuleParam, MeterModule meterModuleParam, DbDaoModule dbDaoModuleParam, CountersModule countersModuleParam, QueueServiceModule queueServiceModuleParam, RateLimitModule rateLimitModuleParam) {
            this.metersModule = metersModuleParam;
            this.queueServiceModule = queueServiceModuleParam;
            this.rateLimitModule = rateLimitModuleParam;
            this.cloudBridgeScopesModule = cloudBridgeScopesModuleParam;
            this.initialize(cloudbridgeAppSupportModuleParam, cloudBridgeScopesModuleParam, configAccessPatternsModuleParam, meterRegistryModuleParam, metersModuleParam, meterModuleParam, dbDaoModuleParam, countersModuleParam, queueServiceModuleParam, rateLimitModuleParam);
        }

        private CloudbridgeMetricsImpl cloudbridgeMetricsImpl() {
            return new CloudbridgeMetricsImpl((CachingCloudbridgeMetricsMeters)this.cachingCloudbridgeMetricsMetersProvider.get(), (CloudbridgeMetricsEnabledChecker)this.lateBindingCloudbridgeMetricsEnabledCheckerProvider.get());
        }

        private DataSourceIdHelper dataSourceIdHelper() {
            return new DataSourceIdHelper((TenantDbDaoCacheWrapper)this.provideTenantCacheWrapperProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoCacheWrapperProvider.get(), (CloudbridgeMetrics)this.cloudbridgeMetricsImpl());
        }

        private CookieMiddlewareHandler cookieMiddlewareHandler() {
            return new CookieMiddlewareHandler((TenantAwareConfigAccessor)this.provideConfigDaoProvider.get(), this.dataSourceIdHelper(), (ClusterMetadata)this.provideClusterMetadataProvider.get(), (CloudbridgeMetrics)this.cloudbridgeMetricsImpl());
        }

        private Meters meters() {
            return MetersModule_ProvideMetersFactory.provideMeters((MetersModule)this.metersModule, (MeterRegistry)((MeterRegistry)this.provideMeterRegistryProvider.get()));
        }

        private QueueService queueService() {
            return QueueServiceModule_ProvideQueueServiceFactory.provideQueueService((QueueServiceModule)this.queueServiceModule, (ClusterMetadata)((ClusterMetadata)this.provideClusterMetadataProvider.get()), this.gcpPubSubQueueServiceProvider, this.awsSqsQueueServiceProvider, this.noOpQueueServiceProvider);
        }

        private ProducerRouteHandler producerRouteHandler() {
            return new ProducerRouteHandler(this.meters(), this.queueService());
        }

        private RateLimiter rateLimiter() {
            return RateLimitModule_ProvideRateLimiterFactory.provideRateLimiter((RateLimitModule)this.rateLimitModule, (ConfigDao)((ConfigDao)this.provideConfigDaoProvider.get()), (ConfigImageCacheWrapper)((ConfigImageCacheWrapper)this.configImageCacheWrapperProvider.get()), (Meters)this.meters(), (ClusterMetadata)((ClusterMetadata)this.provideClusterMetadataProvider.get()), (ClusterDataService)((ClusterDataService)this.provideClusterDataServiceProvider.get()));
        }

        private CloudBridgeScopes cloudBridgeScopes() {
            return CloudBridgeScopesModule_CoroutineScopesFactory.coroutineScopes((CloudBridgeScopesModule)this.cloudBridgeScopesModule, (Vertx)((Vertx)this.provideVertxProvider.get()));
        }

        private ConfigBasedCloudbridgeFlags configBasedCloudbridgeFlags() {
            return new ConfigBasedCloudbridgeFlags((ConfigAccessor)this.provideConfigDaoProvider.get(), this.cloudBridgeScopes());
        }

        private RateLimitHandler rateLimitHandler() {
            return new RateLimitHandler(this.rateLimiter(), (CloudbridgeFlags)this.configBasedCloudbridgeFlags());
        }

        private ProducerHealthChecks producerHealthChecks() {
            return new ProducerHealthChecks((Vertx)this.provideVertxProvider.get(), (ClusterMetadata)this.provideClusterMetadataProvider.get(), this.cloudBridgeScopes());
        }

        private ProducerPublicRoutes producerPublicRoutes() {
            return new ProducerPublicRoutes(this.cookieMiddlewareHandler(), this.producerRouteHandler(), new CorsInvalidOriginFailureHandler(), (ClusterMetadata)this.provideClusterMetadataProvider.get(), this.rateLimitHandler(), this.producerHealthChecks());
        }

        private ProducerOpenAPIRouteBuilder producerOpenAPIRouteBuilder() {
            return new ProducerOpenAPIRouteBuilder((Vertx)this.provideVertxProvider.get());
        }

        private ProducerMainVerticle producerMainVerticle() {
            return new ProducerMainVerticle(this.producerPublicRoutes(), this.producerOpenAPIRouteBuilder());
        }

        private CloudbridgeMetricsImplBootstrapper cloudbridgeMetricsImplBootstrapper() {
            return new CloudbridgeMetricsImplBootstrapper((LateBindingCloudbridgeMetricsEnabledChecker)this.lateBindingCloudbridgeMetricsEnabledCheckerProvider.get(), (ConfigAccessor)this.provideConfigDaoProvider.get(), this.cloudBridgeScopes());
        }

        private CloudbridgeLogLevelVerticle cloudbridgeLogLevelVerticle() {
            return new CloudbridgeLogLevelVerticle((CloudbridgeFlags)this.configBasedCloudbridgeFlags());
        }

        private void initialize(CloudbridgeAppSupportModule cloudbridgeAppSupportModuleParam, CloudBridgeScopesModule cloudBridgeScopesModuleParam, ConfigAccessPatternsModule configAccessPatternsModuleParam, MeterRegistryModule meterRegistryModuleParam, MetersModule metersModuleParam, MeterModule meterModuleParam, DbDaoModule dbDaoModuleParam, CountersModule countersModuleParam, QueueServiceModule queueServiceModuleParam, RateLimitModule rateLimitModuleParam) {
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
            this.tenantAccessDaoImplProvider = TenantAccessDaoImpl_Factory.create(this.provideCoreAccessPatternsProvider, this.cloudbridgeMetricsImplProvider, this.coroutineScopesProvider);
            this.tenantDbDaoImplProvider = TenantDbDaoImpl_Factory.create(this.provideSessionFactoryProvider, this.cloudbridgeMetricsImplProvider, this.coroutineScopesProvider);
            this.provideTenantDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideTenantDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.tenantAccessDaoImplProvider, this.tenantDbDaoImplProvider, this.provideDatabaseProvider));
            this.tenantAccessDaoCacheWrapperImplProvider = DoubleCheck.provider((Provider)TenantAccessDaoCacheWrapperImpl_Factory.create(this.provideTenantDbDaoProvider));
            this.tenantDbDaoCacheWrapperImplProvider = DoubleCheck.provider((Provider)TenantDbDaoCacheWrapperImpl_Factory.create(this.provideTenantDbDaoProvider));
            this.provideTenantCacheWrapperProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideTenantCacheWrapperFactory.create((DbDaoModule)dbDaoModuleParam, this.tenantAccessDaoCacheWrapperImplProvider, this.tenantDbDaoCacheWrapperImplProvider, this.provideDatabaseProvider, this.provideChangelogWatcherProvider, this.coroutineScopesProvider));
            this.provideConfigImageAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.configImageDaoImplProvider = DoubleCheck.provider((Provider)ConfigImageDaoImpl_Factory.create(this.provideConfigImageAccessPatternsProvider, this.cloudbridgeMetricsImplProvider, this.coroutineScopesProvider));
            this.provideConfigImageDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideConfigImageDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.configImageDaoImplProvider, this.coroutineScopesProvider, this.provideChangelogWatcherProvider));
            this.configImageCacheWrapperProvider = DoubleCheck.provider((Provider)ConfigImageCacheWrapper_Factory.create(this.provideConfigImageDaoProvider));
            this.dataSourceDbDaoCacheWrapperProvider = DoubleCheck.provider((Provider)DataSourceDbDaoCacheWrapper_Factory.create(this.configImageCacheWrapperProvider));
            this.provideClusterMetadataProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideClusterMetadataFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideGcpPubSubPublisherProvider = QueueServiceModule_ProvideGcpPubSubPublisherFactory.create((QueueServiceModule)queueServiceModuleParam, this.provideClusterMetadataProvider);
            this.liteInMemoryCountersProvider = LiteInMemoryCounters_Factory.create(this.provideMetersProvider);
            this.inMemoryCountersProvider = InMemoryCounters_Factory.create(this.provideMetersProvider);
            this.provideCountersProvider = DoubleCheck.provider((Provider)CountersModule_ProvideCountersFactory.create((CountersModule)countersModuleParam, this.liteInMemoryCountersProvider, this.inMemoryCountersProvider, this.provideClusterMetadataProvider));
            this.provideGcpPubSubSubscriberProvider = QueueServiceModule_ProvideGcpPubSubSubscriberFactory.create((QueueServiceModule)queueServiceModuleParam);
            this.gcpPubSubQueueServiceProvider = DoubleCheck.provider((Provider)GcpPubSubQueueService_Factory.create(this.provideConfigDaoProvider, this.provideClusterMetadataProvider, this.provideGcpPubSubPublisherProvider, this.provideCountersProvider, this.provideGcpPubSubSubscriberProvider));
            this.provideAWSSqsAsyncClientProvider = QueueServiceModule_ProvideAWSSqsAsyncClientFactory.create((QueueServiceModule)queueServiceModuleParam, this.provideClusterMetadataProvider);
            this.provideAWSSqsAsyncBatchManagerProvider = QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory.create((QueueServiceModule)queueServiceModuleParam, this.provideAWSSqsAsyncClientProvider);
            this.awsSqsQueueServiceProvider = DoubleCheck.provider((Provider)AwsSqsQueueService_Factory.create(this.provideClusterMetadataProvider, this.provideAWSSqsAsyncClientProvider, this.provideAWSSqsAsyncBatchManagerProvider, this.provideCountersProvider, this.coroutineScopesProvider));
            this.noOpQueueServiceProvider = DoubleCheck.provider((Provider)NoOpQueueService_Factory.create());
            this.provideClusterDataServiceProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
        }

        public CloudbridgeApplication application() {
            return new CloudbridgeApplication((Vertx)this.provideVertxProvider.get(), (Verticle)this.producerMainVerticle(), this.cloudbridgeMetricsImplBootstrapper(), this.cloudbridgeLogLevelVerticle());
        }
    }
}

