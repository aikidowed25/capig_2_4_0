/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthManager
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthManager;
import com.facebook.business.cloudbridge.hub.graphql.mutators.inframigration.SetIsMigratingInstanceMutations;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SetIsMigratingInstanceMutations_Factory
implements Factory<SetIsMigratingInstanceMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AuthManager> authManagerProvider;

    public SetIsMigratingInstanceMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<AuthManager> authManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.authManagerProvider = authManagerProvider;
    }

    public SetIsMigratingInstanceMutations get() {
        return SetIsMigratingInstanceMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AuthManager)this.authManagerProvider.get());
    }

    public static SetIsMigratingInstanceMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<AuthManager> authManagerProvider) {
        return new SetIsMigratingInstanceMutations_Factory(scopesProvider, configDaoProvider, authManagerProvider);
    }

    public static SetIsMigratingInstanceMutations newInstance(CloudBridgeScopes scopes, ConfigDao configDao, AuthManager authManager) {
        return new SetIsMigratingInstanceMutations(scopes, configDao, authManager);
    }
}

