/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationService
 *  com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.capig.data.portability.CapigDataMigrationService;
import com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl;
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
public final class InfraMigrationModule_ProvideDataMigrationServiceFactory
implements Factory<CapigDataMigrationService> {
    private final InfraMigrationModule module;
    private final Provider<CapigDataMigrationServiceImpl> dataMigrationServiceImplProvider;

    public InfraMigrationModule_ProvideDataMigrationServiceFactory(InfraMigrationModule module, Provider<CapigDataMigrationServiceImpl> dataMigrationServiceImplProvider) {
        this.module = module;
        this.dataMigrationServiceImplProvider = dataMigrationServiceImplProvider;
    }

    public CapigDataMigrationService get() {
        return InfraMigrationModule_ProvideDataMigrationServiceFactory.provideDataMigrationService(this.module, this.dataMigrationServiceImplProvider);
    }

    public static InfraMigrationModule_ProvideDataMigrationServiceFactory create(InfraMigrationModule module, Provider<CapigDataMigrationServiceImpl> dataMigrationServiceImplProvider) {
        return new InfraMigrationModule_ProvideDataMigrationServiceFactory(module, dataMigrationServiceImplProvider);
    }

    public static CapigDataMigrationService provideDataMigrationService(InfraMigrationModule instance, Provider<CapigDataMigrationServiceImpl> dataMigrationServiceImpl) {
        return (CapigDataMigrationService)Preconditions.checkNotNullFromProvides((Object)instance.provideDataMigrationService(dataMigrationServiceImpl));
    }
}

