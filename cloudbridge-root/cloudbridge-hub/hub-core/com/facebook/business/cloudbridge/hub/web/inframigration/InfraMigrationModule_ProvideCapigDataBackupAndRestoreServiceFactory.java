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

import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.CapigDataBackupAndRestoreServiceImpl;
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
public final class InfraMigrationModule_ProvideCapigDataBackupAndRestoreServiceFactory
implements Factory<CapigDataBackupAndRestoreService> {
    private final InfraMigrationModule module;
    private final Provider<CapigDataBackupAndRestoreServiceImpl> capigDataBackupAndRestoreServiceImplProvider;

    public InfraMigrationModule_ProvideCapigDataBackupAndRestoreServiceFactory(InfraMigrationModule module, Provider<CapigDataBackupAndRestoreServiceImpl> capigDataBackupAndRestoreServiceImplProvider) {
        this.module = module;
        this.capigDataBackupAndRestoreServiceImplProvider = capigDataBackupAndRestoreServiceImplProvider;
    }

    public CapigDataBackupAndRestoreService get() {
        return InfraMigrationModule_ProvideCapigDataBackupAndRestoreServiceFactory.provideCapigDataBackupAndRestoreService(this.module, this.capigDataBackupAndRestoreServiceImplProvider);
    }

    public static InfraMigrationModule_ProvideCapigDataBackupAndRestoreServiceFactory create(InfraMigrationModule module, Provider<CapigDataBackupAndRestoreServiceImpl> capigDataBackupAndRestoreServiceImplProvider) {
        return new InfraMigrationModule_ProvideCapigDataBackupAndRestoreServiceFactory(module, capigDataBackupAndRestoreServiceImplProvider);
    }

    public static CapigDataBackupAndRestoreService provideCapigDataBackupAndRestoreService(InfraMigrationModule instance, Provider<CapigDataBackupAndRestoreServiceImpl> capigDataBackupAndRestoreServiceImpl) {
        return (CapigDataBackupAndRestoreService)Preconditions.checkNotNullFromProvides((Object)instance.provideCapigDataBackupAndRestoreService(capigDataBackupAndRestoreServiceImpl));
    }
}

