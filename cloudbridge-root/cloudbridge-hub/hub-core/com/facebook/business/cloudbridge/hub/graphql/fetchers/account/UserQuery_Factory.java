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
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.UserQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class UserQuery_Factory
implements Factory<UserQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<TenantManager> tenantManagerProvider;

    public UserQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<UserManager> userManagerProvider, Provider<TenantManager> tenantManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.userManagerProvider = userManagerProvider;
        this.tenantManagerProvider = tenantManagerProvider;
    }

    public UserQuery get() {
        return UserQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (UserManager)this.userManagerProvider.get(), (TenantManager)this.tenantManagerProvider.get());
    }

    public static UserQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<UserManager> userManagerProvider, Provider<TenantManager> tenantManagerProvider) {
        return new UserQuery_Factory(scopesProvider, authzEngineProvider, userManagerProvider, tenantManagerProvider);
    }

    public static UserQuery newInstance(CloudBridgeScopes scopes, AuthzEngine authzEngine, UserManager userManager, TenantManager tenantManager) {
        return new UserQuery(scopes, authzEngine, userManager, tenantManager);
    }
}

