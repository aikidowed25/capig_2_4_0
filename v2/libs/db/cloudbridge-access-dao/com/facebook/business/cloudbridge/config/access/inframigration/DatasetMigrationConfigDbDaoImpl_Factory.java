/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.DatasetMigrationConfigAccessPattern
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.config.access.DatasetMigrationConfigAccessPattern;
import com.facebook.business.cloudbridge.config.access.inframigration.DatasetMigrationConfigDbDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DatasetMigrationConfigDbDaoImpl_Factory
implements Factory<DatasetMigrationConfigDbDaoImpl> {
    private final Provider<DatasetMigrationConfigAccessPattern> datasetMigrationConfigAccessPatternsProvider;

    public DatasetMigrationConfigDbDaoImpl_Factory(Provider<DatasetMigrationConfigAccessPattern> datasetMigrationConfigAccessPatternsProvider) {
        this.datasetMigrationConfigAccessPatternsProvider = datasetMigrationConfigAccessPatternsProvider;
    }

    public DatasetMigrationConfigDbDaoImpl get() {
        return DatasetMigrationConfigDbDaoImpl_Factory.newInstance((DatasetMigrationConfigAccessPattern)this.datasetMigrationConfigAccessPatternsProvider.get());
    }

    public static DatasetMigrationConfigDbDaoImpl_Factory create(Provider<DatasetMigrationConfigAccessPattern> datasetMigrationConfigAccessPatternsProvider) {
        return new DatasetMigrationConfigDbDaoImpl_Factory(datasetMigrationConfigAccessPatternsProvider);
    }

    public static DatasetMigrationConfigDbDaoImpl newInstance(DatasetMigrationConfigAccessPattern datasetMigrationConfigAccessPatterns) {
        return new DatasetMigrationConfigDbDaoImpl(datasetMigrationConfigAccessPatterns);
    }
}

