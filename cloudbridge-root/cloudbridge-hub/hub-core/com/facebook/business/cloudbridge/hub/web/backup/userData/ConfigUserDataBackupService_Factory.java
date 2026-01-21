/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  com.facebook.business.cloudbridge.controlplane.account.user.UserManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.backup.userData;

import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.user.UserManager;
import com.facebook.business.cloudbridge.hub.web.backup.userData.ConfigUserDataBackupService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigUserDataBackupService_Factory
implements Factory<ConfigUserDataBackupService> {
    private final Provider<UserManager> userManagerProvider;
    private final Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider;

    public ConfigUserDataBackupService_Factory(Provider<UserManager> userManagerProvider, Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider) {
        this.userManagerProvider = userManagerProvider;
        this.userAuthAccessPatternsProvider = userAuthAccessPatternsProvider;
    }

    public ConfigUserDataBackupService get() {
        return ConfigUserDataBackupService_Factory.newInstance((UserManager)this.userManagerProvider.get(), (UserAuthAccessPatterns)this.userAuthAccessPatternsProvider.get());
    }

    public static ConfigUserDataBackupService_Factory create(Provider<UserManager> userManagerProvider, Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider) {
        return new ConfigUserDataBackupService_Factory(userManagerProvider, userAuthAccessPatternsProvider);
    }

    public static ConfigUserDataBackupService newInstance(UserManager userManager, UserAuthAccessPatterns userAuthAccessPatterns) {
        return new ConfigUserDataBackupService(userManager, userAuthAccessPatterns);
    }
}

