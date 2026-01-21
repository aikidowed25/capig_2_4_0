/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic;

import com.facebook.business.cloudbridge.hub.web.diagnostic.HubDiagnosticRouteHandler;
import com.facebook.business.cloudbridge.hub.web.diagnostic.HubDiagnosticService;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HubDiagnosticRouteHandler_Factory
implements Factory<HubDiagnosticRouteHandler> {
    private final Provider<HubDiagnosticService> serviceProvider;
    private final Provider<InfraTelemetryPublisher> telemetryLoggerProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public HubDiagnosticRouteHandler_Factory(Provider<HubDiagnosticService> serviceProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.serviceProvider = serviceProvider;
        this.telemetryLoggerProvider = telemetryLoggerProvider;
        this.executorProvider = executorProvider;
    }

    public HubDiagnosticRouteHandler get() {
        HubDiagnosticRouteHandler instance = HubDiagnosticRouteHandler_Factory.newInstance((HubDiagnosticService)((Object)this.serviceProvider.get()), (InfraTelemetryPublisher)this.telemetryLoggerProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static HubDiagnosticRouteHandler_Factory create(Provider<HubDiagnosticService> serviceProvider, Provider<InfraTelemetryPublisher> telemetryLoggerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new HubDiagnosticRouteHandler_Factory(serviceProvider, telemetryLoggerProvider, executorProvider);
    }

    public static HubDiagnosticRouteHandler newInstance(HubDiagnosticService service, InfraTelemetryPublisher telemetryLogger) {
        return new HubDiagnosticRouteHandler(service, telemetryLogger);
    }
}

