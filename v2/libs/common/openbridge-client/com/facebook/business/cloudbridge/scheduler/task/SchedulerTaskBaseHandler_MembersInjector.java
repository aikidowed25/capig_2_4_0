/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.MembersInjector
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.InjectedFieldSignature
 *  dagger.internal.QualifierMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.scheduler.task;

import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.InjectedFieldSignature;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
public final class SchedulerTaskBaseHandler_MembersInjector
implements MembersInjector<SchedulerTaskBaseHandler> {
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public SchedulerTaskBaseHandler_MembersInjector(Provider<SchedulerTaskExecutor> executorProvider) {
        this.executorProvider = executorProvider;
    }

    public static MembersInjector<SchedulerTaskBaseHandler> create(Provider<SchedulerTaskExecutor> executorProvider) {
        return new SchedulerTaskBaseHandler_MembersInjector(executorProvider);
    }

    public void injectMembers(SchedulerTaskBaseHandler instance) {
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor(instance, (SchedulerTaskExecutor)this.executorProvider.get());
    }

    @InjectedFieldSignature(value="com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler.executor")
    public static void injectExecutor(SchedulerTaskBaseHandler instance, SchedulerTaskExecutor executor) {
        instance.executor = executor;
    }
}

