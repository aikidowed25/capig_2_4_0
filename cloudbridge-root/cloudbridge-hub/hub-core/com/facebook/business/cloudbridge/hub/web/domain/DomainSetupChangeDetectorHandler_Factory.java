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
package com.facebook.business.cloudbridge.hub.web.domain;

import com.facebook.business.cloudbridge.hub.web.domain.CloudFlareDomainSetupChangeDetectorService;
import com.facebook.business.cloudbridge.hub.web.domain.DomainSetupChangeDetectorHandler;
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
public final class DomainSetupChangeDetectorHandler_Factory
implements Factory<DomainSetupChangeDetectorHandler> {
    private final Provider<CloudFlareDomainSetupChangeDetectorService> cloudFlareDomainSetupChangeDetectorServiceProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public DomainSetupChangeDetectorHandler_Factory(Provider<CloudFlareDomainSetupChangeDetectorService> cloudFlareDomainSetupChangeDetectorServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.cloudFlareDomainSetupChangeDetectorServiceProvider = cloudFlareDomainSetupChangeDetectorServiceProvider;
        this.executorProvider = executorProvider;
    }

    public DomainSetupChangeDetectorHandler get() {
        DomainSetupChangeDetectorHandler instance = DomainSetupChangeDetectorHandler_Factory.newInstance((CloudFlareDomainSetupChangeDetectorService)this.cloudFlareDomainSetupChangeDetectorServiceProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static DomainSetupChangeDetectorHandler_Factory create(Provider<CloudFlareDomainSetupChangeDetectorService> cloudFlareDomainSetupChangeDetectorServiceProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new DomainSetupChangeDetectorHandler_Factory(cloudFlareDomainSetupChangeDetectorServiceProvider, executorProvider);
    }

    public static DomainSetupChangeDetectorHandler newInstance(CloudFlareDomainSetupChangeDetectorService cloudFlareDomainSetupChangeDetectorService) {
        return new DomainSetupChangeDetectorHandler(cloudFlareDomainSetupChangeDetectorService);
    }
}

