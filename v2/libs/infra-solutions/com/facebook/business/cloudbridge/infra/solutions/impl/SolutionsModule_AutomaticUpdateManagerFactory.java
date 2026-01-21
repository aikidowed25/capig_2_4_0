/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.eks.EKSAutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.lcs.LCSAutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPAutomaticUpdateManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_AutomaticUpdateManagerFactory
implements Factory<AutomaticUpdateManager> {
    private final SolutionsModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<GCPAutomaticUpdateManager> gcpAutomaticUpdateManagerProvider;
    private final Provider<EKSAutomaticUpdateManager> eksAutomaticUpdateManagerProvider;
    private final Provider<LCSAutomaticUpdateManager> lcsAutomaticUpdateManagerProvider;

    public SolutionsModule_AutomaticUpdateManagerFactory(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GCPAutomaticUpdateManager> gcpAutomaticUpdateManagerProvider, Provider<EKSAutomaticUpdateManager> eksAutomaticUpdateManagerProvider, Provider<LCSAutomaticUpdateManager> lcsAutomaticUpdateManagerProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.gcpAutomaticUpdateManagerProvider = gcpAutomaticUpdateManagerProvider;
        this.eksAutomaticUpdateManagerProvider = eksAutomaticUpdateManagerProvider;
        this.lcsAutomaticUpdateManagerProvider = lcsAutomaticUpdateManagerProvider;
    }

    public AutomaticUpdateManager get() {
        return SolutionsModule_AutomaticUpdateManagerFactory.automaticUpdateManager(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.gcpAutomaticUpdateManagerProvider, this.eksAutomaticUpdateManagerProvider, this.lcsAutomaticUpdateManagerProvider);
    }

    public static SolutionsModule_AutomaticUpdateManagerFactory create(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<GCPAutomaticUpdateManager> gcpAutomaticUpdateManagerProvider, Provider<EKSAutomaticUpdateManager> eksAutomaticUpdateManagerProvider, Provider<LCSAutomaticUpdateManager> lcsAutomaticUpdateManagerProvider) {
        return new SolutionsModule_AutomaticUpdateManagerFactory(module, clusterMetadataProvider, gcpAutomaticUpdateManagerProvider, eksAutomaticUpdateManagerProvider, lcsAutomaticUpdateManagerProvider);
    }

    public static AutomaticUpdateManager automaticUpdateManager(SolutionsModule instance, ClusterMetadata clusterMetadata, Provider<GCPAutomaticUpdateManager> gcpAutomaticUpdateManager, Provider<EKSAutomaticUpdateManager> eksAutomaticUpdateManager, Provider<LCSAutomaticUpdateManager> lcsAutomaticUpdateManager) {
        return (AutomaticUpdateManager)Preconditions.checkNotNullFromProvides((Object)instance.automaticUpdateManager(clusterMetadata, gcpAutomaticUpdateManager, eksAutomaticUpdateManager, lcsAutomaticUpdateManager));
    }
}

