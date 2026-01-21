/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsAccountIssuesQuery;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantsAccountIssuesQuery_Factory
implements Factory<TenantsAccountIssuesQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDaoProvider;
    private final Provider<TenantAwareConfigDao> configDaoProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;

    public TenantsAccountIssuesQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDaoProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.dataSetHealthCheckDaoProvider = dataSetHealthCheckDaoProvider;
        this.configDaoProvider = configDaoProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
    }

    public TenantsAccountIssuesQuery get() {
        return TenantsAccountIssuesQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (DataSetHealthCheckDbDao)this.dataSetHealthCheckDaoProvider.get(), (TenantAwareConfigDao)this.configDaoProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get());
    }

    public static TenantsAccountIssuesQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDaoProvider, Provider<TenantAwareConfigDao> configDaoProvider, Provider<TenantDbDao> tenantDbDaoProvider) {
        return new TenantsAccountIssuesQuery_Factory(scopesProvider, authzEngineProvider, dataSetHealthCheckDaoProvider, configDaoProvider, tenantDbDaoProvider);
    }

    public static TenantsAccountIssuesQuery newInstance(CloudBridgeScopes scopes, AuthzEngine authzEngine, DataSetHealthCheckDbDao dataSetHealthCheckDao, TenantAwareConfigDao configDao, TenantDbDao tenantDbDao) {
        return new TenantsAccountIssuesQuery(scopes, authzEngine, dataSetHealthCheckDao, configDao, tenantDbDao);
    }
}

