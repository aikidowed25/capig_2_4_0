/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers;

import com.facebook.business.cloudbridge.capig.controlplane.graphql.fetchers.AHSDKDataSourceConfigQuery;
import com.facebook.business.cloudbridge.capig.controlplane.manager.PipelineManager;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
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
public final class AHSDKDataSourceConfigQuery_Factory
implements Factory<AHSDKDataSourceConfigQuery> {
    private final Provider<CloudBridgeScopes> scopesProvider;
    private final Provider<AhSdkService> ahSdkManagerProvider;
    private final Provider<PipelineManager> pipelineManagerProvider;
    private final Provider<AppConfigMetaClient> appConfigMetaClientProvider;

    public AHSDKDataSourceConfigQuery_Factory(Provider<CloudBridgeScopes> scopesProvider, Provider<AhSdkService> ahSdkManagerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<AppConfigMetaClient> appConfigMetaClientProvider) {
        this.scopesProvider = scopesProvider;
        this.ahSdkManagerProvider = ahSdkManagerProvider;
        this.pipelineManagerProvider = pipelineManagerProvider;
        this.appConfigMetaClientProvider = appConfigMetaClientProvider;
    }

    public AHSDKDataSourceConfigQuery get() {
        return AHSDKDataSourceConfigQuery_Factory.newInstance((CloudBridgeScopes)this.scopesProvider.get(), (AhSdkService)this.ahSdkManagerProvider.get(), (PipelineManager)this.pipelineManagerProvider.get(), (AppConfigMetaClient)this.appConfigMetaClientProvider.get());
    }

    public static AHSDKDataSourceConfigQuery_Factory create(Provider<CloudBridgeScopes> scopesProvider, Provider<AhSdkService> ahSdkManagerProvider, Provider<PipelineManager> pipelineManagerProvider, Provider<AppConfigMetaClient> appConfigMetaClientProvider) {
        return new AHSDKDataSourceConfigQuery_Factory(scopesProvider, ahSdkManagerProvider, pipelineManagerProvider, appConfigMetaClientProvider);
    }

    public static AHSDKDataSourceConfigQuery newInstance(CloudBridgeScopes scopes, AhSdkService ahSdkManager, PipelineManager pipelineManager, AppConfigMetaClient appConfigMetaClient) {
        return new AHSDKDataSourceConfigQuery(scopes, ahSdkManager, pipelineManager, appConfigMetaClient);
    }
}

