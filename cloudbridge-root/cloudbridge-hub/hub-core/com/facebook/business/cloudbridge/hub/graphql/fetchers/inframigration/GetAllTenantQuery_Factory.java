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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.GetAllTenantQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GetAllTenantQuery_Factory
implements Factory<GetAllTenantQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<UserManager> userManagerProvider;

    public GetAllTenantQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.userManagerProvider = userManagerProvider;
    }

    public GetAllTenantQuery get() {
        return GetAllTenantQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (UserManager)this.userManagerProvider.get());
    }

    public static GetAllTenantQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider) {
        return new GetAllTenantQuery_Factory(scopesProvider, authzEngineProvider, tenantManagerProvider, userManagerProvider);
    }

    public static GetAllTenantQuery newInstance(CloudBridgeScopes scopes, AuthzEngine authzEngine, TenantManager tenantManager, UserManager userManager) {
        return new GetAllTenantQuery(scopes, authzEngine, tenantManager, userManager);
    }
}

