/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  okhttp3.OkHttpClient
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import okhttp3.OkHttpClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideOkHttpClientFactory
implements Factory<OkHttpClient> {
    public OkHttpClient get() {
        return PlatformGraphQLModule_ProvideOkHttpClientFactory.provideOkHttpClient();
    }

    public static PlatformGraphQLModule_ProvideOkHttpClientFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OkHttpClient provideOkHttpClient() {
        return (OkHttpClient)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideOkHttpClient());
    }

    private static final class InstanceHolder {
        private static final PlatformGraphQLModule_ProvideOkHttpClientFactory INSTANCE = new PlatformGraphQLModule_ProvideOkHttpClientFactory();

        private InstanceHolder() {
        }
    }
}

