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
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupModule;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeBackupModule_BackupEncryptionServiceFactory
implements Factory<BackupEncryptionService> {
    private final CloudbridgeBackupModule module;
    private final Provider<BackupEncryptionServiceImpl> backupEncryptionServiceImplProvider;

    public CloudbridgeBackupModule_BackupEncryptionServiceFactory(CloudbridgeBackupModule module, Provider<BackupEncryptionServiceImpl> backupEncryptionServiceImplProvider) {
        this.module = module;
        this.backupEncryptionServiceImplProvider = backupEncryptionServiceImplProvider;
    }

    public BackupEncryptionService get() {
        return CloudbridgeBackupModule_BackupEncryptionServiceFactory.backupEncryptionService(this.module, (BackupEncryptionServiceImpl)this.backupEncryptionServiceImplProvider.get());
    }

    public static CloudbridgeBackupModule_BackupEncryptionServiceFactory create(CloudbridgeBackupModule module, Provider<BackupEncryptionServiceImpl> backupEncryptionServiceImplProvider) {
        return new CloudbridgeBackupModule_BackupEncryptionServiceFactory(module, backupEncryptionServiceImplProvider);
    }

    public static BackupEncryptionService backupEncryptionService(CloudbridgeBackupModule instance, BackupEncryptionServiceImpl backupEncryptionServiceImpl) {
        return (BackupEncryptionService)Preconditions.checkNotNullFromProvides((Object)instance.backupEncryptionService(backupEncryptionServiceImpl));
    }
}

