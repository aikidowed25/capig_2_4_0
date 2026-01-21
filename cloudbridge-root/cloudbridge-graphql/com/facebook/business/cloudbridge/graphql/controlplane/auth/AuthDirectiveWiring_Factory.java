/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.auth;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.graphql.controlplane.auth.AuthDirectiveWiring;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AuthDirectiveWiring_Factory
implements Factory<AuthDirectiveWiring> {
    private final Provider<AuthManager> authManagerProvider;
    private final Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider;
    private final Provider<CloudBridgeScopes> scopesProvider;

    public AuthDirectiveWiring_Factory(Provider<AuthManager> authManagerProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        this.authManagerProvider = authManagerProvider;
        this.dataMigrationAuthManagerProvider = dataMigrationAuthManagerProvider;
        this.scopesProvider = scopesProvider;
    }

    public AuthDirectiveWiring get() {
        return AuthDirectiveWiring_Factory.newInstance((AuthManager)this.authManagerProvider.get(), (DataMigrationAuthManager)this.dataMigrationAuthManagerProvider.get(), (CloudBridgeScopes)this.scopesProvider.get());
    }

    public static AuthDirectiveWiring_Factory create(Provider<AuthManager> authManagerProvider, Provider<DataMigrationAuthManager> dataMigrationAuthManagerProvider, Provider<CloudBridgeScopes> scopesProvider) {
        return new AuthDirectiveWiring_Factory(authManagerProvider, dataMigrationAuthManagerProvider, scopesProvider);
    }

    public static AuthDirectiveWiring newInstance(AuthManager authManager, DataMigrationAuthManager dataMigrationAuthManager, CloudBridgeScopes scopes) {
        return new AuthDirectiveWiring(authManager, dataMigrationAuthManager, scopes);
    }
}

