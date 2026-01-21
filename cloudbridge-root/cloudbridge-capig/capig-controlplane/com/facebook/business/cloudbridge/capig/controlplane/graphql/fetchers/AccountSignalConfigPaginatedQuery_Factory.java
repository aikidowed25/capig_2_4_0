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

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AccountSignalConfigPaginatedQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.SignalStatusManager;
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
public final class AccountSignalConfigPaginatedQuery_Factory
implements Factory<AccountSignalConfigPaginatedQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;
    private final Provider<SignalStatusManager> signalStatusManagerProvider;

    public AccountSignalConfigPaginatedQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<SignalStatusManager> signalStatusManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
        this.signalStatusManagerProvider = signalStatusManagerProvider;
    }

    public AccountSignalConfigPaginatedQuery get() {
        return AccountSignalConfigPaginatedQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get(), (SignalStatusManager)this.signalStatusManagerProvider.get());
    }

    public static AccountSignalConfigPaginatedQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantDbDao> tenantDbDaoProvider, Provider<SignalStatusManager> signalStatusManagerProvider) {
        return new AccountSignalConfigPaginatedQuery_Factory(scopesProvider, tenantDbDaoProvider, signalStatusManagerProvider);
    }

    public static AccountSignalConfigPaginatedQuery newInstance(CloudBridgeScopes scopes, TenantDbDao tenantDbDao, SignalStatusManager signalStatusManager) {
        return new AccountSignalConfigPaginatedQuery(scopes, tenantDbDao, signalStatusManager);
    }
}

