/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraTenantPreMigrationServiceImpl_Factory
implements Factory<InfraTenantPreMigrationServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public InfraTenantPreMigrationServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<TenantManager> tenantManagerProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<ConfigDao> configDaoProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.tenantMigrationConfigDbDaoProvider = tenantMigrationConfigDbDaoProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public InfraTenantPreMigrationServiceImpl get() {
        return InfraTenantPreMigrationServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDaoProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static InfraTenantPreMigrationServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<TenantManager> tenantManagerProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<ConfigDao> configDaoProvider) {
        return new InfraTenantPreMigrationServiceImpl_Factory(remoteInstanceClientProvider, infraMigrationConfigDbDaoProvider, tenantManagerProvider, tenantMigrationConfigDbDaoProvider, configDaoProvider);
    }

    public static InfraTenantPreMigrationServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, InfraMigrationConfigDbDao infraMigrationConfigDbDao, TenantManager tenantManager, TenantMigrationConfigDbDao tenantMigrationConfigDbDao, ConfigDao configDao) {
        return new InfraTenantPreMigrationServiceImpl(remoteInstanceClient, infraMigrationConfigDbDao, tenantManager, tenantMigrationConfigDbDao, configDao);
    }
}

