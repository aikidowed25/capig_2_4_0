/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceAggregationHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceOptimizationHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.DiagnosticsRoutesHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.offlineEvent.FileEventsAsyncJobHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.pipelineHealth.PipelineHealthMetricsHandler
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceAggregationHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceOptimizationHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.DiagnosticsRoutesHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.offlineEvent.FileEventsAsyncJobHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.pipelineHealth.PipelineHealthMetricsHandler;
import com.facebook.business.cloudbridge.capig.main.CapigInternalRoutes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigInternalRoutes_Factory
implements Factory<CapigInternalRoutes> {
    private final Provider<DiagnosticsRoutesHandler> diagnosticsHandlerProvider;
    private final Provider<FileEventsAsyncJobHandler> fileEventsAsyncJobHandlerProvider;
    private final Provider<CustomAudienceHandler> customAudienceHandlerProvider;
    private final Provider<CustomAudienceAggregationHandler> customAudienceAggregationHandlerProvider;
    private final Provider<PipelineHealthMetricsHandler> pipelineHealthMetricsHandlerProvider;
    private final Provider<CustomAudienceOptimizationHandler> customAudienceOptimizationHandlerProvider;

    public CapigInternalRoutes_Factory(Provider<DiagnosticsRoutesHandler> diagnosticsHandlerProvider, Provider<FileEventsAsyncJobHandler> fileEventsAsyncJobHandlerProvider, Provider<CustomAudienceHandler> customAudienceHandlerProvider, Provider<CustomAudienceAggregationHandler> customAudienceAggregationHandlerProvider, Provider<PipelineHealthMetricsHandler> pipelineHealthMetricsHandlerProvider, Provider<CustomAudienceOptimizationHandler> customAudienceOptimizationHandlerProvider) {
        this.diagnosticsHandlerProvider = diagnosticsHandlerProvider;
        this.fileEventsAsyncJobHandlerProvider = fileEventsAsyncJobHandlerProvider;
        this.customAudienceHandlerProvider = customAudienceHandlerProvider;
        this.customAudienceAggregationHandlerProvider = customAudienceAggregationHandlerProvider;
        this.pipelineHealthMetricsHandlerProvider = pipelineHealthMetricsHandlerProvider;
        this.customAudienceOptimizationHandlerProvider = customAudienceOptimizationHandlerProvider;
    }

    public CapigInternalRoutes get() {
        return CapigInternalRoutes_Factory.newInstance((DiagnosticsRoutesHandler)this.diagnosticsHandlerProvider.get(), (FileEventsAsyncJobHandler)this.fileEventsAsyncJobHandlerProvider.get(), (CustomAudienceHandler)this.customAudienceHandlerProvider.get(), (CustomAudienceAggregationHandler)this.customAudienceAggregationHandlerProvider.get(), (PipelineHealthMetricsHandler)this.pipelineHealthMetricsHandlerProvider.get(), (CustomAudienceOptimizationHandler)this.customAudienceOptimizationHandlerProvider.get());
    }

    public static CapigInternalRoutes_Factory create(Provider<DiagnosticsRoutesHandler> diagnosticsHandlerProvider, Provider<FileEventsAsyncJobHandler> fileEventsAsyncJobHandlerProvider, Provider<CustomAudienceHandler> customAudienceHandlerProvider, Provider<CustomAudienceAggregationHandler> customAudienceAggregationHandlerProvider, Provider<PipelineHealthMetricsHandler> pipelineHealthMetricsHandlerProvider, Provider<CustomAudienceOptimizationHandler> customAudienceOptimizationHandlerProvider) {
        return new CapigInternalRoutes_Factory(diagnosticsHandlerProvider, fileEventsAsyncJobHandlerProvider, customAudienceHandlerProvider, customAudienceAggregationHandlerProvider, pipelineHealthMetricsHandlerProvider, customAudienceOptimizationHandlerProvider);
    }

    public static CapigInternalRoutes newInstance(DiagnosticsRoutesHandler diagnosticsHandler, FileEventsAsyncJobHandler fileEventsAsyncJobHandler, CustomAudienceHandler customAudienceHandler, CustomAudienceAggregationHandler customAudienceAggregationHandler, PipelineHealthMetricsHandler pipelineHealthMetricsHandler, CustomAudienceOptimizationHandler customAudienceOptimizationHandler) {
        return new CapigInternalRoutes(diagnosticsHandler, fileEventsAsyncJobHandler, customAudienceHandler, customAudienceAggregationHandler, pipelineHealthMetricsHandler, customAudienceOptimizationHandler);
    }
}

