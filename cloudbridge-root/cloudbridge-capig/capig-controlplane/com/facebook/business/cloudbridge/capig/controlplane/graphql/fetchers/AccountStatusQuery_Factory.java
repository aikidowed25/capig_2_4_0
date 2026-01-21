/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountStatusQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.DataSourceManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccountStatusQuery_Factory
implements Factory<AccountStatusQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<DataSourceManager> dataSourceManagerProvider;

    public AccountStatusQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataSourceManager> dataSourceManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.dataSourceManagerProvider = dataSourceManagerProvider;
    }

    public AccountStatusQuery get() {
        return AccountStatusQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (DataSourceManager)this.dataSourceManagerProvider.get());
    }

    public static AccountStatusQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<DataSourceManager> dataSourceManagerProvider) {
        return new AccountStatusQuery_Factory(scopesProvider, tenantDbDaoProvider, dataSourceManagerProvider);
    }

    public static AccountStatusQuery newInstance(CloudBridgeScopes scopes, TenantDbDao tenantDbDao, DataSourceManager dataSourceManager) {
        return new AccountStatusQuery(scopes, tenantDbDao, dataSourceManager);
    }
}

