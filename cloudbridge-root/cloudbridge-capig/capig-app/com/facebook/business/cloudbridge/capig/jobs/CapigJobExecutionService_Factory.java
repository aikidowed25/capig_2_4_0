/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.FileEventsHandler
 *  com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.jobs;

import com.facebook.business.cloudbridge.capig.jobs.CapigJobExecutionService;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandler;
import com.facebook.business.cloudbridge.telemetry.InfraTelemetryPublisher;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigJobExecutionService_Factory
implements Factory<CapigJobExecutionService> {
    private final Provider<InfraTelemetryPublisher> telemetryPublisherProvider;
    private final Provider<FileEventsHandler> fileEventsHandlerProvider;
    private final Provider<PipelineHealthMetricsService> pipelineHealthMetricsServiceProvider;

    public CapigJobExecutionService_Factory(Provider<InfraTelemetryPublisher> telemetryPublisherProvider, Provider<FileEventsHandler> fileEventsHandlerProvider, Provider<PipelineHealthMetricsService> pipelineHealthMetricsServiceProvider) {
        this.telemetryPublisherProvider = telemetryPublisherProvider;
        this.fileEventsHandlerProvider = fileEventsHandlerProvider;
        this.pipelineHealthMetricsServiceProvider = pipelineHealthMetricsServiceProvider;
    }

    public CapigJobExecutionService get() {
        return CapigJobExecutionService_Factory.newInstance((InfraTelemetryPublisher)this.telemetryPublisherProvider.get(), (FileEventsHandler)this.fileEventsHandlerProvider.get(), (PipelineHealthMetricsService)this.pipelineHealthMetricsServiceProvider.get());
    }

    public static CapigJobExecutionService_Factory create(Provider<InfraTelemetryPublisher> telemetryPublisherProvider, Provider<FileEventsHandler> fileEventsHandlerProvider, Provider<PipelineHealthMetricsService> pipelineHealthMetricsServiceProvider) {
        return new CapigJobExecutionService_Factory(telemetryPublisherProvider, fileEventsHandlerProvider, pipelineHealthMetricsServiceProvider);
    }

    public static CapigJobExecutionService newInstance(InfraTelemetryPublisher telemetryPublisher, FileEventsHandler fileEventsHandler, PipelineHealthMetricsService pipelineHealthMetricsService) {
        return new CapigJobExecutionService(telemetryPublisher, fileEventsHandler, pipelineHealthMetricsService);
    }
}

