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
package com.facebook.business.cloudbridge.hub.web.config;

import com.facebook.business.cloudbridge.hub.web.config.FeatureRolloutSyncHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import dagger.MembersInjector;
import dagger.internal.DaggerGenerated;
import dagger.internal.QualifierMetadata;
import javax.inject.Provider;

@QualifierMetadata
@DaggerGenerated
public final class FeatureRolloutSyncHandler_MembersInjector
implements MembersInjector<FeatureRolloutSyncHandler> {
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public FeatureRolloutSyncHandler_MembersInjector(Provider<SchedulerTaskExecutor> executorProvider) {
        this.executorProvider = executorProvider;
    }

    public static MembersInjector<FeatureRolloutSyncHandler> create(Provider<SchedulerTaskExecutor> executorProvider) {
        return new FeatureRolloutSyncHandler_MembersInjector(executorProvider);
    }

    public void injectMembers(FeatureRolloutSyncHandler instance) {
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
    }
}

