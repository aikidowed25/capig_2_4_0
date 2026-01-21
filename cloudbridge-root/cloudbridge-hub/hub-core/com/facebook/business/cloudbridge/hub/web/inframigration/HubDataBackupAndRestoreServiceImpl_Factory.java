/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.PartnerMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.TenantMigrationConfigDbDao;
import com.facebook.business.cloudbridge.dao.inframigration.UserMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HubDataBackupAndRestoreServiceImpl_Factory
implements Factory<HubDataBackupAndRestoreServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<UserMigrationConfigDbDao> userMigrationConfigDbDaoProvider;
    private final Provider<UserDataBackupService> userDataBackupServiceProvider;
    private final Provider<PartnerMigrationConfigDbDao> partnerMigrationConfigDbDaoProvider;

    public HubDataBackupAndRestoreServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<UserManager> userManagerProvider, Provider<UserMigrationConfigDbDao> userMigrationConfigDbDaoProvider, Provider<UserDataBackupService> userDataBackupServiceProvider, Provider<PartnerMigrationConfigDbDao> partnerMigrationConfigDbDaoProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.tenantMigrationConfigDbDaoProvider = tenantMigrationConfigDbDaoProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
        this.userManagerProvider = userManagerProvider;
        this.userMigrationConfigDbDaoProvider = userMigrationConfigDbDaoProvider;
        this.userDataBackupServiceProvider = userDataBackupServiceProvider;
        this.partnerMigrationConfigDbDaoProvider = partnerMigrationConfigDbDaoProvider;
    }

    public HubDataBackupAndRestoreServiceImpl get() {
        return HubDataBackupAndRestoreServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (TenantMigrationConfigDbDao)this.tenantMigrationConfigDbDaoProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get(), (UserManager)this.userManagerProvider.get(), (UserMigrationConfigDbDao)this.userMigrationConfigDbDaoProvider.get(), (UserDataBackupService)this.userDataBackupServiceProvider.get(), (PartnerMigrationConfigDbDao)this.partnerMigrationConfigDbDaoProvider.get());
    }

    public static HubDataBackupAndRestoreServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<TenantMigrationConfigDbDao> tenantMigrationConfigDbDaoProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider, Provider<UserManager> userManagerProvider, Provider<UserMigrationConfigDbDao> userMigrationConfigDbDaoProvider, Provider<UserDataBackupService> userDataBackupServiceProvider, Provider<PartnerMigrationConfigDbDao> partnerMigrationConfigDbDaoProvider) {
        return new HubDataBackupAndRestoreServiceImpl_Factory(remoteInstanceClientProvider, tenantMigrationConfigDbDaoProvider, infraMigrationConfigDbDaoProvider, userManagerProvider, userMigrationConfigDbDaoProvider, userDataBackupServiceProvider, partnerMigrationConfigDbDaoProvider);
    }

    public static HubDataBackupAndRestoreServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, TenantMigrationConfigDbDao tenantMigrationConfigDbDao, InfraMigrationConfigDbDao infraMigrationConfigDbDao, UserManager userManager, UserMigrationConfigDbDao userMigrationConfigDbDao, UserDataBackupService userDataBackupService, PartnerMigrationConfigDbDao partnerMigrationConfigDbDao) {
        return new HubDataBackupAndRestoreServiceImpl(remoteInstanceClient, tenantMigrationConfigDbDao, infraMigrationConfigDbDao, userManager, userMigrationConfigDbDao, userDataBackupService, partnerMigrationConfigDbDao);
    }
}

