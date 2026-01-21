/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.autoscale.AutoscaleManager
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
package com.facebook.business.cloudbridge.hub.web.scaling;

import com.facebook.business.cloudbridge.autoscale.AutoscaleManager;
import com.facebook.business.cloudbridge.hub.web.scaling.ReconcileScalingHandler;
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
public final class ReconcileScalingHandler_Factory
implements Factory<ReconcileScalingHandler> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AutoscaleManager> autoscaleManagerProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public ReconcileScalingHandler_Factory(Provider<ConfigDao> configDaoProvider, Provider<AutoscaleManager> autoscaleManagerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.configDaoProvider = configDaoProvider;
        this.autoscaleManagerProvider = autoscaleManagerProvider;
        this.executorProvider = executorProvider;
    }

    public ReconcileScalingHandler get() {
        ReconcileScalingHandler instance = ReconcileScalingHandler_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (AutoscaleManager)this.autoscaleManagerProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static ReconcileScalingHandler_Factory create(Provider<ConfigDao> configDaoProvider, Provider<AutoscaleManager> autoscaleManagerProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new ReconcileScalingHandler_Factory(configDaoProvider, autoscaleManagerProvider, executorProvider);
    }

    public static ReconcileScalingHandler newInstance(ConfigDao configDao, AutoscaleManager autoscaleManager) {
        return new ReconcileScalingHandler(configDao, autoscaleManager);
    }
}

