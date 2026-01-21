/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.pipeline.api.PipelineDispatcher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao;
import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookPostHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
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
public final class GatewayWhatsAppWebhookPostHandler_Factory
implements Factory<GatewayWhatsAppWebhookPostHandler> {
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;
    private final Provider<PipelineDispatcher> dispatcherProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;
    private final Provider<WhatsAppCtwaClidDbDao> whatsAppCtwaClidDbDaoProvider;

    public GatewayWhatsAppWebhookPostHandler_Factory(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<WhatsAppCtwaClidDbDao> whatsAppCtwaClidDbDaoProvider) {
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.dispatcherProvider = dispatcherProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.metricsProvider = metricsProvider;
        this.whatsAppCtwaClidDbDaoProvider = whatsAppCtwaClidDbDaoProvider;
    }

    public GatewayWhatsAppWebhookPostHandler get() {
        return GatewayWhatsAppWebhookPostHandler_Factory.newInstance((DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get(), (PipelineDispatcher)this.dispatcherProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get(), (WhatsAppCtwaClidDbDao)this.whatsAppCtwaClidDbDaoProvider.get());
    }

    public static GatewayWhatsAppWebhookPostHandler_Factory create(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<PipelineDispatcher> dispatcherProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> metricsProvider, Provider<WhatsAppCtwaClidDbDao> whatsAppCtwaClidDbDaoProvider) {
        return new GatewayWhatsAppWebhookPostHandler_Factory(dataSourceDbDaoProvider, dispatcherProvider, dataSourceIdHelperProvider, clusterMetadataProvider, metricsProvider, whatsAppCtwaClidDbDaoProvider);
    }

    public static GatewayWhatsAppWebhookPostHandler newInstance(DataSourceDbDaoCacheWrapper dataSourceDbDao, PipelineDispatcher dispatcher, DataSourceIdHelper dataSourceIdHelper, ClusterMetadata clusterMetadata, CloudbridgeMetrics metrics, WhatsAppCtwaClidDbDao whatsAppCtwaClidDbDao) {
        return new GatewayWhatsAppWebhookPostHandler(dataSourceDbDao, dispatcher, dataSourceIdHelper, clusterMetadata, metrics, whatsAppCtwaClidDbDao);
    }
}

