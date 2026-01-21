/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.storage.CloudbridgeBackupStorageProvider;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeBackupServiceImpl_Factory
implements Factory<CloudbridgeBackupServiceImpl> {
    private final Provider<CloudbridgeBackupStorageProvider> cloudbridgeBackupStorageProvider;
    private final Provider<BackupEncryptionService> backupEncryptionServiceProvider;
    private final Provider<InfraMigrationService> infraMigrationServiceProvider;
    private final Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CloudbridgeBackupServiceImpl_Factory(Provider<CloudbridgeBackupStorageProvider> cloudbridgeBackupStorageProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider, Provider<InfraMigrationService> infraMigrationServiceProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.cloudbridgeBackupStorageProvider = cloudbridgeBackupStorageProvider;
        this.backupEncryptionServiceProvider = backupEncryptionServiceProvider;
        this.infraMigrationServiceProvider = infraMigrationServiceProvider;
        this.infraMigrationBackupServiceProvider = infraMigrationBackupServiceProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CloudbridgeBackupServiceImpl get() {
        return CloudbridgeBackupServiceImpl_Factory.newInstance((CloudbridgeBackupStorageProvider)this.cloudbridgeBackupStorageProvider.get(), (BackupEncryptionService)this.backupEncryptionServiceProvider.get(), (InfraMigrationService)this.infraMigrationServiceProvider.get(), (InfraMigrationBackupService)this.infraMigrationBackupServiceProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CloudbridgeBackupServiceImpl_Factory create(Provider<CloudbridgeBackupStorageProvider> cloudbridgeBackupStorageProvider, Provider<BackupEncryptionService> backupEncryptionServiceProvider, Provider<InfraMigrationService> infraMigrationServiceProvider, Provider<InfraMigrationBackupService> infraMigrationBackupServiceProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CloudbridgeBackupServiceImpl_Factory(cloudbridgeBackupStorageProvider, backupEncryptionServiceProvider, infraMigrationServiceProvider, infraMigrationBackupServiceProvider, clusterMetadataProvider);
    }

    public static CloudbridgeBackupServiceImpl newInstance(CloudbridgeBackupStorageProvider cloudbridgeBackupStorageProvider, BackupEncryptionService backupEncryptionService, InfraMigrationService infraMigrationService, InfraMigrationBackupService infraMigrationBackupService, ClusterMetadata clusterMetadata) {
        return new CloudbridgeBackupServiceImpl(cloudbridgeBackupStorageProvider, backupEncryptionService, infraMigrationService, infraMigrationBackupService, clusterMetadata);
    }
}

