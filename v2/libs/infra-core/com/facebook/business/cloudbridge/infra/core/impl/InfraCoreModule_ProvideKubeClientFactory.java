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
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.kubernetes.client.KubernetesClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class InfraCoreModule_ProvideKubeClientFactory
implements Factory<KubernetesClient> {
    private final InfraCoreModule module;

    public InfraCoreModule_ProvideKubeClientFactory(InfraCoreModule module) {
        this.module = module;
    }

    public KubernetesClient get() {
        return InfraCoreModule_ProvideKubeClientFactory.provideKubeClient(this.module);
    }

    public static InfraCoreModule_ProvideKubeClientFactory create(InfraCoreModule module) {
        return new InfraCoreModule_ProvideKubeClientFactory(module);
    }

    public static KubernetesClient provideKubeClient(InfraCoreModule instance) {
        return (KubernetesClient)Preconditions.checkNotNullFromProvides((Object)instance.provideKubeClient());
    }
}

