/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.ActiveTelemetryQuery;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ActiveTelemetryQuery_Factory
implements Factory<ActiveTelemetryQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public ActiveTelemetryQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public ActiveTelemetryQuery get() {
        return ActiveTelemetryQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static ActiveTelemetryQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider) {
        return new ActiveTelemetryQuery_Factory(scopesProvider, configDaoProvider);
    }

    public static ActiveTelemetryQuery newInstance(CloudBridgeScopes scopes, ConfigDao configDao) {
        return new ActiveTelemetryQuery(scopes, configDao);
    }
}

