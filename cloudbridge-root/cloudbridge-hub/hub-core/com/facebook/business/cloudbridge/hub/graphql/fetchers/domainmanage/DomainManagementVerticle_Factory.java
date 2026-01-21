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
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.DomainManagementVerticle;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainManagementHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainManagementVerticle_Factory
implements Factory<DomainManagementVerticle> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DomainManagementHandler> domainManagementHandlerProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public DomainManagementVerticle_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DomainManagementHandler> domainManagementHandlerProvider, Provider<ConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.domainManagementHandlerProvider = domainManagementHandlerProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public DomainManagementVerticle get() {
        return DomainManagementVerticle_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DomainManagementHandler)this.domainManagementHandlerProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static DomainManagementVerticle_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DomainManagementHandler> domainManagementHandlerProvider, Provider<ConfigDao> configDaoProvider) {
        return new DomainManagementVerticle_Factory(scopesProvider, domainManagementHandlerProvider, configDaoProvider);
    }

    public static DomainManagementVerticle newInstance(CloudBridgeScopes scopes, DomainManagementHandler domainManagementHandler, ConfigDao configDao) {
        return new DomainManagementVerticle(scopes, domainManagementHandler, configDao);
    }
}

