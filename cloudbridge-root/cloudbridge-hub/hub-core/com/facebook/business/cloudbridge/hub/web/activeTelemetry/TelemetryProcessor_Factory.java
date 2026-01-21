/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry.CapigTelemetryService
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.producer.telemetry.ProducerTelemetryService
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.activeTelemetry.CapigTelemetryService;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.HubTelemetryService;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.TelemetryProcessor;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.producer.telemetry.ProducerTelemetryService;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TelemetryProcessor_Factory
implements Factory<TelemetryProcessor> {
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<TelemetryPublisher> telemetryPublisherProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<HubTelemetryService> hubTelemetryServiceProvider;
    private final Provider<CapigTelemetryService> capigTelemetryServiceProvider;
    private final Provider<ProducerTelemetryService> producerTelemetryServiceProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CloudbridgeMetrics> metricsProvider;

    public TelemetryProcessor_Factory(Provider<ConfigAccessor> configAccessorProvider, Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<HubTelemetryService> hubTelemetryServiceProvider, Provider<CapigTelemetryService> capigTelemetryServiceProvider, Provider<ProducerTelemetryService> producerTelemetryServiceProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        this.configAccessorProvider = configAccessorProvider;
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.hubTelemetryServiceProvider = hubTelemetryServiceProvider;
        this.capigTelemetryServiceProvider = capigTelemetryServiceProvider;
        this.producerTelemetryServiceProvider = producerTelemetryServiceProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.scopesProvider = scopesProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.metricsProvider = metricsProvider;
    }

    public TelemetryProcessor get() {
        return TelemetryProcessor_Factory.newInstance((ConfigAccessor)this.configAccessorProvider.get(), (TelemetryPublisher)this.telemetryPublisherProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (HubTelemetryService)this.hubTelemetryServiceProvider.get(), (CapigTelemetryService)this.capigTelemetryServiceProvider.get(), (ProducerTelemetryService)this.producerTelemetryServiceProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get(), (CloudBridgeScopes)this.scopesProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CloudbridgeMetrics)this.metricsProvider.get());
    }

    public static TelemetryProcessor_Factory create(Provider<ConfigAccessor> configAccessorProvider, Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<HubTelemetryService> hubTelemetryServiceProvider, Provider<CapigTelemetryService> capigTelemetryServiceProvider, Provider<ProducerTelemetryService> producerTelemetryServiceProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<CloudBridgeScopes> scopesProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CloudbridgeMetrics> metricsProvider) {
        return new TelemetryProcessor_Factory(configAccessorProvider, telemetryPublisherProvider, tenantDbDaoProvider, hubTelemetryServiceProvider, capigTelemetryServiceProvider, producerTelemetryServiceProvider, telemetryLoggerProvider, scopesProvider, clusterMetadataProvider, metricsProvider);
    }

    public static TelemetryProcessor newInstance(ConfigAccessor configAccessor, TelemetryPublisher telemetryPublisher, TenantDbDao tenantDbDao, HubTelemetryService hubTelemetryService, CapigTelemetryService capigTelemetryService, ProducerTelemetryService producerTelemetryService, InfraTelemetryPublisher telemetryLogger, CloudBridgeScopes scopes, ClusterMetadata clusterMetadata, CloudbridgeMetrics metrics) {
        return new TelemetryProcessor(configAccessor, telemetryPublisher, tenantDbDao, hubTelemetryService, capigTelemetryService, producerTelemetryService, telemetryLogger, scopes, clusterMetadata, metrics);
    }
}

