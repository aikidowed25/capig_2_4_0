/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.fabric8.openshift.client.OpenShiftClient
 */
package com.facebook.business.cloudbridge.infra.core.impl;

import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.fabric8.openshift.client.OpenShiftClient;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class InfraCoreModule_ProvideOpenShiftClientFactory
implements Factory<OpenShiftClient> {
    private final InfraCoreModule module;

    public InfraCoreModule_ProvideOpenShiftClientFactory(InfraCoreModule module) {
        this.module = module;
    }

    public OpenShiftClient get() {
        return InfraCoreModule_ProvideOpenShiftClientFactory.provideOpenShiftClient(this.module);
    }

    public static InfraCoreModule_ProvideOpenShiftClientFactory create(InfraCoreModule module) {
        return new InfraCoreModule_ProvideOpenShiftClientFactory(module);
    }

    public static OpenShiftClient provideOpenShiftClient(InfraCoreModule instance) {
        return (OpenShiftClient)Preconditions.checkNotNullFromProvides((Object)instance.provideOpenShiftClient());
    }
}

