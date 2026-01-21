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
package com.facebook.business.cloudbridge.hub.web.backup.handler;

import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.handler.BackupKeyVerificationHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BackupKeyVerificationHandler_Factory
implements Factory<BackupKeyVerificationHandler> {
    private final Provider<BackupEncryptionService> backupEncryptionServiceProvider;

    public BackupKeyVerificationHandler_Factory(Provider<BackupEncryptionService> backupEncryptionServiceProvider) {
        this.backupEncryptionServiceProvider = backupEncryptionServiceProvider;
    }

    public BackupKeyVerificationHandler get() {
        return BackupKeyVerificationHandler_Factory.newInstance((BackupEncryptionService)this.backupEncryptionServiceProvider.get());
    }

    public static BackupKeyVerificationHandler_Factory create(Provider<BackupEncryptionService> backupEncryptionServiceProvider) {
        return new BackupKeyVerificationHandler_Factory(backupEncryptionServiceProvider);
    }

    public static BackupKeyVerificationHandler newInstance(BackupEncryptionService backupEncryptionService) {
        return new BackupKeyVerificationHandler(backupEncryptionService);
    }
}

