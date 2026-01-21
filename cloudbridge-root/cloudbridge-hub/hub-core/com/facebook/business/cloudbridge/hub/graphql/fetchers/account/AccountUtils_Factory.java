/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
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

import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.tenant.TenantManager;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.account.AccountUtils;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccountUtils_Factory
implements Factory<AccountUtils> {
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<TenantManager> tenantManagerProvider;
    private final Provider<UserManager> userManagerProvider;

    public AccountUtils_Factory(Provider<AuthzEngine> authzEngineProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider) {
        this.authzEngineProvider = authzEngineProvider;
        this.tenantManagerProvider = tenantManagerProvider;
        this.userManagerProvider = userManagerProvider;
    }

    public AccountUtils get() {
        return AccountUtils_Factory.newInstance((AuthzEngine)this.authzEngineProvider.get(), (TenantManager)this.tenantManagerProvider.get(), (UserManager)this.userManagerProvider.get());
    }

    public static AccountUtils_Factory create(Provider<AuthzEngine> authzEngineProvider, Provider<TenantManager> tenantManagerProvider, Provider<UserManager> userManagerProvider) {
        return new AccountUtils_Factory(authzEngineProvider, tenantManagerProvider, userManagerProvider);
    }

    public static AccountUtils newInstance(AuthzEngine authzEngine, TenantManager tenantManager, UserManager userManager) {
        return new AccountUtils(authzEngine, tenantManager, userManager);
    }
}

