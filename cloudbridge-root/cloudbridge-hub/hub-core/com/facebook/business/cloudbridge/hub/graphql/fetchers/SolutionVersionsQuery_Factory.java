/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.SolutionVersionsQuery;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SolutionVersionsQuery_Factory
implements Factory<SolutionVersionsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<SolutionVersionsResolver> solutionVersionsResolverProvider;

    public SolutionVersionsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<SolutionVersionsResolver> solutionVersionsResolverProvider) {
        this.scopesProvider = scopesProvider;
        this.solutionVersionsResolverProvider = solutionVersionsResolverProvider;
    }

    public SolutionVersionsQuery get() {
        return SolutionVersionsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (SolutionVersionsResolver)this.solutionVersionsResolverProvider.get());
    }

    public static SolutionVersionsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<SolutionVersionsResolver> solutionVersionsResolverProvider) {
        return new SolutionVersionsQuery_Factory(scopesProvider, solutionVersionsResolverProvider);
    }

    public static SolutionVersionsQuery newInstance(CloudBridgeScopes scopes, SolutionVersionsResolver solutionVersionsResolver) {
        return new SolutionVersionsQuery(scopes, solutionVersionsResolver);
    }
}

