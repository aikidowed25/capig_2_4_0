/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskBaseHandler_MembersInjector
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk;

import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSDKConfigSyncRoutesHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSDKConfigSyncService;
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
public final class AppSDKConfigSyncRoutesHandler_Factory
implements Factory<AppSDKConfigSyncRoutesHandler> {
    private final Provider<AppSDKConfigSyncService> serviceProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public AppSDKConfigSyncRoutesHandler_Factory(Provider<AppSDKConfigSyncService> serviceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.serviceProvider = serviceProvider;
        this.executorProvider = executorProvider;
    }

    public AppSDKConfigSyncRoutesHandler get() {
        AppSDKConfigSyncRoutesHandler instance = AppSDKConfigSyncRoutesHandler_Factory.newInstance((AppSDKConfigSyncService)((Object)this.serviceProvider.get()));
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static AppSDKConfigSyncRoutesHandler_Factory create(Provider<AppSDKConfigSyncService> serviceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new AppSDKConfigSyncRoutesHandler_Factory(serviceProvider, executorProvider);
    }

    public static AppSDKConfigSyncRoutesHandler newInstance(AppSDKConfigSyncService service) {
        return new AppSDKConfigSyncRoutesHandler(service);
    }
}

