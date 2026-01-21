/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.plugins;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.plugins.PartnerIntegrationPluginQuery;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerIntegrationPluginQuery_Factory
implements Factory<PartnerIntegrationPluginQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<ConfigDao> configDaoProvider;

    public PartnerIntegrationPluginQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<DomainHelper> domainHelperProvider, Provider<ConfigDao> configDaoProvider) {
        this.scopesProvider = scopesProvider;
        this.flagsProvider = flagsProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.configDaoProvider = configDaoProvider;
    }

    public PartnerIntegrationPluginQuery get() {
        return PartnerIntegrationPluginQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (ConfigDao)this.configDaoProvider.get());
    }

    public static PartnerIntegrationPluginQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<DomainHelper> domainHelperProvider, Provider<ConfigDao> configDaoProvider) {
        return new PartnerIntegrationPluginQuery_Factory(scopesProvider, flagsProvider, domainHelperProvider, configDaoProvider);
    }

    public static PartnerIntegrationPluginQuery newInstance(CloudBridgeScopes scopes, CloudbridgeFlags flags, DomainHelper domainHelper, ConfigDao configDao) {
        return new PartnerIntegrationPluginQuery(scopes, flags, domainHelper, configDao);
    }
}

