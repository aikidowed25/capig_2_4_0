/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.pipelineHealth;

import com.facebook.business.cloudbridge.capig.controlplane.web.pipelineHealth.PipelineHealthMetricsHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import com.facebook.business.pipeline.health.PipelineHealthMetricsService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PipelineHealthMetricsHandler_Factory
implements Factory<PipelineHealthMetricsHandler> {
    private final Provider<AHPConfigFeatures> featuresProvider;
    private final Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider;
    private final Provider<PipelineHealthMetricsService> serviceProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public PipelineHealthMetricsHandler_Factory(Provider<AHPConfigFeatures> featuresProvider, Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<PipelineHealthMetricsService> serviceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.featuresProvider = featuresProvider;
        this.asyncJobTriggerServiceProvider = asyncJobTriggerServiceProvider;
        this.serviceProvider = serviceProvider;
        this.executorProvider = executorProvider;
    }

    public PipelineHealthMetricsHandler get() {
        PipelineHealthMetricsHandler instance = PipelineHealthMetricsHandler_Factory.newInstance((AHPConfigFeatures)this.featuresProvider.get(), (AsyncJobTriggerService)this.asyncJobTriggerServiceProvider.get(), (PipelineHealthMetricsService)this.serviceProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static PipelineHealthMetricsHandler_Factory create(Provider<AHPConfigFeatures> featuresProvider, Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<PipelineHealthMetricsService> serviceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new PipelineHealthMetricsHandler_Factory(featuresProvider, asyncJobTriggerServiceProvider, serviceProvider, executorProvider);
    }

    public static PipelineHealthMetricsHandler newInstance(AHPConfigFeatures features, AsyncJobTriggerService asyncJobTriggerService, PipelineHealthMetricsService service) {
        return new PipelineHealthMetricsHandler(features, asyncJobTriggerService, service);
    }
}

