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

import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupServiceImpl;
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
public final class InfraMigrationModule_ProvideInfraMigrationBackupServiceFactory
implements Factory<InfraMigrationBackupService> {
    private final InfraMigrationModule module;
    private final Provider<InfraMigrationBackupServiceImpl> infraMigrationBackupServiceProvider;

    public InfraMigrationModule_ProvideInfraMigrationBackupServiceFactory(InfraMigrationModule module, Provider<InfraMigrationBackupServiceImpl> infraMigrationBackupServiceProvider) {
        this.module = module;
        this.infraMigrationBackupServiceProvider = infraMigrationBackupServiceProvider;
    }

    public InfraMigrationBackupService get() {
        return InfraMigrationModule_ProvideInfraMigrationBackupServiceFactory.provideInfraMigrationBackupService(this.module, this.infraMigrationBackupServiceProvider);
    }

    public static InfraMigrationModule_ProvideInfraMigrationBackupServiceFactory create(InfraMigrationModule module, Provider<InfraMigrationBackupServiceImpl> infraMigrationBackupServiceProvider) {
        return new InfraMigrationModule_ProvideInfraMigrationBackupServiceFactory(module, infraMigrationBackupServiceProvider);
    }

    public static InfraMigrationBackupService provideInfraMigrationBackupService(InfraMigrationModule instance, Provider<InfraMigrationBackupServiceImpl> infraMigrationBackupService) {
        return (InfraMigrationBackupService)Preconditions.checkNotNullFromProvides((Object)instance.provideInfraMigrationBackupService(infraMigrationBackupService));
    }
}

