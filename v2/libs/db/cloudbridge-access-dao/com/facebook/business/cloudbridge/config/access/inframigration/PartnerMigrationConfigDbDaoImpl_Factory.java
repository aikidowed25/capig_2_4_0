/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.PartnerMigrationConfigAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.config.access.PartnerMigrationConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.inframigration.PartnerMigrationConfigDbDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerMigrationConfigDbDaoImpl_Factory
implements Factory<PartnerMigrationConfigDbDaoImpl> {
    private final Provider<PartnerMigrationConfigAccessPatterns> partnerMigrationConfigAccessPatternsProvider;

    public PartnerMigrationConfigDbDaoImpl_Factory(Provider<PartnerMigrationConfigAccessPatterns> partnerMigrationConfigAccessPatternsProvider) {
        this.partnerMigrationConfigAccessPatternsProvider = partnerMigrationConfigAccessPatternsProvider;
    }

    public PartnerMigrationConfigDbDaoImpl get() {
        return PartnerMigrationConfigDbDaoImpl_Factory.newInstance((PartnerMigrationConfigAccessPatterns)this.partnerMigrationConfigAccessPatternsProvider.get());
    }

    public static PartnerMigrationConfigDbDaoImpl_Factory create(Provider<PartnerMigrationConfigAccessPatterns> partnerMigrationConfigAccessPatternsProvider) {
        return new PartnerMigrationConfigDbDaoImpl_Factory(partnerMigrationConfigAccessPatternsProvider);
    }

    public static PartnerMigrationConfigDbDaoImpl newInstance(PartnerMigrationConfigAccessPatterns partnerMigrationConfigAccessPatterns) {
        return new PartnerMigrationConfigDbDaoImpl(partnerMigrationConfigAccessPatterns);
    }
}

