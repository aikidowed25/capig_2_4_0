/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.PartnerDomainNameQuery;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerDomainNameQuery_Factory
implements Factory<PartnerDomainNameQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DomainHelper> domainHelperProvider;

    public PartnerDomainNameQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DomainHelper> domainHelperProvider) {
        this.scopesProvider = scopesProvider;
        this.domainHelperProvider = domainHelperProvider;
    }

    public PartnerDomainNameQuery get() {
        return PartnerDomainNameQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DomainHelper)this.domainHelperProvider.get());
    }

    public static PartnerDomainNameQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DomainHelper> domainHelperProvider) {
        return new PartnerDomainNameQuery_Factory(scopesProvider, domainHelperProvider);
    }

    public static PartnerDomainNameQuery newInstance(CloudBridgeScopes scopes, DomainHelper domainHelper) {
        return new PartnerDomainNameQuery(scopes, domainHelper);
    }
}

