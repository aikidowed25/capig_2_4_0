/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.cloudbridge.hub.web.backup.BackupSecretInitializationService;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BackupSecretInitializationService_Factory
implements Factory<BackupSecretInitializationService> {
    private final Provider<BackupEncryptionService> backupEncryptionServiceProvider;

    public BackupSecretInitializationService_Factory(Provider<BackupEncryptionService> backupEncryptionServiceProvider) {
        this.backupEncryptionServiceProvider = backupEncryptionServiceProvider;
    }

    public BackupSecretInitializationService get() {
        return BackupSecretInitializationService_Factory.newInstance((BackupEncryptionService)this.backupEncryptionServiceProvider.get());
    }

    public static BackupSecretInitializationService_Factory create(Provider<BackupEncryptionService> backupEncryptionServiceProvider) {
        return new BackupSecretInitializationService_Factory(backupEncryptionServiceProvider);
    }

    public static BackupSecretInitializationService newInstance(BackupEncryptionService backupEncryptionService) {
        return new BackupSecretInitializationService(backupEncryptionService);
    }
}

