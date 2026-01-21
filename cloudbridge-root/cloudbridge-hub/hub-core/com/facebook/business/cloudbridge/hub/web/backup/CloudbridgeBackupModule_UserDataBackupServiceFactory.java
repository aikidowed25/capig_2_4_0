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
import com.facebook.business.cloudbridge.hub.web.backup.userData.ConfigUserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class CloudbridgeBackupModule_UserDataBackupServiceFactory
implements Factory<UserDataBackupService> {
    private final CloudbridgeBackupModule module;
    private final Provider<ConfigUserDataBackupService> configUserDataBackupServiceProvider;

    public CloudbridgeBackupModule_UserDataBackupServiceFactory(CloudbridgeBackupModule module, Provider<ConfigUserDataBackupService> configUserDataBackupServiceProvider) {
        this.module = module;
        this.configUserDataBackupServiceProvider = configUserDataBackupServiceProvider;
    }

    public UserDataBackupService get() {
        return CloudbridgeBackupModule_UserDataBackupServiceFactory.userDataBackupService(this.module, this.configUserDataBackupServiceProvider);
    }

    public static CloudbridgeBackupModule_UserDataBackupServiceFactory create(CloudbridgeBackupModule module, Provider<ConfigUserDataBackupService> configUserDataBackupServiceProvider) {
        return new CloudbridgeBackupModule_UserDataBackupServiceFactory(module, configUserDataBackupServiceProvider);
    }

    public static UserDataBackupService userDataBackupService(CloudbridgeBackupModule instance, Provider<ConfigUserDataBackupService> configUserDataBackupService) {
        return (UserDataBackupService)Preconditions.checkNotNullFromProvides((Object)instance.userDataBackupService(configUserDataBackupService));
    }
}

