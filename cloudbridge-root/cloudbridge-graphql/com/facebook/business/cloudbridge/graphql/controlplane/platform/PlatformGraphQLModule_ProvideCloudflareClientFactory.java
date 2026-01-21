/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  okhttp3.OkHttpClient
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideCloudflareClientFactory
implements Factory<CloudflareClient> {
    private final Provider<OkHttpClient> okHttpClientProvider;

    public PlatformGraphQLModule_ProvideCloudflareClientFactory(Provider<OkHttpClient> okHttpClientProvider) {
        this.okHttpClientProvider = okHttpClientProvider;
    }

    public CloudflareClient get() {
        return PlatformGraphQLModule_ProvideCloudflareClientFactory.provideCloudflareClient((OkHttpClient)this.okHttpClientProvider.get());
    }

    public static PlatformGraphQLModule_ProvideCloudflareClientFactory create(Provider<OkHttpClient> okHttpClientProvider) {
        return new PlatformGraphQLModule_ProvideCloudflareClientFactory(okHttpClientProvider);
    }

    public static CloudflareClient provideCloudflareClient(OkHttpClient okHttpClient) {
        return (CloudflareClient)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideCloudflareClient(okHttpClient));
    }
}

