/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.SolutionsList;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.AWSSolutionUpdates;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodebuildUpdateRunner;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.LongRunningJobUpdateRunner;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.UpdateHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AWSSolutionUpdates_Factory
implements Factory<AWSSolutionUpdates> {
    private final Provider<SolutionVersionsResolver> solutionVersionsResolverProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<AutomaticUpdateManager> automaticUpdateManagerProvider;
    private final Provider<SolutionsList> solutionsListProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<CodebuildUpdateRunner> codebuildUpdateRunnerProvider;
    private final Provider<LongRunningJobUpdateRunner> longRunningJobUpdateRunnerProvider;
    private final Provider<UpdateHelper> updateHelperProvider;

    public AWSSolutionUpdates_Factory(Provider<SolutionVersionsResolver> solutionVersionsResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider, Provider<SolutionsList> solutionsListProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CodebuildUpdateRunner> codebuildUpdateRunnerProvider, Provider<LongRunningJobUpdateRunner> longRunningJobUpdateRunnerProvider, Provider<UpdateHelper> updateHelperProvider) {
        this.solutionVersionsResolverProvider = solutionVersionsResolverProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.automaticUpdateManagerProvider = automaticUpdateManagerProvider;
        this.solutionsListProvider = solutionsListProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.codebuildUpdateRunnerProvider = codebuildUpdateRunnerProvider;
        this.longRunningJobUpdateRunnerProvider = longRunningJobUpdateRunnerProvider;
        this.updateHelperProvider = updateHelperProvider;
    }

    public AWSSolutionUpdates get() {
        return AWSSolutionUpdates_Factory.newInstance((SolutionVersionsResolver)this.solutionVersionsResolverProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (AutomaticUpdateManager)this.automaticUpdateManagerProvider.get(), (SolutionsList)this.solutionsListProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (CodebuildUpdateRunner)this.codebuildUpdateRunnerProvider.get(), (LongRunningJobUpdateRunner)this.longRunningJobUpdateRunnerProvider.get(), (UpdateHelper)this.updateHelperProvider.get());
    }

    public static AWSSolutionUpdates_Factory create(Provider<SolutionVersionsResolver> solutionVersionsResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider, Provider<SolutionsList> solutionsListProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<CodebuildUpdateRunner> codebuildUpdateRunnerProvider, Provider<LongRunningJobUpdateRunner> longRunningJobUpdateRunnerProvider, Provider<UpdateHelper> updateHelperProvider) {
        return new AWSSolutionUpdates_Factory(solutionVersionsResolverProvider, builtinSolutionsManagerProvider, automaticUpdateManagerProvider, solutionsListProvider, clusterMetadataProvider, codebuildUpdateRunnerProvider, longRunningJobUpdateRunnerProvider, updateHelperProvider);
    }

    public static AWSSolutionUpdates newInstance(SolutionVersionsResolver solutionVersionsResolver, BuiltinSolutionsManager builtinSolutionsManager, AutomaticUpdateManager automaticUpdateManager, SolutionsList solutionsList, ClusterMetadata clusterMetadata, CodebuildUpdateRunner codebuildUpdateRunner, LongRunningJobUpdateRunner longRunningJobUpdateRunner, UpdateHelper updateHelper) {
        return new AWSSolutionUpdates(solutionVersionsResolver, builtinSolutionsManager, automaticUpdateManager, solutionsList, clusterMetadata, codebuildUpdateRunner, longRunningJobUpdateRunner, updateHelper);
    }
}

