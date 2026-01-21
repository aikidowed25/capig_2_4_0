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
package com.facebook.business.cloudbridge.graphql.controlplane;

import com.facebook.business.cloudbridge.graphql.controlplane.ControlPlaneGraphQLModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import okhttp3.OkHttpClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class ControlPlaneGraphQLModule_ProvideOkHttpClientFactory
implements Factory<OkHttpClient> {
    public OkHttpClient get() {
        return ControlPlaneGraphQLModule_ProvideOkHttpClientFactory.provideOkHttpClient();
    }

    public static ControlPlaneGraphQLModule_ProvideOkHttpClientFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static OkHttpClient provideOkHttpClient() {
        return (OkHttpClient)Preconditions.checkNotNullFromProvides((Object)ControlPlaneGraphQLModule.INSTANCE.provideOkHttpClient());
    }

    private static final class InstanceHolder {
        private static final ControlPlaneGraphQLModule_ProvideOkHttpClientFactory INSTANCE = new ControlPlaneGraphQLModule_ProvideOkHttpClientFactory();

        private InstanceHolder() {
        }
    }
}

