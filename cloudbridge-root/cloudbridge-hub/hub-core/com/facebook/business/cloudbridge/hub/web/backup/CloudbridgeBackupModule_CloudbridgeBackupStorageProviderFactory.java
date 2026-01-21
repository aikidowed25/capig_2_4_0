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
import com.facebook.business.cloudbridge.hub.web.backup.storage.CloudbridgeBackupStorageProvider;
import com.facebook.business.cloudbridge.hub.web.backup.storage.CloudbridgeBackupStorageProviderFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeBackupModule_CloudbridgeBackupStorageProviderFactory
implements Factory<CloudbridgeBackupStorageProvider> {
    private final CloudbridgeBackupModule module;
    private final Provider<CloudbridgeBackupStorageProviderFactory> cloudbridgeBackupStorageProviderFactoryProvider;

    public CloudbridgeBackupModule_CloudbridgeBackupStorageProviderFactory(CloudbridgeBackupModule module, Provider<CloudbridgeBackupStorageProviderFactory> cloudbridgeBackupStorageProviderFactoryProvider) {
        this.module = module;
        this.cloudbridgeBackupStorageProviderFactoryProvider = cloudbridgeBackupStorageProviderFactoryProvider;
    }

    public CloudbridgeBackupStorageProvider get() {
        return CloudbridgeBackupModule_CloudbridgeBackupStorageProviderFactory.cloudbridgeBackupStorageProvider(this.module, (CloudbridgeBackupStorageProviderFactory)this.cloudbridgeBackupStorageProviderFactoryProvider.get());
    }

    public static CloudbridgeBackupModule_CloudbridgeBackupStorageProviderFactory create(CloudbridgeBackupModule module, Provider<CloudbridgeBackupStorageProviderFactory> cloudbridgeBackupStorageProviderFactoryProvider) {
        return new CloudbridgeBackupModule_CloudbridgeBackupStorageProviderFactory(module, cloudbridgeBackupStorageProviderFactoryProvider);
    }

    public static CloudbridgeBackupStorageProvider cloudbridgeBackupStorageProvider(CloudbridgeBackupModule instance, CloudbridgeBackupStorageProviderFactory cloudbridgeBackupStorageProviderFactory) {
        return (CloudbridgeBackupStorageProvider)Preconditions.checkNotNullFromProvides((Object)instance.cloudbridgeBackupStorageProvider(cloudbridgeBackupStorageProviderFactory));
    }
}

