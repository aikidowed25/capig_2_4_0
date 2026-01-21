/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.MembersInjector
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.QualifierMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.domain;

import com.facebook.business.cloudbridge.hub.web.domain.DomainSetupChangeDetectorHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
public final class DomainSetupChangeDetectorHandler_MembersInjector
implements MembersInjector<DomainSetupChangeDetectorHandler> {
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public DomainSetupChangeDetectorHandler_MembersInjector(Provider<SchedulerTaskExecutor> executorProvider) {
        this.executorProvider = executorProvider;
    }

    public static MembersInjector<DomainSetupChangeDetectorHandler> create(Provider<SchedulerTaskExecutor> executorProvider) {
        return new DomainSetupChangeDetectorHandler_MembersInjector(executorProvider);
    }

    public void injectMembers(DomainSetupChangeDetectorHandler instance) {
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
    }
}

