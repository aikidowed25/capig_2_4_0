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
 *  io.vertx.ext.auth.authentication.AuthenticationProvider
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account;

import com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAuthProvider;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAuthProvider;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.ext.auth.authentication.AuthenticationProvider;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccountAuthProviderModule_ProvidesCredentialsAuthProviderFactory
implements Factory<AuthenticationProvider> {
    private final AccountAuthProviderModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ConfigAuthProvider> configAuthProvider;
    private final Provider<CognitoAuthProvider> cognitoAuthProvider;

    public AccountAuthProviderModule_ProvidesCredentialsAuthProviderFactory(AccountAuthProviderModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigAuthProvider> configAuthProvider, Provider<CognitoAuthProvider> cognitoAuthProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.configAuthProvider = configAuthProvider;
        this.cognitoAuthProvider = cognitoAuthProvider;
    }

    public AuthenticationProvider get() {
        return AccountAuthProviderModule_ProvidesCredentialsAuthProviderFactory.providesCredentialsAuthProvider(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.configAuthProvider, this.cognitoAuthProvider);
    }

    public static AccountAuthProviderModule_ProvidesCredentialsAuthProviderFactory create(AccountAuthProviderModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigAuthProvider> configAuthProvider, Provider<CognitoAuthProvider> cognitoAuthProvider) {
        return new AccountAuthProviderModule_ProvidesCredentialsAuthProviderFactory(module, clusterMetadataProvider, configAuthProvider, cognitoAuthProvider);
    }

    public static AuthenticationProvider providesCredentialsAuthProvider(AccountAuthProviderModule instance, ClusterMetadata clusterMetadata, Provider<ConfigAuthProvider> configAuthProvider, Provider<CognitoAuthProvider> cognitoAuthProvider) {
        return (AuthenticationProvider)Preconditions.checkNotNullFromProvides((Object)instance.providesCredentialsAuthProvider(clusterMetadata, configAuthProvider, cognitoAuthProvider));
    }
}

