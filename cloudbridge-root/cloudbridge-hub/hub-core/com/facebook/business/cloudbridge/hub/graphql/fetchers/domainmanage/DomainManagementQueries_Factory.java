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
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.DomainManagementQueries;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainManagementQueries_Factory
implements Factory<DomainManagementQueries> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DomainHandler> domainHandlerProvider;

    public DomainManagementQueries_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<DomainHandler> domainHandlerProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.domainHandlerProvider = domainHandlerProvider;
    }

    public DomainManagementQueries get() {
        return DomainManagementQueries_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (DomainHandler)this.domainHandlerProvider.get());
    }

    public static DomainManagementQueries_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<DomainHandler> domainHandlerProvider) {
        return new DomainManagementQueries_Factory(scopesProvider, configDaoProvider, domainHandlerProvider);
    }

    public static DomainManagementQueries newInstance(CloudBridgeScopes scopes, ConfigDao configDao, DomainHandler domainHandler) {
        return new DomainManagementQueries(scopes, configDao, domainHandler);
    }
}

