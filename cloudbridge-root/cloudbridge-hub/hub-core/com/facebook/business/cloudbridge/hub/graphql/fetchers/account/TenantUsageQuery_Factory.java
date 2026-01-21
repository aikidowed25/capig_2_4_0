/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantUsageUtils;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.TenantUsageQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantUsageQuery_Factory
implements Factory<TenantUsageQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<TenantUsageUtils> tenantUsageUtilsProvider;

    public TenantUsageQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantUsageUtils> tenantUsageUtilsProvider) {
        this.scopesProvider = scopesProvider;
        this.tenantUsageUtilsProvider = tenantUsageUtilsProvider;
    }

    public TenantUsageQuery get() {
        return TenantUsageQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (TenantUsageUtils)this.tenantUsageUtilsProvider.get());
    }

    public static TenantUsageQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<TenantUsageUtils> tenantUsageUtilsProvider) {
        return new TenantUsageQuery_Factory(scopesProvider, tenantUsageUtilsProvider);
    }

    public static TenantUsageQuery newInstance(CloudBridgeScopes scopes, TenantUsageUtils tenantUsageUtils) {
        return new TenantUsageQuery(scopes, tenantUsageUtils);
    }
}

