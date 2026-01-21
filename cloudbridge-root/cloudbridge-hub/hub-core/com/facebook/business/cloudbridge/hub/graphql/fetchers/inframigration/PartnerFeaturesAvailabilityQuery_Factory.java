/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.inframigration.PartnerFeaturesAvailabilityQuery;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerFeaturesAvailabilityQuery_Factory
implements Factory<PartnerFeaturesAvailabilityQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public PartnerFeaturesAvailabilityQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<DomainHelper> domainHelperProvider) {
        this.scopesProvider = scopesProvider;
        this.configDaoProvider = configDaoProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public PartnerFeaturesAvailabilityQuery get() {
        return PartnerFeaturesAvailabilityQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (ConfigDao)this.configDaoProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static PartnerFeaturesAvailabilityQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<ConfigDao> configDaoProvider, Provider<DomainHelper> domainHelperProvider) {
        return new PartnerFeaturesAvailabilityQuery_Factory(scopesProvider, configDaoProvider, domainHelperProvider);
    }

    public static PartnerFeaturesAvailabilityQuery newInstance(CloudBridgeScopes scopes, ConfigDao configDao, DomainHelper domainHelper) {
        return new PartnerFeaturesAvailabilityQuery(scopes, configDao, domainHelper);
    }
}

