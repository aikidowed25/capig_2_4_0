/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKConfigHelper
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkConfigMetaClient
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.ahSdk;

import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AHSDKConfigHelper;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkConfigMetaClient;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AppConfigMetaClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AHSDKConfigHelper_Factory
implements Factory<AHSDKConfigHelper> {
    private final Provider<AppConfigMetaClient> appConfigMetaClientProvider;
    private final Provider<AhSdkConfigMetaClient> ahSdkConfigMetaClientProvider;

    public AHSDKConfigHelper_Factory(Provider<AppConfigMetaClient> appConfigMetaClientProvider, Provider<AhSdkConfigMetaClient> ahSdkConfigMetaClientProvider) {
        this.appConfigMetaClientProvider = appConfigMetaClientProvider;
        this.ahSdkConfigMetaClientProvider = ahSdkConfigMetaClientProvider;
    }

    public AHSDKConfigHelper get() {
        return AHSDKConfigHelper_Factory.newInstance((AppConfigMetaClient)this.appConfigMetaClientProvider.get(), (AhSdkConfigMetaClient)this.ahSdkConfigMetaClientProvider.get());
    }

    public static AHSDKConfigHelper_Factory create(Provider<AppConfigMetaClient> appConfigMetaClientProvider, Provider<AhSdkConfigMetaClient> ahSdkConfigMetaClientProvider) {
        return new AHSDKConfigHelper_Factory(appConfigMetaClientProvider, ahSdkConfigMetaClientProvider);
    }

    public static AHSDKConfigHelper newInstance(AppConfigMetaClient appConfigMetaClient, AhSdkConfigMetaClient ahSdkConfigMetaClient) {
        return new AHSDKConfigHelper(appConfigMetaClient, ahSdkConfigMetaClient);
    }
}

