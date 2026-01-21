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
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvidePartnerFeaturesMigrationServiceFactory
implements Factory<PartnerFeaturesMigrationService> {
    private final InfraMigrationModule module;
    private final Provider<PartnerFeaturesMigrationServiceImpl> partnerFeaturesMigrationServiceProvider;

    public InfraMigrationModule_ProvidePartnerFeaturesMigrationServiceFactory(InfraMigrationModule module, Provider<PartnerFeaturesMigrationServiceImpl> partnerFeaturesMigrationServiceProvider) {
        this.module = module;
        this.partnerFeaturesMigrationServiceProvider = partnerFeaturesMigrationServiceProvider;
    }

    public PartnerFeaturesMigrationService get() {
        return InfraMigrationModule_ProvidePartnerFeaturesMigrationServiceFactory.providePartnerFeaturesMigrationService(this.module, this.partnerFeaturesMigrationServiceProvider);
    }

    public static InfraMigrationModule_ProvidePartnerFeaturesMigrationServiceFactory create(InfraMigrationModule module, Provider<PartnerFeaturesMigrationServiceImpl> partnerFeaturesMigrationServiceProvider) {
        return new InfraMigrationModule_ProvidePartnerFeaturesMigrationServiceFactory(module, partnerFeaturesMigrationServiceProvider);
    }

    public static PartnerFeaturesMigrationService providePartnerFeaturesMigrationService(InfraMigrationModule instance, Provider<PartnerFeaturesMigrationServiceImpl> partnerFeaturesMigrationService) {
        return (PartnerFeaturesMigrationService)Preconditions.checkNotNullFromProvides((Object)instance.providePartnerFeaturesMigrationService(partnerFeaturesMigrationService));
    }
}

