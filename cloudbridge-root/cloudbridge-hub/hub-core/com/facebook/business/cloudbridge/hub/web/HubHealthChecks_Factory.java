/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web;

import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.hub.web.HubHealthChecks;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionRolloutPolicy;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class HubHealthChecks_Factory
implements Factory<HubHealthChecks> {
    private final Provider<Vertx> vertxProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<CloudBridgeScopes> cloudBridgeScopesProvider;
    private final Provider<AutomaticUpdateManager> automaticUpdateManagerProvider;
    private final Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public HubHealthChecks_Factory(Provider<Vertx> vertxProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider, Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.vertxProvider = vertxProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.cloudBridgeScopesProvider = cloudBridgeScopesProvider;
        this.automaticUpdateManagerProvider = automaticUpdateManagerProvider;
        this.solutionRolloutPolicyProvider = solutionRolloutPolicyProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public HubHealthChecks get() {
        return HubHealthChecks_Factory.newInstance((Vertx)this.vertxProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (CloudBridgeScopes)this.cloudBridgeScopesProvider.get(), (AutomaticUpdateManager)this.automaticUpdateManagerProvider.get(), (SolutionRolloutPolicy)this.solutionRolloutPolicyProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static HubHealthChecks_Factory create(Provider<Vertx> vertxProvider, Provider<ClusterMetadata> clusterMetadataProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<CloudBridgeScopes> cloudBridgeScopesProvider, Provider<AutomaticUpdateManager> automaticUpdateManagerProvider, Provider<SolutionRolloutPolicy> solutionRolloutPolicyProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new HubHealthChecks_Factory(vertxProvider, clusterMetadataProvider, configAccessorProvider, cloudBridgeScopesProvider, automaticUpdateManagerProvider, solutionRolloutPolicyProvider, ahpConfigFeaturesProvider);
    }

    public static HubHealthChecks newInstance(Vertx vertx, ClusterMetadata clusterMetadata, ConfigAccessor configAccessor, CloudBridgeScopes cloudBridgeScopes, AutomaticUpdateManager automaticUpdateManager, SolutionRolloutPolicy solutionRolloutPolicy, AHPConfigFeatures ahpConfigFeatures) {
        return new HubHealthChecks(vertx, clusterMetadata, configAccessor, cloudBridgeScopes, automaticUpdateManager, solutionRolloutPolicy, ahpConfigFeatures);
    }
}

