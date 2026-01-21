/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.inframigration;

import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataMigrationAuthManager_Factory
implements Factory<DataMigrationAuthManager> {
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;

    public DataMigrationAuthManager_Factory(Provider<AuthzEngine> authzEngineProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider) {
        this.authzEngineProvider = authzEngineProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
    }

    public DataMigrationAuthManager get() {
        return DataMigrationAuthManager_Factory.newInstance((AuthzEngine)this.authzEngineProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get());
    }

    public static DataMigrationAuthManager_Factory create(Provider<AuthzEngine> authzEngineProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider) {
        return new DataMigrationAuthManager_Factory(authzEngineProvider, infraMigrationConfigDbDaoProvider);
    }

    public static DataMigrationAuthManager newInstance(AuthzEngine authzEngine, InfraMigrationConfigDbDao infraMigrationConfigDbDao) {
        return new DataMigrationAuthManager(authzEngine, infraMigrationConfigDbDao);
    }
}

