/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.ConfigRepository
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.config;

import com.facebook.business.cloudbridge.config.access.ConfigRepository;
import com.facebook.business.cloudbridge.hub.web.config.ConfigRepositoryCleanUpHandler;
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
public final class ConfigRepositoryCleanUpHandler_Factory
implements Factory<ConfigRepositoryCleanUpHandler> {
    private final Provider<ConfigRepository> configRepositoryProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public ConfigRepositoryCleanUpHandler_Factory(Provider<ConfigRepository> configRepositoryProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.configRepositoryProvider = configRepositoryProvider;
        this.executorProvider = executorProvider;
    }

    public ConfigRepositoryCleanUpHandler get() {
        ConfigRepositoryCleanUpHandler instance = ConfigRepositoryCleanUpHandler_Factory.newInstance((ConfigRepository)this.configRepositoryProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static ConfigRepositoryCleanUpHandler_Factory create(Provider<ConfigRepository> configRepositoryProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new ConfigRepositoryCleanUpHandler_Factory(configRepositoryProvider, executorProvider);
    }

    public static ConfigRepositoryCleanUpHandler newInstance(ConfigRepository configRepository) {
        return new ConfigRepositoryCleanUpHandler(configRepository);
    }
}

