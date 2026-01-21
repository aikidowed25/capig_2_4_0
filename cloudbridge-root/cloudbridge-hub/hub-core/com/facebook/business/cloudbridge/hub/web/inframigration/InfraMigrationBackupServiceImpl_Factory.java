/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationService
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.capig.data.portability.CapigDataMigrationService;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationBackupServiceImpl_Factory
implements Factory<InfraMigrationBackupServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<CapigDataBackupAndRestoreService> capigBackupAndRestoreServiceProvider;
    private final Provider<HubDataBackupAndRestoreService> hubDataBackupAndRestoreServiceProvider;
    private final Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;
    private final Provider<BackupEncryptionService> backupEncryptionServiceProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<CapigDataMigrationService> capigDataMigrationServiceProvider;
    private final Provider<UserDataBackupService> userDataBackupServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public InfraMigrationBackupServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<CapigDataBackupAndRestoreService> capigBackupAndRestoreServiceProvider, Provider<HubDataBackupAndRestoreService> hubDataBackupAndRestoreServiceProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<CapigDataMigrationService> capigDataMigrationServiceProvider, Provider<UserDataBackupService> userDataBackupServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider, Provider<DomainHelper> domainHelperProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.capigBackupAndRestoreServiceProvider = capigBackupAndRestoreServiceProvider;
        this.hubDataBackupAndRestoreServiceProvider = hubDataBackupAndRestoreServiceProvider;
        this.tenantMigrationConfigDbDaoProvider = tenantMigrationConfigDbDaoProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
        this.backupEncryptionServiceProvider = backupEncryptionServiceProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.capigDataMigrationServiceProvider = capigDataMigrationServiceProvider;
        this.userDataBackupServiceProvider = userDataBackupServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.infraTenantPreMigrationServiceProvider = infraTenantPreMigrationServiceProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public InfraMigrationBackupServiceImpl get() {
        return InfraMigrationBackupServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (CapigDataBackupAndRestoreService)this.capigBackupAndRestoreServiceProvider.get(), (HubDataBackupAndRestoreService)this.hubDataBackupAndRestoreServiceProvider.get(), (TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDaoProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get(), (BackupEncryptionService)this.backupEncryptionServiceProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (CapigDataMigrationService)this.capigDataMigrationServiceProvider.get(), (UserDataBackupService)this.userDataBackupServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (InfraTenantPreMigrationService)this.infraTenantPreMigrationServiceProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static InfraMigrationBackupServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<CapigDataBackupAndRestoreService> capigBackupAndRestoreServiceProvider, Provider<HubDataBackupAndRestoreService> hubDataBackupAndRestoreServiceProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<CapigDataMigrationService> capigDataMigrationServiceProvider, Provider<UserDataBackupService> userDataBackupServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<InfraTenantPreMigrationService> infraTenantPreMigrationServiceProvider, Provider<DomainHelper> domainHelperProvider) {
        return new InfraMigrationBackupServiceImpl_Factory(remoteInstanceClientProvider, capigBackupAndRestoreServiceProvider, hubDataBackupAndRestoreServiceProvider, tenantMigrationConfigDbDaoProvider, infraMigrationConfigDbDaoProvider, backupEncryptionServiceProvider, tenantDbDaoProvider, capigDataMigrationServiceProvider, userDataBackupServiceProvider, clusterMetadataProvider, infraTenantPreMigrationServiceProvider, domainHelperProvider);
    }

    public static InfraMigrationBackupServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, CapigDataBackupAndRestoreService capigBackupAndRestoreService, HubDataBackupAndRestoreService hubDataBackupAndRestoreService, TenantMigrationConfigDbDao tenantMigrationConfigDbDao, InfraMigrationConfigDbDao infraMigrationConfigDbDao, BackupEncryptionService backupEncryptionService, TenantDbDao tenantDbDao, CapigDataMigrationService capigDataMigrationService, UserDataBackupService userDataBackupService, ClusterMetadata clusterMetadata, InfraTenantPreMigrationService infraTenantPreMigrationService, DomainHelper domainHelper) {
        return new InfraMigrationBackupServiceImpl(remoteInstanceClient, capigBackupAndRestoreService, hubDataBackupAndRestoreService, tenantMigrationConfigDbDao, infraMigrationConfigDbDao, backupEncryptionService, tenantDbDao, capigDataMigrationService, userDataBackupService, clusterMetadata, infraTenantPreMigrationService, domainHelper);
    }
}

