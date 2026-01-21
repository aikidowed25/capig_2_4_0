/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AuthzEngine_Factory
implements Factory<AuthzEngine> {
    private final Provider<AccountManagementService> accountManagerProvider;
    private final Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider;

    public AuthzEngine_Factory(Provider<AccountManagementService> accountManagerProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider) {
        this.accountManagerProvider = accountManagerProvider;
        this.headlessClientManagementServiceProvider = headlessClientManagementServiceProvider;
    }

    public AuthzEngine get() {
        return AuthzEngine_Factory.newInstance((AccountManagementService)this.accountManagerProvider.get(), (HeadlessClientManagementService)this.headlessClientManagementServiceProvider.get());
    }

    public static AuthzEngine_Factory create(Provider<AccountManagementService> accountManagerProvider, Provider<HeadlessClientManagementService> headlessClientManagementServiceProvider) {
        return new AuthzEngine_Factory(accountManagerProvider, headlessClientManagementServiceProvider);
    }

    public static AuthzEngine newInstance(AccountManagementService accountManager, HeadlessClientManagementService headlessClientManagementService) {
        return new AuthzEngine(accountManager, headlessClientManagementService);
    }
}

