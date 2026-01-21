/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.graphql.mutators;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.mutators.SolutionsVersionsMutations;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SolutionsVersionsMutations_Factory
implements Factory<SolutionsVersionsMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<SolutionUpdates> solutionUpdatesProvider;
    private final Provider<SolutionVersionsResolver> solutionVersionsResolverProvider;

    public SolutionsVersionsMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<SolutionUpdates> solutionUpdatesProvider, Provider<SolutionVersionsResolver> solutionVersionsResolverProvider) {
        this.scopesProvider = scopesProvider;
        this.solutionUpdatesProvider = solutionUpdatesProvider;
        this.solutionVersionsResolverProvider = solutionVersionsResolverProvider;
    }

    public SolutionsVersionsMutations get() {
        return SolutionsVersionsMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (SolutionUpdates)this.solutionUpdatesProvider.get(), (SolutionVersionsResolver)this.solutionVersionsResolverProvider.get());
    }

    public static SolutionsVersionsMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<SolutionUpdates> solutionUpdatesProvider, Provider<SolutionVersionsResolver> solutionVersionsResolverProvider) {
        return new SolutionsVersionsMutations_Factory(scopesProvider, solutionUpdatesProvider, solutionVersionsResolverProvider);
    }

    public static SolutionsVersionsMutations newInstance(CloudBridgeScopes scopes, SolutionUpdates solutionUpdates, SolutionVersionsResolver solutionVersionsResolver) {
        return new SolutionsVersionsMutations(scopes, solutionUpdates, solutionVersionsResolver);
    }
}

