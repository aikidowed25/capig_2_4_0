/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceTableManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceTableManager;
import com.facebook.business.audience.infra.impl.AudienceInfraModule;
import com.facebook.business.audience.infra.impl.AudienceTableManagerImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class AudienceInfraModule_ProvideAudienceTableManagerFactory
implements Factory<AudienceTableManager> {
    private final AudienceInfraModule module;
    private final Provider<AudienceTableManagerImpl> audienceTableManagerImplProvider;

    public AudienceInfraModule_ProvideAudienceTableManagerFactory(AudienceInfraModule module, Provider<AudienceTableManagerImpl> audienceTableManagerImplProvider) {
        this.module = module;
        this.audienceTableManagerImplProvider = audienceTableManagerImplProvider;
    }

    public AudienceTableManager get() {
        return AudienceInfraModule_ProvideAudienceTableManagerFactory.provideAudienceTableManager(this.module, (AudienceTableManagerImpl)this.audienceTableManagerImplProvider.get());
    }

    public static AudienceInfraModule_ProvideAudienceTableManagerFactory create(AudienceInfraModule module, Provider<AudienceTableManagerImpl> audienceTableManagerImplProvider) {
        return new AudienceInfraModule_ProvideAudienceTableManagerFactory(module, audienceTableManagerImplProvider);
    }

    public static AudienceTableManager provideAudienceTableManager(AudienceInfraModule instance, AudienceTableManagerImpl audienceTableManagerImpl) {
        return (AudienceTableManager)Preconditions.checkNotNullFromProvides((Object)instance.provideAudienceTableManager(audienceTableManagerImpl));
    }
}

