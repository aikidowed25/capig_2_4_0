/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.mutators.AHSDKDataSourceConfigMutations;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AHSDKDataSourceConfigMutations_Factory
implements Factory<AHSDKDataSourceConfigMutations> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<AhSdkService> ahSdkManagerProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;

    public AHSDKDataSourceConfigMutations_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhSdkService> ahSdkManagerProvider, Provider<PipelineManager> pipelineManagerProvider) {
        this.scopesProvider = scopesProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.ahSdkManagerProvider = ahSdkManagerProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
    }

    public AHSDKDataSourceConfigMutations get() {
        return AHSDKDataSourceConfigMutations_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (AhSdkService)this.ahSdkManagerProvider.get(), (PipelineManager)this.pipelineManagerProvider.get());
    }

    public static AHSDKDataSourceConfigMutations_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhSdkService> ahSdkManagerProvider, Provider<PipelineManager> pipelineManagerProvider) {
        return new AHSDKDataSourceConfigMutations_Factory(scopesProvider, ahpConfigFeaturesProvider, ahSdkManagerProvider, pipelineManagerProvider);
    }

    public static AHSDKDataSourceConfigMutations newInstance(CloudBridgeScopes scopes, AHPConfigFeatures ahpConfigFeatures, AhSdkService ahSdkManager, PipelineManager pipelineManager) {
        return new AHSDKDataSourceConfigMutations(scopes, ahpConfigFeatures, ahSdkManager, pipelineManager);
    }
}

