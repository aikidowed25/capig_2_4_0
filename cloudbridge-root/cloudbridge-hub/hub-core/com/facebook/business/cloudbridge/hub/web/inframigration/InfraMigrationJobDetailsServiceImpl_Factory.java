/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationJobDetailsServiceImpl_Factory
implements Factory<InfraMigrationJobDetailsServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;
    private final Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider;
    private final Provider<DatasetMigrationConfigDbDao> datasetMigrationConfigDbDaoProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public InfraMigrationJobDetailsServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<DatasetMigrationConfigDbDao> datasetMigrationConfigDbDaoProvider, Provider<DomainHelper> domainHelperProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
        this.tenantMigrationConfigDbDaoProvider = tenantMigrationConfigDbDaoProvider;
        this.datasetMigrationConfigDbDaoProvider = datasetMigrationConfigDbDaoProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public InfraMigrationJobDetailsServiceImpl get() {
        return InfraMigrationJobDetailsServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get(), (TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDaoProvider.get(), (DatasetMigrationConfigDbDao)this.datasetMigrationConfigDbDaoProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static InfraMigrationJobDetailsServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<DatasetMigrationConfigDbDao> datasetMigrationConfigDbDaoProvider, Provider<DomainHelper> domainHelperProvider) {
        return new InfraMigrationJobDetailsServiceImpl_Factory(remoteInstanceClientProvider, infraMigrationConfigDbDaoProvider, tenantMigrationConfigDbDaoProvider, datasetMigrationConfigDbDaoProvider, domainHelperProvider);
    }

    public static InfraMigrationJobDetailsServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, InfraMigrationConfigDbDao infraMigrationConfigDbDao, TenantMigrationConfigDbDao tenantMigrationConfigDbDao, DatasetMigrationConfigDbDao datasetMigrationConfigDbDao, DomainHelper domainHelper) {
        return new InfraMigrationJobDetailsServiceImpl(remoteInstanceClient, infraMigrationConfigDbDao, tenantMigrationConfigDbDao, datasetMigrationConfigDbDao, domainHelper);
    }
}

