/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.recovery;

import com.facebook.business.cloudbridge.hub.web.recovery.RecoveryTriggerHandler;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerService;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RecoveryTriggerHandler_Factory
implements Factory<RecoveryTriggerHandler> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public RecoveryTriggerHandler_Factory(Provider<ConfigDao> configDaoProvider, Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.configDaoProvider = configDaoProvider;
        this.asyncJobTriggerServiceProvider = asyncJobTriggerServiceProvider;
        this.executorProvider = executorProvider;
    }

    public RecoveryTriggerHandler get() {
        RecoveryTriggerHandler instance = RecoveryTriggerHandler_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (AsyncJobTriggerService)this.asyncJobTriggerServiceProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static RecoveryTriggerHandler_Factory create(Provider<ConfigDao> configDaoProvider, Provider<AsyncJobTriggerService> asyncJobTriggerServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new RecoveryTriggerHandler_Factory(configDaoProvider, asyncJobTriggerServiceProvider, executorProvider);
    }

    public static RecoveryTriggerHandler newInstance(ConfigDao configDao, AsyncJobTriggerService asyncJobTriggerService) {
        return new RecoveryTriggerHandler(configDao, asyncJobTriggerService);
    }
}

