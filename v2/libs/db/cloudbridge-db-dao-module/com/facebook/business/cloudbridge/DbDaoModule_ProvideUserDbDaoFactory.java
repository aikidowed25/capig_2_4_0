/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl
 *  com.facebook.business.cloudbridge.dao.user.UserDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.user.UserAccessDaoImpl;
import com.facebook.business.cloudbridge.dao.user.UserDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideUserDbDaoFactory
implements Factory<UserDbDao> {
    private final DbDaoModule module;
    private final Provider<UserAccessDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideUserDbDaoFactory(DbDaoModule module, Provider<UserAccessDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public UserDbDao get() {
        return DbDaoModule_ProvideUserDbDaoFactory.provideUserDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideUserDbDaoFactory create(DbDaoModule module, Provider<UserAccessDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideUserDbDaoFactory(module, accessDaoProvider);
    }

    public static UserDbDao provideUserDbDao(DbDaoModule instance, Provider<UserAccessDaoImpl> accessDao) {
        return (UserDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideUserDbDao(accessDao));
    }
}

