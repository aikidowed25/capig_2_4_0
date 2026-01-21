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
package com.facebook.business.cloudbridge.hub.web.datausage.handler;

import com.facebook.business.cloudbridge.hub.web.datausage.PipelineUsageService;
import com.facebook.business.cloudbridge.hub.web.datausage.handler.DataUsageRoutesHandler;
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
public final class DataUsageRoutesHandler_Factory
implements Factory<DataUsageRoutesHandler> {
    private final Provider<PipelineUsageService> pipelineUsageServiceProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public DataUsageRoutesHandler_Factory(Provider<PipelineUsageService> pipelineUsageServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.pipelineUsageServiceProvider = pipelineUsageServiceProvider;
        this.executorProvider = executorProvider;
    }

    public DataUsageRoutesHandler get() {
        DataUsageRoutesHandler instance = DataUsageRoutesHandler_Factory.newInstance((PipelineUsageService)((Object)this.pipelineUsageServiceProvider.get()));
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static DataUsageRoutesHandler_Factory create(Provider<PipelineUsageService> pipelineUsageServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new DataUsageRoutesHandler_Factory(pipelineUsageServiceProvider, executorProvider);
    }

    public static DataUsageRoutesHandler newInstance(PipelineUsageService pipelineUsageService) {
        return new DataUsageRoutesHandler(pipelineUsageService);
    }
}

