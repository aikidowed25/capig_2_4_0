/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient
 */
package com.facebook.business.cloudbridge.controlplane.account.cognito;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAuthProvider;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager;
import com.facebook.business.cloudbridge.controlplane.account.management.AccountManagementService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CognitoAuthProvider_Factory
implements Factory<CognitoAuthProvider> {
    private final Provider<CognitoIdentityProviderClient> cognitoClientProvider;
    private final Provider<CloudBridgeScopes> cloudBridgeScopesProvider;
    private final Provider<CognitoCredentialsManager> cognitoCredentialsManagerProvider;
    private final Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider;
    private final Provider<AccountManagementService> accountManagementServiceProvider;

    public CognitoAuthProvider_Factory(Provider<CognitoIdentityProviderClient> cognitoClientProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<CognitoCredentialsManager> cognitoCredentialsManagerProvider, Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider, Provider<AccountManagementService> accountManagementServiceProvider) {
        this.cognitoClientProvider = cognitoClientProvider;
        this.cloudBridgeScopesProvider = cloudBridgeScopesProvider;
        this.cognitoCredentialsManagerProvider = cognitoCredentialsManagerProvider;
        this.userAuthAccessPatternsProvider = userAuthAccessPatternsProvider;
        this.accountManagementServiceProvider = accountManagementServiceProvider;
    }

    public CognitoAuthProvider get() {
        return CognitoAuthProvider_Factory.newInstance((CognitoIdentityProviderClient)this.cognitoClientProvider.get(), (CloudBridgeScopes)this.cloudBridgeScopesProvider.get(), (CognitoCredentialsManager)this.cognitoCredentialsManagerProvider.get(), (UserAuthAccessPatterns)this.userAuthAccessPatternsProvider.get(), (AccountManagementService)this.accountManagementServiceProvider.get());
    }

    public static CognitoAuthProvider_Factory create(Provider<CognitoIdentityProviderClient> cognitoClientProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<CognitoCredentialsManager> cognitoCredentialsManagerProvider, Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider, Provider<AccountManagementService> accountManagementServiceProvider) {
        return new CognitoAuthProvider_Factory(cognitoClientProvider, cloudBridgeScopesProvider, cognitoCredentialsManagerProvider, userAuthAccessPatternsProvider, accountManagementServiceProvider);
    }

    public static CognitoAuthProvider newInstance(CognitoIdentityProviderClient cognitoClient, CloudBridgeScopes cloudBridgeScopes, CognitoCredentialsManager cognitoCredentialsManager, UserAuthAccessPatterns userAuthAccessPatterns, AccountManagementService accountManagementService) {
        return new CognitoAuthProvider(cognitoClient, cloudBridgeScopes, cognitoCredentialsManager, userAuthAccessPatterns, accountManagementService);
    }
}

