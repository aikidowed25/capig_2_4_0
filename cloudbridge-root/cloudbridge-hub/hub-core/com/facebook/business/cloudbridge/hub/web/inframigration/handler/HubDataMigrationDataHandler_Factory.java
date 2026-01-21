/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.handler;

import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.handler.HubDataMigrationDataHandler;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HubDataMigrationDataHandler_Factory
implements Factory<HubDataMigrationDataHandler> {
    private final Provider<UserDataBackupService> userDataBackupServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider;

    public HubDataMigrationDataHandler_Factory(Provider<UserDataBackupService> userDataBackupServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider) {
        this.userDataBackupServiceProvider = userDataBackupServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.dataMigrationAuthServiceProvider = dataMigrationAuthServiceProvider;
    }

    public HubDataMigrationDataHandler get() {
        return HubDataMigrationDataHandler_Factory.newInstance((UserDataBackupService)this.userDataBackupServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (DataMigrationAuthService)this.dataMigrationAuthServiceProvider.get());
    }

    public static HubDataMigrationDataHandler_Factory create(Provider<UserDataBackupService> userDataBackupServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider) {
        return new HubDataMigrationDataHandler_Factory(userDataBackupServiceProvider, clusterMetadataProvider, tenantDbDaoProvider, dataMigrationAuthServiceProvider);
    }

    public static HubDataMigrationDataHandler newInstance(UserDataBackupService userDataBackupService, ClusterMetadata clusterMetadata, TenantDbDao tenantDbDao, DataMigrationAuthService dataMigrationAuthService) {
        return new HubDataMigrationDataHandler(userDataBackupService, clusterMetadata, tenantDbDao, dataMigrationAuthService);
    }
}

