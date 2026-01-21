/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule;
import com.facebook.business.cloudbridge.controlplane.account.headless.ConfigHeadlessClientManagementService;
import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AccountAuthProviderModule_ProvidesHeadlessClientManagementServiceFactory
implements Factory<HeadlessClientManagementService> {
    private final AccountAuthProviderModule module;
    private final Provider<ConfigHeadlessClientManagementService> configHeadlessClientManagementServiceProvider;

    public AccountAuthProviderModule_ProvidesHeadlessClientManagementServiceFactory(AccountAuthProviderModule module, Provider<ConfigHeadlessClientManagementService> configHeadlessClientManagementServiceProvider) {
        this.module = module;
        this.configHeadlessClientManagementServiceProvider = configHeadlessClientManagementServiceProvider;
    }

    public HeadlessClientManagementService get() {
        return AccountAuthProviderModule_ProvidesHeadlessClientManagementServiceFactory.providesHeadlessClientManagementService(this.module, this.configHeadlessClientManagementServiceProvider);
    }

    public static AccountAuthProviderModule_ProvidesHeadlessClientManagementServiceFactory create(AccountAuthProviderModule module, Provider<ConfigHeadlessClientManagementService> configHeadlessClientManagementServiceProvider) {
        return new AccountAuthProviderModule_ProvidesHeadlessClientManagementServiceFactory(module, configHeadlessClientManagementServiceProvider);
    }

    public static HeadlessClientManagementService providesHeadlessClientManagementService(AccountAuthProviderModule instance, Provider<ConfigHeadlessClientManagementService> configHeadlessClientManagementService) {
        return (HeadlessClientManagementService)Preconditions.checkNotNullFromProvides((Object)instance.providesHeadlessClientManagementService(configHeadlessClientManagementService));
    }
}

