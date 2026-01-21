/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.hub.graphql.mutators.CertificateMutations
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.platform;

import com.facebook.business.cloudbridge.graphql.controlplane.platform.CertMutations;
import com.facebook.business.cloudbridge.graphql.controlplane.platform.PlatformGraphQLModule;
import com.facebook.business.cloudbridge.hub.graphql.mutators.CertificateMutations;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class PlatformGraphQLModule_ProvideCertificateMutationsFactory
implements Factory<CertMutations> {
    private final Provider<CertificateMutations> certificateMutationsProvider;

    public PlatformGraphQLModule_ProvideCertificateMutationsFactory(Provider<CertificateMutations> certificateMutationsProvider) {
        this.certificateMutationsProvider = certificateMutationsProvider;
    }

    public CertMutations get() {
        return PlatformGraphQLModule_ProvideCertificateMutationsFactory.provideCertificateMutations((CertificateMutations)this.certificateMutationsProvider.get());
    }

    public static PlatformGraphQLModule_ProvideCertificateMutationsFactory create(Provider<CertificateMutations> certificateMutationsProvider) {
        return new PlatformGraphQLModule_ProvideCertificateMutationsFactory(certificateMutationsProvider);
    }

    public static CertMutations provideCertificateMutations(CertificateMutations certificateMutations) {
        return (CertMutations)Preconditions.checkNotNullFromProvides((Object)PlatformGraphQLModule.INSTANCE.provideCertificateMutations(certificateMutations));
    }
}

