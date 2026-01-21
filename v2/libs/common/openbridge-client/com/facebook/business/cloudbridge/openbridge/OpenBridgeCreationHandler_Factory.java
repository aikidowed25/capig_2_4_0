/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.BootstrapOptions
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTaskExecutor
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.infra.core.BootstrapOptions;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientDomainService;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeCreationHandler;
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
public final class OpenBridgeCreationHandler_Factory
implements Factory<OpenBridgeCreationHandler> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider;
    private final Provider<BootstrapOptions> optionsProvider;
    private final Provider<SchedulerTaskExecutor> executorProvider;

    public OpenBridgeCreationHandler_Factory(Provider<ConfigDao> configDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<BootstrapOptions> optionsProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        this.configDaoProvider = configDaoProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.openBridgeClientDomainServiceProvider = openBridgeClientDomainServiceProvider;
        this.optionsProvider = optionsProvider;
        this.executorProvider = executorProvider;
    }

    public OpenBridgeCreationHandler get() {
        OpenBridgeCreationHandler instance = OpenBridgeCreationHandler_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (OpenBridgeClientDomainService)this.openBridgeClientDomainServiceProvider.get(), (BootstrapOptions)this.optionsProvider.get());
        SchedulerTaskBaseHandler_MembersInjector.injectExecutor(instance, (SchedulerTaskExecutor)this.executorProvider.get());
        return instance;
    }

    public static OpenBridgeCreationHandler_Factory create(Provider<ConfigDao> configDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<OpenBridgeClientDomainService> openBridgeClientDomainServiceProvider, Provider<BootstrapOptions> optionsProvider, Provider<SchedulerTaskExecutor> executorProvider) {
        return new OpenBridgeCreationHandler_Factory(configDaoProvider, tenantDbDaoProvider, clusterMetadataProvider, openBridgeClientDomainServiceProvider, optionsProvider, executorProvider);
    }

    public static OpenBridgeCreationHandler newInstance(ConfigDao configDao, TenantDbDao tenantDbDao, ClusterMetadata clusterMetadata, OpenBridgeClientDomainService openBridgeClientDomainService, BootstrapOptions options) {
        return new OpenBridgeCreationHandler(configDao, tenantDbDao, clusterMetadata, openBridgeClientDomainService, options);
    }
}

