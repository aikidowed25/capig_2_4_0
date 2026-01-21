/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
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

import com.facebook.business.audience.consumer.services.interfaces.AudienceConsumerService;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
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
public final class CustomAudienceHandler_Factory
implements Factory<CustomAudienceHandler> {
    private final Provider<AudienceConsumerService> serviceProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public CustomAudienceHandler_Factory(Provider<AudienceConsumerService> serviceProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.serviceProvider = serviceProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.executorProvider = executorProvider;
    }

    public CustomAudienceHandler get() {
        CustomAudienceHandler instance = CustomAudienceHandler_Factory.newInstance((AudienceConsumerService)this.serviceProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static CustomAudienceHandler_Factory create(Provider<AudienceConsumerService> serviceProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new CustomAudienceHandler_Factory(serviceProvider, tenantDbDaoProvider, ahpConfigFeaturesProvider, executorProvider);
    }

    public static CustomAudienceHandler newInstance(AudienceConsumerService service, TenantDbDao tenantDbDao, AHPConfigFeatures ahpConfigFeatures) {
        return new CustomAudienceHandler(service, tenantDbDao, ahpConfigFeatures);
    }
}

