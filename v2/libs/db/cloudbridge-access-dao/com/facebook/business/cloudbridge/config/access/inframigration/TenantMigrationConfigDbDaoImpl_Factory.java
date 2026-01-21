/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.TenantMigrationConfigAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.inframigration;

import com.facebook.business.cloudbridge.config.access.TenantMigrationConfigAccessPatterns;
import com.facebook.business.cloudbridge.config.access.inframigration.TenantMigrationConfigDbDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class TenantMigrationConfigDbDaoImpl_Factory
implements Factory<TenantMigrationConfigDbDaoImpl> {
    private final Provider<TenantMigrationConfigAccessPatterns> tenantMigrationConfigAccessPatternsProvider;

    public TenantMigrationConfigDbDaoImpl_Factory(Provider<TenantMigrationConfigAccessPatterns> tenantMigrationConfigAccessPatternsProvider) {
        this.tenantMigrationConfigAccessPatternsProvider = tenantMigrationConfigAccessPatternsProvider;
    }

    public TenantMigrationConfigDbDaoImpl get() {
        return TenantMigrationConfigDbDaoImpl_Factory.newInstance((TenantMigrationConfigAccessPatterns)this.tenantMigrationConfigAccessPatternsProvider.get());
    }

    public static TenantMigrationConfigDbDaoImpl_Factory create(Provider<TenantMigrationConfigAccessPatterns> tenantMigrationConfigAccessPatternsProvider) {
        return new TenantMigrationConfigDbDaoImpl_Factory(tenantMigrationConfigAccessPatternsProvider);
    }

    public static TenantMigrationConfigDbDaoImpl newInstance(TenantMigrationConfigAccessPatterns tenantMigrationConfigAccessPatterns) {
        return new TenantMigrationConfigDbDaoImpl(tenantMigrationConfigAccessPatterns);
    }
}

