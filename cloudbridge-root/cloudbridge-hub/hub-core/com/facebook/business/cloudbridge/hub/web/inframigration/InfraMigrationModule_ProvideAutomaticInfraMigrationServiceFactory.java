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

import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.AutomaticInfraMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvideAutomaticInfraMigrationServiceFactory
implements Factory<AutomaticInfraMigrationService> {
    private final InfraMigrationModule module;
    private final Provider<AutomaticInfraMigrationServiceImpl> automaticInfraMigrationServiceProvider;

    public InfraMigrationModule_ProvideAutomaticInfraMigrationServiceFactory(InfraMigrationModule module, Provider<AutomaticInfraMigrationServiceImpl> automaticInfraMigrationServiceProvider) {
        this.module = module;
        this.automaticInfraMigrationServiceProvider = automaticInfraMigrationServiceProvider;
    }

    public AutomaticInfraMigrationService get() {
        return InfraMigrationModule_ProvideAutomaticInfraMigrationServiceFactory.provideAutomaticInfraMigrationService(this.module, this.automaticInfraMigrationServiceProvider);
    }

    public static InfraMigrationModule_ProvideAutomaticInfraMigrationServiceFactory create(InfraMigrationModule module, Provider<AutomaticInfraMigrationServiceImpl> automaticInfraMigrationServiceProvider) {
        return new InfraMigrationModule_ProvideAutomaticInfraMigrationServiceFactory(module, automaticInfraMigrationServiceProvider);
    }

    public static AutomaticInfraMigrationService provideAutomaticInfraMigrationService(InfraMigrationModule instance, Provider<AutomaticInfraMigrationServiceImpl> automaticInfraMigrationService) {
        return (AutomaticInfraMigrationService)Preconditions.checkNotNullFromProvides((Object)instance.provideAutomaticInfraMigrationService(automaticInfraMigrationService));
    }
}

