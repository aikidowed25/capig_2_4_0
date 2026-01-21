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
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.hub.graphql.mutators.SignalsGatewayInstanceMutation;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SignalsGatewayInstanceMutation_Factory
implements Factory<SignalsGatewayInstanceMutation> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public SignalsGatewayInstanceMutation_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<ConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public SignalsGatewayInstanceMutation get() {
        return SignalsGatewayInstanceMutation_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static SignalsGatewayInstanceMutation_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<ConfigDao> configDaoProvider) {
        return new SignalsGatewayInstanceMutation_Factory(scopesProvider, authzEngineProvider, configDaoProvider);
    }

    public static SignalsGatewayInstanceMutation newInstance(CloudBridgeScopes scopes, AuthzEngine authzEngine, ConfigDao configDao) {
        return new SignalsGatewayInstanceMutation(scopes, authzEngine, configDao);
    }
}

