/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns
 *  com.facebook.business.cloudbridge.dao.user.UserDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.auth;

import com.facebook.business.cloudbridge.config.access.user.UserAuthAccessPatterns;
import com.facebook.business.cloudbridge.controlplane.account.auth.ConfigAccountManagementService;
import com.facebook.business.cloudbridge.dao.user.UserDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigAccountManagementService_Factory
implements Factory<ConfigAccountManagementService> {
    private final Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider;
    private final Provider<UserDbDao> userDbDaoProvider;

    public ConfigAccountManagementService_Factory(Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider, Provider<UserDbDao> userDbDaoProvider) {
        this.userAuthAccessPatternsProvider = userAuthAccessPatternsProvider;
        this.userDbDaoProvider = userDbDaoProvider;
    }

    public ConfigAccountManagementService get() {
        return ConfigAccountManagementService_Factory.newInstance((UserAuthAccessPatterns)this.userAuthAccessPatternsProvider.get(), (UserDbDao)this.userDbDaoProvider.get());
    }

    public static ConfigAccountManagementService_Factory create(Provider<UserAuthAccessPatterns> userAuthAccessPatternsProvider, Provider<UserDbDao> userDbDaoProvider) {
        return new ConfigAccountManagementService_Factory(userAuthAccessPatternsProvider, userDbDaoProvider);
    }

    public static ConfigAccountManagementService newInstance(UserAuthAccessPatterns userAuthAccessPatterns, UserDbDao userDbDao) {
        return new ConfigAccountManagementService(userAuthAccessPatterns, userDbDao);
    }
}

