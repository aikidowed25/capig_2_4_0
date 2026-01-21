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

import com.facebook.business.cloudbridge.hub.web.backup.AutomaticBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.AutomaticBackupServiceImpl;
import com.facebook.business.cloudbridge.hub.web.backup.CloudbridgeBackupModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeBackupModule_AutomaticBackupServiceFactory
implements Factory<AutomaticBackupService> {
    private final CloudbridgeBackupModule module;
    private final Provider<AutomaticBackupServiceImpl> automaticBackupServiceImplProvider;

    public CloudbridgeBackupModule_AutomaticBackupServiceFactory(CloudbridgeBackupModule module, Provider<AutomaticBackupServiceImpl> automaticBackupServiceImplProvider) {
        this.module = module;
        this.automaticBackupServiceImplProvider = automaticBackupServiceImplProvider;
    }

    public AutomaticBackupService get() {
        return CloudbridgeBackupModule_AutomaticBackupServiceFactory.automaticBackupService(this.module, (AutomaticBackupServiceImpl)this.automaticBackupServiceImplProvider.get());
    }

    public static CloudbridgeBackupModule_AutomaticBackupServiceFactory create(CloudbridgeBackupModule module, Provider<AutomaticBackupServiceImpl> automaticBackupServiceImplProvider) {
        return new CloudbridgeBackupModule_AutomaticBackupServiceFactory(module, automaticBackupServiceImplProvider);
    }

    public static AutomaticBackupService automaticBackupService(CloudbridgeBackupModule instance, AutomaticBackupServiceImpl automaticBackupServiceImpl) {
        return (AutomaticBackupService)Preconditions.checkNotNullFromProvides((Object)instance.automaticBackupService(automaticBackupServiceImpl));
    }
}

