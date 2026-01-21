/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  com.facebook.business.cloudbridge.dao.user.UserDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient
 */
package com.facebook.business.cloudbridge.controlplane.account.cognito;

import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoAccountManagementService;
import com.facebook.business.cloudbridge.controlplane.account.cognito.CognitoCredentialsManager;
import com.facebook.business.cloudbridge.dao.user.UserDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import software.amazon.awssdk.services.cognitoidentityprovider.CognitoIdentityProviderClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CognitoAccountManagementService_Factory
implements Factory<CognitoAccountManagementService> {
    private final Provider<CognitoIdentityProviderClient> cognitoClientProvider;
    private final Provider<CognitoCredentialsManager> cognitoCredentialsManagerProvider;
    private final Provider<UserDbDao> userDbDaoProvider;
    private final Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider;

    public CognitoAccountManagementService_Factory(Provider<CognitoIdentityProviderClient> cognitoClientProvider, Provider<CognitoCredentialsManager> cognitoCredentialsManagerProvider, Provider<UserDbDao> userDbDaoProvider, Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider) {
        this.cognitoClientProvider = cognitoClientProvider;
        this.cognitoCredentialsManagerProvider = cognitoCredentialsManagerProvider;
        this.userDbDaoProvider = userDbDaoProvider;
        this.userAuthAccessPatternsProvider = userAuthAccessPatternsProvider;
    }

    public CognitoAccountManagementService get() {
        return CognitoAccountManagementService_Factory.newInstance((CognitoIdentityProviderClient)this.cognitoClientProvider.get(), (CognitoCredentialsManager)this.cognitoCredentialsManagerProvider.get(), (UserDbDao)this.userDbDaoProvider.get(), (UserAuthAccessPatterns)this.userAuthAccessPatternsProvider.get());
    }

    public static CognitoAccountManagementService_Factory create(Provider<CognitoIdentityProviderClient> cognitoClientProvider, Provider<CognitoCredentialsManager> cognitoCredentialsManagerProvider, Provider<UserDbDao> userDbDaoProvider, Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider) {
        return new CognitoAccountManagementService_Factory(cognitoClientProvider, cognitoCredentialsManagerProvider, userDbDaoProvider, userAuthAccessPatternsProvider);
    }

    public static CognitoAccountManagementService newInstance(CognitoIdentityProviderClient cognitoClient, CognitoCredentialsManager cognitoCredentialsManager, UserDbDao userDbDao, UserAuthAccessPatterns userAuthAccessPatterns) {
        return new CognitoAccountManagementService(cognitoClient, cognitoCredentialsManager, userDbDao, userAuthAccessPatterns);
    }
}

