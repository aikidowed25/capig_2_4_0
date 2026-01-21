/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.CodeBuildEnvironmentVariables;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CodeBuildEnvironmentVariables_Factory
implements Factory<CodeBuildEnvironmentVariables> {
    private final Provider<VersionResolver> versionResolverProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AHPConfigFeatures> aHPConfigFeaturesProvider;

    public CodeBuildEnvironmentVariables_Factory(Provider<VersionResolver> versionResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> aHPConfigFeaturesProvider) {
        this.versionResolverProvider = versionResolverProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.aHPConfigFeaturesProvider = aHPConfigFeaturesProvider;
    }

    public CodeBuildEnvironmentVariables get() {
        return CodeBuildEnvironmentVariables_Factory.newInstance((VersionResolver)this.versionResolverProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (AHPConfigFeatures)this.aHPConfigFeaturesProvider.get());
    }

    public static CodeBuildEnvironmentVariables_Factory create(Provider<VersionResolver> versionResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AHPConfigFeatures> aHPConfigFeaturesProvider) {
        return new CodeBuildEnvironmentVariables_Factory(versionResolverProvider, builtinSolutionsManagerProvider, clusterMetadataProvider, aHPConfigFeaturesProvider);
    }

    public static CodeBuildEnvironmentVariables newInstance(VersionResolver versionResolver, BuiltinSolutionsManager builtinSolutionsManager, ClusterMetadata clusterMetadata, AHPConfigFeatures aHPConfigFeatures) {
        return new CodeBuildEnvironmentVariables(versionResolver, builtinSolutionsManager, clusterMetadata, aHPConfigFeatures);
    }
}

