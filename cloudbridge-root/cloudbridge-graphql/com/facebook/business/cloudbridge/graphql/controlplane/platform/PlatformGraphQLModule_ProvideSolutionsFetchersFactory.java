/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.CombinedSolutionVersionsQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.RoutesQuery
 *  com.facebook.business.cloudbridge.hub.graphql.fetchers.SolutionVersionsQuery
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.SolutionsQueries;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.CombinedSolutionVersionsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.RoutesQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.SolutionVersionsQuery;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideSolutionsFetchersFactory
implements Factory<SolutionsQueries> {
    private final Provider<CombinedSolutionVersionsQuery> combinedSolutionVersionsQueryProvider;
    private final Provider<SolutionVersionsQuery> solutionVersionsQueryProvider;
    private final Provider<RoutesQuery> routesQueryProvider;

    public PlatformGraphQLModule_ProvideSolutionsFetchersFactory(Provider<CombinedSolutionVersionsQuery> combinedSolutionVersionsQueryProvider, Provider<SolutionVersionsQuery> solutionVersionsQueryProvider, Provider<RoutesQuery> routesQueryProvider) {
        this.combinedSolutionVersionsQueryProvider = combinedSolutionVersionsQueryProvider;
        this.solutionVersionsQueryProvider = solutionVersionsQueryProvider;
        this.routesQueryProvider = routesQueryProvider;
    }

    public SolutionsQueries get() {
        return PlatformGraphQLModule_ProvideSolutionsFetchersFactory.provideSolutionsFetchers((CombinedSolutionVersionsQuery)this.combinedSolutionVersionsQueryProvider.get(), (SolutionVersionsQuery)this.solutionVersionsQueryProvider.get(), (RoutesQuery)this.routesQueryProvider.get());
    }

    public static PlatformGraphQLModule_ProvideSolutionsFetchersFactory create(Provider<CombinedSolutionVersionsQuery> combinedSolutionVersionsQueryProvider, Provider<SolutionVersionsQuery> solutionVersionsQueryProvider, Provider<RoutesQuery> routesQueryProvider) {
        return new PlatformGraphQLModule_ProvideSolutionsFetchersFactory(combinedSolutionVersionsQueryProvider, solutionVersionsQueryProvider, routesQueryProvider);
    }

    public static SolutionsQueries provideSolutionsFetchers(CombinedSolutionVersionsQuery combinedSolutionVersionsQuery, SolutionVersionsQuery solutionVersionsQuery, RoutesQuery routesQuery) {
        return (SolutionsQueries)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideSolutionsFetchers(combinedSolutionVersionsQuery, solutionVersionsQuery, routesQuery));
    }
}

