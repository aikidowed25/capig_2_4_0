/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl
 *  com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.DbDaoModule;
import com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl;
import com.facebook.business.cloudbridge.dao.whatsapp.WhatsAppCtwaClidDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DbDaoModule_ProvideWhatsAppCtwaClidDbDaoFactory
implements Factory<WhatsAppCtwaClidDbDao> {
    private final DbDaoModule module;
    private final Provider<WhatsAppCtwaClidDbDaoImpl> accessDaoProvider;

    public DbDaoModule_ProvideWhatsAppCtwaClidDbDaoFactory(DbDaoModule module, Provider<WhatsAppCtwaClidDbDaoImpl> accessDaoProvider) {
        this.module = module;
        this.accessDaoProvider = accessDaoProvider;
    }

    public WhatsAppCtwaClidDbDao get() {
        return DbDaoModule_ProvideWhatsAppCtwaClidDbDaoFactory.provideWhatsAppCtwaClidDbDao(this.module, this.accessDaoProvider);
    }

    public static DbDaoModule_ProvideWhatsAppCtwaClidDbDaoFactory create(DbDaoModule module, Provider<WhatsAppCtwaClidDbDaoImpl> accessDaoProvider) {
        return new DbDaoModule_ProvideWhatsAppCtwaClidDbDaoFactory(module, accessDaoProvider);
    }

    public static WhatsAppCtwaClidDbDao provideWhatsAppCtwaClidDbDao(DbDaoModule instance, Provider<WhatsAppCtwaClidDbDaoImpl> accessDao) {
        return (WhatsAppCtwaClidDbDao)Preconditions.checkNotNullFromProvides((Object)instance.provideWhatsAppCtwaClidDbDao(accessDao));
    }
}

