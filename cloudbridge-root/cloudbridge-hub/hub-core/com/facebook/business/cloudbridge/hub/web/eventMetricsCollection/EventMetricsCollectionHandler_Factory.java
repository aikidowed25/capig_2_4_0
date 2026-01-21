/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.eventMetricsCollection;

import com.facebook.business.cloudbridge.hub.web.eventMetricsCollection.EventMetricsCollectionHandler;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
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
public final class EventMetricsCollectionHandler_Factory
implements Factory<EventMetricsCollectionHandler> {
    private final Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public EventMetricsCollectionHandler_Factory(Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.asyncJobTriggerServiceProvider = asyncJobTriggerServiceProvider;
        this.executorProvider = executorProvider;
    }

    public EventMetricsCollectionHandler get() {
        EventMetricsCollectionHandler instance = EventMetricsCollectionHandler_Factory.newInstance((AsyncJobTriggerService)this.asyncJobTriggerServiceProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static EventMetricsCollectionHandler_Factory create(Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new EventMetricsCollectionHandler_Factory(asyncJobTriggerServiceProvider, executorProvider);
    }

    public static EventMetricsCollectionHandler newInstance(AsyncJobTriggerService asyncJobTriggerService) {
        return new EventMetricsCollectionHandler(asyncJobTriggerService);
    }
}

