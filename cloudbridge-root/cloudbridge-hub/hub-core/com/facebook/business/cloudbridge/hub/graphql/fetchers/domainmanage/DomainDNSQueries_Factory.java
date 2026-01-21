/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.DomainDNSQueries;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DomainDNSQueries_Factory
implements Factory<DomainDNSQueries> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<DomainHandler> domainHandlerProvider;

    public DomainDNSQueries_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<DomainHandler> domainHandlerProvider) {
        this.scopesProvider = scopesProvider;
        this.domainHandlerProvider = domainHandlerProvider;
    }

    public DomainDNSQueries get() {
        return DomainDNSQueries_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (DomainHandler)this.domainHandlerProvider.get());
    }

    public static DomainDNSQueries_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<DomainHandler> domainHandlerProvider) {
        return new DomainDNSQueries_Factory(scopesProvider, domainHandlerProvider);
    }

    public static DomainDNSQueries newInstance(CloudBridgeScopes scopes, DomainHandler domainHandler) {
        return new DomainDNSQueries(scopes, domainHandler);
    }
}

