/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.WhatsAppCtwaClidAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.whatsapp;

import com.facebook.business.cloudbridge.config.access.WhatsAppCtwaClidAccessPatterns;
import com.facebook.business.cloudbridge.config.access.whatsapp.WhatsAppCtwaClidDbDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class WhatsAppCtwaClidDbDaoImpl_Factory
implements Factory<WhatsAppCtwaClidDbDaoImpl> {
    private final Provider<WhatsAppCtwaClidAccessPatterns> whatsAppCtwaClidAccessPatternsProvider;

    public WhatsAppCtwaClidDbDaoImpl_Factory(Provider<WhatsAppCtwaClidAccessPatterns> whatsAppCtwaClidAccessPatternsProvider) {
        this.whatsAppCtwaClidAccessPatternsProvider = whatsAppCtwaClidAccessPatternsProvider;
    }

    public WhatsAppCtwaClidDbDaoImpl get() {
        return WhatsAppCtwaClidDbDaoImpl_Factory.newInstance((WhatsAppCtwaClidAccessPatterns)this.whatsAppCtwaClidAccessPatternsProvider.get());
    }

    public static WhatsAppCtwaClidDbDaoImpl_Factory create(Provider<WhatsAppCtwaClidAccessPatterns> whatsAppCtwaClidAccessPatternsProvider) {
        return new WhatsAppCtwaClidDbDaoImpl_Factory(whatsAppCtwaClidAccessPatternsProvider);
    }

    public static WhatsAppCtwaClidDbDaoImpl newInstance(WhatsAppCtwaClidAccessPatterns whatsAppCtwaClidAccessPatterns) {
        return new WhatsAppCtwaClidDbDaoImpl(whatsAppCtwaClidAccessPatterns);
    }
}

