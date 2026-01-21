/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationCredentialServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvideInfraMigrationCredentialServiceFactory
implements Factory<InfraMigrationCredentialService> {
    private final InfraMigrationModule module;
    private final Provider<InfraMigrationCredentialServiceImpl> infraMigrationCredentialServiceImplProvider;

    public InfraMigrationModule_ProvideInfraMigrationCredentialServiceFactory(InfraMigrationModule module, Provider<InfraMigrationCredentialServiceImpl> infraMigrationCredentialServiceImplProvider) {
        this.module = module;
        this.infraMigrationCredentialServiceImplProvider = infraMigrationCredentialServiceImplProvider;
    }

    public InfraMigrationCredentialService get() {
        return InfraMigrationModule_ProvideInfraMigrationCredentialServiceFactory.provideInfraMigrationCredentialService(this.module, this.infraMigrationCredentialServiceImplProvider);
    }

    public static InfraMigrationModule_ProvideInfraMigrationCredentialServiceFactory create(InfraMigrationModule module, Provider<InfraMigrationCredentialServiceImpl> infraMigrationCredentialServiceImplProvider) {
        return new InfraMigrationModule_ProvideInfraMigrationCredentialServiceFactory(module, infraMigrationCredentialServiceImplProvider);
    }

    public static InfraMigrationCredentialService provideInfraMigrationCredentialService(InfraMigrationModule instance, Provider<InfraMigrationCredentialServiceImpl> infraMigrationCredentialServiceImpl) {
        return (InfraMigrationCredentialService)Preconditions.checkNotNullFromProvides((Object)instance.provideInfraMigrationCredentialService(infraMigrationCredentialServiceImpl));
    }
}

