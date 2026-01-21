/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantQuery_Factory
implements Factory<TenantQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<AccountUtils> accountUtilsProvider;

    public TenantQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider, Provider<AuthzEngine> authzEngineProvider, Provider<AccountUtils> accountUtilsProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.userManagerProvider = userManagerProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.accountUtilsProvider = accountUtilsProvider;
    }

    public TenantQuery get() {
        return TenantQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (UserManager)this.userManagerProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (AccountUtils)this.accountUtilsProvider.get());
    }

    public static TenantQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider, Provider<AuthzEngine> authzEngineProvider, Provider<AccountUtils> accountUtilsProvider) {
        return new TenantQuery_Factory(scopesProvider, tenantManagerProvider, userManagerProvider, authzEngineProvider, accountUtilsProvider);
    }

    public static TenantQuery newInstance(CloudBridgeScopes scopes, TenantManager tenantManager, UserManager userManager, AuthzEngine authzEngine, AccountUtils accountUtils) {
        return new TenantQuery(scopes, tenantManager, userManager, authzEngine, accountUtils);
    }
}

