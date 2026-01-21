/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.tenant;

import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantManager_Factory
implements Factory<TenantManager> {
    private final Provider<AccountManagementService> accountManagerProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;

    public TenantManager_Factory(Provider<AccountManagementService> accountManagerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<UserManager> userManagerProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider) {
        this.accountManagerProvider = accountManagerProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.userManagerProvider = userManagerProvider;
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
    }

    public TenantManager get() {
        return TenantManager_Factory.newInstance((AccountManagementService)this.accountManagerProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (UserManager)this.userManagerProvider.get(), (DataSourceDbDao)this.dataSourceDbDaoProvider.get());
    }

    public static TenantManager_Factory create(Provider<AccountManagementService> accountManagerProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<UserManager> userManagerProvider, Provider<DataSourceDbDao> dataSourceDbDaoProvider) {
        return new TenantManager_Factory(accountManagerProvider, tenantDbDaoProvider, userManagerProvider, dataSourceDbDaoProvider);
    }

    public static TenantManager newInstance(AccountManagementService accountManager, TenantDbDao tenantDbDao, UserManager userManager, DataSourceDbDao dataSourceDbDao) {
        return new TenantManager(accountManager, tenantDbDao, userManager, dataSourceDbDao);
    }
}

