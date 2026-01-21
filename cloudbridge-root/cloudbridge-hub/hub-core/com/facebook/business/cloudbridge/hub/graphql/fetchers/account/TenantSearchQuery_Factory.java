/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantSearchQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantSearchQuery_Factory
implements Factory<TenantSearchQuery> {
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public TenantSearchQuery_Factory(Provider<TenantManager> tenantManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.tenantManagerProvider = tenantManagerProvider;
        this.scopesProvider = scopesProvider;
    }

    public TenantSearchQuery get() {
        return TenantSearchQuery_Factory.newInstance((TenantManager)this.tenantManagerProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static TenantSearchQuery_Factory create(Provider<TenantManager> tenantManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new TenantSearchQuery_Factory(tenantManagerProvider, scopesProvider);
    }

    public static TenantSearchQuery newInstance(TenantManager tenantManager, CloudBridgeScopes scopes) {
        return new TenantSearchQuery(tenantManager, scopes);
    }
}

