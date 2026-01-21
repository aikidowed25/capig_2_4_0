/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.infra.solutions.impl.AddonSolutionsInstallationImpl;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import com.facebook.business.cloudbridge.infra.solutions.impl.noop.NoopAddonSolutionsInstallation;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_AddonSolutionsInstallationFactory
implements Factory<AddonSolutionsInstallation> {
    private final SolutionsModule module;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AddonSolutionsInstallationImpl> addonSolutionsInstallationImplProvider;
    private final Provider<NoopAddonSolutionsInstallation> noopAddonSolutionsInstallationProvider;

    public SolutionsModule_AddonSolutionsInstallationFactory(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AddonSolutionsInstallationImpl> addonSolutionsInstallationImplProvider, Provider<NoopAddonSolutionsInstallation> noopAddonSolutionsInstallationProvider) {
        this.module = module;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.addonSolutionsInstallationImplProvider = addonSolutionsInstallationImplProvider;
        this.noopAddonSolutionsInstallationProvider = noopAddonSolutionsInstallationProvider;
    }

    public AddonSolutionsInstallation get() {
        return SolutionsModule_AddonSolutionsInstallationFactory.addonSolutionsInstallation(this.module, (ClusterMetadata)this.clusterMetadataProvider.get(), this.addonSolutionsInstallationImplProvider, this.noopAddonSolutionsInstallationProvider);
    }

    public static SolutionsModule_AddonSolutionsInstallationFactory create(SolutionsModule module, Provider<ClusterMetadata> clusterMetadataProvider, Provider<AddonSolutionsInstallationImpl> addonSolutionsInstallationImplProvider, Provider<NoopAddonSolutionsInstallation> noopAddonSolutionsInstallationProvider) {
        return new SolutionsModule_AddonSolutionsInstallationFactory(module, clusterMetadataProvider, addonSolutionsInstallationImplProvider, noopAddonSolutionsInstallationProvider);
    }

    public static AddonSolutionsInstallation addonSolutionsInstallation(SolutionsModule instance, ClusterMetadata clusterMetadata, Provider<AddonSolutionsInstallationImpl> addonSolutionsInstallationImpl, Provider<NoopAddonSolutionsInstallation> noopAddonSolutionsInstallation) {
        return (AddonSolutionsInstallation)Preconditions.checkNotNullFromProvides((Object)instance.addonSolutionsInstallation(clusterMetadata, addonSolutionsInstallationImpl, noopAddonSolutionsInstallation));
    }
}

