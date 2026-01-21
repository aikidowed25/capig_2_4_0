/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators.account;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.hub.graphql.mutators.account.AutomaticSystemOptimizationsMutations;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutomaticSystemOptimizationsMutations_Factory
implements Factory<AutomaticSystemOptimizationsMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AuthzEngine> authzEngineProvider;

    public AutomaticSystemOptimizationsMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<AuthzEngine> authzEngineProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.authzEngineProvider = authzEngineProvider;
    }

    public AutomaticSystemOptimizationsMutations get() {
        return AutomaticSystemOptimizationsMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AuthzEngine)this.authzEngineProvider.get());
    }

    public static AutomaticSystemOptimizationsMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<AuthzEngine> authzEngineProvider) {
        return new AutomaticSystemOptimizationsMutations_Factory(scopesProvider, configDaoProvider, authzEngineProvider);
    }

    public static AutomaticSystemOptimizationsMutations newInstance(CloudBridgeScopes scopes, ConfigDao configDao, AuthzEngine authzEngine) {
        return new AutomaticSystemOptimizationsMutations(scopes, configDao, authzEngine);
    }
}

