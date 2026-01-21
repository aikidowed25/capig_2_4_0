/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.daos.impl.AudienceDaoImpl
 *  com.facebook.business.audience.daos.impl.AudienceDaoImpl_Factory
 *  com.facebook.business.audience.daos.impl.AudienceRuleDaoImpl
 *  com.facebook.business.audience.daos.impl.AudienceRuleDaoImpl_Factory
 *  com.facebook.business.audience.daos.impl.AudienceTableMetadataDaoImpl
 *  com.facebook.business.audience.daos.impl.AudienceTableMetadataDaoImpl_Factory
 *  com.facebook.business.audience.daos.interfaces.AudienceDao
 *  com.facebook.business.audience.daos.interfaces.AudienceRuleDao
 *  com.facebook.business.audience.daos.interfaces.AudienceTableMetadataDao
 *  com.facebook.business.audience.infra.AudienceAggregator
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.AudienceFetcher
 *  com.facebook.business.audience.infra.AudienceStreamManager
 *  com.facebook.business.audience.infra.AudienceTableManager
 *  com.facebook.business.audience.infra.CloudResourcesInfo
 *  com.facebook.business.audience.infra.impl.AWSAudienceDatabase
 *  com.facebook.business.audience.infra.impl.AWSAudienceDatabase_Factory
 *  com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo
 *  com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo_Factory
 *  com.facebook.business.audience.infra.impl.AudienceAggregatorImpl
 *  com.facebook.business.audience.infra.impl.AudienceAggregatorImpl_Factory
 *  com.facebook.business.audience.infra.impl.AudienceFetcherImpl
 *  com.facebook.business.audience.infra.impl.AudienceFetcherImpl_Factory
 *  com.facebook.business.audience.infra.impl.AudienceInfraModule
 *  com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvideAudienceAggregatorFactory
 *  com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvideAudienceFetcherFactory
 *  com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvideAudienceStreamManagerFactory
 *  com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvideAudienceTableManagerFactory
 *  com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvidesAudienceDatabaseFactory
 *  com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvidesCloudResourcesInfoFactory
 *  com.facebook.business.audience.infra.impl.AudienceTableManagerImpl
 *  com.facebook.business.audience.infra.impl.AudienceTableManagerImpl_Factory
 *  com.facebook.business.audience.infra.impl.NoopAudienceDatabase
 *  com.facebook.business.audience.infra.impl.NoopAudienceDatabase_Factory
 *  com.facebook.business.audience.infra.impl.NoopCloudResourcesInfo_Factory
 *  com.facebook.business.audience.managers.impls.AudienceConditionEvaluatorFactory_Factory
 *  com.facebook.business.audience.managers.impls.AudienceDataManagerImpl
 *  com.facebook.business.audience.managers.impls.AudienceDataManagerImpl_Factory
 *  com.facebook.business.audience.managers.impls.AudienceIngestionHelper_Factory
 *  com.facebook.business.audience.managers.impls.AudienceRuleManagerImpl
 *  com.facebook.business.audience.managers.impls.AudienceRuleManagerImpl_Factory
 *  com.facebook.business.audience.managers.impls.AudienceRuleMatcher
 *  com.facebook.business.audience.managers.impls.AudienceRuleMatcher_Factory
 *  com.facebook.business.audience.managers.interfaces.AudienceDataManager
 *  com.facebook.business.audience.managers.interfaces.AudienceRuleManager
 *  com.facebook.business.audience.mapping.AudienceDataObjectMapper_Factory
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.capig.extension.service.meters.MetersModule
 *  com.facebook.business.capig.extension.service.meters.MetersModule_ProvideMetersFactory
 *  com.facebook.business.cloudbridge.DbDaoModule
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideConfigImageDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideDataDestinationDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideDataSourceDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvidePipelineDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantCacheWrapperFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideUserDbDaoFactory
 *  com.facebook.business.cloudbridge.DbDaoModule_ProvideWhatsAppCtwaClidDbDaoFactory
 *  com.facebook.business.cloudbridge.Firehose
 *  com.facebook.business.cloudbridge.FirehoseImpl
 *  com.facebook.business.cloudbridge.FirehoseImpl_Factory
 *  com.facebook.business.cloudbridge.SchedulerTriggerHandler
 *  com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager
 *  com.facebook.business.cloudbridge.auth.usertoken.impl.UserTokenManagerImpl
 *  com.facebook.business.cloudbridge.aws.AwsInfraCoreModule
 *  com.facebook.business.cloudbridge.aws.AwsInfraCoreModule_ProvideAWSCognitoClientFactory
 *  com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics.EventMetricsHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSdkConfigHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryService
 *  com.facebook.business.cloudbridge.capig.controlplane.web.scheduler.CapigSchedulerTriggerHandler
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule_CoroutineScopesFactory
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreener
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatternsImpl
 *  com.facebook.business.cloudbridge.config.access.BootstrapActionAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.config.access.DataDestinationAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.HeadlessClientAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository
 *  com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.SolutionsDataAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.TestEventConfigAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.TestEventSessionConfigAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.WhatsAppCtwaClidAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl
 *  com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl
 *  com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl
 *  com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.access.user.UserAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl
 *  com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl_Factory
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.config.watch.ChangelogWatcher
 *  com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers
 *  com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule
 *  com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule_ProvidesAccountManagementServiceFactory
 *  com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule_ProvidesHeadlessClientManagementServiceFactory
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.CSRFHandlerProvider
 *  com.facebook.business.cloudbridge.controlplane.account.CSRFHandlerProvider_Factory
 *  com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder
 *  com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAccountManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAccountManagementService_Factory
 *  com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService_Factory
 *  com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager
 *  com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager_Factory
 *  com.facebook.business.cloudbridge.controlplane.account.headless.ConfigHeadlessClientManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.headless.ConfigHeadlessClientManagementService_Factory
 *  com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService
 *  com.facebook.business.cloudbridge.controlplane.account.partner.consent.RedirectingPartnerConsentHandler
 *  com.facebook.business.cloudbridge.controlplane.account.partner.consent.RejectingPartnerConsentHandler
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper
 *  com.facebook.business.cloudbridge.dao.cache.ConfigImageDao
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao
 *  com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl_Factory
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl_Factory
 *  com.facebook.business.cloudbridge.dao.user.UserDbDao
 *  com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao
 *  com.facebook.business.cloudbridge.dataplane.AppInstrumentHandler
 *  com.facebook.business.cloudbridge.dataplane.BrowserEventsHandler
 *  com.facebook.business.cloudbridge.dataplane.CapiEventsRequestBodyHandler
 *  com.facebook.business.cloudbridge.dataplane.CheckSgwPlatformHandler
 *  com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler
 *  com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler
 *  com.facebook.business.cloudbridge.dataplane.CrashMinidumpHandler
 *  com.facebook.business.cloudbridge.dataplane.DataPlaneVerticle
 *  com.facebook.business.cloudbridge.dataplane.DataSourceIdPathParamHandler
 *  com.facebook.business.cloudbridge.dataplane.DataSourceIdPayloadParamHandler
 *  com.facebook.business.cloudbridge.dataplane.DeferralLinkHandler
 *  com.facebook.business.cloudbridge.dataplane.EventHandlerUtils
 *  com.facebook.business.cloudbridge.dataplane.FileEventsHandler
 *  com.facebook.business.cloudbridge.dataplane.ImagePixelRequestParamsHandler
 *  com.facebook.business.cloudbridge.dataplane.QueueConsumerHandler
 *  com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter
 *  com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineEmitter
 *  com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopic
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneComponent
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneComponent$Builder
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineDispatcherFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineServiceFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineServiceProcessorListFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineServiceSinksFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineSourcesFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePreProcessingPipelineObserverListFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule
 *  com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvideCloudWatchAsyncClientBuilderFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvideDynamoDbAsyncClientBuilderFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvideKinesisAsyncClientBuilderFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvidesKinesisMainPipelineEmitterFactory
 *  com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvidesKinesisMainPipelineTopicFactory
 *  com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil
 *  com.facebook.business.cloudbridge.dataplane.processors.AhIntegrityPayloadBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhProhibitedSourceBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnverifiedEventBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedDataFilteringProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedEventNameBlockingProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil
 *  com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil_Factory
 *  com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.ModifyEventTimePipelineProcessor
 *  com.facebook.business.cloudbridge.dataplane.processors.RemoveInvalidFieldsPipelineProcessor
 *  com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkRoutes
 *  com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkUtil
 *  com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutes
 *  com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutesBuilder
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTEndpointHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupCreationHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupDeletionHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupUpdateHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersCreationHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersDeletionHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersUpdateHandler
 *  com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils
 *  com.facebook.business.cloudbridge.dataplane.sources.BrowserESTRuleGroupsTransformer
 *  com.facebook.business.cloudbridge.dataplane.sources.BrowserEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.BrowserIWLParametersTransformer
 *  com.facebook.business.cloudbridge.dataplane.sources.CapiEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.FileEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.sources.ImagePixelPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookGetHandler
 *  com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookPostHandler
 *  com.facebook.business.cloudbridge.dataplane.webhook.SGWWebhookEndpointHandler
 *  com.facebook.business.cloudbridge.dataplane.webhook.mapper.WebhookPayloadMapper
 *  com.facebook.business.cloudbridge.dataplane.webhook.sources.WebhookEventsPipelineSource
 *  com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookGetHandler
 *  com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookPostHandler
 *  com.facebook.business.cloudbridge.dataplane.whatsapp.sources.WhatsAppEventsPipelineSource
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
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.flags.impl.ConfigBasedCloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterDataService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.DatabaseProviders
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule
 *  com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule_ProvideCloudStorageFactoryFactory
 *  com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper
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
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule
 *  com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule_BuiltinSolutionsManagerFactory
 *  com.facebook.business.cloudbridge.infra.solutions.impl.db.DbBuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.impl.db.DbBuiltinSolutionsManager_Factory
 *  com.facebook.business.cloudbridge.jinja.Jinja
 *  com.facebook.business.cloudbridge.jinja.JinjaImpl_Factory
 *  com.facebook.business.cloudbridge.lock.LockService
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
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService
 *  com.facebook.business.cloudbridge.pipeline.source.ahPixel.MetaPixelConfigClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKConfigHelper
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkConfigMetaClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager
 *  com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper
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
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTask
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpMultiDestPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisClient
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisClient_Factory
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisPublisher
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceAudienceStorePublisherFactory
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceCustomHttpPublisherFactory
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.telemetry.AppInstrumentTelemetryPublisher
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProfilingTelemetryProcessor
 *  com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  com.facebook.business.cloudbridge.testEvent.TestEventService
 *  com.facebook.business.cloudbridge.testEvent.TestEventServiceImpl
 *  com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapServiceFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapServiceFactory_Impl
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapService_Factory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ClockFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterMetadataFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideLockServiceFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideMeterConfigFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideSessionFactoryFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideVertxFactory
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeApplication
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideBootstrapActionAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideChangelogWatcherFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigDaoFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideCoreAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideDataDestinationAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideDataSourceAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideHeadlessClientAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideSolutionsDataAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideTestEventConfigAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideTestEventTimerConfigAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideUserAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideUserAuthAccessPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideWhatsAppCtwaClidPatternsFactory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryDefaultFactory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryHttp2Factory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryInternalFactory
 *  com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebRequestScreenerFactory
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  com.facebook.business.pipeline.api.PipelineProcessor
 *  com.facebook.business.pipeline.api.PipelineSink
 *  com.facebook.business.pipeline.api.PipelineSource
 *  com.facebook.business.pipeline.api.PreProcessingPipelineObserver
 *  com.facebook.business.pltv.daos.impl.PltvDaoImpl
 *  com.facebook.business.pltv.daos.impl.PltvDaoImpl_Factory
 *  com.facebook.business.pltv.daos.impl.PltvServiceImpl
 *  com.facebook.business.pltv.daos.impl.PltvServiceImpl_Factory
 *  com.facebook.business.pltv.daos.interfaces.PltvDao
 *  com.facebook.business.pltv.daos.interfaces.PltvService
 *  com.facebook.business.storage.daos.impl.StorageTableCreatorImpl
 *  com.facebook.business.storage.daos.impl.StorageTableCreatorImpl_Factory
 *  com.facebook.business.storage.daos.interfaces.StorageTableCreator
 *  com.google.cloud.pubsub.v1.Publisher
 *  com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub
 *  com.meta.business.cloudbridge.dataplane.processors.PipelineServiceEventFilterProcessor
 *  com.meta.business.cloudbridge.pipeline.observers.MissingRequiredParameterObserver
 *  com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver
 *  com.meta.business.cloudbridge.pipeline.observers.PurchaseEventValidationObserver
 *  com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver
 *  com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver
 *  com.meta.business.cloudbridge.service.pipeline.ConversionsAPIMultiDestPublisher
 *  com.meta.business.cloudbridge.service.pipeline.ConversionsApiTestEventPublisher
 *  com.meta.business.cloudbridge.service.pipeline.PartnerAgentService
 *  com.meta.business.cloudbridge.service.pipeline.PartnerAgentService_Factory
 *  com.meta.business.cloudbridge.service.pipeline.PipelineServiceCAPIPublisherFactory
 *  com.meta.business.cloudbridge.service.pipeline.PipelineServiceCAPIPublisherFactory_Factory
 *  com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisher
 *  com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServiceCAPIPublisherFactory
 *  com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServiceCAPIPublisherFactory_Factory
 *  com.meta.business.cloudbridge.service.pipeline.SinkDataMapper
 *  com.meta.business.pipeline.core.PipelineDispatcherImpl
 *  com.meta.business.pipeline.core.PipelineDispatcherImpl_Factory
 *  com.meta.business.pipeline.core.PipelineService
 *  com.meta.business.ubaia.chat.ChatHandlerFactory
 *  com.meta.business.ubaia.chat.UnknownMessageHandler
 *  com.meta.business.ubaia.chat.ZendeskMessageHandler
 *  com.meta.business.ubaia.partners.GenericPartnerClient
 *  com.meta.business.ubaia.partners.MetaAIClient
 *  com.meta.business.ubaia.routes.OmniAiAgentEndpointHandler
 *  com.meta.business.ubaia.webhooks.ChatWebhookHandler
 *  com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.DoubleCheck
 *  dagger.internal.InstanceFactory
 *  dagger.internal.Preconditions
 *  io.fabric8.kubernetes.client.KubernetesClient
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.vertx.core.DeploymentOptions
 *  io.vertx.core.Verticle
 *  io.vertx.core.Vertx
 *  io.vertx.ext.web.Router
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 *  org.hibernate.SessionFactory
 *  software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClientBuilder
 *  software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient
 *  software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClientBuilder
 *  software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder
 *  software.amazon.awssdk.services.sqs.SqsAsyncClient
 *  software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.audience.daos.impl.AudienceDaoImpl;
import com.facebook.business.audience.daos.impl.AudienceDaoImpl_Factory;
import com.facebook.business.audience.daos.impl.AudienceRuleDaoImpl;
import com.facebook.business.audience.daos.impl.AudienceRuleDaoImpl_Factory;
import com.facebook.business.audience.daos.impl.AudienceTableMetadataDaoImpl;
import com.facebook.business.audience.daos.impl.AudienceTableMetadataDaoImpl_Factory;
import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceRuleDao;
import com.facebook.business.audience.daos.interfaces.AudienceTableMetadataDao;
import com.facebook.business.audience.infra.AudienceAggregator;
import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.AudienceFetcher;
import com.facebook.business.audience.infra.AudienceStreamManager;
import com.facebook.business.audience.infra.AudienceTableManager;
import com.facebook.business.audience.infra.CloudResourcesInfo;
import com.facebook.business.audience.infra.impl.AWSAudienceDatabase;
import com.facebook.business.audience.infra.impl.AWSAudienceDatabase_Factory;
import com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo;
import com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo_Factory;
import com.facebook.business.audience.infra.impl.AudienceAggregatorImpl;
import com.facebook.business.audience.infra.impl.AudienceAggregatorImpl_Factory;
import com.facebook.business.audience.infra.impl.AudienceFetcherImpl;
import com.facebook.business.audience.infra.impl.AudienceFetcherImpl_Factory;
import com.facebook.business.audience.infra.impl.AudienceInfraModule;
import com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvideAudienceAggregatorFactory;
import com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvideAudienceFetcherFactory;
import com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvideAudienceStreamManagerFactory;
import com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvideAudienceTableManagerFactory;
import com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvidesAudienceDatabaseFactory;
import com.facebook.business.audience.infra.impl.AudienceInfraModule_ProvidesCloudResourcesInfoFactory;
import com.facebook.business.audience.infra.impl.AudienceTableManagerImpl;
import com.facebook.business.audience.infra.impl.AudienceTableManagerImpl_Factory;
import com.facebook.business.audience.infra.impl.NoopAudienceDatabase;
import com.facebook.business.audience.infra.impl.NoopAudienceDatabase_Factory;
import com.facebook.business.audience.infra.impl.NoopCloudResourcesInfo_Factory;
import com.facebook.business.audience.managers.impls.AudienceConditionEvaluatorFactory_Factory;
import com.facebook.business.audience.managers.impls.AudienceDataManagerImpl;
import com.facebook.business.audience.managers.impls.AudienceDataManagerImpl_Factory;
import com.facebook.business.audience.managers.impls.AudienceIngestionHelper_Factory;
import com.facebook.business.audience.managers.impls.AudienceRuleManagerImpl;
import com.facebook.business.audience.managers.impls.AudienceRuleManagerImpl_Factory;
import com.facebook.business.audience.managers.impls.AudienceRuleMatcher;
import com.facebook.business.audience.managers.impls.AudienceRuleMatcher_Factory;
import com.facebook.business.audience.managers.interfaces.AudienceDataManager;
import com.facebook.business.audience.managers.interfaces.AudienceRuleManager;
import com.facebook.business.audience.mapping.AudienceDataObjectMapper_Factory;
import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.capig.extension.service.meters.MetersModule;
import com.facebook.business.capig.extension.service.meters.MetersModule_ProvideMetersFactory;
import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideConfigImageDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideDataDestinationDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideDataSourceDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvidePipelineDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantCacheWrapperFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideTenantDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideUserDbDaoFactory;
import com.facebook.business.cloudbridge.DbDaoModule_ProvideWhatsAppCtwaClidDbDaoFactory;
import com.facebook.business.cloudbridge.Firehose;
import com.facebook.business.cloudbridge.FirehoseImpl;
import com.facebook.business.cloudbridge.FirehoseImpl_Factory;
import com.facebook.business.cloudbridge.SchedulerTriggerHandler;
import com.facebook.business.cloudbridge.auth.usertoken.UserTokenManager;
import com.facebook.business.cloudbridge.auth.usertoken.impl.UserTokenManagerImpl;
import com.facebook.business.cloudbridge.auth.usertoken.impl.UserTokenManagerImpl_Factory;
import com.facebook.business.cloudbridge.aws.AwsInfraCoreModule;
import com.facebook.business.cloudbridge.aws.AwsInfraCoreModule_ProvideAWSCognitoClientFactory;
import com.facebook.business.cloudbridge.capig.controlplane.web.blockedEventTypes.CapigBlockedEventTypesHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics.EventMetricsHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSdkConfigHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryService;
import com.facebook.business.cloudbridge.capig.controlplane.web.scheduler.CapigSchedulerTriggerHandler;
import com.facebook.business.cloudbridge.capig.main.AppSdkDataPlaneRoutes;
import com.facebook.business.cloudbridge.capig.main.CapigBootstrap;
import com.facebook.business.cloudbridge.capig.main.CapigComponent;
import com.facebook.business.cloudbridge.capig.main.CapigHealthChecks;
import com.facebook.business.cloudbridge.capig.main.CapigHealthChecks_Factory;
import com.facebook.business.cloudbridge.capig.main.CapigHttpVerticle;
import com.facebook.business.cloudbridge.capig.main.CapigMainVerticle;
import com.facebook.business.cloudbridge.capig.main.DataplaneInternalMonitoringRoutes;
import com.facebook.business.cloudbridge.capig.main.DataplaneMonitoringRoutes;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopesModule_CoroutineScopesFactory;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreener;
import com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceRecordAccessPatternsImpl_Factory;
import com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatternsImpl_Factory;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatterns;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatternsImpl;
import com.facebook.business.cloudbridge.config.access.AudienceTableMetadataAccessPatternsImpl_Factory;
import com.facebook.business.cloudbridge.config.access.BootstrapActionAccessPatterns;
import com.facebook.business.cloudbridge.config.access.ConfigImageAccessPatterns;
import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.config.access.DataDestinationAccessPatterns;
import com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns;
import com.facebook.business.cloudbridge.config.access.HeadlessClientAccessPatterns;
import com.facebook.business.cloudbridge.config.access.PaginatedConfigRepository;
import com.facebook.business.cloudbridge.config.access.PipelineAccessPatterns;
import com.facebook.business.cloudbridge.config.access.SolutionsDataAccessPatterns;
import com.facebook.business.cloudbridge.config.access.TestEventConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.TestEventSessionConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.WhatsAppCtwaClidAccessPatterns;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl;
import com.facebook.business.cloudbridge.config.access.cache.ConfigImageDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.core.CoreAccessPatterns;
import com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl;
import com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.pipeline.PipelineAccessDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoCacheWrapperImpl_Factory;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.tenant.TenantAccessDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl;
import com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.access.user.UserAccessPatterns;
import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl;
import com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl_Factory;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures_Factory;
import com.facebook.business.cloudbridge.config.watch.ChangelogWatcher;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthHandlers;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule_ProvidesAccountManagementServiceFactory;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule_ProvidesHeadlessClientManagementServiceFactory;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.CSRFHandlerProvider;
import com.facebook.business.cloudbridge.controlplane.account.CSRFHandlerProvider_Factory;
import com.facebook.business.cloudbridge.controlplane.account.OpenApiRouteBuilder;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAccountManagementService_Factory;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService_Factory;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager_Factory;
import com.facebook.business.cloudbridge.controlplane.account.headless.ConfigHeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.headless.ConfigHeadlessClientManagementService_Factory;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RedirectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RejectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageCacheWrapper_Factory;
import com.facebook.business.cloudbridge.dao.cache.ConfigImageDao;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper_Factory;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper_Factory;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDao;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.pipeline.PipelineDbDaoCacheWrapper_Factory;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoCacheWrapperImpl_Factory;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDaoImpl_Factory;
import com.facebook.business.cloudbridge.dao.user.UserDbDao;
import com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao;
import com.facebook.business.cloudbridge.dataplane.AppInstrumentHandler;
import com.facebook.business.cloudbridge.dataplane.BrowserEventsHandler;
import com.facebook.business.cloudbridge.dataplane.CapiEventsRequestBodyHandler;
import com.facebook.business.cloudbridge.dataplane.CheckSgwPlatformHandler;
import com.facebook.business.cloudbridge.dataplane.CookieMiddlewareHandler;
import com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler;
import com.facebook.business.cloudbridge.dataplane.CrashMinidumpHandler;
import com.facebook.business.cloudbridge.dataplane.DataPlaneVerticle;
import com.facebook.business.cloudbridge.dataplane.DataSourceIdPathParamHandler;
import com.facebook.business.cloudbridge.dataplane.DataSourceIdPayloadParamHandler;
import com.facebook.business.cloudbridge.dataplane.DeferralLinkHandler;
import com.facebook.business.cloudbridge.dataplane.EventHandlerUtils;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.dataplane.ImagePixelRequestParamsHandler;
import com.facebook.business.cloudbridge.dataplane.QueueConsumerHandler;
import com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineEmitter;
import com.facebook.business.cloudbridge.dataplane.channels.KinesisPipelineImplTopic;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneComponent;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineDispatcherFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineServiceFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineServiceProcessorListFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineServiceSinksFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePipelineSourcesFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneModule_ProvidePreProcessingPipelineObserverListFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvideCloudWatchAsyncClientBuilderFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvideDynamoDbAsyncClientBuilderFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvideKinesisAsyncClientBuilderFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvidesKinesisMainPipelineEmitterFactory;
import com.facebook.business.cloudbridge.dataplane.daggers.KinesisModule_ProvidesKinesisMainPipelineTopicFactory;
import com.facebook.business.cloudbridge.dataplane.gatewaypixel.AHPixelFeatureFlagUtil;
import com.facebook.business.cloudbridge.dataplane.processors.AhIntegrityPayloadBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhProhibitedSourceBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnverifiedEventBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedDataFilteringProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedEventNameBlockingProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil_Factory;
import com.facebook.business.cloudbridge.dataplane.processors.CCRuleEvaluateProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.ModifyEventTimePipelineProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.RemoveInvalidFieldsPipelineProcessor;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkRoutes;
import com.facebook.business.cloudbridge.dataplane.routes.BrowserSdkUtil;
import com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutes;
import com.facebook.business.cloudbridge.dataplane.routes.DataPlaneRoutesBuilder;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTEndpointHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupCreationHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupDeletionHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserESTRuleGroupUpdateHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersCreationHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersDeletionHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.BrowserIWLParametersUpdateHandler;
import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserESTRuleGroupsTransformer;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserIWLParametersTransformer;
import com.facebook.business.cloudbridge.dataplane.sources.CapiEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.FileEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.sources.ImagePixelPipelineSource;
import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookGetHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookPostHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.SGWWebhookEndpointHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.mapper.WebhookPayloadMapper;
import com.facebook.business.cloudbridge.dataplane.webhook.sources.WebhookEventsPipelineSource;
import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookGetHandler;
import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookPostHandler;
import com.facebook.business.cloudbridge.dataplane.whatsapp.sources.WhatsAppEventsPipelineSource;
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
import com.facebook.business.cloudbridge.infra.core.impl.ClusterSecretServiceCacheWrapper;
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
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule_BuiltinSolutionsManagerFactory;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbBuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbBuiltinSolutionsManager_Factory;
import com.facebook.business.cloudbridge.jinja.Jinja;
import com.facebook.business.cloudbridge.jinja.JinjaImpl_Factory;
import com.facebook.business.cloudbridge.lock.LockService;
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
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelConfigSgwDbManager;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.AhPixelService;
import com.facebook.business.cloudbridge.pipeline.source.ahPixel.MetaPixelConfigClient;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKConfigHelper;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkConfigMetaClient;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import com.facebook.business.cloudbridge.pipeline.source.util.BlockedEventTypesHelper;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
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
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTask;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextHasher;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.AudienceStoreMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.CustomHttpMultiDestPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisClient;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisClient_Factory;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.KinesisPublisher;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceAudienceStorePublisherFactory;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.PipelineServiceCustomHttpPublisherFactory;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.telemetry.AppInstrumentTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor;
import com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor_Factory;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProfilingTelemetryProcessor;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProfilingTelemetryProcessor_Factory;
import com.facebook.business.cloudbridge.telemetry.pixel.PixelSdkProflingTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher_Factory;
import com.facebook.business.cloudbridge.testEvent.TestEventService;
import com.facebook.business.cloudbridge.testEvent.TestEventServiceImpl;
import com.facebook.business.cloudbridge.testEvent.TestEventServiceImpl_Factory;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapServiceFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapServiceFactory_Impl;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppBootstrapService_Factory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ClockFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideClusterMetadataFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideLockServiceFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideMeterConfigFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideSessionFactoryFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule_ProvideVertxFactory;
import com.facebook.business.cloudbridge.vertx.CloudbridgeApplication;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideBootstrapActionAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideChangelogWatcherFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigDaoFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideCoreAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideDataDestinationAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideDataSourceAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideHeadlessClientAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideSolutionsDataAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideTestEventConfigAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideTestEventTimerConfigAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideUserAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideUserAuthAccessPatternsFactory;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule_ProvideWhatsAppCtwaClidPatternsFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryDefaultFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryHttp2Factory;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebClientFactoryInternalFactory;
import com.facebook.business.cloudbridge.vertx.WebClientModule_ProvideWebRequestScreenerFactory;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import com.facebook.business.pipeline.api.PipelineProcessor;
import com.facebook.business.pipeline.api.PipelineSink;
import com.facebook.business.pipeline.api.PipelineSource;
import com.facebook.business.pipeline.api.PreProcessingPipelineObserver;
import com.facebook.business.pltv.daos.impl.PltvDaoImpl;
import com.facebook.business.pltv.daos.impl.PltvDaoImpl_Factory;
import com.facebook.business.pltv.daos.impl.PltvServiceImpl;
import com.facebook.business.pltv.daos.impl.PltvServiceImpl_Factory;
import com.facebook.business.pltv.daos.interfaces.PltvDao;
import com.facebook.business.pltv.daos.interfaces.PltvService;
import com.facebook.business.storage.daos.impl.StorageTableCreatorImpl;
import com.facebook.business.storage.daos.impl.StorageTableCreatorImpl_Factory;
import com.facebook.business.storage.daos.interfaces.StorageTableCreator;
import com.google.cloud.pubsub.v1.Publisher;
import com.google.cloud.pubsub.v1.stub.GrpcSubscriberStub;
import com.meta.business.cloudbridge.dataplane.processors.PipelineServiceEventFilterProcessor;
import com.meta.business.cloudbridge.pipeline.observers.MissingRequiredParameterObserver;
import com.meta.business.cloudbridge.pipeline.observers.PixelSdkProfilingDataObserver;
import com.meta.business.cloudbridge.pipeline.observers.PurchaseEventValidationObserver;
import com.meta.business.cloudbridge.pipeline.observers.SDKVersionUpdateObserver;
import com.meta.business.cloudbridge.pipeline.observers.TestEventsObserver;
import com.meta.business.cloudbridge.service.pipeline.ConversionsAPIMultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.ConversionsApiTestEventPublisher;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService;
import com.meta.business.cloudbridge.service.pipeline.PartnerAgentService_Factory;
import com.meta.business.cloudbridge.service.pipeline.PipelineServiceCAPIPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.PipelineServiceCAPIPublisherFactory_Factory;
import com.meta.business.cloudbridge.service.pipeline.PrivateConversionsAPIMultiDestPublisher;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServiceCAPIPublisherFactory;
import com.meta.business.cloudbridge.service.pipeline.PrivatePipelineServiceCAPIPublisherFactory_Factory;
import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import com.meta.business.pipeline.core.PipelineDispatcherImpl;
import com.meta.business.pipeline.core.PipelineDispatcherImpl_Factory;
import com.meta.business.pipeline.core.PipelineService;
import com.meta.business.ubaia.chat.ChatHandlerFactory;
import com.meta.business.ubaia.chat.UnknownMessageHandler;
import com.meta.business.ubaia.chat.ZendeskMessageHandler;
import com.meta.business.ubaia.partners.GenericPartnerClient;
import com.meta.business.ubaia.partners.MetaAIClient;
import com.meta.business.ubaia.routes.OmniAiAgentEndpointHandler;
import com.meta.business.ubaia.webhooks.ChatWebhookHandler;
import com.meta.business.ubaia.webhooks.PartnerDataWebhookHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.DoubleCheck;
import dagger.internal.InstanceFactory;
import dagger.internal.Preconditions;
import io.fabric8.kubernetes.client.KubernetesClient;
import io.micrometer.core.instrument.MeterRegistry;
import io.vertx.core.DeploymentOptions;
import io.vertx.core.Verticle;
import io.vertx.core.Vertx;
import io.vertx.ext.web.Router;
import io.vertx.ext.web.client.WebClient;
import java.time.Clock;
import java.util.List;
import javax.inject.Provider;
import org.hibernate.SessionFactory;
import software.amazon.awssdk.services.cloudwatch.CloudWatchAsyncClientBuilder;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;
import software.amazon.awssdk.services.dynamodb.DynamoDbAsyncClientBuilder;
import software.amazon.awssdk.services.kinesis.KinesisAsyncClientBuilder;
import software.amazon.awssdk.services.sqs.SqsAsyncClient;
import software.amazon.awssdk.services.sqs.batchmanager.SqsAsyncBatchManager;

@DaggerGenerated
public final class DaggerCapigComponent {
    private DaggerCapigComponent() {
    }

    public static CapigComponent.Builder builder() {
        return new Builder();
    }

    private static final class Builder
    implements CapigComponent.Builder {
        private CloudbridgeAppSupportModule cloudbridgeAppSupportModule;
        private String httpHost;
        private List<SchedulerTask> schedulerTasks;
        private Integer httpPort;
        private String appSecret;
        private DeploymentOptions pipelineDeploymentOptions;
        private String graphAPIURL;
        private String capiBasePublisherPath;
        private Boolean capiBasePublisherPathSslEnabled;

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
        public Builder httpHost(String httpHost) {
            this.httpHost = (String)Preconditions.checkNotNull((Object)httpHost);
            return this;
        }

        @Override
        public Builder schedulerTasks(List<SchedulerTask> schedulerTasks) {
            this.schedulerTasks = (List)Preconditions.checkNotNull(schedulerTasks);
            return this;
        }

        @Override
        public Builder httpPort(int httpPort) {
            this.httpPort = (Integer)Preconditions.checkNotNull((Object)httpPort);
            return this;
        }

        @Override
        public Builder appSecret(String secret) {
            this.appSecret = (String)Preconditions.checkNotNull((Object)secret);
            return this;
        }

        @Override
        public Builder pipelineDeploymentOptions(DeploymentOptions options) {
            this.pipelineDeploymentOptions = (DeploymentOptions)Preconditions.checkNotNull((Object)options);
            return this;
        }

        @Override
        public Builder graphAPIURL(String graphAPIURL) {
            this.graphAPIURL = (String)Preconditions.checkNotNull((Object)graphAPIURL);
            return this;
        }

        @Override
        public Builder capiBasePublisherPath(String capiBasePublisherPath) {
            this.capiBasePublisherPath = (String)Preconditions.checkNotNull((Object)capiBasePublisherPath);
            return this;
        }

        @Override
        public Builder capiBasePublisherPathSslEnabled(boolean capiBasePublisherPathSslEnabled) {
            this.capiBasePublisherPathSslEnabled = (Boolean)Preconditions.checkNotNull((Object)capiBasePublisherPathSslEnabled);
            return this;
        }

        @Override
        public CapigComponent build() {
            Preconditions.checkBuilderRequirement((Object)this.cloudbridgeAppSupportModule, CloudbridgeAppSupportModule.class);
            Preconditions.checkBuilderRequirement((Object)this.httpHost, String.class);
            Preconditions.checkBuilderRequirement(this.schedulerTasks, List.class);
            Preconditions.checkBuilderRequirement((Object)this.httpPort, Integer.class);
            Preconditions.checkBuilderRequirement((Object)this.appSecret, String.class);
            Preconditions.checkBuilderRequirement((Object)this.pipelineDeploymentOptions, DeploymentOptions.class);
            Preconditions.checkBuilderRequirement((Object)this.graphAPIURL, String.class);
            Preconditions.checkBuilderRequirement((Object)this.capiBasePublisherPath, String.class);
            Preconditions.checkBuilderRequirement((Object)this.capiBasePublisherPathSslEnabled, Boolean.class);
            return new CapigComponentImpl(this.cloudbridgeAppSupportModule, new CloudBridgeScopesModule(), new ConfigAccessPatternsModule(), new MeterRegistryModule(), new MetersModule(), new MeterModule(), new DbDaoModule(), new CountersModule(), new AccountAuthProviderModule(), new InfraCoreModule(), new AwsInfraCoreModule(), new SolutionsModule(), new WebClientModule(), new AudienceInfraModule(), new DomainManagementModule(), new QueueServiceModule(), new CloudStorageModule(), this.httpHost, this.schedulerTasks, this.httpPort, this.appSecret, this.pipelineDeploymentOptions, this.graphAPIURL, this.capiBasePublisherPath, this.capiBasePublisherPathSslEnabled);
        }
    }

    private static final class CapigComponentImpl
    implements CapigComponent {
        private final String httpHost;
        private final Integer httpPort;
        private final WebClientModule webClientModule;
        private final CloudBridgeScopesModule cloudBridgeScopesModule;
        private final InfraCoreModule infraCoreModule;
        private final List<SchedulerTask> schedulerTasks;
        private final String graphAPIURL;
        private final String appSecret;
        private final AccountAuthProviderModule accountAuthProviderModule;
        private final MetersModule metersModule;
        private final CloudStorageModule cloudStorageModule;
        private final QueueServiceModule queueServiceModule;
        private final CapigComponentImpl capigComponentImpl = this;
        private Provider<MeterConfig> provideMeterConfigProvider;
        private Provider<MeterOptionsProvider> provideMetricsOptionsProvider;
        private Provider<Vertx> provideVertxProvider;
        private Provider<ClusterMetadata> provideClusterMetadataProvider;
        private Provider<CloudBridgeScopes> coroutineScopesProvider;
        private Provider<ConfigRepository> provideConfigRepositoryProvider;
        private Provider<ConfigImageAccessPatterns> provideConfigImageAccessPatternsProvider;
        private Provider<MeterRegistry> provideMeterRegistryProvider;
        private Provider<Meters> provideMetersProvider;
        private Provider<CachingCloudbridgeMetricsMeters> cachingCloudbridgeMetricsMetersProvider;
        private Provider<LateBindingCloudbridgeMetricsEnabledChecker> lateBindingCloudbridgeMetricsEnabledCheckerProvider;
        private Provider<CloudbridgeMetricsImpl> cloudbridgeMetricsImplProvider;
        private Provider<ConfigImageDaoImpl> configImageDaoImplProvider;
        private Provider<Clock> clockProvider;
        private Provider<ChangelogWatcher> provideChangelogWatcherProvider;
        private Provider<ConfigImageDao> provideConfigImageDaoProvider;
        private Provider<CapigHealthChecks> capigHealthChecksProvider;
        private Provider<ConfigImageCacheWrapper> configImageCacheWrapperProvider;
        private Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoCacheWrapperProvider;
        private Provider<PipelineDbDaoCacheWrapper> pipelineDbDaoCacheWrapperProvider;
        private Provider<LiteInMemoryCounters> liteInMemoryCountersProvider;
        private Provider<InMemoryCounters> inMemoryCountersProvider;
        private Provider<Counters> provideCountersProvider;
        private Provider<SessionFactory> provideSessionFactoryProvider;
        private Provider<TenantAwareConfigDao> provideMariadbConfigDaoProvider;
        private Provider<CoreAccessPatterns> provideCoreAccessPatternsProvider;
        private Provider<TenantAwareConfigDao> provideAccessDbConfigDaoProvider;
        private Provider<DatabaseProviders> provideDatabaseProvider;
        private Provider<TenantAwareConfigDao> provideConfigDaoProvider;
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
        private Provider<ClusterDataService> provideClusterDataServiceProvider;
        private Provider<AWSClusterEncryptionService> aWSClusterEncryptionServiceProvider;
        private Provider<GCPClusterEncryptionService> gCPClusterEncryptionServiceProvider;
        private Provider<ClusterEncryptionService> provideClusterEncryptionServiceProvider;
        private Provider<DbClusterSecretService> dbClusterSecretServiceProvider;
        private Provider<TenantAccessDaoCacheWrapperImpl> tenantAccessDaoCacheWrapperImplProvider;
        private Provider<TenantDbDaoCacheWrapperImpl> tenantDbDaoCacheWrapperImplProvider;
        private Provider<TenantDbDaoCacheWrapper> provideTenantCacheWrapperProvider;
        private Provider<PaginatedConfigRepository> providePaginatedConfigRepositoryProvider;
        private Provider<PipelineAccessPatterns> providePipelineAccessPatternsProvider;
        private Provider<DataSourceAccessPatterns> provideDataSourceAccessPatternsProvider;
        private Provider<DataSourceAccessDaoImpl> dataSourceAccessDaoImplProvider;
        private Provider<DataSourceDbDao> provideDataSourceDbDaoProvider;
        private Provider<DataPlaneComponent.Builder> dataPlaneComponentBuilderProvider;
        private Provider<HeadlessClientAccessPatterns> provideHeadlessClientAccessPatternsProvider;
        private Provider<String> appSecretProvider;
        private Provider<ConfigHeadlessClientManagementService> configHeadlessClientManagementServiceProvider;
        private Provider<HeadlessClientManagementService> providesHeadlessClientManagementServiceProvider;
        private Provider<CognitoIdentityProviderClient> provideAWSCognitoClientProvider;
        private Provider<CognitoCredentialsManager> cognitoCredentialsManagerProvider;
        private Provider<UserAccessPatterns> provideUserAccessPatternsProvider;
        private Provider<UserAccessDaoImpl> userAccessDaoImplProvider;
        private Provider<UserDbDao> provideUserDbDaoProvider;
        private Provider<UserAuthAccessPatterns> provideUserAuthAccessPatternsProvider;
        private Provider<CognitoAccountManagementService> cognitoAccountManagementServiceProvider;
        private Provider<ConfigAccountManagementService> configAccountManagementServiceProvider;
        private Provider<CSRFHandlerProvider> cSRFHandlerProvider;
        private Provider<SolutionsDataAccessPatterns> provideSolutionsDataAccessPatternsProvider;
        private Provider<DbBuiltinSolutionsManager> dbBuiltinSolutionsManagerProvider;
        private Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
        private Provider<BootstrapActionAccessPatterns> provideBootstrapActionAccessPatternsProvider;
        private CloudbridgeAppBootstrapService_Factory cloudbridgeAppBootstrapServiceProvider;
        private Provider<CloudbridgeAppBootstrapServiceFactory> cloudbridgeAppBootstrapServiceFactoryProvider;
        private Provider<LockService> provideLockServiceProvider;
        private Provider<ConfigBasedCloudbridgeFlags> configBasedCloudbridgeFlagsProvider;
        private Provider<AudienceTableMetadataAccessPatternsImpl> audienceTableMetadataAccessPatternsImplProvider;
        private Provider<AudienceTableMetadataAccessPatterns> provideAudienceTableMetadataAccessPatternsProvider;
        private Provider<AudienceTableMetadataDaoImpl> audienceTableMetadataDaoImplProvider;
        private Provider<AudienceTableMetadataDao> provideAudienceTableMetadataDaoProvider;
        private Provider<AWSCloudResourcesInfo> aWSCloudResourcesInfoProvider;
        private Provider<AWSAudienceDatabase> aWSAudienceDatabaseProvider;
        private Provider<NoopAudienceDatabase> noopAudienceDatabaseProvider;
        private Provider<AudienceDatabase> providesAudienceDatabaseProvider;
        private Provider<AudienceTableManagerImpl> audienceTableManagerImplProvider;
        private Provider<AudienceTableManager> provideAudienceTableManagerProvider;
        private Provider<StorageTableCreatorImpl> storageTableCreatorImplProvider;
        private Provider<StorageTableCreator> provideStorageTableCreatorProvider;
        private Provider<PltvDaoImpl> pltvDaoImplProvider;
        private Provider<PltvDao> providePltvDaoProvider;
        private Provider<PltvServiceImpl> pltvServiceImplProvider;
        private Provider<PltvService> providePltvServiceProvider;
        private Provider<PipelineAccessDaoImpl> pipelineAccessDaoImplProvider;
        private Provider<PipelineDbDao> providePipelineDbDaoProvider;
        private Provider<DataDestinationAccessPatterns> provideDataDestinationAccessPatternsProvider;
        private Provider<DataDestinationDbDaoImpl> dataDestinationDbDaoImplProvider;
        private Provider<DataDestinationDbDao> provideDataDestinationDbDaoProvider;
        private Provider<WebRequestScreener> provideWebRequestScreenerProvider;
        private Provider<WebClientFactory> provideWebClientFactoryHttp2Provider;
        private Provider<WebClient> provideWebClientProvider;
        private Provider<TelemetryPublisher> telemetryPublisherProvider;
        private Provider<PixelSdkProfilingTelemetryProcessor> pixelSdkProfilingTelemetryProcessorProvider;
        private Provider<UserTokenManagerImpl> userTokenManagerImplProvider;
        private Provider<AppInstrumentTelemetryProcessor> appInstrumentTelemetryProcessorProvider;
        private Provider<WhatsAppCtwaClidAccessPatterns> provideWhatsAppCtwaClidPatternsProvider;
        private Provider<WhatsAppCtwaClidDbDaoImpl> whatsAppCtwaClidDbDaoImplProvider;
        private Provider<WhatsAppCtwaClidDbDao> provideWhatsAppCtwaClidDbDaoProvider;
        private Provider<Jinja> provideJinjaProvider;
        private Provider<TestEventSessionConfigAccessPatterns> provideTestEventTimerConfigAccessPatternsProvider;
        private Provider<TestEventConfigAccessPatterns> provideTestEventConfigAccessPatternsProvider;
        private Provider<TestEventServiceImpl> testEventServiceImplProvider;
        private Provider<TestEventService> provideTestEventServiceProvider;
        private Provider<Publisher> provideGcpPubSubPublisherProvider;
        private Provider<GrpcSubscriberStub> provideGcpPubSubSubscriberProvider;
        private Provider<GcpPubSubQueueService> gcpPubSubQueueServiceProvider;
        private Provider<SqsAsyncClient> provideAWSSqsAsyncClientProvider;
        private Provider<SqsAsyncBatchManager> provideAWSSqsAsyncBatchManagerProvider;
        private Provider<AwsSqsQueueService> awsSqsQueueServiceProvider;
        private Provider<NoOpQueueService> noOpQueueServiceProvider;
        private Provider<PartnerAgentService> partnerAgentServiceProvider;
        private Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoCacheWrapperProvider;
        private Provider<AHPConfigFeatures> aHPConfigFeaturesProvider;
        private Provider<QueueService> provideQueueServiceProvider;
        private Provider<String> capiBasePublisherPathProvider;
        private Provider<Boolean> capiBasePublisherPathSslEnabledProvider;
        private Provider<PipelineServiceCAPIPublisherFactory> pipelineServiceCAPIPublisherFactoryProvider;
        private Provider<AhintegrityProcessorUtil> ahintegrityProcessorUtilProvider;
        private Provider<PrivatePipelineServiceCAPIPublisherFactory> privatePipelineServiceCAPIPublisherFactoryProvider;
        private Provider<KinesisClient> kinesisClientProvider;
        private Provider<AudienceRecordAccessPatternsImpl> audienceRecordAccessPatternsImplProvider;
        private Provider<AudienceRecordAccessPatterns> provideAudienceRecordAccessPatternsProvider;
        private Provider<AudienceFetcherImpl> audienceFetcherImplProvider;
        private Provider<AudienceFetcher> provideAudienceFetcherProvider;
        private Provider<AudienceAggregatorImpl> audienceAggregatorImplProvider;
        private Provider<AudienceAggregator> provideAudienceAggregatorProvider;
        private Provider<AudienceRuleAccessPatternsImpl> audienceRuleAccessPatternsImplProvider;
        private Provider<AudienceRuleAccessPatterns> provideAudienceRuleAccessPatternsProvider;
        private Provider<AudienceRuleDaoImpl> audienceRuleDaoImplProvider;
        private Provider<AudienceRuleDao> provideAudienceRuleDaoProvider;
        private Provider<AudienceDaoImpl> audienceDaoImplProvider;
        private Provider<AudienceDao> provideAudienceDaoProvider;
        private Provider<AudienceRuleMatcher> audienceRuleMatcherProvider;
        private Provider<CloudResourcesInfo> providesCloudResourcesInfoProvider;
        private Provider<FirehoseImpl> firehoseImplProvider;
        private Provider<Firehose> provideFirehoseProvider;
        private Provider<AudienceStreamManager> provideAudienceStreamManagerProvider;
        private Provider<AudienceRuleManagerImpl> audienceRuleManagerImplProvider;
        private Provider<AudienceRuleManager> provideAudienceRuleManagerProvider;
        private Provider<AudienceDataManagerImpl> audienceDataManagerImplProvider;
        private Provider<AudienceDataManager> provideAudienceDataManagerProvider;

        private CapigComponentImpl(CloudbridgeAppSupportModule cloudbridgeAppSupportModuleParam, CloudBridgeScopesModule cloudBridgeScopesModuleParam, ConfigAccessPatternsModule configAccessPatternsModuleParam, MeterRegistryModule meterRegistryModuleParam, MetersModule metersModuleParam, MeterModule meterModuleParam, DbDaoModule dbDaoModuleParam, CountersModule countersModuleParam, AccountAuthProviderModule accountAuthProviderModuleParam, InfraCoreModule infraCoreModuleParam, AwsInfraCoreModule awsInfraCoreModuleParam, SolutionsModule solutionsModuleParam, WebClientModule webClientModuleParam, AudienceInfraModule audienceInfraModuleParam, DomainManagementModule domainManagementModuleParam, QueueServiceModule queueServiceModuleParam, CloudStorageModule cloudStorageModuleParam, String httpHostParam, List<SchedulerTask> schedulerTasksParam, Integer httpPortParam, String appSecretParam, DeploymentOptions pipelineDeploymentOptionsParam, String graphAPIURLParam, String capiBasePublisherPathParam, Boolean capiBasePublisherPathSslEnabledParam) {
            this.httpHost = httpHostParam;
            this.httpPort = httpPortParam;
            this.webClientModule = webClientModuleParam;
            this.cloudBridgeScopesModule = cloudBridgeScopesModuleParam;
            this.infraCoreModule = infraCoreModuleParam;
            this.schedulerTasks = schedulerTasksParam;
            this.graphAPIURL = graphAPIURLParam;
            this.appSecret = appSecretParam;
            this.accountAuthProviderModule = accountAuthProviderModuleParam;
            this.metersModule = metersModuleParam;
            this.cloudStorageModule = cloudStorageModuleParam;
            this.queueServiceModule = queueServiceModuleParam;
            this.initialize(cloudbridgeAppSupportModuleParam, cloudBridgeScopesModuleParam, configAccessPatternsModuleParam, meterRegistryModuleParam, metersModuleParam, meterModuleParam, dbDaoModuleParam, countersModuleParam, accountAuthProviderModuleParam, infraCoreModuleParam, awsInfraCoreModuleParam, solutionsModuleParam, webClientModuleParam, audienceInfraModuleParam, domainManagementModuleParam, queueServiceModuleParam, cloudStorageModuleParam, httpHostParam, schedulerTasksParam, httpPortParam, appSecretParam, pipelineDeploymentOptionsParam, graphAPIURLParam, capiBasePublisherPathParam, capiBasePublisherPathSslEnabledParam);
            this.initialize2(cloudbridgeAppSupportModuleParam, cloudBridgeScopesModuleParam, configAccessPatternsModuleParam, meterRegistryModuleParam, metersModuleParam, meterModuleParam, dbDaoModuleParam, countersModuleParam, accountAuthProviderModuleParam, infraCoreModuleParam, awsInfraCoreModuleParam, solutionsModuleParam, webClientModuleParam, audienceInfraModuleParam, domainManagementModuleParam, queueServiceModuleParam, cloudStorageModuleParam, httpHostParam, schedulerTasksParam, httpPortParam, appSecretParam, pipelineDeploymentOptionsParam, graphAPIURLParam, capiBasePublisherPathParam, capiBasePublisherPathSslEnabledParam);
        }

        private DataplaneMonitoringRoutes dataplaneMonitoringRoutes() {
            return new DataplaneMonitoringRoutes((ClusterMetadata)this.provideClusterMetadataProvider.get(), (CapigHealthChecks)this.capigHealthChecksProvider.get());
        }

        private BlockedEventTypesHelper blockedEventTypesHelper() {
            return new BlockedEventTypesHelper((PipelineDbDaoCacheWrapper)this.pipelineDbDaoCacheWrapperProvider.get());
        }

        private CapigBlockedEventTypesHandler capigBlockedEventTypesHandler() {
            return new CapigBlockedEventTypesHandler((DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoCacheWrapperProvider.get(), this.blockedEventTypesHelper());
        }

        private EventMetricsHandler eventMetricsHandler() {
            return new EventMetricsHandler((Counters)this.provideCountersProvider.get());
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

        private ProfileTelemetryService profileTelemetryService() {
            return new ProfileTelemetryService(this.telemetryPublisher(), (ClusterMetadata)this.provideClusterMetadataProvider.get());
        }

        private ProfileTelemetryHandler profileTelemetryHandler() {
            return new ProfileTelemetryHandler(this.profileTelemetryService(), (CloudbridgeFlags)this.configBasedCloudbridgeFlags());
        }

        private ClusterSecretService clusterSecretService() {
            return InfraCoreModule_ProvideClusterSecretServiceFactory.provideClusterSecretService((InfraCoreModule)this.infraCoreModule, this.dbClusterSecretServiceProvider);
        }

        private WebClientFactory namedWebClientFactory2() {
            return WebClientModule_ProvideWebClientFactoryInternalFactory.provideWebClientFactoryInternal((WebClientModule)this.webClientModule, (Vertx)((Vertx)this.provideVertxProvider.get()));
        }

        private SchedulerTriggerHandler schedulerTriggerHandler() {
            return new SchedulerTriggerHandler(this.clusterSecretService(), (ClusterDataService)this.provideClusterDataServiceProvider.get(), (ConfigDao)this.provideConfigDaoProvider.get(), this.namedWebClientFactory2());
        }

        private CapigSchedulerTriggerHandler capigSchedulerTriggerHandler() {
            return new CapigSchedulerTriggerHandler(this.schedulerTriggerHandler(), this.schedulerTasks);
        }

        private DataplaneInternalMonitoringRoutes dataplaneInternalMonitoringRoutes() {
            return new DataplaneInternalMonitoringRoutes(this.eventMetricsHandler(), this.profileTelemetryHandler(), this.capigSchedulerTriggerHandler(), this.schedulerTasks);
        }

        private CloudbridgeMetricsImpl cloudbridgeMetricsImpl() {
            return new CloudbridgeMetricsImpl((CachingCloudbridgeMetricsMeters)this.cachingCloudbridgeMetricsMetersProvider.get(), (CloudbridgeMetricsEnabledChecker)this.lateBindingCloudbridgeMetricsEnabledCheckerProvider.get());
        }

        private DataSourceIdHelper dataSourceIdHelper() {
            return new DataSourceIdHelper((TenantDbDaoCacheWrapper)this.provideTenantCacheWrapperProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoCacheWrapperProvider.get(), (CloudbridgeMetrics)this.cloudbridgeMetricsImpl());
        }

        private AppConfigMetaClient appConfigMetaClient() {
            return new AppConfigMetaClient(this.webClient(), this.graphAPIURL);
        }

        private AhSdkConfigMetaClient ahSdkConfigMetaClient() {
            return new AhSdkConfigMetaClient(this.webClient(), this.graphAPIURL);
        }

        private AHSDKConfigHelper aHSDKConfigHelper() {
            return new AHSDKConfigHelper(this.appConfigMetaClient(), this.ahSdkConfigMetaClient());
        }

        private AhSdkService ahSdkService() {
            return new AhSdkService((DataSourceDbDao)this.provideDataSourceDbDaoProvider.get(), this.aHSDKConfigHelper());
        }

        private AHPConfigFeatures aHPConfigFeatures() {
            return new AHPConfigFeatures((ConfigDao)this.provideConfigDaoProvider.get(), (CloudbridgeFlags)this.configBasedCloudbridgeFlags(), (ClusterMetadata)this.provideClusterMetadataProvider.get());
        }

        private AhSdkApiVersioningHelper ahSdkApiVersioningHelper() {
            return new AhSdkApiVersioningHelper((Counters)this.provideCountersProvider.get());
        }

        private AppSdkConfigHandler appSdkConfigHandler() {
            return new AppSdkConfigHandler(this.dataSourceIdHelper(), this.ahSdkService(), (DomainHelper)this.provideDomainHelperProvider.get(), (CloudbridgeFlags)this.configBasedCloudbridgeFlags(), (ConfigAccessor)this.provideConfigDaoProvider.get(), this.aHPConfigFeatures(), this.ahSdkApiVersioningHelper(), (TenantDbDao)this.provideTenantDbDaoProvider.get());
        }

        private AppSdkDataPlaneRoutes appSdkDataPlaneRoutes() {
            return new AppSdkDataPlaneRoutes(this.appSdkConfigHandler());
        }

        private DataPlaneRoutesBuilder dataPlaneRoutesBuilder() {
            return new DataPlaneRoutesBuilder(this.dataPlaneComponentBuilderProvider);
        }

        private RejectingPartnerConsentHandler rejectingPartnerConsentHandler() {
            return new RejectingPartnerConsentHandler((ConfigAccessor)this.provideConfigDaoProvider.get(), (ClusterMetadata)this.provideClusterMetadataProvider.get(), this.aHPConfigFeatures());
        }

        private AccountManagementService accountManagementService() {
            return AccountAuthProviderModule_ProvidesAccountManagementServiceFactory.providesAccountManagementService((AccountAuthProviderModule)this.accountAuthProviderModule, (ClusterMetadata)((ClusterMetadata)this.provideClusterMetadataProvider.get()), this.cognitoAccountManagementServiceProvider, this.configAccountManagementServiceProvider);
        }

        private AuthzEngine authzEngine() {
            return new AuthzEngine(this.accountManagementService(), (HeadlessClientManagementService)this.providesHeadlessClientManagementServiceProvider.get());
        }

        private RedirectingPartnerConsentHandler redirectingPartnerConsentHandler() {
            return new RedirectingPartnerConsentHandler((ConfigDao)this.provideConfigDaoProvider.get(), this.authzEngine(), this.aHPConfigFeatures());
        }

        private AccountAuthHandlers accountAuthHandlers() {
            return new AccountAuthHandlers((Vertx)this.provideVertxProvider.get(), this.appSecret, (ClusterMetadata)this.provideClusterMetadataProvider.get(), (HeadlessClientManagementService)this.providesHeadlessClientManagementServiceProvider.get(), this.rejectingPartnerConsentHandler(), this.redirectingPartnerConsentHandler(), this.authzEngine(), (ConfigDao)this.provideConfigDaoProvider.get(), this.aHPConfigFeatures(), this.clusterSecretService(), (CSRFHandlerProvider)this.cSRFHandlerProvider.get(), (ClusterDataService)this.provideClusterDataServiceProvider.get());
        }

        private OpenApiRouteBuilder openApiRouteBuilder() {
            return new OpenApiRouteBuilder((Vertx)this.provideVertxProvider.get(), this.accountAuthHandlers());
        }

        private CapigHttpVerticle capigHttpVerticle() {
            return new CapigHttpVerticle(this.httpHost, this.httpPort, this.dataplaneMonitoringRoutes(), this.capigBlockedEventTypesHandler(), this.dataplaneInternalMonitoringRoutes(), this.appSdkDataPlaneRoutes(), this.dataPlaneRoutesBuilder(), this.cloudBridgeScopes(), (DomainHelper)this.provideDomainHelperProvider.get(), (CloudbridgeMetrics)this.cloudbridgeMetricsImpl(), this.openApiRouteBuilder(), (ClusterMetadata)this.provideClusterMetadataProvider.get());
        }

        private CapigMainVerticle capigMainVerticle() {
            return new CapigMainVerticle(this.capigHttpVerticle(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (ClusterMetadata)this.provideClusterMetadataProvider.get());
        }

        private CloudbridgeMetricsImplBootstrapper cloudbridgeMetricsImplBootstrapper() {
            return new CloudbridgeMetricsImplBootstrapper((LateBindingCloudbridgeMetricsEnabledChecker)this.lateBindingCloudbridgeMetricsEnabledCheckerProvider.get(), (ConfigAccessor)this.provideConfigDaoProvider.get(), this.cloudBridgeScopes());
        }

        private CloudbridgeLogLevelVerticle cloudbridgeLogLevelVerticle() {
            return new CloudbridgeLogLevelVerticle((CloudbridgeFlags)this.configBasedCloudbridgeFlags());
        }

        private Meters meters() {
            return MetersModule_ProvideMetersFactory.provideMeters((MetersModule)this.metersModule, (MeterRegistry)((MeterRegistry)this.provideMeterRegistryProvider.get()));
        }

        private CloudStorageServiceFactory cloudStorageServiceFactory() {
            return CloudStorageModule_ProvideCloudStorageFactoryFactory.provideCloudStorageFactory((CloudStorageModule)this.cloudStorageModule, (ClusterMetadata)((ClusterMetadata)this.provideClusterMetadataProvider.get()));
        }

        private WebClientFactory namedWebClientFactory3() {
            return WebClientModule_ProvideWebClientFactoryDefaultFactory.provideWebClientFactoryDefault((WebClientModule)this.webClientModule, (Vertx)((Vertx)this.provideVertxProvider.get()), (WebRequestScreener)this.webRequestScreener());
        }

        private ClusterEncryptionService clusterEncryptionService() {
            return InfraCoreModule_ProvideClusterEncryptionServiceFactory.provideClusterEncryptionService((InfraCoreModule)this.infraCoreModule, (ClusterMetadata)((ClusterMetadata)this.provideClusterMetadataProvider.get()), this.aWSClusterEncryptionServiceProvider, this.gCPClusterEncryptionServiceProvider);
        }

        private PartnerAgentService partnerAgentService() {
            return new PartnerAgentService((TenantAwareConfigAccessor)this.provideConfigDaoProvider.get(), (ClusterMetadata)this.provideClusterMetadataProvider.get());
        }

        private void initialize(CloudbridgeAppSupportModule cloudbridgeAppSupportModuleParam, CloudBridgeScopesModule cloudBridgeScopesModuleParam, ConfigAccessPatternsModule configAccessPatternsModuleParam, MeterRegistryModule meterRegistryModuleParam, MetersModule metersModuleParam, MeterModule meterModuleParam, DbDaoModule dbDaoModuleParam, CountersModule countersModuleParam, AccountAuthProviderModule accountAuthProviderModuleParam, InfraCoreModule infraCoreModuleParam, AwsInfraCoreModule awsInfraCoreModuleParam, SolutionsModule solutionsModuleParam, WebClientModule webClientModuleParam, AudienceInfraModule audienceInfraModuleParam, DomainManagementModule domainManagementModuleParam, QueueServiceModule queueServiceModuleParam, CloudStorageModule cloudStorageModuleParam, String httpHostParam, List<SchedulerTask> schedulerTasksParam, Integer httpPortParam, String appSecretParam, DeploymentOptions pipelineDeploymentOptionsParam, String graphAPIURLParam, String capiBasePublisherPathParam, Boolean capiBasePublisherPathSslEnabledParam) {
            this.provideMeterConfigProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideMeterConfigFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideMetricsOptionsProvider = MeterModule_ProvideMetricsOptionsFactory.create((MeterModule)meterModuleParam, (Provider)PromethuesMetricsOptions_Factory.create(), (Provider)SimpleMetricsOptions_Factory.create(), (Provider)OtlpMetricsOptions_Factory.create(), this.provideMeterConfigProvider);
            this.provideVertxProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideVertxFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam, this.provideMetricsOptionsProvider, this.provideMeterConfigProvider));
            this.provideClusterMetadataProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideClusterMetadataFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.coroutineScopesProvider = CloudBridgeScopesModule_CoroutineScopesFactory.create((CloudBridgeScopesModule)cloudBridgeScopesModuleParam, this.provideVertxProvider);
            this.provideConfigRepositoryProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideConfigRepositoryFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideConfigImageAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideConfigImageAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.provideMeterRegistryProvider = DoubleCheck.provider((Provider)MeterRegistryModule_ProvideMeterRegistryFactory.create((MeterRegistryModule)meterRegistryModuleParam, this.provideMetricsOptionsProvider, this.provideMeterConfigProvider));
            this.provideMetersProvider = MetersModule_ProvideMetersFactory.create((MetersModule)metersModuleParam, this.provideMeterRegistryProvider);
            this.cachingCloudbridgeMetricsMetersProvider = DoubleCheck.provider((Provider)CachingCloudbridgeMetricsMeters_Factory.create(this.provideMetersProvider));
            this.lateBindingCloudbridgeMetricsEnabledCheckerProvider = DoubleCheck.provider((Provider)LateBindingCloudbridgeMetricsEnabledChecker_Factory.create());
            this.cloudbridgeMetricsImplProvider = CloudbridgeMetricsImpl_Factory.create(this.cachingCloudbridgeMetricsMetersProvider, this.lateBindingCloudbridgeMetricsEnabledCheckerProvider);
            this.configImageDaoImplProvider = DoubleCheck.provider((Provider)ConfigImageDaoImpl_Factory.create(this.provideConfigImageAccessPatternsProvider, this.cloudbridgeMetricsImplProvider, this.coroutineScopesProvider));
            this.clockProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ClockFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideChangelogWatcherProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideChangelogWatcherFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideVertxProvider, this.clockProvider, this.provideConfigRepositoryProvider, this.cloudbridgeMetricsImplProvider));
            this.provideConfigImageDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideConfigImageDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.configImageDaoImplProvider, this.coroutineScopesProvider, this.provideChangelogWatcherProvider));
            this.capigHealthChecksProvider = DoubleCheck.provider((Provider)CapigHealthChecks_Factory.create(this.provideVertxProvider, this.provideClusterMetadataProvider, this.coroutineScopesProvider, this.provideConfigImageDaoProvider));
            this.configImageCacheWrapperProvider = DoubleCheck.provider((Provider)ConfigImageCacheWrapper_Factory.create(this.provideConfigImageDaoProvider));
            this.dataSourceDbDaoCacheWrapperProvider = DoubleCheck.provider((Provider)DataSourceDbDaoCacheWrapper_Factory.create(this.configImageCacheWrapperProvider));
            this.pipelineDbDaoCacheWrapperProvider = DoubleCheck.provider((Provider)PipelineDbDaoCacheWrapper_Factory.create(this.configImageCacheWrapperProvider));
            this.liteInMemoryCountersProvider = LiteInMemoryCounters_Factory.create(this.provideMetersProvider);
            this.inMemoryCountersProvider = InMemoryCounters_Factory.create(this.provideMetersProvider);
            this.provideCountersProvider = DoubleCheck.provider((Provider)CountersModule_ProvideCountersFactory.create((CountersModule)countersModuleParam, this.liteInMemoryCountersProvider, this.inMemoryCountersProvider, this.provideClusterMetadataProvider));
            this.provideSessionFactoryProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideSessionFactoryFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideMariadbConfigDaoProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideVertxProvider, this.provideSessionFactoryProvider));
            this.provideCoreAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideCoreAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.provideAccessDbConfigDaoProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideAccessDbConfigDaoFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideCoreAccessPatternsProvider, this.provideChangelogWatcherProvider, this.coroutineScopesProvider));
            this.provideDatabaseProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideDatabaseProviderFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.provideConfigDaoProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideConfigDaoFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideMariadbConfigDaoProvider, this.provideAccessDbConfigDaoProvider, this.provideDatabaseProvider));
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
            this.provideClusterDataServiceProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideClusterDataServiceFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.aWSClusterEncryptionServiceProvider = AWSClusterEncryptionService_Factory.create(this.provideClusterMetadataProvider);
            this.gCPClusterEncryptionServiceProvider = GCPClusterEncryptionService_Factory.create(this.provideClusterMetadataProvider);
            this.provideClusterEncryptionServiceProvider = InfraCoreModule_ProvideClusterEncryptionServiceFactory.create((InfraCoreModule)infraCoreModuleParam, this.provideClusterMetadataProvider, this.aWSClusterEncryptionServiceProvider, this.gCPClusterEncryptionServiceProvider);
            this.dbClusterSecretServiceProvider = DbClusterSecretService_Factory.create(this.provideClusterDataServiceProvider, this.provideClusterEncryptionServiceProvider);
            this.tenantAccessDaoCacheWrapperImplProvider = DoubleCheck.provider((Provider)TenantAccessDaoCacheWrapperImpl_Factory.create(this.provideTenantDbDaoProvider));
            this.tenantDbDaoCacheWrapperImplProvider = DoubleCheck.provider((Provider)TenantDbDaoCacheWrapperImpl_Factory.create(this.provideTenantDbDaoProvider));
            this.provideTenantCacheWrapperProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideTenantCacheWrapperFactory.create((DbDaoModule)dbDaoModuleParam, this.tenantAccessDaoCacheWrapperImplProvider, this.tenantDbDaoCacheWrapperImplProvider, this.provideDatabaseProvider, this.provideChangelogWatcherProvider, this.coroutineScopesProvider));
            this.providePaginatedConfigRepositoryProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvidePaginatedConfigRepositoryFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.providePipelineAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvidePipelineAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.providePaginatedConfigRepositoryProvider));
            this.provideDataSourceAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideDataSourceAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.providePaginatedConfigRepositoryProvider, this.providePipelineAccessPatternsProvider));
            this.dataSourceAccessDaoImplProvider = DataSourceAccessDaoImpl_Factory.create(this.provideDataSourceAccessPatternsProvider);
            this.provideDataSourceDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideDataSourceDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.dataSourceAccessDaoImplProvider));
            this.dataPlaneComponentBuilderProvider = new Provider<DataPlaneComponent.Builder>(){

                public DataPlaneComponent.Builder get() {
                    return new DataPlaneComponentBuilder(capigComponentImpl);
                }
            };
            this.provideHeadlessClientAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideHeadlessClientAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.appSecretProvider = InstanceFactory.create((Object)appSecretParam);
            this.configHeadlessClientManagementServiceProvider = DoubleCheck.provider((Provider)ConfigHeadlessClientManagementService_Factory.create(this.provideVertxProvider, this.provideHeadlessClientAccessPatternsProvider, this.appSecretProvider));
            this.providesHeadlessClientManagementServiceProvider = DoubleCheck.provider((Provider)AccountAuthProviderModule_ProvidesHeadlessClientManagementServiceFactory.create((AccountAuthProviderModule)accountAuthProviderModuleParam, this.configHeadlessClientManagementServiceProvider));
            this.provideAWSCognitoClientProvider = DoubleCheck.provider((Provider)AwsInfraCoreModule_ProvideAWSCognitoClientFactory.create((AwsInfraCoreModule)awsInfraCoreModuleParam, this.provideClusterMetadataProvider));
            this.cognitoCredentialsManagerProvider = CognitoCredentialsManager_Factory.create(this.provideClusterDataServiceProvider);
            this.provideUserAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideUserAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.userAccessDaoImplProvider = UserAccessDaoImpl_Factory.create(this.provideUserAccessPatternsProvider, this.cloudbridgeMetricsImplProvider, this.coroutineScopesProvider);
            this.provideUserDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideUserDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.userAccessDaoImplProvider));
            this.provideUserAuthAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideUserAuthAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.cognitoAccountManagementServiceProvider = DoubleCheck.provider((Provider)CognitoAccountManagementService_Factory.create(this.provideAWSCognitoClientProvider, this.cognitoCredentialsManagerProvider, this.provideUserDbDaoProvider, this.provideUserAuthAccessPatternsProvider));
            this.configAccountManagementServiceProvider = ConfigAccountManagementService_Factory.create(this.provideUserAuthAccessPatternsProvider, this.provideUserDbDaoProvider);
            this.cSRFHandlerProvider = DoubleCheck.provider((Provider)CSRFHandlerProvider_Factory.create(this.provideVertxProvider, this.appSecretProvider));
            this.provideSolutionsDataAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideSolutionsDataAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.dbBuiltinSolutionsManagerProvider = DbBuiltinSolutionsManager_Factory.create(this.provideSolutionsDataAccessPatternsProvider);
            this.builtinSolutionsManagerProvider = DoubleCheck.provider((Provider)SolutionsModule_BuiltinSolutionsManagerFactory.create((SolutionsModule)solutionsModuleParam, this.dbBuiltinSolutionsManagerProvider));
            this.provideBootstrapActionAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideBootstrapActionAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.cloudbridgeAppBootstrapServiceProvider = CloudbridgeAppBootstrapService_Factory.create(this.provideBootstrapActionAccessPatternsProvider);
            this.cloudbridgeAppBootstrapServiceFactoryProvider = CloudbridgeAppBootstrapServiceFactory_Impl.create((CloudbridgeAppBootstrapService_Factory)this.cloudbridgeAppBootstrapServiceProvider);
            this.provideLockServiceProvider = DoubleCheck.provider((Provider)CloudbridgeAppSupportModule_ProvideLockServiceFactory.create((CloudbridgeAppSupportModule)cloudbridgeAppSupportModuleParam));
            this.configBasedCloudbridgeFlagsProvider = ConfigBasedCloudbridgeFlags_Factory.create(this.provideConfigDaoProvider, this.coroutineScopesProvider);
            this.audienceTableMetadataAccessPatternsImplProvider = AudienceTableMetadataAccessPatternsImpl_Factory.create(this.provideConfigRepositoryProvider);
            this.provideAudienceTableMetadataAccessPatternsProvider = DoubleCheck.provider(this.audienceTableMetadataAccessPatternsImplProvider);
            this.audienceTableMetadataDaoImplProvider = AudienceTableMetadataDaoImpl_Factory.create(this.provideAudienceTableMetadataAccessPatternsProvider);
            this.provideAudienceTableMetadataDaoProvider = DoubleCheck.provider(this.audienceTableMetadataDaoImplProvider);
            this.aWSCloudResourcesInfoProvider = AWSCloudResourcesInfo_Factory.create(this.provideClusterMetadataProvider);
            this.aWSAudienceDatabaseProvider = AWSAudienceDatabase_Factory.create(this.aWSCloudResourcesInfoProvider, this.provideClusterMetadataProvider);
            this.noopAudienceDatabaseProvider = NoopAudienceDatabase_Factory.create(this.provideClusterMetadataProvider);
            this.providesAudienceDatabaseProvider = DoubleCheck.provider((Provider)AudienceInfraModule_ProvidesAudienceDatabaseFactory.create((AudienceInfraModule)audienceInfraModuleParam, this.aWSAudienceDatabaseProvider, this.noopAudienceDatabaseProvider, this.provideClusterMetadataProvider));
            this.audienceTableManagerImplProvider = AudienceTableManagerImpl_Factory.create(this.providesAudienceDatabaseProvider);
            this.provideAudienceTableManagerProvider = DoubleCheck.provider((Provider)AudienceInfraModule_ProvideAudienceTableManagerFactory.create((AudienceInfraModule)audienceInfraModuleParam, this.audienceTableManagerImplProvider));
            this.storageTableCreatorImplProvider = StorageTableCreatorImpl_Factory.create(this.provideAudienceTableMetadataDaoProvider, this.provideAudienceTableManagerProvider, this.provideClusterMetadataProvider, this.providesAudienceDatabaseProvider);
            this.provideStorageTableCreatorProvider = DoubleCheck.provider(this.storageTableCreatorImplProvider);
            this.pltvDaoImplProvider = PltvDaoImpl_Factory.create(this.providesAudienceDatabaseProvider);
            this.providePltvDaoProvider = DoubleCheck.provider(this.pltvDaoImplProvider);
            this.pltvServiceImplProvider = PltvServiceImpl_Factory.create(this.provideStorageTableCreatorProvider, this.providePltvDaoProvider);
            this.providePltvServiceProvider = DoubleCheck.provider(this.pltvServiceImplProvider);
            this.pipelineAccessDaoImplProvider = PipelineAccessDaoImpl_Factory.create(this.providePipelineAccessPatternsProvider);
            this.providePipelineDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvidePipelineDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.pipelineAccessDaoImplProvider));
            this.provideDataDestinationAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideDataDestinationAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.providePaginatedConfigRepositoryProvider, this.providePipelineAccessPatternsProvider));
            this.dataDestinationDbDaoImplProvider = DataDestinationDbDaoImpl_Factory.create(this.provideDataDestinationAccessPatternsProvider);
            this.provideDataDestinationDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideDataDestinationDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.dataDestinationDbDaoImplProvider));
            this.provideWebRequestScreenerProvider = WebClientModule_ProvideWebRequestScreenerFactory.create((WebClientModule)webClientModuleParam, this.configBasedCloudbridgeFlagsProvider, this.coroutineScopesProvider, this.provideClusterMetadataProvider);
        }

        private void initialize2(CloudbridgeAppSupportModule cloudbridgeAppSupportModuleParam, CloudBridgeScopesModule cloudBridgeScopesModuleParam, ConfigAccessPatternsModule configAccessPatternsModuleParam, MeterRegistryModule meterRegistryModuleParam, MetersModule metersModuleParam, MeterModule meterModuleParam, DbDaoModule dbDaoModuleParam, CountersModule countersModuleParam, AccountAuthProviderModule accountAuthProviderModuleParam, InfraCoreModule infraCoreModuleParam, AwsInfraCoreModule awsInfraCoreModuleParam, SolutionsModule solutionsModuleParam, WebClientModule webClientModuleParam, AudienceInfraModule audienceInfraModuleParam, DomainManagementModule domainManagementModuleParam, QueueServiceModule queueServiceModuleParam, CloudStorageModule cloudStorageModuleParam, String httpHostParam, List<SchedulerTask> schedulerTasksParam, Integer httpPortParam, String appSecretParam, DeploymentOptions pipelineDeploymentOptionsParam, String graphAPIURLParam, String capiBasePublisherPathParam, Boolean capiBasePublisherPathSslEnabledParam) {
            this.provideWebClientFactoryHttp2Provider = WebClientModule_ProvideWebClientFactoryHttp2Factory.create((WebClientModule)webClientModuleParam, this.provideVertxProvider, this.provideWebRequestScreenerProvider);
            this.provideWebClientProvider = WebClientModule_ProvideWebClientFactory.create((WebClientModule)webClientModuleParam, this.provideWebClientFactoryHttp2Provider);
            this.telemetryPublisherProvider = TelemetryPublisher_Factory.create(this.provideWebClientProvider, this.provideConfigDaoProvider, this.provideClusterMetadataProvider, this.provideDomainHelperProvider, this.coroutineScopesProvider);
            this.pixelSdkProfilingTelemetryProcessorProvider = DoubleCheck.provider((Provider)PixelSdkProfilingTelemetryProcessor_Factory.create(this.coroutineScopesProvider, this.telemetryPublisherProvider, this.clockProvider));
            this.userTokenManagerImplProvider = DoubleCheck.provider((Provider)UserTokenManagerImpl_Factory.create(this.provideVertxProvider, this.appSecretProvider));
            this.appInstrumentTelemetryProcessorProvider = DoubleCheck.provider((Provider)AppInstrumentTelemetryProcessor_Factory.create(this.coroutineScopesProvider, this.telemetryPublisherProvider, this.provideConfigDaoProvider, this.dataSourceDbDaoCacheWrapperProvider, this.provideClusterMetadataProvider, this.clockProvider));
            this.provideWhatsAppCtwaClidPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideWhatsAppCtwaClidPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.whatsAppCtwaClidDbDaoImplProvider = WhatsAppCtwaClidDbDaoImpl_Factory.create(this.provideWhatsAppCtwaClidPatternsProvider);
            this.provideWhatsAppCtwaClidDbDaoProvider = DoubleCheck.provider((Provider)DbDaoModule_ProvideWhatsAppCtwaClidDbDaoFactory.create((DbDaoModule)dbDaoModuleParam, this.whatsAppCtwaClidDbDaoImplProvider));
            this.provideJinjaProvider = DoubleCheck.provider((Provider)JinjaImpl_Factory.create());
            this.provideTestEventTimerConfigAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideTestEventTimerConfigAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.provideTestEventConfigAccessPatternsProvider = DoubleCheck.provider((Provider)ConfigAccessPatternsModule_ProvideTestEventConfigAccessPatternsFactory.create((ConfigAccessPatternsModule)configAccessPatternsModuleParam, this.provideConfigRepositoryProvider));
            this.testEventServiceImplProvider = TestEventServiceImpl_Factory.create(this.provideTestEventTimerConfigAccessPatternsProvider, this.provideTestEventConfigAccessPatternsProvider, this.cloudbridgeMetricsImplProvider);
            this.provideTestEventServiceProvider = DoubleCheck.provider(this.testEventServiceImplProvider);
            this.provideGcpPubSubPublisherProvider = QueueServiceModule_ProvideGcpPubSubPublisherFactory.create((QueueServiceModule)queueServiceModuleParam, this.provideClusterMetadataProvider);
            this.provideGcpPubSubSubscriberProvider = QueueServiceModule_ProvideGcpPubSubSubscriberFactory.create((QueueServiceModule)queueServiceModuleParam);
            this.gcpPubSubQueueServiceProvider = DoubleCheck.provider((Provider)GcpPubSubQueueService_Factory.create(this.provideConfigDaoProvider, this.provideClusterMetadataProvider, this.provideGcpPubSubPublisherProvider, this.provideCountersProvider, this.provideGcpPubSubSubscriberProvider));
            this.provideAWSSqsAsyncClientProvider = QueueServiceModule_ProvideAWSSqsAsyncClientFactory.create((QueueServiceModule)queueServiceModuleParam, this.provideClusterMetadataProvider);
            this.provideAWSSqsAsyncBatchManagerProvider = QueueServiceModule_ProvideAWSSqsAsyncBatchManagerFactory.create((QueueServiceModule)queueServiceModuleParam, this.provideAWSSqsAsyncClientProvider);
            this.awsSqsQueueServiceProvider = DoubleCheck.provider((Provider)AwsSqsQueueService_Factory.create(this.provideClusterMetadataProvider, this.provideAWSSqsAsyncClientProvider, this.provideAWSSqsAsyncBatchManagerProvider, this.provideCountersProvider, this.coroutineScopesProvider));
            this.noOpQueueServiceProvider = DoubleCheck.provider((Provider)NoOpQueueService_Factory.create());
            this.partnerAgentServiceProvider = PartnerAgentService_Factory.create(this.provideConfigDaoProvider, this.provideClusterMetadataProvider);
            this.dataDestinationDbDaoCacheWrapperProvider = DoubleCheck.provider((Provider)DataDestinationDbDaoCacheWrapper_Factory.create(this.configImageCacheWrapperProvider));
            this.aHPConfigFeaturesProvider = AHPConfigFeatures_Factory.create(this.provideConfigDaoProvider, this.configBasedCloudbridgeFlagsProvider, this.provideClusterMetadataProvider);
            this.provideQueueServiceProvider = QueueServiceModule_ProvideQueueServiceFactory.create((QueueServiceModule)queueServiceModuleParam, this.provideClusterMetadataProvider, this.gcpPubSubQueueServiceProvider, this.awsSqsQueueServiceProvider, this.noOpQueueServiceProvider);
            this.capiBasePublisherPathProvider = InstanceFactory.create((Object)capiBasePublisherPathParam);
            this.capiBasePublisherPathSslEnabledProvider = InstanceFactory.create((Object)capiBasePublisherPathSslEnabledParam);
            this.pipelineServiceCAPIPublisherFactoryProvider = DoubleCheck.provider((Provider)PipelineServiceCAPIPublisherFactory_Factory.create(this.provideCountersProvider, this.partnerAgentServiceProvider, this.cloudbridgeMetricsImplProvider, this.dataDestinationDbDaoCacheWrapperProvider, this.configBasedCloudbridgeFlagsProvider, this.aHPConfigFeaturesProvider, this.provideQueueServiceProvider, this.provideConfigDaoProvider, this.capiBasePublisherPathProvider, this.capiBasePublisherPathSslEnabledProvider, this.provideWebClientFactoryHttp2Provider));
            this.ahintegrityProcessorUtilProvider = DoubleCheck.provider((Provider)AhintegrityProcessorUtil_Factory.create(this.provideWebClientProvider, this.dataDestinationDbDaoCacheWrapperProvider));
            this.privatePipelineServiceCAPIPublisherFactoryProvider = DoubleCheck.provider((Provider)PrivatePipelineServiceCAPIPublisherFactory_Factory.create(this.provideCountersProvider, this.cloudbridgeMetricsImplProvider, this.provideConfigDaoProvider, this.provideQueueServiceProvider, this.provideWebClientFactoryHttp2Provider, this.partnerAgentServiceProvider));
            this.kinesisClientProvider = DoubleCheck.provider((Provider)KinesisClient_Factory.create(this.provideConfigDaoProvider, this.coroutineScopesProvider));
            this.audienceRecordAccessPatternsImplProvider = AudienceRecordAccessPatternsImpl_Factory.create(this.provideConfigRepositoryProvider);
            this.provideAudienceRecordAccessPatternsProvider = DoubleCheck.provider(this.audienceRecordAccessPatternsImplProvider);
            this.audienceFetcherImplProvider = AudienceFetcherImpl_Factory.create(this.providesAudienceDatabaseProvider);
            this.provideAudienceFetcherProvider = DoubleCheck.provider((Provider)AudienceInfraModule_ProvideAudienceFetcherFactory.create((AudienceInfraModule)audienceInfraModuleParam, this.audienceFetcherImplProvider));
            this.audienceAggregatorImplProvider = AudienceAggregatorImpl_Factory.create(this.providesAudienceDatabaseProvider);
            this.provideAudienceAggregatorProvider = DoubleCheck.provider((Provider)AudienceInfraModule_ProvideAudienceAggregatorFactory.create((AudienceInfraModule)audienceInfraModuleParam, this.audienceAggregatorImplProvider));
            this.audienceRuleAccessPatternsImplProvider = AudienceRuleAccessPatternsImpl_Factory.create(this.provideConfigRepositoryProvider);
            this.provideAudienceRuleAccessPatternsProvider = DoubleCheck.provider(this.audienceRuleAccessPatternsImplProvider);
            this.audienceRuleDaoImplProvider = AudienceRuleDaoImpl_Factory.create(this.provideAudienceRuleAccessPatternsProvider);
            this.provideAudienceRuleDaoProvider = DoubleCheck.provider(this.audienceRuleDaoImplProvider);
            this.audienceDaoImplProvider = AudienceDaoImpl_Factory.create(this.provideAudienceRecordAccessPatternsProvider, this.provideAudienceFetcherProvider, this.provideAudienceAggregatorProvider, this.provideAudienceTableManagerProvider, this.provideAudienceRuleDaoProvider, this.provideClusterMetadataProvider, this.providesAudienceDatabaseProvider, this.coroutineScopesProvider);
            this.provideAudienceDaoProvider = DoubleCheck.provider(this.audienceDaoImplProvider);
            this.audienceRuleMatcherProvider = AudienceRuleMatcher_Factory.create((Provider)AudienceConditionEvaluatorFactory_Factory.create());
            this.providesCloudResourcesInfoProvider = DoubleCheck.provider((Provider)AudienceInfraModule_ProvidesCloudResourcesInfoFactory.create((AudienceInfraModule)audienceInfraModuleParam, this.aWSCloudResourcesInfoProvider, (Provider)NoopCloudResourcesInfo_Factory.create(), this.provideClusterMetadataProvider));
            this.firehoseImplProvider = FirehoseImpl_Factory.create(this.provideClusterMetadataProvider, this.providesCloudResourcesInfoProvider);
            this.provideFirehoseProvider = DoubleCheck.provider(this.firehoseImplProvider);
            this.provideAudienceStreamManagerProvider = DoubleCheck.provider((Provider)AudienceInfraModule_ProvideAudienceStreamManagerFactory.create((AudienceInfraModule)audienceInfraModuleParam, this.provideFirehoseProvider));
            this.audienceRuleManagerImplProvider = AudienceRuleManagerImpl_Factory.create((Provider)AudienceDataObjectMapper_Factory.create(), this.provideAudienceDaoProvider, this.provideAudienceRuleDaoProvider, this.audienceRuleMatcherProvider, this.provideAudienceStreamManagerProvider, (Provider)AudienceIngestionHelper_Factory.create());
            this.provideAudienceRuleManagerProvider = DoubleCheck.provider(this.audienceRuleManagerImplProvider);
            this.audienceDataManagerImplProvider = AudienceDataManagerImpl_Factory.create((Provider)AudienceDataObjectMapper_Factory.create(), this.provideAudienceRuleManagerProvider);
            this.provideAudienceDataManagerProvider = DoubleCheck.provider(this.audienceDataManagerImplProvider);
        }

        public CloudbridgeApplication application() {
            return new CloudbridgeApplication((Vertx)this.provideVertxProvider.get(), (Verticle)this.capigMainVerticle(), this.cloudbridgeMetricsImplBootstrapper(), this.cloudbridgeLogLevelVerticle());
        }

        @Override
        public CapigBootstrap bootstrapService() {
            return new CapigBootstrap((CloudbridgeAppBootstrapServiceFactory)this.cloudbridgeAppBootstrapServiceFactoryProvider.get(), (LockService)this.provideLockServiceProvider.get(), (ConfigDao)this.provideConfigDaoProvider.get(), (ClusterMetadata)this.provideClusterMetadataProvider.get());
        }
    }

    private static final class DataPlaneComponentImpl
    implements DataPlaneComponent {
        private final DataPlaneModule dataPlaneModule;
        private final Router router;
        private final CapigComponentImpl capigComponentImpl;
        private final DataPlaneComponentImpl dataPlaneComponentImpl = this;
        private Provider<PipelineService> providePipelineServiceProvider;
        private Provider<PipelineDispatcherImpl> pipelineDispatcherImplProvider;
        private Provider<PipelineDispatcher> providePipelineDispatcherProvider;
        private Provider<CloudBridgeScopes> coroutineScopesProvider;
        private Provider<KinesisAsyncClientBuilder> provideKinesisAsyncClientBuilderProvider;
        private Provider<KinesisPipelineEmitter> providesKinesisMainPipelineEmitterProvider;
        private Provider<DynamoDbAsyncClientBuilder> provideDynamoDbAsyncClientBuilderProvider;
        private Provider<CloudWatchAsyncClientBuilder> provideCloudWatchAsyncClientBuilderProvider;
        private Provider<KinesisPipelineImplTopic> providesKinesisMainPipelineTopicProvider;

        private DataPlaneComponentImpl(CapigComponentImpl capigComponentImpl, DataPlaneModule dataPlaneModuleParam, KinesisModule kinesisModuleParam, Router routerParam) {
            this.capigComponentImpl = capigComponentImpl;
            this.dataPlaneModule = dataPlaneModuleParam;
            this.router = routerParam;
            this.initialize(dataPlaneModuleParam, kinesisModuleParam, routerParam);
        }

        private CookieMiddlewareHandler cookieMiddlewareHandler() {
            return new CookieMiddlewareHandler((TenantAwareConfigAccessor)this.capigComponentImpl.provideConfigDaoProvider.get(), this.capigComponentImpl.dataSourceIdHelper(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private UserDataFieldProcessor userDataFieldProcessor() {
            return new UserDataFieldProcessor(new TextHasher());
        }

        private BrowserEventsHandler browserEventsHandler() {
            return new BrowserEventsHandler(this.capigComponentImpl.meters(), (PipelineDispatcher)this.providePipelineDispatcherProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), this.capigComponentImpl.dataSourceIdHelper(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), this.capigComponentImpl.aHPConfigFeatures(), this.userDataFieldProcessor());
        }

        private AHPixelFeatureFlagUtil aHPixelFeatureFlagUtil() {
            return new AHPixelFeatureFlagUtil(this.capigComponentImpl.aHPConfigFeatures());
        }

        private AhPixelConfigSgwDbManager ahPixelConfigSgwDbManager() {
            return new AhPixelConfigSgwDbManager((DataSourceDbDao)this.capigComponentImpl.provideDataSourceDbDaoProvider.get(), this.capigComponentImpl.aHPConfigFeatures(), (PipelineDbDao)this.capigComponentImpl.providePipelineDbDaoProvider.get(), (DataDestinationDbDao)this.capigComponentImpl.provideDataDestinationDbDaoProvider.get());
        }

        private MetaPixelConfigClient metaPixelConfigClient() {
            return new MetaPixelConfigClient(this.capigComponentImpl.webClient());
        }

        private AhPixelService ahPixelService() {
            return new AhPixelService(this.ahPixelConfigSgwDbManager(), this.metaPixelConfigClient(), this.capigComponentImpl.blockedEventTypesHelper());
        }

        private BrowserESTRuleGroupsTransformer browserESTRuleGroupsTransformer() {
            return new BrowserESTRuleGroupsTransformer(new ESTUtils());
        }

        private BrowserESTRuleGroupHandler browserESTRuleGroupHandler() {
            return new BrowserESTRuleGroupHandler(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper(), this.browserESTRuleGroupsTransformer());
        }

        private BrowserESTRuleGroupCreationHandler browserESTRuleGroupCreationHandler() {
            return new BrowserESTRuleGroupCreationHandler(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper(), this.browserESTRuleGroupsTransformer());
        }

        private BrowserESTRuleGroupUpdateHandler browserESTRuleGroupUpdateHandler() {
            return new BrowserESTRuleGroupUpdateHandler(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper(), this.browserESTRuleGroupsTransformer());
        }

        private BrowserESTRuleGroupDeletionHandler browserESTRuleGroupDeletionHandler() {
            return new BrowserESTRuleGroupDeletionHandler(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper());
        }

        private BrowserIWLParametersTransformer browserIWLParametersTransformer() {
            return new BrowserIWLParametersTransformer(new ESTUtils());
        }

        private BrowserIWLParametersHandler browserIWLParametersHandler() {
            return new BrowserIWLParametersHandler(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper(), this.browserIWLParametersTransformer());
        }

        private BrowserIWLParametersCreationHandler browserIWLParametersCreationHandler() {
            return new BrowserIWLParametersCreationHandler(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper(), this.browserIWLParametersTransformer(), new ESTUtils());
        }

        private BrowserIWLParametersUpdateHandler browserIWLParametersUpdateHandler() {
            return new BrowserIWLParametersUpdateHandler(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper(), this.browserIWLParametersTransformer(), new ESTUtils());
        }

        private BrowserIWLParametersDeletionHandler browserIWLParametersDeletionHandler() {
            return new BrowserIWLParametersDeletionHandler(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper());
        }

        private PixelSdkProflingTelemetryPublisher pixelSdkProflingTelemetryPublisher() {
            return new PixelSdkProflingTelemetryPublisher((TenantAwareConfigAccessor)this.capigComponentImpl.provideConfigDaoProvider.get(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), (Clock)this.capigComponentImpl.clockProvider.get(), (PixelSdkProfilingTelemetryProcessor)this.capigComponentImpl.pixelSdkProfilingTelemetryProcessorProvider.get());
        }

        private BrowserSdkUtil browserSdkUtil() {
            return new BrowserSdkUtil(this.ahPixelService(), this.capigComponentImpl.dataSourceIdHelper(), this.aHPixelFeatureFlagUtil(), this.capigComponentImpl.aHPConfigFeatures());
        }

        private CheckSgwPlatformHandler checkSgwPlatformHandler() {
            return new CheckSgwPlatformHandler(this.capigComponentImpl.aHPConfigFeatures());
        }

        private BrowserESTEndpointHandler browserESTEndpointHandler() {
            return new BrowserESTEndpointHandler((UserTokenManager)this.capigComponentImpl.userTokenManagerImplProvider.get());
        }

        private BrowserSdkRoutes browserSdkRoutes() {
            return new BrowserSdkRoutes((Vertx)this.capigComponentImpl.provideVertxProvider.get(), this.router, (ConfigAccessor)this.capigComponentImpl.provideConfigDaoProvider.get(), this.capigComponentImpl.meters(), this.aHPixelFeatureFlagUtil(), this.capigComponentImpl.dataSourceIdHelper(), this.browserESTRuleGroupHandler(), this.browserESTRuleGroupCreationHandler(), this.browserESTRuleGroupUpdateHandler(), this.browserESTRuleGroupDeletionHandler(), this.browserIWLParametersHandler(), this.browserIWLParametersCreationHandler(), this.browserIWLParametersUpdateHandler(), this.browserIWLParametersDeletionHandler(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), this.pixelSdkProflingTelemetryPublisher(), this.ahPixelService(), this.browserSdkUtil(), (ConfigDao)this.capigComponentImpl.provideConfigDaoProvider.get(), this.checkSgwPlatformHandler(), this.capigComponentImpl.aHPConfigFeatures(), this.browserESTEndpointHandler(), this.capigComponentImpl.webClient());
        }

        private GenericPartnerClient genericPartnerClient() {
            return new GenericPartnerClient((ConfigDao)this.capigComponentImpl.provideConfigDaoProvider.get(), this.capigComponentImpl.webClient());
        }

        private MetaAIClient metaAIClient() {
            return new MetaAIClient(this.genericPartnerClient(), (ConfigDao)this.capigComponentImpl.provideConfigDaoProvider.get());
        }

        private ZendeskMessageHandler zendeskMessageHandler() {
            return new ZendeskMessageHandler(this.metaAIClient());
        }

        private ChatHandlerFactory chatHandlerFactory() {
            return new ChatHandlerFactory(this.zendeskMessageHandler(), new UnknownMessageHandler());
        }

        private ChatWebhookHandler chatWebhookHandler() {
            return new ChatWebhookHandler(this.chatHandlerFactory());
        }

        private PartnerDataWebhookHandler partnerDataWebhookHandler() {
            return new PartnerDataWebhookHandler(this.genericPartnerClient());
        }

        private OmniAiAgentEndpointHandler omniAiAgentEndpointHandler() {
            return new OmniAiAgentEndpointHandler((CloudbridgeFlags)this.capigComponentImpl.configBasedCloudbridgeFlags());
        }

        private BrowserEventsPipelineSource browserEventsPipelineSource() {
            return new BrowserEventsPipelineSource(this.router, this.cookieMiddlewareHandler(), this.browserEventsHandler(), new CorsInvalidOriginFailureHandler(), this.browserSdkRoutes(), this.chatWebhookHandler(), this.partnerDataWebhookHandler(), this.omniAiAgentEndpointHandler(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), (CloudbridgeFlags)this.capigComponentImpl.configBasedCloudbridgeFlags());
        }

        private CloudBridgeScopes cloudBridgeScopes() {
            return CloudBridgeScopesModule_CoroutineScopesFactory.coroutineScopes((CloudBridgeScopesModule)this.capigComponentImpl.cloudBridgeScopesModule, (Vertx)((Vertx)this.capigComponentImpl.provideVertxProvider.get()));
        }

        private CapiEventsRequestBodyHandler capiEventsRequestBodyHandler() {
            return new CapiEventsRequestBodyHandler(this.capigComponentImpl.meters(), (PipelineDispatcher)this.providePipelineDispatcherProvider.get(), this.cloudBridgeScopes(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), this.capigComponentImpl.dataSourceIdHelper(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), this.capigComponentImpl.ahSdkApiVersioningHelper(), new TextHasher(), this.userDataFieldProcessor());
        }

        private DeferralLinkHandler deferralLinkHandler() {
            return new DeferralLinkHandler((DataSourceDbDao)this.capigComponentImpl.provideDataSourceDbDaoProvider.get(), (PipelineDbDao)this.capigComponentImpl.providePipelineDbDaoProvider.get(), (DataDestinationDbDao)this.capigComponentImpl.provideDataDestinationDbDaoProvider.get(), this.capigComponentImpl.webClient());
        }

        private AppInstrumentTelemetryPublisher appInstrumentTelemetryPublisher() {
            return new AppInstrumentTelemetryPublisher((AppInstrumentTelemetryProcessor)this.capigComponentImpl.appInstrumentTelemetryProcessorProvider.get());
        }

        private AppInstrumentHandler appInstrumentHandler() {
            return new AppInstrumentHandler(this.appInstrumentTelemetryPublisher(), this.capigComponentImpl.ahSdkApiVersioningHelper());
        }

        private CrashMinidumpHandler crashMinidumpHandler() {
            return new CrashMinidumpHandler(this.capigComponentImpl.webClient(), this.capigComponentImpl.ahSdkApiVersioningHelper());
        }

        private CapiEventsPipelineSource capiEventsPipelineSource() {
            return new CapiEventsPipelineSource(this.capiEventsRequestBodyHandler(), new DataSourceIdPathParamHandler(), new DataSourceIdPayloadParamHandler(), this.deferralLinkHandler(), this.appInstrumentHandler(), this.crashMinidumpHandler(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private ImagePixelRequestParamsHandler imagePixelRequestParamsHandler() {
            return new ImagePixelRequestParamsHandler(this.capigComponentImpl.meters(), (PipelineDispatcher)this.providePipelineDispatcherProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), this.capigComponentImpl.dataSourceIdHelper(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), this.userDataFieldProcessor());
        }

        private ImagePixelPipelineSource imagePixelPipelineSource() {
            return new ImagePixelPipelineSource(this.imagePixelRequestParamsHandler(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private InfraTelemetryPublisher infraTelemetryPublisher() {
            return new InfraTelemetryPublisher(this.capigComponentImpl.telemetryPublisher(), (ConfigAccessor)this.capigComponentImpl.provideConfigDaoProvider.get(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get());
        }

        private FileEventsHandler fileEventsHandler() {
            return new FileEventsHandler(this.cloudBridgeScopes(), (TenantAwareConfigDao)this.capigComponentImpl.provideConfigDaoProvider.get(), (TenantDbDao)this.capigComponentImpl.provideTenantDbDaoProvider.get(), this.capigComponentImpl.dataSourceIdHelper(), (PipelineDispatcher)this.providePipelineDispatcherProvider.get(), new StandardCsvEventConverter(), this.capigComponentImpl.cloudStorageServiceFactory(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), (CloudbridgeFlags)this.capigComponentImpl.configBasedCloudbridgeFlags(), (DomainHelper)this.capigComponentImpl.provideDomainHelperProvider.get(), this.infraTelemetryPublisher(), this.userDataFieldProcessor(), this.capigComponentImpl.clusterSecretService(), this.capigComponentImpl.namedWebClientFactory3());
        }

        private FileEventsPipelineSource fileEventsPipelineSource() {
            return new FileEventsPipelineSource((Vertx)this.capigComponentImpl.provideVertxProvider.get(), this.fileEventsHandler(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get());
        }

        private GatewayWhatsAppWebhookPostHandler gatewayWhatsAppWebhookPostHandler() {
            return new GatewayWhatsAppWebhookPostHandler((DataSourceDbDaoCacheWrapper)this.capigComponentImpl.dataSourceDbDaoCacheWrapperProvider.get(), (PipelineDispatcher)this.providePipelineDispatcherProvider.get(), this.capigComponentImpl.dataSourceIdHelper(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), (WhatsAppCtwaClidDbDao)this.capigComponentImpl.provideWhatsAppCtwaClidDbDaoProvider.get());
        }

        private GatewayWhatsAppWebhookGetHandler gatewayWhatsAppWebhookGetHandler() {
            return new GatewayWhatsAppWebhookGetHandler((DataSourceDbDaoCacheWrapper)this.capigComponentImpl.dataSourceDbDaoCacheWrapperProvider.get(), this.capigComponentImpl.dataSourceIdHelper());
        }

        private WhatsAppEventsPipelineSource whatsAppEventsPipelineSource() {
            return new WhatsAppEventsPipelineSource(this.gatewayWhatsAppWebhookPostHandler(), this.gatewayWhatsAppWebhookGetHandler());
        }

        private WebhookPayloadMapper webhookPayloadMapper() {
            return new WebhookPayloadMapper((Jinja)this.capigComponentImpl.provideJinjaProvider.get());
        }

        private GenericWebhookManager genericWebhookManager() {
            return new GenericWebhookManager((DataSourceDbDao)this.capigComponentImpl.provideDataSourceDbDaoProvider.get(), this.capigComponentImpl.clusterEncryptionService());
        }

        private GenericWebhookPostHandler genericWebhookPostHandler() {
            return new GenericWebhookPostHandler(this.capigComponentImpl.aHPConfigFeatures(), (PipelineDispatcher)this.providePipelineDispatcherProvider.get(), this.capigComponentImpl.dataSourceIdHelper(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), (Counters)this.capigComponentImpl.provideCountersProvider.get(), this.webhookPayloadMapper(), this.genericWebhookManager(), this.capigComponentImpl.clusterEncryptionService());
        }

        private GenericWebhookGetHandler genericWebhookGetHandler() {
            return new GenericWebhookGetHandler((DataSourceDbDaoCacheWrapper)this.capigComponentImpl.dataSourceDbDaoCacheWrapperProvider.get(), this.capigComponentImpl.dataSourceIdHelper(), this.capigComponentImpl.aHPConfigFeatures());
        }

        private SGWWebhookEndpointHandler sGWWebhookEndpointHandler() {
            return new SGWWebhookEndpointHandler((CloudbridgeFlags)this.capigComponentImpl.configBasedCloudbridgeFlags());
        }

        private WebhookEventsPipelineSource webhookEventsPipelineSource() {
            return new WebhookEventsPipelineSource(this.genericWebhookPostHandler(), this.genericWebhookGetHandler(), this.sGWWebhookEndpointHandler());
        }

        private List<PipelineSource> namedListOfPipelineSource() {
            return DataPlaneModule_ProvidePipelineSourcesFactory.providePipelineSources((DataPlaneModule)this.dataPlaneModule, (BrowserEventsPipelineSource)this.browserEventsPipelineSource(), (CapiEventsPipelineSource)this.capiEventsPipelineSource(), (ImagePixelPipelineSource)this.imagePixelPipelineSource(), (FileEventsPipelineSource)this.fileEventsPipelineSource(), (WhatsAppEventsPipelineSource)this.whatsAppEventsPipelineSource(), (WebhookEventsPipelineSource)this.webhookEventsPipelineSource());
        }

        private PurchaseEventValidationObserver purchaseEventValidationObserver() {
            return new PurchaseEventValidationObserver((Counters)this.capigComponentImpl.provideCountersProvider.get());
        }

        private TestEventsObserver testEventsObserver() {
            return new TestEventsObserver((TestEventService)this.capigComponentImpl.provideTestEventServiceProvider.get());
        }

        private SDKVersionUpdateObserver sDKVersionUpdateObserver() {
            return new SDKVersionUpdateObserver((DataSourceDbDaoCacheWrapper)this.capigComponentImpl.dataSourceDbDaoCacheWrapperProvider.get(), (DataSourceDbDao)this.capigComponentImpl.provideDataSourceDbDaoProvider.get());
        }

        private MissingRequiredParameterObserver missingRequiredParameterObserver() {
            return new MissingRequiredParameterObserver((Counters)this.capigComponentImpl.provideCountersProvider.get());
        }

        private PixelSdkProfilingDataObserver pixelSdkProfilingDataObserver() {
            return new PixelSdkProfilingDataObserver(this.pixelSdkProflingTelemetryPublisher(), (CloudbridgeFlags)this.capigComponentImpl.configBasedCloudbridgeFlags());
        }

        private List<PreProcessingPipelineObserver> namedListOfPreProcessingPipelineObserver() {
            return DataPlaneModule_ProvidePreProcessingPipelineObserverListFactory.providePreProcessingPipelineObserverList((DataPlaneModule)this.dataPlaneModule, (PurchaseEventValidationObserver)this.purchaseEventValidationObserver(), (TestEventsObserver)this.testEventsObserver(), (SDKVersionUpdateObserver)this.sDKVersionUpdateObserver(), (MissingRequiredParameterObserver)this.missingRequiredParameterObserver(), (PixelSdkProfilingDataObserver)this.pixelSdkProfilingDataObserver());
        }

        private QueueService queueService() {
            return QueueServiceModule_ProvideQueueServiceFactory.provideQueueService((QueueServiceModule)this.capigComponentImpl.queueServiceModule, (ClusterMetadata)((ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get()), this.capigComponentImpl.gcpPubSubQueueServiceProvider, this.capigComponentImpl.awsSqsQueueServiceProvider, this.capigComponentImpl.noOpQueueServiceProvider);
        }

        private PipelineServiceEventFilterProcessor pipelineServiceEventFilterProcessor() {
            return new PipelineServiceEventFilterProcessor((Counters)this.capigComponentImpl.provideCountersProvider.get(), this.queueService());
        }

        private RemoveInvalidFieldsPipelineProcessor removeInvalidFieldsPipelineProcessor() {
            return new RemoveInvalidFieldsPipelineProcessor((TenantAwareConfigAccessor)this.capigComponentImpl.provideConfigDaoProvider.get());
        }

        private List<PipelineProcessor> namedListOfPipelineProcessor() {
            return DataPlaneModule_ProvidePipelineServiceProcessorListFactory.providePipelineServiceProcessorList((DataPlaneModule)this.dataPlaneModule, (PipelineServiceEventFilterProcessor)this.pipelineServiceEventFilterProcessor(), (RemoveInvalidFieldsPipelineProcessor)this.removeInvalidFieldsPipelineProcessor(), (ModifyEventTimePipelineProcessor)new ModifyEventTimePipelineProcessor());
        }

        private ConversionsApiTestEventPublisher conversionsApiTestEventPublisher() {
            return new ConversionsApiTestEventPublisher(this.capigComponentImpl.webClient(), (DataDestinationDbDaoCacheWrapper)this.capigComponentImpl.dataDestinationDbDaoCacheWrapperProvider.get(), this.capigComponentImpl.partnerAgentService(), (Counters)this.capigComponentImpl.provideCountersProvider.get());
        }

        private AhUnwantedDataFilteringProcessor ahUnwantedDataFilteringProcessor() {
            return new AhUnwantedDataFilteringProcessor((AhintegrityProcessorUtil)this.capigComponentImpl.ahintegrityProcessorUtilProvider.get());
        }

        private AhProhibitedSourceBlockingProcessor ahProhibitedSourceBlockingProcessor() {
            return new AhProhibitedSourceBlockingProcessor((Counters)this.capigComponentImpl.provideCountersProvider.get(), (AhintegrityProcessorUtil)this.capigComponentImpl.ahintegrityProcessorUtilProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private AhUnverifiedEventBlockingProcessor ahUnverifiedEventBlockingProcessor() {
            return new AhUnverifiedEventBlockingProcessor((Counters)this.capigComponentImpl.provideCountersProvider.get(), (AhintegrityProcessorUtil)this.capigComponentImpl.ahintegrityProcessorUtilProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private AhUnwantedEventNameBlockingProcessor ahUnwantedEventNameBlockingProcessor() {
            return new AhUnwantedEventNameBlockingProcessor((Counters)this.capigComponentImpl.provideCountersProvider.get(), (AhintegrityProcessorUtil)this.capigComponentImpl.ahintegrityProcessorUtilProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private AhIntegrityPayloadBlockingProcessor ahIntegrityPayloadBlockingProcessor() {
            return new AhIntegrityPayloadBlockingProcessor((Counters)this.capigComponentImpl.provideCountersProvider.get(), (AhintegrityProcessorUtil)this.capigComponentImpl.ahintegrityProcessorUtilProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private CCRuleEvaluateProcessor cCRuleEvaluateProcessor() {
            return new CCRuleEvaluateProcessor((AhintegrityProcessorUtil)this.capigComponentImpl.ahintegrityProcessorUtilProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private ConversionsAPIMultiDestPublisher conversionsAPIMultiDestPublisher() {
            return new ConversionsAPIMultiDestPublisher(this.cloudBridgeScopes(), (PipelineServiceCAPIPublisherFactory)this.capigComponentImpl.pipelineServiceCAPIPublisherFactoryProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), this.conversionsApiTestEventPublisher(), new AhSdkPipelineProcessor(), this.ahUnwantedDataFilteringProcessor(), this.ahProhibitedSourceBlockingProcessor(), this.ahUnverifiedEventBlockingProcessor(), this.ahUnwantedEventNameBlockingProcessor(), this.ahIntegrityPayloadBlockingProcessor(), this.cCRuleEvaluateProcessor(), this.userDataFieldProcessor(), new TextHasher(), this.capigComponentImpl.aHPConfigFeatures(), new SinkDataMapper());
        }

        private PrivateConversionsAPIMultiDestPublisher privateConversionsAPIMultiDestPublisher() {
            return new PrivateConversionsAPIMultiDestPublisher(this.cloudBridgeScopes(), (PrivatePipelineServiceCAPIPublisherFactory)this.capigComponentImpl.privatePipelineServiceCAPIPublisherFactoryProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), this.userDataFieldProcessor(), new TextHasher(), new SinkDataMapper());
        }

        private KinesisPublisher kinesisPublisher() {
            return new KinesisPublisher((ConfigAccessor)this.capigComponentImpl.provideConfigDaoProvider.get(), (Counters)this.capigComponentImpl.provideCountersProvider.get(), (KinesisClient)this.capigComponentImpl.kinesisClientProvider.get(), this.cloudBridgeScopes(), new SinkDataMapper());
        }

        private ClusterSecretServiceCacheWrapper clusterSecretServiceCacheWrapper() {
            return new ClusterSecretServiceCacheWrapper(this.capigComponentImpl.clusterSecretService());
        }

        private EventCustomSchemaParser eventCustomSchemaParser() {
            return new EventCustomSchemaParser((Jinja)this.capigComponentImpl.provideJinjaProvider.get());
        }

        private PipelineServiceCustomHttpPublisherFactory pipelineServiceCustomHttpPublisherFactory() {
            return new PipelineServiceCustomHttpPublisherFactory((DataDestinationDbDaoCacheWrapper)this.capigComponentImpl.dataDestinationDbDaoCacheWrapperProvider.get(), (Counters)this.capigComponentImpl.provideCountersProvider.get(), (CloudbridgeFlags)this.capigComponentImpl.configBasedCloudbridgeFlags(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), this.clusterSecretServiceCacheWrapper(), this.eventCustomSchemaParser(), this.capigComponentImpl.webRequestScreener(), this.capigComponentImpl.namedWebClientFactory());
        }

        private CustomHttpMultiDestPublisher customHttpMultiDestPublisher() {
            return new CustomHttpMultiDestPublisher(this.cloudBridgeScopes(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), this.pipelineServiceCustomHttpPublisherFactory(), new SinkDataMapper());
        }

        private PipelineServiceAudienceStorePublisherFactory pipelineServiceAudienceStorePublisherFactory() {
            return new PipelineServiceAudienceStorePublisherFactory((AudienceDataManager)this.capigComponentImpl.provideAudienceDataManagerProvider.get(), (DataDestinationDbDaoCacheWrapper)this.capigComponentImpl.dataDestinationDbDaoCacheWrapperProvider.get(), (Counters)this.capigComponentImpl.provideCountersProvider.get(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl());
        }

        private AudienceStoreMultiDestPublisher audienceStoreMultiDestPublisher() {
            return new AudienceStoreMultiDestPublisher(this.cloudBridgeScopes(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), this.pipelineServiceAudienceStorePublisherFactory(), new SinkDataMapper());
        }

        private List<PipelineSink> namedListOfPipelineSink() {
            return DataPlaneModule_ProvidePipelineServiceSinksFactory.providePipelineServiceSinks((DataPlaneModule)this.dataPlaneModule, (ConversionsAPIMultiDestPublisher)this.conversionsAPIMultiDestPublisher(), (PrivateConversionsAPIMultiDestPublisher)this.privateConversionsAPIMultiDestPublisher(), (KinesisPublisher)this.kinesisPublisher(), (CustomHttpMultiDestPublisher)this.customHttpMultiDestPublisher(), (AudienceStoreMultiDestPublisher)this.audienceStoreMultiDestPublisher());
        }

        private EventHandlerUtils eventHandlerUtils() {
            return new EventHandlerUtils(this.userDataFieldProcessor(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get());
        }

        private QueueConsumerHandler queueConsumerHandler() {
            return new QueueConsumerHandler((Counters)this.capigComponentImpl.provideCountersProvider.get(), this.queueService(), (CloudbridgeMetrics)this.capigComponentImpl.cloudbridgeMetricsImpl(), (PipelineDispatcher)this.providePipelineDispatcherProvider.get(), this.capigComponentImpl.dataSourceIdHelper(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), this.eventHandlerUtils());
        }

        private DataPlaneVerticle dataPlaneVerticle() {
            return new DataPlaneVerticle(this.namedListOfPipelineSource(), this.namedListOfPreProcessingPipelineObserver(), this.namedListOfPipelineProcessor(), this.namedListOfPipelineSink(), DoubleCheck.lazy(this.providesKinesisMainPipelineEmitterProvider), DoubleCheck.lazy(this.providesKinesisMainPipelineTopicProvider), (PipelineService)this.providePipelineServiceProvider.get(), this.queueConsumerHandler(), (ConfigDao)this.capigComponentImpl.provideConfigDaoProvider.get(), (ClusterMetadata)this.capigComponentImpl.provideClusterMetadataProvider.get(), this.capigComponentImpl.openApiRouteBuilder(), this.router);
        }

        private void initialize(DataPlaneModule dataPlaneModuleParam, KinesisModule kinesisModuleParam, Router routerParam) {
            this.providePipelineServiceProvider = DoubleCheck.provider((Provider)DataPlaneModule_ProvidePipelineServiceFactory.create((DataPlaneModule)dataPlaneModuleParam, this.capigComponentImpl.provideConfigDaoProvider, this.capigComponentImpl.configBasedCloudbridgeFlagsProvider, this.capigComponentImpl.providePltvServiceProvider));
            this.pipelineDispatcherImplProvider = PipelineDispatcherImpl_Factory.create(this.providePipelineServiceProvider, this.capigComponentImpl.pipelineDbDaoCacheWrapperProvider, this.capigComponentImpl.cloudbridgeMetricsImplProvider);
            this.providePipelineDispatcherProvider = DoubleCheck.provider((Provider)DataPlaneModule_ProvidePipelineDispatcherFactory.create((DataPlaneModule)dataPlaneModuleParam, this.pipelineDispatcherImplProvider));
            this.coroutineScopesProvider = CloudBridgeScopesModule_CoroutineScopesFactory.create((CloudBridgeScopesModule)this.capigComponentImpl.cloudBridgeScopesModule, this.capigComponentImpl.provideVertxProvider);
            this.provideKinesisAsyncClientBuilderProvider = KinesisModule_ProvideKinesisAsyncClientBuilderFactory.create((KinesisModule)kinesisModuleParam);
            this.providesKinesisMainPipelineEmitterProvider = KinesisModule_ProvidesKinesisMainPipelineEmitterFactory.create((KinesisModule)kinesisModuleParam, this.coroutineScopesProvider, this.provideKinesisAsyncClientBuilderProvider);
            this.provideDynamoDbAsyncClientBuilderProvider = KinesisModule_ProvideDynamoDbAsyncClientBuilderFactory.create((KinesisModule)kinesisModuleParam);
            this.provideCloudWatchAsyncClientBuilderProvider = KinesisModule_ProvideCloudWatchAsyncClientBuilderFactory.create((KinesisModule)kinesisModuleParam);
            this.providesKinesisMainPipelineTopicProvider = KinesisModule_ProvidesKinesisMainPipelineTopicFactory.create((KinesisModule)kinesisModuleParam, this.coroutineScopesProvider, this.provideKinesisAsyncClientBuilderProvider, this.provideDynamoDbAsyncClientBuilderProvider, this.provideCloudWatchAsyncClientBuilderProvider);
        }

        public DataPlaneRoutes dataPlaneRoutes() {
            return new DataPlaneRoutes((Vertx)this.capigComponentImpl.provideVertxProvider.get(), this.dataPlaneVerticle());
        }
    }

    private static final class DataPlaneComponentBuilder
    implements DataPlaneComponent.Builder {
        private final CapigComponentImpl capigComponentImpl;
        private Router router;

        private DataPlaneComponentBuilder(CapigComponentImpl capigComponentImpl) {
            this.capigComponentImpl = capigComponentImpl;
        }

        public DataPlaneComponentBuilder router(Router router) {
            this.router = (Router)Preconditions.checkNotNull((Object)router);
            return this;
        }

        public DataPlaneComponent build() {
            Preconditions.checkBuilderRequirement((Object)this.router, Router.class);
            return new DataPlaneComponentImpl(this.capigComponentImpl, new DataPlaneModule(), new KinesisModule(), this.router);
        }
    }
}

