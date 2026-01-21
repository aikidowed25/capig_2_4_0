/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerIntegrationsQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerIntegrationsQuery_Factory
implements Factory<PartnerIntegrationsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AuthzEngine> authzEngineProvider;

    public PartnerIntegrationsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<DomainHelper> domainHelperProvider, Provider<ConfigDao> configDaoProvider, Provider<AuthzEngine> authzEngineProvider) {
        this.scopesProvider = scopesProvider;
        this.flagsProvider = flagsProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.configDaoProvider = configDaoProvider;
        this.authzEngineProvider = authzEngineProvider;
    }

    public PartnerIntegrationsQuery get() {
        return PartnerIntegrationsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (ConfigDao)this.configDaoProvider.get(), (AuthzEngine)this.authzEngineProvider.get());
    }

    public static PartnerIntegrationsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<DomainHelper> domainHelperProvider, Provider<ConfigDao> configDaoProvider, Provider<AuthzEngine> authzEngineProvider) {
        return new PartnerIntegrationsQuery_Factory(scopesProvider, flagsProvider, domainHelperProvider, configDaoProvider, authzEngineProvider);
    }

    public static PartnerIntegrationsQuery newInstance(CloudBridgeScopes scopes, CloudbridgeFlags flags, DomainHelper domainHelper, ConfigDao configDao, AuthzEngine authzEngine) {
        return new PartnerIntegrationsQuery(scopes, flags, domainHelper, configDao, authzEngine);
    }
}

