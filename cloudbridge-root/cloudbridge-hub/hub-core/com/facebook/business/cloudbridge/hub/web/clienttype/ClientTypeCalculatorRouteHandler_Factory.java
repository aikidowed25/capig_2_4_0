/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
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
package com.facebook.business.cloudbridge.hub.web.clienttype;

import com.facebook.business.cloudbridge.dao.datadestination.DataDestinationDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.web.clienttype.ClientTypeCalculatorRouteHandler;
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
public final class ClientTypeCalculatorRouteHandler_Factory
implements Factory<ClientTypeCalculatorRouteHandler> {
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;
    private final Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public ClientTypeCalculatorRouteHandler_Factory(Provider<TenantDbDao> tenantDbDaoProvider, Provider<ConfigDao> configDaoProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.configDaoProvider = configDaoProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.dataDestinationDbDaoProvider = dataDestinationDbDaoProvider;
        this.executorProvider = executorProvider;
    }

    public ClientTypeCalculatorRouteHandler get() {
        ClientTypeCalculatorRouteHandler instance = ClientTypeCalculatorRouteHandler_Factory.newInstance((TenantDbDao)this.tenantDbDaoProvider.get(), (ConfigDao)this.configDaoProvider.get(), (DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get(), (DataDestinationDbDaoCacheWrapper)this.dataDestinationDbDaoProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor((SchedulerTaskBaseHandler)instance, (SchedulerTaskExecutor)((SchedulerTaskExecutor)this.executorProvider.get()));
        return instance;
    }

    public static ClientTypeCalculatorRouteHandler_Factory create(Provider<TenantDbDao> tenantDbDaoProvider, Provider<ConfigDao> configDaoProvider, Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<DataDestinationDbDaoCacheWrapper> dataDestinationDbDaoProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new ClientTypeCalculatorRouteHandler_Factory(tenantDbDaoProvider, configDaoProvider, dataSourceDbDaoProvider, dataDestinationDbDaoProvider, executorProvider);
    }

    public static ClientTypeCalculatorRouteHandler newInstance(TenantDbDao tenantDbDao, ConfigDao configDao, DataSourceDbDaoCacheWrapper dataSourceDbDao, DataDestinationDbDaoCacheWrapper dataDestinationDbDao) {
        return new ClientTypeCalculatorRouteHandler(tenantDbDao, configDao, dataSourceDbDao, dataDestinationDbDao);
    }
}

