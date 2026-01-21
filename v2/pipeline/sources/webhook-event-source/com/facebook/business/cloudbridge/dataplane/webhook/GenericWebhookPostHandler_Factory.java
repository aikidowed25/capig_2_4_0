/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.webhook;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookPostHandler;
import com.facebook.business.cloudbridge.dataplane.webhook.mapper.WebhookPayloadMapper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.pipeline.api.PipelineDispatcher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GenericWebhookPostHandler_Factory
implements Factory<GenericWebhookPostHandler> {
    private final Provider<AHPConfigFeatures> configFeaturesProvider;
    private final Provider<PipelineDispatcher> dispatcherProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<Counters> countersProvider;
    private final Provider<WebhookPayloadMapper> webhookPayloadMapperProvider;
    private final Provider<GenericWebhookManager> webhookManagerProvider;
    private final Provider<ClusterEncryptionService> encryptionServiceProvider;

    public GenericWebhookPostHandler_Factory(Provider<AHPConfigFeatures> configFeaturesProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<Counters> countersProvider, Provider<WebhookPayloadMapper> webhookPayloadMapperProvider, Provider<GenericWebhookManager> webhookManagerProvider, Provider<ClusterEncryptionService> encryptionServiceProvider) {
        this.configFeaturesProvider = configFeaturesProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.metricsProvider = metricsProvider;
        this.countersProvider = countersProvider;
        this.webhookPayloadMapperProvider = webhookPayloadMapperProvider;
        this.webhookManagerProvider = webhookManagerProvider;
        this.encryptionServiceProvider = encryptionServiceProvider;
    }

    public GenericWebhookPostHandler get() {
        return GenericWebhookPostHandler_Factory.newInstance((AHPConfigFeatures)this.configFeaturesProvider.get(), (PipelineDispatcher)this.dispatcherProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (Counters)this.countersProvider.get(), (WebhookPayloadMapper)this.webhookPayloadMapperProvider.get(), (GenericWebhookManager)this.webhookManagerProvider.get(), (ClusterEncryptionService)this.encryptionServiceProvider.get());
    }

    public static GenericWebhookPostHandler_Factory create(Provider<AHPConfigFeatures> configFeaturesProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<Counters> countersProvider, Provider<WebhookPayloadMapper> webhookPayloadMapperProvider, Provider<GenericWebhookManager> webhookManagerProvider, Provider<ClusterEncryptionService> encryptionServiceProvider) {
        return new GenericWebhookPostHandler_Factory(configFeaturesProvider, dispatcherProvider, dataSourceIdHelperProvider, clusterMetadataProvider, metricsProvider, countersProvider, webhookPayloadMapperProvider, webhookManagerProvider, encryptionServiceProvider);
    }

    public static GenericWebhookPostHandler newInstance(AHPConfigFeatures configFeatures, PipelineDispatcher dispatcher, DataSourceIdHelper dataSourceIdHelper, ClusterMetadata clusterMetadata, CloudbridgeMetrics metrics, Counters counters, WebhookPayloadMapper webhookPayloadMapper, GenericWebhookManager webhookManager, ClusterEncryptionService encryptionService) {
        return new GenericWebhookPostHandler(configFeatures, dispatcher, dataSourceIdHelper, clusterMetadata, metrics, counters, webhookPayloadMapper, webhookManager, encryptionService);
    }
}

