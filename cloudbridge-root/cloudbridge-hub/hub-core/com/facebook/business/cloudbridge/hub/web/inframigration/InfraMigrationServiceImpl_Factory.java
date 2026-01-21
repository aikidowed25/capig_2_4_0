/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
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

import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationServiceImpl_Factory
implements Factory<InfraMigrationServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;
    private final Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<InfraMigrationJobDetailsService> infraMigrationJobDetailsServiceProvider;
    private final Provider<CapigDataBackupAndRestoreService> capigBackupAndRestoreServiceProvider;
    private final Provider<HubDataBackupAndRestoreService> hubDataBackupAndRestoreServiceProvider;
    private final Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider;
    private final Provider<PartnerFeaturesMigrationService> partnerFeaturesMigrationServiceProvider;

    public InfraMigrationServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<TenantManager> tenantManagerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<InfraMigrationJobDetailsService> infraMigrationJobDetailsServiceProvider, Provider<CapigDataBackupAndRestoreService> capigBackupAndRestoreServiceProvider, Provider<HubDataBackupAndRestoreService> hubDataBackupAndRestoreServiceProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider, Provider<PartnerFeaturesMigrationService> partnerFeaturesMigrationServiceProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
        this.tenantMigrationConfigDbDaoProvider = tenantMigrationConfigDbDaoProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.infraMigrationJobDetailsServiceProvider = infraMigrationJobDetailsServiceProvider;
        this.capigBackupAndRestoreServiceProvider = capigBackupAndRestoreServiceProvider;
        this.hubDataBackupAndRestoreServiceProvider = hubDataBackupAndRestoreServiceProvider;
        this.infraMigrationBackupServiceProvider = infraMigrationBackupServiceProvider;
        this.partnerFeaturesMigrationServiceProvider = partnerFeaturesMigrationServiceProvider;
    }

    public InfraMigrationServiceImpl get() {
        return InfraMigrationServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get(), (TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDaoProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (InfraMigrationJobDetailsService)this.infraMigrationJobDetailsServiceProvider.get(), (CapigDataBackupAndRestoreService)this.capigBackupAndRestoreServiceProvider.get(), (HubDataBackupAndRestoreService)this.hubDataBackupAndRestoreServiceProvider.get(), (InfraMigrationBackupService)this.infraMigrationBackupServiceProvider.get(), (PartnerFeaturesMigrationService)this.partnerFeaturesMigrationServiceProvider.get());
    }

    public static InfraMigrationServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<TenantManager> tenantManagerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<InfraMigrationJobDetailsService> infraMigrationJobDetailsServiceProvider, Provider<CapigDataBackupAndRestoreService> capigBackupAndRestoreServiceProvider, Provider<HubDataBackupAndRestoreService> hubDataBackupAndRestoreServiceProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider, Provider<PartnerFeaturesMigrationService> partnerFeaturesMigrationServiceProvider) {
        return new InfraMigrationServiceImpl_Factory(remoteInstanceClientProvider, infraMigrationConfigDbDaoProvider, tenantMigrationConfigDbDaoProvider, tenantManagerProvider, tenantDbDaoProvider, infraMigrationJobDetailsServiceProvider, capigBackupAndRestoreServiceProvider, hubDataBackupAndRestoreServiceProvider, infraMigrationBackupServiceProvider, partnerFeaturesMigrationServiceProvider);
    }

    public static InfraMigrationServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, InfraMigrationConfigDbDao infraMigrationConfigDbDao, TenantMigrationConfigDbDao tenantMigrationConfigDbDao, TenantManager tenantManager, TenantDbDao tenantDbDao, InfraMigrationJobDetailsService infraMigrationJobDetailsService, CapigDataBackupAndRestoreService capigBackupAndRestoreService, HubDataBackupAndRestoreService hubDataBackupAndRestoreService, InfraMigrationBackupService infraMigrationBackupService, PartnerFeaturesMigrationService partnerFeaturesMigrationService) {
        return new InfraMigrationServiceImpl(remoteInstanceClient, infraMigrationConfigDbDao, tenantMigrationConfigDbDao, tenantManager, tenantDbDao, infraMigrationJobDetailsService, capigBackupAndRestoreService, hubDataBackupAndRestoreService, infraMigrationBackupService, partnerFeaturesMigrationService);
    }
}

