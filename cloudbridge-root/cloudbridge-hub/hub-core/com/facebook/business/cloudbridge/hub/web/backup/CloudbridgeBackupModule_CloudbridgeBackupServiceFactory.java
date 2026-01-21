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
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeBackupModule_CloudbridgeBackupServiceFactory
implements Factory<CloudbridgeBackupService> {
    private final CloudbridgeBackupModule module;
    private final Provider<CloudbridgeBackupServiceImpl> cloudbridgeBackupServiceImplProvider;

    public CloudbridgeBackupModule_CloudbridgeBackupServiceFactory(CloudbridgeBackupModule module, Provider<CloudbridgeBackupServiceImpl> cloudbridgeBackupServiceImplProvider) {
        this.module = module;
        this.cloudbridgeBackupServiceImplProvider = cloudbridgeBackupServiceImplProvider;
    }

    public CloudbridgeBackupService get() {
        return CloudbridgeBackupModule_CloudbridgeBackupServiceFactory.cloudbridgeBackupService(this.module, (CloudbridgeBackupServiceImpl)this.cloudbridgeBackupServiceImplProvider.get());
    }

    public static CloudbridgeBackupModule_CloudbridgeBackupServiceFactory create(CloudbridgeBackupModule module, Provider<CloudbridgeBackupServiceImpl> cloudbridgeBackupServiceImplProvider) {
        return new CloudbridgeBackupModule_CloudbridgeBackupServiceFactory(module, cloudbridgeBackupServiceImplProvider);
    }

    public static CloudbridgeBackupService cloudbridgeBackupService(CloudbridgeBackupModule instance, CloudbridgeBackupServiceImpl cloudbridgeBackupServiceImpl) {
        return (CloudbridgeBackupService)Preconditions.checkNotNullFromProvides((Object)instance.cloudbridgeBackupService(cloudbridgeBackupServiceImpl));
    }
}

