/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.commons.web.WebRequestScreenerImpl
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.DataDestinationMutations;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataDestinationManager;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.dataDestination.DataDestinationAuthHandler;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.commons.web.WebRequestScreenerImpl;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventCustomSchemaParser;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.meta.business.cloudbridge.idgenerator.PipelineServiceIdGenerator;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationMutations_Factory
implements Factory<DataDestinationMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<DataDestinationManager> dataDestinationManagerProvider;
    private final Provider<PipelineServiceIdGenerator> idGeneratorProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<WebClient> webClientProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<AhSdkService> ahSdkManagerProvider;
    private final Provider<EventCustomSchemaParser> schemaParserProvider;
    private final Provider<DataDestinationAuthHandler> authHandlerProvider;
    private final Provider<WebRequestScreenerImpl> webRequestScreenerProvider;

    public DataDestinationMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<WebClient> webClientProvider, Provider<ConfigDao> configDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhSdkService> ahSdkManagerProvider, Provider<EventCustomSchemaParser> schemaParserProvider, Provider<DataDestinationAuthHandler> authHandlerProvider, Provider<WebRequestScreenerImpl> webRequestScreenerProvider) {
        this.scopesProvider = scopesProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.dataDestinationManagerProvider = dataDestinationManagerProvider;
        this.idGeneratorProvider = idGeneratorProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.webClientProvider = webClientProvider;
        this.configDaoProvider = configDaoProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.ahSdkManagerProvider = ahSdkManagerProvider;
        this.schemaParserProvider = schemaParserProvider;
        this.authHandlerProvider = authHandlerProvider;
        this.webRequestScreenerProvider = webRequestScreenerProvider;
    }

    public DataDestinationMutations get() {
        return DataDestinationMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (DataDestinationManager)this.dataDestinationManagerProvider.get(), (PipelineServiceIdGenerator)this.idGeneratorProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (WebClient)this.webClientProvider.get(), (ConfigDao)this.configDaoProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (AhSdkService)this.ahSdkManagerProvider.get(), (EventCustomSchemaParser)this.schemaParserProvider.get(), (DataDestinationAuthHandler)this.authHandlerProvider.get(), (WebRequestScreenerImpl)this.webRequestScreenerProvider.get());
    }

    public static DataDestinationMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<DataDestinationManager> dataDestinationManagerProvider, Provider<PipelineServiceIdGenerator> idGeneratorProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<WebClient> webClientProvider, Provider<ConfigDao> configDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhSdkService> ahSdkManagerProvider, Provider<EventCustomSchemaParser> schemaParserProvider, Provider<DataDestinationAuthHandler> authHandlerProvider, Provider<WebRequestScreenerImpl> webRequestScreenerProvider) {
        return new DataDestinationMutations_Factory(scopesProvider, pipelineManagerProvider, dataDestinationManagerProvider, idGeneratorProvider, dataSourceDbDaoProvider, webClientProvider, configDaoProvider, telemetryLoggerProvider, ahpConfigFeaturesProvider, ahSdkManagerProvider, schemaParserProvider, authHandlerProvider, webRequestScreenerProvider);
    }

    public static DataDestinationMutations newInstance(CloudBridgeScopes scopes, PipelineManager pipelineManager, DataDestinationManager dataDestinationManager, PipelineServiceIdGenerator idGenerator, DataSourceDbDao dataSourceDbDao, WebClient webClient, ConfigDao configDao, InfraTelemetryPublisher telemetryLogger, AHPConfigFeatures ahpConfigFeatures, AhSdkService ahSdkManager, EventCustomSchemaParser schemaParser, DataDestinationAuthHandler authHandler, WebRequestScreenerImpl webRequestScreener) {
        return new DataDestinationMutations(scopes, pipelineManager, dataDestinationManager, idGenerator, dataSourceDbDao, webClient, configDao, telemetryLogger, ahpConfigFeatures, ahSdkManager, schemaParser, authHandler, webRequestScreener);
    }
}

