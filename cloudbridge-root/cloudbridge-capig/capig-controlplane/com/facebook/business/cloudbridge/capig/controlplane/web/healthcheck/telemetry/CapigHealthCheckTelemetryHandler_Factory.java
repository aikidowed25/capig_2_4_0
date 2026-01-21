/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry;

import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.CapigHealthCheckTelemetryHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.telemetry.HealthCheckTelemetryService;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.telemetry.web.TelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigHealthCheckTelemetryHandler_Factory
implements Factory<CapigHealthCheckTelemetryHandler> {
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<HealthCheckTelemetryService> healthCheckTelemetryServiceProvider;
    private final Provider<TelemetryPublisher> telemetryPublisherProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public CapigHealthCheckTelemetryHandler_Factory(Provider<ConfigAccessor> configAccessorProvider, Provider<HealthCheckTelemetryService> healthCheckTelemetryServiceProvider, Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.configAccessorProvider = configAccessorProvider;
        this.healthCheckTelemetryServiceProvider = healthCheckTelemetryServiceProvider;
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.flagsProvider = flagsProvider;
        this.executorProvider = executorProvider;
    }

    public CapigHealthCheckTelemetryHandler get() {
        CapigHealthCheckTelemetryHandler instance = CapigHealthCheckTelemetryHandler_Factory.newInstance((ConfigAccessor)this.configAccessorProvider.get(), (HealthCheckTelemetryService)this.healthCheckTelemetryServiceProvider.get(), (TelemetryPublisher)this.telemetryPublisherProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static CapigHealthCheckTelemetryHandler_Factory create(Provider<ConfigAccessor> configAccessorProvider, Provider<HealthCheckTelemetryService> healthCheckTelemetryServiceProvider, Provider<TelemetryPublisher> telemetryPublisherProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new CapigHealthCheckTelemetryHandler_Factory(configAccessorProvider, healthCheckTelemetryServiceProvider, telemetryPublisherProvider, tenantDbDaoProvider, flagsProvider, executorProvider);
    }

    public static CapigHealthCheckTelemetryHandler newInstance(ConfigAccessor configAccessor, HealthCheckTelemetryService healthCheckTelemetryService, TelemetryPublisher telemetryPublisher, TenantDbDao tenantDbDao, CloudbridgeFlags flags) {
        return new CapigHealthCheckTelemetryHandler(configAccessor, healthCheckTelemetryService, telemetryPublisher, tenantDbDao, flags);
    }
}

