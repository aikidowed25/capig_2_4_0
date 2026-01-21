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
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraTenantPreMigrationServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvideInfraTenantPreMigrationServiceFactory
implements Factory<InfraTenantPreMigrationService> {
    private final InfraMigrationModule module;
    private final Provider<InfraTenantPreMigrationServiceImpl> infraTenantPreMigrationServiceImplProvider;

    public InfraMigrationModule_ProvideInfraTenantPreMigrationServiceFactory(InfraMigrationModule module, Provider<InfraTenantPreMigrationServiceImpl> infraTenantPreMigrationServiceImplProvider) {
        this.module = module;
        this.infraTenantPreMigrationServiceImplProvider = infraTenantPreMigrationServiceImplProvider;
    }

    public InfraTenantPreMigrationService get() {
        return InfraMigrationModule_ProvideInfraTenantPreMigrationServiceFactory.provideInfraTenantPreMigrationService(this.module, this.infraTenantPreMigrationServiceImplProvider);
    }

    public static InfraMigrationModule_ProvideInfraTenantPreMigrationServiceFactory create(InfraMigrationModule module, Provider<InfraTenantPreMigrationServiceImpl> infraTenantPreMigrationServiceImplProvider) {
        return new InfraMigrationModule_ProvideInfraTenantPreMigrationServiceFactory(module, infraTenantPreMigrationServiceImplProvider);
    }

    public static InfraTenantPreMigrationService provideInfraTenantPreMigrationService(InfraMigrationModule instance, Provider<InfraTenantPreMigrationServiceImpl> infraTenantPreMigrationServiceImpl) {
        return (InfraTenantPreMigrationService)Preconditions.checkNotNullFromProvides((Object)instance.provideInfraTenantPreMigrationService(infraTenantPreMigrationServiceImpl));
    }
}

