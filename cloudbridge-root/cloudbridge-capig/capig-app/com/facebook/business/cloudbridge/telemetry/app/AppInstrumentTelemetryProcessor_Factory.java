/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.telemetry.app;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.telemetry.app.AppInstrumentTelemetryProcessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AppInstrumentTelemetryProcessor_Factory
implements Factory<AppInstrumentTelemetryProcessor> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TelemetryPublisher> telemetryPublisherProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceCacheProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<Clock> clockProvider;

    public AppInstrumentTelemetryProcessor_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceCacheProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<Clock> clockProvider) {
        this.scopesProvider = scopesProvider;
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.dataSourceCacheProvider = dataSourceCacheProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.clockProvider = clockProvider;
    }

    public AppInstrumentTelemetryProcessor get() {
        return AppInstrumentTelemetryProcessor_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TelemetryPublisher)this.telemetryPublisherProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceCacheProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (Clock)this.clockProvider.get());
    }

    public static AppInstrumentTelemetryProcessor_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceCacheProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<Clock> clockProvider) {
        return new AppInstrumentTelemetryProcessor_Factory(scopesProvider, telemetryPublisherProvider, configAccessorProvider, dataSourceCacheProvider, clusterMetadataProvider, clockProvider);
    }

    public static AppInstrumentTelemetryProcessor newInstance(CloudBridgeScopes scopes, TelemetryPublisher telemetryPublisher, ConfigAccessor configAccessor, DataSourceDbDaoCacheWrapper dataSourceCache, ClusterMetadata clusterMetadata, Clock clock) {
        return new AppInstrumentTelemetryProcessor(scopes, telemetryPublisher, configAccessor, dataSourceCache, clusterMetadata, clock);
    }
}

