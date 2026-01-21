/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.daos.interfaces.AudienceDao
 *  com.facebook.business.audience.daos.interfaces.AudienceStoreDao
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

import com.facebook.business.audience.daos.interfaces.AudienceDao;
import com.facebook.business.audience.daos.interfaces.AudienceStoreDao;
import com.facebook.business.cloudbridge.capig.controlplane.web.audience.CustomAudienceAggregationHandler;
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
public final class CustomAudienceAggregationHandler_Factory
implements Factory<CustomAudienceAggregationHandler> {
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<AudienceStoreDao> audienceStoreDaoProvider;
    private final Provider<AudienceDao> audienceDaoProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public CustomAudienceAggregationHandler_Factory(Provider<TenantDbDao> tenantDbDaoProvider, Provider<AudienceStoreDao> audienceStoreDaoProvider, Provider<AudienceDao> audienceDaoProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.audienceStoreDaoProvider = audienceStoreDaoProvider;
        this.audienceDaoProvider = audienceDaoProvider;
        this.executorProvider = executorProvider;
    }

    public CustomAudienceAggregationHandler get() {
        CustomAudienceAggregationHandler instance = CustomAudienceAggregationHandler_Factory.newInstance((TenantDbDao)this.tenantDbDaoProvider.get(), (AudienceStoreDao)this.audienceStoreDaoProvider.get(), (AudienceDao)this.audienceDaoProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static CustomAudienceAggregationHandler_Factory create(Provider<TenantDbDao> tenantDbDaoProvider, Provider<AudienceStoreDao> audienceStoreDaoProvider, Provider<AudienceDao> audienceDaoProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new CustomAudienceAggregationHandler_Factory(tenantDbDaoProvider, audienceStoreDaoProvider, audienceDaoProvider, executorProvider);
    }

    public static CustomAudienceAggregationHandler newInstance(TenantDbDao tenantDbDao, AudienceStoreDao audienceStoreDao, AudienceDao audienceDao) {
        return new CustomAudienceAggregationHandler(tenantDbDao, audienceStoreDao, audienceDao);
    }
}

