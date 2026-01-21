/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.MembersInjector
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.QualifierMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cdn;

import com.facebook.business.cloudbridge.cdn.IndependentPixelVersionUpdateHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
public final class IndependentPixelVersionUpdateHandler_MembersInjector
implements MembersInjector<IndependentPixelVersionUpdateHandler> {
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public IndependentPixelVersionUpdateHandler_MembersInjector(Provider<SchedulerTaskExecutor> executorProvider) {
        this.executorProvider = executorProvider;
    }

    public static MembersInjector<IndependentPixelVersionUpdateHandler> create(Provider<SchedulerTaskExecutor> executorProvider) {
        return new IndependentPixelVersionUpdateHandler_MembersInjector(executorProvider);
    }

    public void injectMembers(IndependentPixelVersionUpdateHandler instance) {
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor(instance, (SchedulerTaskExecutor)this.executorProvider.get());
    }
}

