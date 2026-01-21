/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.daos.interfaces.AudienceDao
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.audience;

import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceOptimizationHandler;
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
public final class CustomAudienceOptimizationHandler_Factory
implements Factory<CustomAudienceOptimizationHandler> {
    private final Provider<AudienceDao> audienceDaoProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public CustomAudienceOptimizationHandler_Factory(Provider<AudienceDao> audienceDaoProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.audienceDaoProvider = audienceDaoProvider;
        this.executorProvider = executorProvider;
    }

    public CustomAudienceOptimizationHandler get() {
        CustomAudienceOptimizationHandler instance = CustomAudienceOptimizationHandler_Factory.newInstance((AudienceDao)this.audienceDaoProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static CustomAudienceOptimizationHandler_Factory create(Provider<AudienceDao> audienceDaoProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new CustomAudienceOptimizationHandler_Factory(audienceDaoProvider, executorProvider);
    }

    public static CustomAudienceOptimizationHandler newInstance(AudienceDao audienceDao) {
        return new CustomAudienceOptimizationHandler(audienceDao);
    }
}

