/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.ALBUsageQuery;
import com.facebook.business.cloudbridge.infra.core.ingress.IngressDomainService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ALBUsageQuery_Factory
implements Factory<ALBUsageQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<IngressDomainService> ingressDomainServiceProvider;

    public ALBUsageQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        this.scopesProvider = scopesProvider;
        this.ingressDomainServiceProvider = ingressDomainServiceProvider;
    }

    public ALBUsageQuery get() {
        return ALBUsageQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (IngressDomainService)this.ingressDomainServiceProvider.get());
    }

    public static ALBUsageQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<IngressDomainService> ingressDomainServiceProvider) {
        return new ALBUsageQuery_Factory(scopesProvider, ingressDomainServiceProvider);
    }

    public static ALBUsageQuery newInstance(CloudBridgeScopes scopes, IngressDomainService ingressDomainService) {
        return new ALBUsageQuery(scopes, ingressDomainService);
    }
}

