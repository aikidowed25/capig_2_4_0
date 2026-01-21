/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceFetcher
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceFetcher;
import com.facebook.business.audience.infra.impl.AudienceFetcherImpl;
import com.facebook.business.audience.infra.impl.AudienceInfraModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AudienceInfraModule_ProvideAudienceFetcherFactory
implements Factory<AudienceFetcher> {
    private final AudienceInfraModule module;
    private final Provider<AudienceFetcherImpl> audienceFetcherImplProvider;

    public AudienceInfraModule_ProvideAudienceFetcherFactory(AudienceInfraModule module, Provider<AudienceFetcherImpl> audienceFetcherImplProvider) {
        this.module = module;
        this.audienceFetcherImplProvider = audienceFetcherImplProvider;
    }

    public AudienceFetcher get() {
        return AudienceInfraModule_ProvideAudienceFetcherFactory.provideAudienceFetcher(this.module, (AudienceFetcherImpl)this.audienceFetcherImplProvider.get());
    }

    public static AudienceInfraModule_ProvideAudienceFetcherFactory create(AudienceInfraModule module, Provider<AudienceFetcherImpl> audienceFetcherImplProvider) {
        return new AudienceInfraModule_ProvideAudienceFetcherFactory(module, audienceFetcherImplProvider);
    }

    public static AudienceFetcher provideAudienceFetcher(AudienceInfraModule instance, AudienceFetcherImpl audienceFetcherImpl) {
        return (AudienceFetcher)Preconditions.checkNotNullFromProvides((Object)instance.provideAudienceFetcher(audienceFetcherImpl));
    }
}

