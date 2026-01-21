/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataDestination.CapiAccessTokenStatusCheck;
import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDao;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapiAccessTokenStatusCheck_Factory
implements Factory<CapiAccessTokenStatusCheck> {
    private final Provider<OpenBridgeClient> openBridgeConfigurationClientProvider;
    private final Provider<DataDestinationDbDao> dataDestinationDbDaoProvider;
    private final Provider<MetricsAggregator> metricsAggregatorProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;

    public CapiAccessTokenStatusCheck_Factory(Provider<OpenBridgeClient> openBridgeConfigurationClientProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider) {
        this.openBridgeConfigurationClientProvider = openBridgeConfigurationClientProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.metricsAggregatorProvider = metricsAggregatorProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
    }

    public CapiAccessTokenStatusCheck get() {
        return CapiAccessTokenStatusCheck_Factory.newInstance((OpenBridgeClient)this.openBridgeConfigurationClientProvider.get(), (DataDestinationDbDao)this.dataDestinationDbDaoProvider.get(), (MetricsAggregator)this.metricsAggregatorProvider.get(), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get());
    }

    public static CapiAccessTokenStatusCheck_Factory create(Provider<OpenBridgeClient> openBridgeConfigurationClientProvider, Provider<DataDestinationDbDao> dataDestinationDbDaoProvider, Provider<MetricsAggregator> metricsAggregatorProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider) {
        return new CapiAccessTokenStatusCheck_Factory(openBridgeConfigurationClientProvider, dataDestinationDbDaoProvider, metricsAggregatorProvider, telemetryLoggerProvider);
    }

    public static CapiAccessTokenStatusCheck newInstance(OpenBridgeClient openBridgeConfigurationClient, DataDestinationDbDao dataDestinationDbDao, MetricsAggregator metricsAggregator, InfraTelemetryPublisher telemetryLogger) {
        return new CapiAccessTokenStatusCheck(openBridgeConfigurationClient, dataDestinationDbDao, metricsAggregator, telemetryLogger);
    }
}

