/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.RoutesQuery;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RoutesQuery_Factory
implements Factory<RoutesQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public RoutesQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.flagsProvider = flagsProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public RoutesQuery get() {
        return RoutesQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static RoutesQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AuthzEngine> authzEngineProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ConfigDao> configDaoProvider) {
        return new RoutesQuery_Factory(scopesProvider, authzEngineProvider, flagsProvider, configDaoProvider);
    }

    public static RoutesQuery newInstance(CloudBridgeScopes scopes, AuthzEngine authzEngine, CloudbridgeFlags flags, ConfigDao configDao) {
        return new RoutesQuery(scopes, authzEngine, flags, configDao);
    }
}

