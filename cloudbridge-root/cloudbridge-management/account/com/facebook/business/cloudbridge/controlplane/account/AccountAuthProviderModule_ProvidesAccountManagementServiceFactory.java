/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccountAuthProviderModule_ProvidesAccountManagementServiceFactory
implements Factory<AccountManagementService> {
    private final AccountAuthProviderModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CognitoAccountManagementService> cognitoAccountManagementServiceProvider;
    private final Provider<ConfigAccountManagementService> configAccountManagementServiceProvider;

    public AccountAuthProviderModule_ProvidesAccountManagementServiceFactory(AccountAuthProviderModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CognitoAccountManagementService> cognitoAccountManagementServiceProvider, Provider<ConfigAccountManagementService> configAccountManagementServiceProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.cognitoAccountManagementServiceProvider = cognitoAccountManagementServiceProvider;
        this.configAccountManagementServiceProvider = configAccountManagementServiceProvider;
    }

    public AccountManagementService get() {
        return AccountAuthProviderModule_ProvidesAccountManagementServiceFactory.providesAccountManagementService(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.cognitoAccountManagementServiceProvider, this.configAccountManagementServiceProvider);
    }

    public static AccountAuthProviderModule_ProvidesAccountManagementServiceFactory create(AccountAuthProviderModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CognitoAccountManagementService> cognitoAccountManagementServiceProvider, Provider<ConfigAccountManagementService> configAccountManagementServiceProvider) {
        return new AccountAuthProviderModule_ProvidesAccountManagementServiceFactory(module, clusterMetadataProvider, cognitoAccountManagementServiceProvider, configAccountManagementServiceProvider);
    }

    public static AccountManagementService providesAccountManagementService(AccountAuthProviderModule instance, ClusterMetadata clusterMetadata, Provider<CognitoAccountManagementService> cognitoAccountManagementService, Provider<ConfigAccountManagementService> configAccountManagementService) {
        return (AccountManagementService)Preconditions.checkNotNullFromProvides((Object)instance.providesAccountManagementService(clusterMetadata, cognitoAccountManagementService, configAccountManagementService));
    }
}

