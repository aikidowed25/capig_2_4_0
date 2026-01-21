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

import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsService;
import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationJobDetailsServiceImpl;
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
public final class InfraMigrationModule_ProvideInfraMigrationJobDetailsServiceFactory
implements Factory<InfraMigrationJobDetailsService> {
    private final InfraMigrationModule module;
    private final Provider<InfraMigrationJobDetailsServiceImpl> infraMigrationJobDetailsServiceImplProvider;

    public InfraMigrationModule_ProvideInfraMigrationJobDetailsServiceFactory(InfraMigrationModule module, Provider<InfraMigrationJobDetailsServiceImpl> infraMigrationJobDetailsServiceImplProvider) {
        this.module = module;
        this.infraMigrationJobDetailsServiceImplProvider = infraMigrationJobDetailsServiceImplProvider;
    }

    public InfraMigrationJobDetailsService get() {
        return InfraMigrationModule_ProvideInfraMigrationJobDetailsServiceFactory.provideInfraMigrationJobDetailsService(this.module, this.infraMigrationJobDetailsServiceImplProvider);
    }

    public static InfraMigrationModule_ProvideInfraMigrationJobDetailsServiceFactory create(InfraMigrationModule module, Provider<InfraMigrationJobDetailsServiceImpl> infraMigrationJobDetailsServiceImplProvider) {
        return new InfraMigrationModule_ProvideInfraMigrationJobDetailsServiceFactory(module, infraMigrationJobDetailsServiceImplProvider);
    }

    public static InfraMigrationJobDetailsService provideInfraMigrationJobDetailsService(InfraMigrationModule instance, Provider<InfraMigrationJobDetailsServiceImpl> infraMigrationJobDetailsServiceImpl) {
        return (InfraMigrationJobDetailsService)Preconditions.checkNotNullFromProvides((Object)instance.provideInfraMigrationJobDetailsService(infraMigrationJobDetailsServiceImpl));
    }
}

