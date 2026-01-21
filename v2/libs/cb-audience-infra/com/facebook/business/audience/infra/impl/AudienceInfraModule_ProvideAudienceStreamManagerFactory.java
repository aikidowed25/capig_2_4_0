/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceStreamManager
 *  com.facebook.business.cloudbridge.Firehose
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceStreamManager;
import com.facebook.business.audience.infra.impl.AudienceInfraModule;
import com.facebook.business.cloudbridge.Firehose;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AudienceInfraModule_ProvideAudienceStreamManagerFactory
implements Factory<AudienceStreamManager> {
    private final AudienceInfraModule module;
    private final Provider<Firehose> firehoseProvider;

    public AudienceInfraModule_ProvideAudienceStreamManagerFactory(AudienceInfraModule module, Provider<Firehose> firehoseProvider) {
        this.module = module;
        this.firehoseProvider = firehoseProvider;
    }

    public AudienceStreamManager get() {
        return AudienceInfraModule_ProvideAudienceStreamManagerFactory.provideAudienceStreamManager(this.module, (Firehose)this.firehoseProvider.get());
    }

    public static AudienceInfraModule_ProvideAudienceStreamManagerFactory create(AudienceInfraModule module, Provider<Firehose> firehoseProvider) {
        return new AudienceInfraModule_ProvideAudienceStreamManagerFactory(module, firehoseProvider);
    }

    public static AudienceStreamManager provideAudienceStreamManager(AudienceInfraModule instance, Firehose firehose) {
        return (AudienceStreamManager)Preconditions.checkNotNullFromProvides((Object)instance.provideAudienceStreamManager(firehose));
    }
}

