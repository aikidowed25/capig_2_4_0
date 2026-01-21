/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterSecretService
 *  com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandlerModule;
import com.facebook.business.cloudbridge.dataplane.StandardCsvEventConverter;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterSecretService;
import com.facebook.business.cloudbridge.infra.core.storage.CloudStorageServiceFactory;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.UserDataFieldProcessor;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class FileEventsHandlerModule_ProvideAsyncJobFileEventsHandlerFactory
implements Factory<FileEventsHandler> {
    private final FileEventsHandlerModule module;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantAwareConfigDao> configAccessorProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<StandardCsvEventConverter> eventConverterProvider;
    private final Provider<CloudStorageServiceFactory> fileFetcherFactoryProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeFlags> cloudbridgeFlagsProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;
    private final Provider<UserDataFieldProcessor> userDataFieldProcessorProvider;
    private final Provider<ClusterSecretService> secretServiceProvider;
    private final Provider<WebClientFactory> webClientFactoryProvider;

    public FileEventsHandlerModule_ProvideAsyncJobFileEventsHandlerFactory(FileEventsHandlerModule module, Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configAccessorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<StandardCsvEventConverter> eventConverterProvider, Provider<CloudStorageServiceFactory> fileFetcherFactoryProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> cloudbridgeFlagsProvider, Provider<DomainHelper> domainHelperProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider, Provider<ClusterSecretService> secretServiceProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        this.module = module;
        this.scopesProvider = scopesProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.eventConverterProvider = eventConverterProvider;
        this.fileFetcherFactoryProvider = fileFetcherFactoryProvider;
        this.metricsProvider = metricsProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.cloudbridgeFlagsProvider = cloudbridgeFlagsProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
        this.userDataFieldProcessorProvider = userDataFieldProcessorProvider;
        this.secretServiceProvider = secretServiceProvider;
        this.webClientFactoryProvider = webClientFactoryProvider;
    }

    public FileEventsHandler get() {
        return FileEventsHandlerModule_ProvideAsyncJobFileEventsHandlerFactory.provideAsyncJobFileEventsHandler(this.module, (CloudBridgeScopes)this.scopesProvider.get(), (TenantAwareConfigDao)this.configAccessorProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (StandardCsvEventConverter)this.eventConverterProvider.get(), (CloudStorageServiceFactory)this.fileFetcherFactoryProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeFlags)this.cloudbridgeFlagsProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get(), (UserDataFieldProcessor)this.userDataFieldProcessorProvider.get(), (ClusterSecretService)this.secretServiceProvider.get(), (WebClientFactory)this.webClientFactoryProvider.get());
    }

    public static FileEventsHandlerModule_ProvideAsyncJobFileEventsHandlerFactory create(FileEventsHandlerModule module, Provider<CloudBridgeScopes> scopesProvider, Provider<TenantAwareConfigDao> configAccessorProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<StandardCsvEventConverter> eventConverterProvider, Provider<CloudStorageServiceFactory> fileFetcherFactoryProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeFlags> cloudbridgeFlagsProvider, Provider<DomainHelper> domainHelperProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider, Provider<UserDataFieldProcessor> userDataFieldProcessorProvider, Provider<ClusterSecretService> secretServiceProvider, Provider<WebClientFactory> webClientFactoryProvider) {
        return new FileEventsHandlerModule_ProvideAsyncJobFileEventsHandlerFactory(module, scopesProvider, configAccessorProvider, tenantDbDaoProvider, dataSourceIdHelperProvider, eventConverterProvider, fileFetcherFactoryProvider, metricsProvider, clusterMetadataProvider, cloudbridgeFlagsProvider, domainHelperProvider, infraTelemetryPublisherProvider, userDataFieldProcessorProvider, secretServiceProvider, webClientFactoryProvider);
    }

    public static FileEventsHandler provideAsyncJobFileEventsHandler(FileEventsHandlerModule instance, CloudBridgeScopes scopes, TenantAwareConfigDao configAccessor, TenantDbDao tenantDbDao, DataSourceIdHelper dataSourceIdHelper, StandardCsvEventConverter eventConverter, CloudStorageServiceFactory fileFetcherFactory, CloudbridgeMetrics metrics, ClusterMetadata clusterMetadata, CloudbridgeFlags cloudbridgeFlags, DomainHelper domainHelper, InfraTelemetryPublisher infraTelemetryPublisher, UserDataFieldProcessor userDataFieldProcessor, ClusterSecretService secretService, WebClientFactory webClientFactory) {
        return (FileEventsHandler)Preconditions.checkNotNullFromProvides((Object)instance.provideAsyncJobFileEventsHandler(scopes, configAccessor, tenantDbDao, dataSourceIdHelper, eventConverter, fileFetcherFactory, metrics, clusterMetadata, cloudbridgeFlags, domainHelper, infraTelemetryPublisher, userDataFieldProcessor, secretService, webClientFactory));
    }
}

