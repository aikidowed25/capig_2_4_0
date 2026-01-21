/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.update;

import com.facebook.business.cloudbridge.hub.web.update.AutomaticUpdateStatusSyncHandler;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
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
public final class AutomaticUpdateStatusSyncHandler_Factory
implements Factory<AutomaticUpdateStatusSyncHandler> {
    private final Provider<AutomaticUpdateManager> automaticUpdateManagerProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public AutomaticUpdateStatusSyncHandler_Factory(Provider<AutomaticUpdateManager> automaticUpdateManagerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.automaticUpdateManagerProvider = automaticUpdateManagerProvider;
        this.executorProvider = executorProvider;
    }

    public AutomaticUpdateStatusSyncHandler get() {
        AutomaticUpdateStatusSyncHandler instance = AutomaticUpdateStatusSyncHandler_Factory.newInstance((AutomaticUpdateManager)this.automaticUpdateManagerProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static AutomaticUpdateStatusSyncHandler_Factory create(Provider<AutomaticUpdateManager> automaticUpdateManagerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new AutomaticUpdateStatusSyncHandler_Factory(automaticUpdateManagerProvider, executorProvider);
    }

    public static AutomaticUpdateStatusSyncHandler newInstance(AutomaticUpdateManager automaticUpdateManager) {
        return new AutomaticUpdateStatusSyncHandler(automaticUpdateManager);
    }
}

