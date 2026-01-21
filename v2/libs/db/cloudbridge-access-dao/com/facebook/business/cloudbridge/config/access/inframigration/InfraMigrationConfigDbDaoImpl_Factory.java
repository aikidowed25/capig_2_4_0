/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.InfraMigrationConfigAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.config.access.InfraMigrationConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.inframigration.InfraMigrationConfigDbDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationConfigDbDaoImpl_Factory
implements Factory<InfraMigrationConfigDbDaoImpl> {
    private final Provider<InfraMigrationConfigAccessPatterns> infraMigrationConfigAccessPatternsProvider;

    public InfraMigrationConfigDbDaoImpl_Factory(Provider<InfraMigrationConfigAccessPatterns> infraMigrationConfigAccessPatternsProvider) {
        this.infraMigrationConfigAccessPatternsProvider = infraMigrationConfigAccessPatternsProvider;
    }

    public InfraMigrationConfigDbDaoImpl get() {
        return InfraMigrationConfigDbDaoImpl_Factory.newInstance((InfraMigrationConfigAccessPatterns)this.infraMigrationConfigAccessPatternsProvider.get());
    }

    public static InfraMigrationConfigDbDaoImpl_Factory create(Provider<InfraMigrationConfigAccessPatterns> infraMigrationConfigAccessPatternsProvider) {
        return new InfraMigrationConfigDbDaoImpl_Factory(infraMigrationConfigAccessPatternsProvider);
    }

    public static InfraMigrationConfigDbDaoImpl newInstance(InfraMigrationConfigAccessPatterns infraMigrationConfigAccessPatterns) {
        return new InfraMigrationConfigDbDaoImpl(infraMigrationConfigAccessPatterns);
    }
}

