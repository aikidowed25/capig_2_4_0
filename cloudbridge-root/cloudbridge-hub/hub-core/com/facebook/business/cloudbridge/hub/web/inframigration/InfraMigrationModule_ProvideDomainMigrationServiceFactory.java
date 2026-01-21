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
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvideDomainMigrationServiceFactory
implements Factory<DomainMigrationService> {
    private final InfraMigrationModule module;
    private final Provider<DomainMigrationServiceImpl> domainMigrationServiceProvider;

    public InfraMigrationModule_ProvideDomainMigrationServiceFactory(InfraMigrationModule module, Provider<DomainMigrationServiceImpl> domainMigrationServiceProvider) {
        this.module = module;
        this.domainMigrationServiceProvider = domainMigrationServiceProvider;
    }

    public DomainMigrationService get() {
        return InfraMigrationModule_ProvideDomainMigrationServiceFactory.provideDomainMigrationService(this.module, this.domainMigrationServiceProvider);
    }

    public static InfraMigrationModule_ProvideDomainMigrationServiceFactory create(InfraMigrationModule module, Provider<DomainMigrationServiceImpl> domainMigrationServiceProvider) {
        return new InfraMigrationModule_ProvideDomainMigrationServiceFactory(module, domainMigrationServiceProvider);
    }

    public static DomainMigrationService provideDomainMigrationService(InfraMigrationModule instance, Provider<DomainMigrationServiceImpl> domainMigrationService) {
        return (DomainMigrationService)Preconditions.checkNotNullFromProvides((Object)instance.provideDomainMigrationService(domainMigrationService));
    }
}

