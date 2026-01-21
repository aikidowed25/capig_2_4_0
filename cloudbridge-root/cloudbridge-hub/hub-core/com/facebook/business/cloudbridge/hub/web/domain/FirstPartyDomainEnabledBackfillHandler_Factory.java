/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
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

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.web.domain.FirstPartyDomainEnabledBackfillHandler;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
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
public final class FirstPartyDomainEnabledBackfillHandler_Factory
implements Factory<FirstPartyDomainEnabledBackfillHandler> {
    private final Provider<TenantDbDao> tenantBulkDbDaoProvider;
    private final Provider<OpenBridgeClient> openBridgeClientProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public FirstPartyDomainEnabledBackfillHandler_Factory(Provider<TenantDbDao> tenantBulkDbDaoProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.tenantBulkDbDaoProvider = tenantBulkDbDaoProvider;
        this.openBridgeClientProvider = openBridgeClientProvider;
        this.executorProvider = executorProvider;
    }

    public FirstPartyDomainEnabledBackfillHandler get() {
        FirstPartyDomainEnabledBackfillHandler instance = FirstPartyDomainEnabledBackfillHandler_Factory.newInstance((TenantDbDao)this.tenantBulkDbDaoProvider.get(), (OpenBridgeClient)this.openBridgeClientProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static FirstPartyDomainEnabledBackfillHandler_Factory create(Provider<TenantDbDao> tenantBulkDbDaoProvider, Provider<OpenBridgeClient> openBridgeClientProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new FirstPartyDomainEnabledBackfillHandler_Factory(tenantBulkDbDaoProvider, openBridgeClientProvider, executorProvider);
    }

    public static FirstPartyDomainEnabledBackfillHandler newInstance(TenantDbDao tenantBulkDbDao, OpenBridgeClient openBridgeClient) {
        return new FirstPartyDomainEnabledBackfillHandler(tenantBulkDbDao, openBridgeClient);
    }
}

