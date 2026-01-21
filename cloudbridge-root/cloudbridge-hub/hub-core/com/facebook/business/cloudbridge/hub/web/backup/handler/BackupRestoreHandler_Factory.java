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

import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.handler.BackupRestoreHandler;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BackupRestoreHandler_Factory
implements Factory<BackupRestoreHandler> {
    private final Provider<CloudbridgeBackupService> cloudBridgeBackupServiceProvider;
    private final Provider<BackupEncryptionService> backupEncryptionServiceProvider;
    private final Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider;

    public BackupRestoreHandler_Factory(Provider<CloudbridgeBackupService> cloudBridgeBackupServiceProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider) {
        this.cloudBridgeBackupServiceProvider = cloudBridgeBackupServiceProvider;
        this.backupEncryptionServiceProvider = backupEncryptionServiceProvider;
        this.infraMigrationBackupServiceProvider = infraMigrationBackupServiceProvider;
    }

    public BackupRestoreHandler get() {
        return BackupRestoreHandler_Factory.newInstance((CloudbridgeBackupService)this.cloudBridgeBackupServiceProvider.get(), (BackupEncryptionService)this.backupEncryptionServiceProvider.get(), (InfraMigrationBackupService)this.infraMigrationBackupServiceProvider.get());
    }

    public static BackupRestoreHandler_Factory create(Provider<CloudbridgeBackupService> cloudBridgeBackupServiceProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider) {
        return new BackupRestoreHandler_Factory(cloudBridgeBackupServiceProvider, backupEncryptionServiceProvider, infraMigrationBackupServiceProvider);
    }

    public static BackupRestoreHandler newInstance(CloudbridgeBackupService cloudBridgeBackupService, BackupEncryptionService backupEncryptionService, InfraMigrationBackupService infraMigrationBackupService) {
        return new BackupRestoreHandler(cloudBridgeBackupService, backupEncryptionService, infraMigrationBackupService);
    }
}

