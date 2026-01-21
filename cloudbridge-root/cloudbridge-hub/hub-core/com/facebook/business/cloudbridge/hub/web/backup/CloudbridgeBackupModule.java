/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.web.backup;

import com.facebook.business.cloudbridge.hub.web.backup.AutomaticBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.AutomaticBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionService;
import com.facebook.business.cloudbridge.hub.web.backup.encryption.BackupEncryptionServiceImpl;
import com.facebook.business.cloudbridge.hub.web.backup.storage.CloudbridgeBackupStorageProvider;
import com.facebook.business.cloudbridge.hub.web.backup.storage.CloudbridgeBackupStorageProviderFactory;
import com.facebook.business.cloudbridge.hub.web.backup.userData.ConfigUserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000L\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006H\u0007J\u0010\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nH\u0007J\u0010\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u0010\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0012H\u0007J\u0016\u0010\u0013\u001a\u00020\u00142\f\u0010\u0015\u001a\b\u0012\u0004\u0012\u00020\u00170\u0016H\u0007\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupModule;", "", "()V", "automaticBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/AutomaticBackupService;", "automaticBackupServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/backup/AutomaticBackupServiceImpl;", "backupEncryptionService", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionService;", "backupEncryptionServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/backup/encryption/BackupEncryptionServiceImpl;", "cloudbridgeBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupService;", "cloudbridgeBackupServiceImpl", "Lcom/facebook/business/cloudbridge/hub/web/backup/CloudbridgeBackupServiceImpl;", "cloudbridgeBackupStorageProvider", "Lcom/facebook/business/cloudbridge/hub/web/backup/storage/CloudbridgeBackupStorageProvider;", "cloudbridgeBackupStorageProviderFactory", "Lcom/facebook/business/cloudbridge/hub/web/backup/storage/CloudbridgeBackupStorageProviderFactory;", "userDataBackupService", "Lcom/facebook/business/cloudbridge/hub/web/backup/userData/UserDataBackupService;", "configUserDataBackupService", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/hub/web/backup/userData/ConfigUserDataBackupService;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudbridgeBackupModule {
    @Provides
    @Singleton
    @NotNull
    public final CloudbridgeBackupStorageProvider cloudbridgeBackupStorageProvider(@NotNull CloudbridgeBackupStorageProviderFactory cloudbridgeBackupStorageProviderFactory) {
        Intrinsics.checkNotNullParameter((Object)cloudbridgeBackupStorageProviderFactory, (String)"cloudbridgeBackupStorageProviderFactory");
        return cloudbridgeBackupStorageProviderFactory;
    }

    @Provides
    @NotNull
    public final CloudbridgeBackupService cloudbridgeBackupService(@NotNull CloudbridgeBackupServiceImpl cloudbridgeBackupServiceImpl) {
        Intrinsics.checkNotNullParameter((Object)cloudbridgeBackupServiceImpl, (String)"cloudbridgeBackupServiceImpl");
        return cloudbridgeBackupServiceImpl;
    }

    @Provides
    @NotNull
    public final AutomaticBackupService automaticBackupService(@NotNull AutomaticBackupServiceImpl automaticBackupServiceImpl) {
        Intrinsics.checkNotNullParameter((Object)automaticBackupServiceImpl, (String)"automaticBackupServiceImpl");
        return automaticBackupServiceImpl;
    }

    @Provides
    @Singleton
    @NotNull
    public final BackupEncryptionService backupEncryptionService(@NotNull BackupEncryptionServiceImpl backupEncryptionServiceImpl) {
        Intrinsics.checkNotNullParameter((Object)backupEncryptionServiceImpl, (String)"backupEncryptionServiceImpl");
        return backupEncryptionServiceImpl;
    }

    @Provides
    @Singleton
    @NotNull
    public final UserDataBackupService userDataBackupService(@NotNull Provider<ConfigUserDataBackupService> configUserDataBackupService) {
        Intrinsics.checkNotNullParameter(configUserDataBackupService, (String)"configUserDataBackupService");
        Object object = configUserDataBackupService.get();
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (UserDataBackupService)object;
    }
}

