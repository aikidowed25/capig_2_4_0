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

import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreService;
import com.facebook.business.cloudbridge.hub.web.inframigration.HubDataBackupAndRestoreServiceImpl;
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
public final class InfraMigrationModule_ProvideHubDataBackupAndRestoreServiceFactory
implements Factory<HubDataBackupAndRestoreService> {
    private final InfraMigrationModule module;
    private final Provider<HubDataBackupAndRestoreServiceImpl> hubDataBackupAndRestoreServiceImplProvider;

    public InfraMigrationModule_ProvideHubDataBackupAndRestoreServiceFactory(InfraMigrationModule module, Provider<HubDataBackupAndRestoreServiceImpl> hubDataBackupAndRestoreServiceImplProvider) {
        this.module = module;
        this.hubDataBackupAndRestoreServiceImplProvider = hubDataBackupAndRestoreServiceImplProvider;
    }

    public HubDataBackupAndRestoreService get() {
        return InfraMigrationModule_ProvideHubDataBackupAndRestoreServiceFactory.provideHubDataBackupAndRestoreService(this.module, this.hubDataBackupAndRestoreServiceImplProvider);
    }

    public static InfraMigrationModule_ProvideHubDataBackupAndRestoreServiceFactory create(InfraMigrationModule module, Provider<HubDataBackupAndRestoreServiceImpl> hubDataBackupAndRestoreServiceImplProvider) {
        return new InfraMigrationModule_ProvideHubDataBackupAndRestoreServiceFactory(module, hubDataBackupAndRestoreServiceImplProvider);
    }

    public static HubDataBackupAndRestoreService provideHubDataBackupAndRestoreService(InfraMigrationModule instance, Provider<HubDataBackupAndRestoreServiceImpl> hubDataBackupAndRestoreServiceImpl) {
        return (HubDataBackupAndRestoreService)Preconditions.checkNotNullFromProvides((Object)instance.provideHubDataBackupAndRestoreService(hubDataBackupAndRestoreServiceImpl));
    }
}

