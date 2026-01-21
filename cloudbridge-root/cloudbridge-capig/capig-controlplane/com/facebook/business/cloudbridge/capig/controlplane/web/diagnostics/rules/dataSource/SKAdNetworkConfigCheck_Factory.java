/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource;

import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.rules.dataSource.SKAdNetworkConfigCheck;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SKAdNetworkConfigCheck_Factory
implements Factory<SKAdNetworkConfigCheck> {
    private final Provider<AhSdkService> sdkManagerProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<AppConfigMetaClient> appConfigMetaClientProvider;

    public SKAdNetworkConfigCheck_Factory(Provider<AhSdkService> sdkManagerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<AppConfigMetaClient> appConfigMetaClientProvider) {
        this.sdkManagerProvider = sdkManagerProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.appConfigMetaClientProvider = appConfigMetaClientProvider;
    }

    public SKAdNetworkConfigCheck get() {
        return SKAdNetworkConfigCheck_Factory.newInstance((AhSdkService)this.sdkManagerProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (AppConfigMetaClient)this.appConfigMetaClientProvider.get());
    }

    public static SKAdNetworkConfigCheck_Factory create(Provider<AhSdkService> sdkManagerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<AppConfigMetaClient> appConfigMetaClientProvider) {
        return new SKAdNetworkConfigCheck_Factory(sdkManagerProvider, pipelineManagerProvider, appConfigMetaClientProvider);
    }

    public static SKAdNetworkConfigCheck newInstance(AhSdkService sdkManager, PipelineManager pipelineManager, AppConfigMetaClient appConfigMetaClient) {
        return new SKAdNetworkConfigCheck(sdkManager, pipelineManager, appConfigMetaClient);
    }
}

