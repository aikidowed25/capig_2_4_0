/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.kubernetes.client.KubernetesClient
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideKubernetesClientFactory
implements Factory<KubernetesClient> {
    public KubernetesClient get() {
        return PlatformGraphQLModule_ProvideKubernetesClientFactory.provideKubernetesClient();
    }

    public static PlatformGraphQLModule_ProvideKubernetesClientFactory create() {
        return InstanceHolder.INSTANCE;
    }

    public static KubernetesClient provideKubernetesClient() {
        return (KubernetesClient)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideKubernetesClient());
    }

    private static final class InstanceHolder {
        private static final PlatformGraphQLModule_ProvideKubernetesClientFactory INSTANCE = new PlatformGraphQLModule_ProvideKubernetesClientFactory();

        private InstanceHolder() {
        }
    }
}

