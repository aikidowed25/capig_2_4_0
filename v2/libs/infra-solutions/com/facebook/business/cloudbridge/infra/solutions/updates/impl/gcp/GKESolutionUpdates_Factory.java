/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  com.facebook.business.cloudbridge.infra.solutions.SolutionsList
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.SolutionsList;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GKESolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.UpdateRunner;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GKESolutionUpdates_Factory
implements Factory<GKESolutionUpdates> {
    private final Provider<SolutionVersionsResolver> solutionVersionsResolverProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<AutomaticUpdateManager> automaticUpdateManagerProvider;
    private final Provider<SolutionsList> solutionsListProvider;
    private final Provider<UpdateRunner> updateRunnerProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public GKESolutionUpdates_Factory(Provider<SolutionVersionsResolver> solutionVersionsResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider, Provider<SolutionsList> solutionsListProvider, Provider<UpdateRunner> updateRunnerProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.solutionVersionsResolverProvider = solutionVersionsResolverProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.automaticUpdateManagerProvider = automaticUpdateManagerProvider;
        this.solutionsListProvider = solutionsListProvider;
        this.updateRunnerProvider = updateRunnerProvider;
        this.flagsProvider = flagsProvider;
    }

    public GKESolutionUpdates get() {
        return GKESolutionUpdates_Factory.newInstance((SolutionVersionsResolver)this.solutionVersionsResolverProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (AutomaticUpdateManager)this.automaticUpdateManagerProvider.get(), (SolutionsList)this.solutionsListProvider.get(), (UpdateRunner)this.updateRunnerProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static GKESolutionUpdates_Factory create(Provider<SolutionVersionsResolver> solutionVersionsResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider, Provider<SolutionsList> solutionsListProvider, Provider<UpdateRunner> updateRunnerProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new GKESolutionUpdates_Factory(solutionVersionsResolverProvider, builtinSolutionsManagerProvider, automaticUpdateManagerProvider, solutionsListProvider, updateRunnerProvider, flagsProvider);
    }

    public static GKESolutionUpdates newInstance(SolutionVersionsResolver solutionVersionsResolver, BuiltinSolutionsManager builtinSolutionsManager, AutomaticUpdateManager automaticUpdateManager, SolutionsList solutionsList, UpdateRunner updateRunner, CloudbridgeFlags flags) {
        return new GKESolutionUpdates(solutionVersionsResolver, builtinSolutionsManager, automaticUpdateManager, solutionsList, updateRunner, flags);
    }
}

