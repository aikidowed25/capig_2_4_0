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
package com.facebook.business.cloudbridge.hub.web.activeTelemetry;

import com.facebook.business.cloudbridge.hub.web.activeTelemetry.PublishMetricsTelemetryHandler;
import com.facebook.business.cloudbridge.hub.web.activeTelemetry.TelemetryProcessor;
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
public final class PublishMetricsTelemetryHandler_Factory
implements Factory<PublishMetricsTelemetryHandler> {
    private final Provider<TelemetryProcessor> telemetryProcessorProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public PublishMetricsTelemetryHandler_Factory(Provider<TelemetryProcessor> telemetryProcessorProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.telemetryProcessorProvider = telemetryProcessorProvider;
        this.executorProvider = executorProvider;
    }

    public PublishMetricsTelemetryHandler get() {
        PublishMetricsTelemetryHandler instance = PublishMetricsTelemetryHandler_Factory.newInstance((TelemetryProcessor)this.telemetryProcessorProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static PublishMetricsTelemetryHandler_Factory create(Provider<TelemetryProcessor> telemetryProcessorProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new PublishMetricsTelemetryHandler_Factory(telemetryProcessorProvider, executorProvider);
    }

    public static PublishMetricsTelemetryHandler newInstance(TelemetryProcessor telemetryProcessor) {
        return new PublishMetricsTelemetryHandler(telemetryProcessor);
    }
}

