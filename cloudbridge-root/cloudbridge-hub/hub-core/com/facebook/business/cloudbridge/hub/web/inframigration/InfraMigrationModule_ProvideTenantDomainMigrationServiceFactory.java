/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationModule;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.TenantDomainMigrationServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvideTenantDomainMigrationServiceFactory
implements Factory<TenantDomainMigrationService> {
    private final InfraMigrationModule module;
    private final Provider<TenantDomainMigrationServiceImpl> tenantDomainMigrationServiceProvider;

    public InfraMigrationModule_ProvideTenantDomainMigrationServiceFactory(InfraMigrationModule module, Provider<TenantDomainMigrationServiceImpl> tenantDomainMigrationServiceProvider) {
        this.module = module;
        this.tenantDomainMigrationServiceProvider = tenantDomainMigrationServiceProvider;
    }

    public TenantDomainMigrationService get() {
        return InfraMigrationModule_ProvideTenantDomainMigrationServiceFactory.provideTenantDomainMigrationService(this.module, this.tenantDomainMigrationServiceProvider);
    }

    public static InfraMigrationModule_ProvideTenantDomainMigrationServiceFactory create(InfraMigrationModule module, Provider<TenantDomainMigrationServiceImpl> tenantDomainMigrationServiceProvider) {
        return new InfraMigrationModule_ProvideTenantDomainMigrationServiceFactory(module, tenantDomainMigrationServiceProvider);
    }

    public static TenantDomainMigrationService provideTenantDomainMigrationService(InfraMigrationModule instance, Provider<TenantDomainMigrationServiceImpl> tenantDomainMigrationService) {
        return (TenantDomainMigrationService)Preconditions.checkNotNullFromProvides((Object)instance.provideTenantDomainMigrationService(tenantDomainMigrationService));
    }
}

