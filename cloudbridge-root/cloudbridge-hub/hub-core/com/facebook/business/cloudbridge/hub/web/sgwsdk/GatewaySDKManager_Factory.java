/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.sgwsdk;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.hub.web.sgwsdk.GatewaySDKManager;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GatewaySDKManager_Factory
implements Factory<GatewaySDKManager> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<AddonSolutionsManager> solutionsManagerProvider;
    private final Provider<AddonSolutionsInstallation> solutionsInstallationProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public GatewaySDKManager_Factory(Provider<ClusterMetadata> clusterMetadataProvider, Provider<AddonSolutionsManager> solutionsManagerProvider, Provider<AddonSolutionsInstallation> solutionsInstallationProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.solutionsManagerProvider = solutionsManagerProvider;
        this.solutionsInstallationProvider = solutionsInstallationProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public GatewaySDKManager get() {
        return GatewaySDKManager_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get(), (AddonSolutionsManager)this.solutionsManagerProvider.get(), (AddonSolutionsInstallation)this.solutionsInstallationProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static GatewaySDKManager_Factory create(Provider<ClusterMetadata> clusterMetadataProvider, Provider<AddonSolutionsManager> solutionsManagerProvider, Provider<AddonSolutionsInstallation> solutionsInstallationProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new GatewaySDKManager_Factory(clusterMetadataProvider, solutionsManagerProvider, solutionsInstallationProvider, ahpConfigFeaturesProvider);
    }

    public static GatewaySDKManager newInstance(ClusterMetadata clusterMetadata, AddonSolutionsManager solutionsManager, AddonSolutionsInstallation solutionsInstallation, AHPConfigFeatures ahpConfigFeatures) {
        return new GatewaySDKManager(clusterMetadata, solutionsManager, solutionsInstallation, ahpConfigFeatures);
    }
}

