/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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
package com.facebook.business.cloudbridge.hub.web.inframigration.handler;

import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.handler.AutomaticMigrationHandler;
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
public final class AutomaticMigrationHandler_Factory
implements Factory<AutomaticMigrationHandler> {
    private final Provider<AutomaticInfraMigrationService> automaticInfraMigrationServiceProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public AutomaticMigrationHandler_Factory(Provider<AutomaticInfraMigrationService> automaticInfraMigrationServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.automaticInfraMigrationServiceProvider = automaticInfraMigrationServiceProvider;
        this.configDaoProvider = configDaoProvider;
        this.executorProvider = executorProvider;
    }

    public AutomaticMigrationHandler get() {
        AutomaticMigrationHandler instance = AutomaticMigrationHandler_Factory.newInstance((AutomaticInfraMigrationService)this.automaticInfraMigrationServiceProvider.get(), (ConfigDao)this.configDaoProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static AutomaticMigrationHandler_Factory create(Provider<AutomaticInfraMigrationService> automaticInfraMigrationServiceProvider, Provider<ConfigDao> configDaoProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new AutomaticMigrationHandler_Factory(automaticInfraMigrationServiceProvider, configDaoProvider, executorProvider);
    }

    public static AutomaticMigrationHandler newInstance(AutomaticInfraMigrationService automaticInfraMigrationService, ConfigDao configDao) {
        return new AutomaticMigrationHandler(automaticInfraMigrationService, configDao);
    }
}

