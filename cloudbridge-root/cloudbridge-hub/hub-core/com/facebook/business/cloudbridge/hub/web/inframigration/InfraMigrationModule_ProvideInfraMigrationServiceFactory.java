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

import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationModule;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvideInfraMigrationServiceFactory
implements Factory<InfraMigrationService> {
    private final InfraMigrationModule module;
    private final Provider<InfraMigrationServiceImpl> infraMigrationServiceImplProvider;

    public InfraMigrationModule_ProvideInfraMigrationServiceFactory(InfraMigrationModule module, Provider<InfraMigrationServiceImpl> infraMigrationServiceImplProvider) {
        this.module = module;
        this.infraMigrationServiceImplProvider = infraMigrationServiceImplProvider;
    }

    public InfraMigrationService get() {
        return InfraMigrationModule_ProvideInfraMigrationServiceFactory.provideInfraMigrationService(this.module, this.infraMigrationServiceImplProvider);
    }

    public static InfraMigrationModule_ProvideInfraMigrationServiceFactory create(InfraMigrationModule module, Provider<InfraMigrationServiceImpl> infraMigrationServiceImplProvider) {
        return new InfraMigrationModule_ProvideInfraMigrationServiceFactory(module, infraMigrationServiceImplProvider);
    }

    public static InfraMigrationService provideInfraMigrationService(InfraMigrationModule instance, Provider<InfraMigrationServiceImpl> infraMigrationServiceImpl) {
        return (InfraMigrationService)Preconditions.checkNotNullFromProvides((Object)instance.provideInfraMigrationService(infraMigrationServiceImpl));
    }
}

