/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  okhttp3.OkHttpClient
 */
package com.facebook.business.cloudbridge.cloudflare.cloudflareclient;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import okhttp3.OkHttpClient;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudflareClient_Factory
implements Factory<CloudflareClient> {
    private final Provider<OkHttpClient> okHttpClientProvider;

    public CloudflareClient_Factory(Provider<OkHttpClient> okHttpClientProvider) {
        this.okHttpClientProvider = okHttpClientProvider;
    }

    public CloudflareClient get() {
        return CloudflareClient_Factory.newInstance((OkHttpClient)this.okHttpClientProvider.get());
    }

    public static CloudflareClient_Factory create(Provider<OkHttpClient> okHttpClientProvider) {
        return new CloudflareClient_Factory(okHttpClientProvider);
    }

    public static CloudflareClient newInstance(OkHttpClient okHttpClient) {
        return new CloudflareClient(okHttpClient);
    }
}

