/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.partner.PartnerUsageAccessDaoImpl
 *  com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.partner.PartnerUsageAccessDaoImpl;
import com.facebook.business.cloudbridge.dao.partner.PartnerUsageDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvidePartnerUsageDbDaoFactory
implements Factory<PartnerUsageDbDao> {
    private final DbDaoModule module;
    private final Provider<PartnerUsageAccessDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvidePartnerUsageDbDaoFactory(DbDaoModule module, Provider<PartnerUsageAccessDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public PartnerUsageDbDao get() {
        return DbDaoModule_ProvidePartnerUsageDbDaoFactory.providePartnerUsageDbDao(this.module, (PartnerUsageAccessDaoImpl)this.accessDaoProvider.get());
    }

    public static DbDaoModule_ProvidePartnerUsageDbDaoFactory create(DbDaoModule module, Provider<PartnerUsageAccessDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvidePartnerUsageDbDaoFactory(module, accessDaoProvider);
    }

    public static PartnerUsageDbDao providePartnerUsageDbDao(DbDaoModule instance, PartnerUsageAccessDaoImpl accessDao) {
        return (PartnerUsageDbDao)Preconditions.checkNotNullFromProvides((Object)instance.providePartnerUsageDbDao(accessDao));
    }
}

