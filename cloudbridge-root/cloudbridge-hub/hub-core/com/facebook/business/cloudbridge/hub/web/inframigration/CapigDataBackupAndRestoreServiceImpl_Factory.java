/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationService
 *  com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.capig.data.portability.CapigDataMigrationService;
import com.facebook.business.cloudbridge.dao.inframigration.DatasetMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigDataBackupAndRestoreServiceImpl_Factory
implements Factory<CapigDataBackupAndRestoreServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;
    private final Provider<DatasetMigrationConfigDbDao> datasetMigrationConfigDbDaoProvider;
    private final Provider<CapigDataMigrationService> capigDataMigrationServiceProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;

    public CapigDataBackupAndRestoreServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<DatasetMigrationConfigDbDao> datasetMigrationConfigDbDaoProvider, Provider<CapigDataMigrationService> capigDataMigrationServiceProvider, Provider<TenantDbDao> tenantDbDaoProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.tenantMigrationConfigDbDaoProvider = tenantMigrationConfigDbDaoProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
        this.datasetMigrationConfigDbDaoProvider = datasetMigrationConfigDbDaoProvider;
        this.capigDataMigrationServiceProvider = capigDataMigrationServiceProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
    }

    public CapigDataBackupAndRestoreServiceImpl get() {
        return CapigDataBackupAndRestoreServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDaoProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get(), (DatasetMigrationConfigDbDao)this.datasetMigrationConfigDbDaoProvider.get(), (CapigDataMigrationService)this.capigDataMigrationServiceProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get());
    }

    public static CapigDataBackupAndRestoreServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<DatasetMigrationConfigDbDao> datasetMigrationConfigDbDaoProvider, Provider<CapigDataMigrationService> capigDataMigrationServiceProvider, Provider<TenantDbDao> tenantDbDaoProvider) {
        return new CapigDataBackupAndRestoreServiceImpl_Factory(remoteInstanceClientProvider, tenantMigrationConfigDbDaoProvider, infraMigrationConfigDbDaoProvider, datasetMigrationConfigDbDaoProvider, capigDataMigrationServiceProvider, tenantDbDaoProvider);
    }

    public static CapigDataBackupAndRestoreServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, TenantMigrationConfigDbDao tenantMigrationConfigDbDao, InfraMigrationConfigDbDao infraMigrationConfigDbDao, DatasetMigrationConfigDbDao datasetMigrationConfigDbDao, CapigDataMigrationService capigDataMigrationService, TenantDbDao tenantDbDao) {
        return new CapigDataBackupAndRestoreServiceImpl(remoteInstanceClient, tenantMigrationConfigDbDao, infraMigrationConfigDbDao, datasetMigrationConfigDbDao, capigDataMigrationService, tenantDbDao);
    }
}

