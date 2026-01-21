/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceAggregator
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceAggregator;
import com.facebook.business.audience.infra.impl.AudienceAggregatorImpl;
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
public final class AudienceInfraModule_ProvideAudienceAggregatorFactory
implements Factory<AudienceAggregator> {
    private final AudienceInfraModule module;
    private final Provider<AudienceAggregatorImpl> audienceAggregatorImplProvider;

    public AudienceInfraModule_ProvideAudienceAggregatorFactory(AudienceInfraModule module, Provider<AudienceAggregatorImpl> audienceAggregatorImplProvider) {
        this.module = module;
        this.audienceAggregatorImplProvider = audienceAggregatorImplProvider;
    }

    public AudienceAggregator get() {
        return AudienceInfraModule_ProvideAudienceAggregatorFactory.provideAudienceAggregator(this.module, (AudienceAggregatorImpl)this.audienceAggregatorImplProvider.get());
    }

    public static AudienceInfraModule_ProvideAudienceAggregatorFactory create(AudienceInfraModule module, Provider<AudienceAggregatorImpl> audienceAggregatorImplProvider) {
        return new AudienceInfraModule_ProvideAudienceAggregatorFactory(module, audienceAggregatorImplProvider);
    }

    public static AudienceAggregator provideAudienceAggregator(AudienceInfraModule instance, AudienceAggregatorImpl audienceAggregatorImpl) {
        return (AudienceAggregator)Preconditions.checkNotNullFromProvides((Object)instance.provideAudienceAggregator(audienceAggregatorImpl));
    }
}

