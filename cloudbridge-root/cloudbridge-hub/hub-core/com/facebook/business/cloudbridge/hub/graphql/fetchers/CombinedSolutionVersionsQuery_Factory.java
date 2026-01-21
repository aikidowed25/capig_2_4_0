/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.CombinedSolutionVersionsQuery;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CombinedSolutionVersionsQuery_Factory
implements Factory<CombinedSolutionVersionsQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<SolutionVersionsResolver> solutionVersionsResolverProvider;

    public CombinedSolutionVersionsQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<SolutionVersionsResolver> solutionVersionsResolverProvider) {
        this.scopesProvider = scopesProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.solutionVersionsResolverProvider = solutionVersionsResolverProvider;
    }

    public CombinedSolutionVersionsQuery get() {
        return CombinedSolutionVersionsQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (SolutionVersionsResolver)this.solutionVersionsResolverProvider.get());
    }

    public static CombinedSolutionVersionsQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<SolutionVersionsResolver> solutionVersionsResolverProvider) {
        return new CombinedSolutionVersionsQuery_Factory(scopesProvider, builtinSolutionsManagerProvider, solutionVersionsResolverProvider);
    }

    public static CombinedSolutionVersionsQuery newInstance(CloudBridgeScopes scopes, BuiltinSolutionsManager builtinSolutionsManager, SolutionVersionsResolver solutionVersionsResolver) {
        return new CombinedSolutionVersionsQuery(scopes, builtinSolutionsManager, solutionVersionsResolver);
    }
}

