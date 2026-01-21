/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.CapigDiagnosticsService;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.DiagnosticsRoutesHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DiagnosticsRoutesHandler_Factory
implements Factory<DiagnosticsRoutesHandler> {
    private final Provider<CapigDiagnosticsService> serviceProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public DiagnosticsRoutesHandler_Factory(Provider<CapigDiagnosticsService> serviceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.serviceProvider = serviceProvider;
        this.executorProvider = executorProvider;
    }

    public DiagnosticsRoutesHandler get() {
        DiagnosticsRoutesHandler instance = DiagnosticsRoutesHandler_Factory.newInstance((CapigDiagnosticsService)((Object)this.serviceProvider.get()));
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static DiagnosticsRoutesHandler_Factory create(Provider<CapigDiagnosticsService> serviceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new DiagnosticsRoutesHandler_Factory(serviceProvider, executorProvider);
    }

    public static DiagnosticsRoutesHandler newInstance(CapigDiagnosticsService service) {
        return new DiagnosticsRoutesHandler(service);
    }
}

