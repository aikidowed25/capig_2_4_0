/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthManager;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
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
public final class InfraMigrationModule_ProvideDataMigrationAuthServiceFactory
implements Factory<DataMigrationAuthService> {
    private final InfraMigrationModule module;
    private final Provider<DataMigrationAuthManager> dataMigrationAuthServiceProvider;

    public InfraMigrationModule_ProvideDataMigrationAuthServiceFactory(InfraMigrationModule module, Provider<DataMigrationAuthManager> dataMigrationAuthServiceProvider) {
        this.module = module;
        this.dataMigrationAuthServiceProvider = dataMigrationAuthServiceProvider;
    }

    public DataMigrationAuthService get() {
        return InfraMigrationModule_ProvideDataMigrationAuthServiceFactory.provideDataMigrationAuthService(this.module, this.dataMigrationAuthServiceProvider);
    }

    public static InfraMigrationModule_ProvideDataMigrationAuthServiceFactory create(InfraMigrationModule module, Provider<DataMigrationAuthManager> dataMigrationAuthServiceProvider) {
        return new InfraMigrationModule_ProvideDataMigrationAuthServiceFactory(module, dataMigrationAuthServiceProvider);
    }

    public static DataMigrationAuthService provideDataMigrationAuthService(InfraMigrationModule instance, Provider<DataMigrationAuthManager> dataMigrationAuthService) {
        return (DataMigrationAuthService)Preconditions.checkNotNullFromProvides((Object)instance.provideDataMigrationAuthService(dataMigrationAuthService));
    }
}

