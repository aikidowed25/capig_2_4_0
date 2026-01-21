/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AuthManager_Factory
implements Factory<AuthManager> {
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<TenantDbDao> tenantDbDaoProvider;

    public AuthManager_Factory(Provider<AuthzEngine> authzEngineProvider, Provider<TenantDbDao> tenantDbDaoProvider) {
        this.authzEngineProvider = authzEngineProvider;
        this.tenantDbDaoProvider = tenantDbDaoProvider;
    }

    public AuthManager get() {
        return AuthManager_Factory.newInstance((AuthzEngine)this.authzEngineProvider.get(), (TenantDbDao)this.tenantDbDaoProvider.get());
    }

    public static AuthManager_Factory create(Provider<AuthzEngine> authzEngineProvider, Provider<TenantDbDao> tenantDbDaoProvider) {
        return new AuthManager_Factory(authzEngineProvider, tenantDbDaoProvider);
    }

    public static AuthManager newInstance(AuthzEngine authzEngine, TenantDbDao tenantDbDao) {
        return new AuthManager(authzEngine, tenantDbDao);
    }
}

