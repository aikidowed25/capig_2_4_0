/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils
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
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantsQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantsQuery_Factory
implements Factory<TenantsQuery> {
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<TenantUsageUtils> tenantUsageUtilsProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public TenantsQuery_Factory(Provider<TenantManager> tenantManagerProvider, Provider<TenantUsageUtils> tenantUsageUtilsProvider, Provider<AuthzEngine> authzEngineProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.tenantManagerProvider = tenantManagerProvider;
        this.tenantUsageUtilsProvider = tenantUsageUtilsProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.scopesProvider = scopesProvider;
    }

    public TenantsQuery get() {
        return TenantsQuery_Factory.newInstance((TenantManager)this.tenantManagerProvider.get(), (TenantUsageUtils)this.tenantUsageUtilsProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static TenantsQuery_Factory create(Provider<TenantManager> tenantManagerProvider, Provider<TenantUsageUtils> tenantUsageUtilsProvider, Provider<AuthzEngine> authzEngineProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new TenantsQuery_Factory(tenantManagerProvider, tenantUsageUtilsProvider, authzEngineProvider, scopesProvider);
    }

    public static TenantsQuery newInstance(TenantManager tenantManager, TenantUsageUtils tenantUsageUtils, AuthzEngine authzEngine, CloudBridgeScopes scopes) {
        return new TenantsQuery(tenantManager, tenantUsageUtils, authzEngine, scopes);
    }
}

