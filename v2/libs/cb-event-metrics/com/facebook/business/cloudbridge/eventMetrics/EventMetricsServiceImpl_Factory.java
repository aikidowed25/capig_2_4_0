/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.eventMetrics;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.metrics.MetricsDbDao;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceImpl;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class EventMetricsServiceImpl_Factory
implements Factory<EventMetricsServiceImpl> {
    private final Provider<Counters> countersProvider;
    private final Provider<MetricsDbDao> metricsDbDaoProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider;

    public EventMetricsServiceImpl_Factory(Provider<Counters> countersProvider, Provider<MetricsDbDao> metricsDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider) {
        this.countersProvider = countersProvider;
        this.metricsDbDaoProvider = metricsDbDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.infraTelemetryPublisherProvider = infraTelemetryPublisherProvider;
    }

    public EventMetricsServiceImpl get() {
        return EventMetricsServiceImpl_Factory.newInstance((Counters)this.countersProvider.get(), (MetricsDbDao)this.metricsDbDaoProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (InfraTelemetryPublisher)this.infraTelemetryPublisherProvider.get());
    }

    public static EventMetricsServiceImpl_Factory create(Provider<Counters> countersProvider, Provider<MetricsDbDao> metricsDbDaoProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<InfraTelemetryPublisher> infraTelemetryPublisherProvider) {
        return new EventMetricsServiceImpl_Factory(countersProvider, metricsDbDaoProvider, dataSourceDbDaoProvider, infraTelemetryPublisherProvider);
    }

    public static EventMetricsServiceImpl newInstance(Counters counters, MetricsDbDao metricsDbDao, DataSourceDbDao dataSourceDbDao, InfraTelemetryPublisher infraTelemetryPublisher) {
        return new EventMetricsServiceImpl(counters, metricsDbDao, dataSourceDbDao, infraTelemetryPublisher);
    }
}

