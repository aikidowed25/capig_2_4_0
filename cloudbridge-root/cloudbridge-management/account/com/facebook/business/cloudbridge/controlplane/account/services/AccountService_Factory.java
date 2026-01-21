/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.services;

import com.facebook.business.cloudbridge.controlplane.account.services.AccountService;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccountService_Factory
implements Factory<AccountService> {
    private final Provider<AuthenticationProvider> authenticatorProvider;
    private final Provider<UserManager> userManagerProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;

    public AccountService_Factory(Provider<AuthenticationProvider> authenticatorProvider, Provider<UserManager> userManagerProvider, Provider<ConfigAccessor> configAccessorProvider) {
        this.authenticatorProvider = authenticatorProvider;
        this.userManagerProvider = userManagerProvider;
        this.configAccessorProvider = configAccessorProvider;
    }

    public AccountService get() {
        return AccountService_Factory.newInstance((AuthenticationProvider)this.authenticatorProvider.get(), (UserManager)this.userManagerProvider.get(), (ConfigAccessor)this.configAccessorProvider.get());
    }

    public static AccountService_Factory create(Provider<AuthenticationProvider> authenticatorProvider, Provider<UserManager> userManagerProvider, Provider<ConfigAccessor> configAccessorProvider) {
        return new AccountService_Factory(authenticatorProvider, userManagerProvider, configAccessorProvider);
    }

    public static AccountService newInstance(AuthenticationProvider authenticator, UserManager userManager, ConfigAccessor configAccessor) {
        return new AccountService(authenticator, userManager, configAccessor);
    }
}

