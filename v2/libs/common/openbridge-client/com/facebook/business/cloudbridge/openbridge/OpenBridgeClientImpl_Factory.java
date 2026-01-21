/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientImpl;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class OpenBridgeClientImpl_Factory
implements Factory<OpenBridgeClientImpl> {
    private final Provider<WebClient> webClientProvider;
    private final Provider<TenantAwareConfigDao> configDaoProvider;
    private final Provider<String> graphApiBaseUrlProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public OpenBridgeClientImpl_Factory(Provider<WebClient> webClientProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<String> graphApiBaseUrlProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.webClientProvider = webClientProvider;
        this.configDaoProvider = configDaoProvider;
        this.graphApiBaseUrlProvider = graphApiBaseUrlProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public OpenBridgeClientImpl get() {
        return OpenBridgeClientImpl_Factory.newInstance((WebClient)this.webClientProvider.get(), (TenantAwareConfigDao)this.configDaoProvider.get(), (String)this.graphApiBaseUrlProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static OpenBridgeClientImpl_Factory create(Provider<WebClient> webClientProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<String> graphApiBaseUrlProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new OpenBridgeClientImpl_Factory(webClientProvider, configDaoProvider, graphApiBaseUrlProvider, dataDestinationDbDaoProvider, telemetryLoggerProvider, clusterMetadataProvider);
    }

    public static OpenBridgeClientImpl newInstance(WebClient webClient, TenantAwareConfigDao configDao, String graphApiBaseUrl, DataDestinationDbDao dataDestinationDbDao, InfraTelemetryPublisher telemetryLogger, ClusterMetadata clusterMetadata) {
        return new OpenBridgeClientImpl(webClient, configDao, graphApiBaseUrl, dataDestinationDbDao, telemetryLogger, clusterMetadata);
    }
}

