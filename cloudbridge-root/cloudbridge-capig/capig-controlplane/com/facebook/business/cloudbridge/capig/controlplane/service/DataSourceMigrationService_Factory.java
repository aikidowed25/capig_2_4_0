/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.service;

import com.facebook.business.capig.data.portability.CapigDataMigrationServiceImpl;
import com.facebook.business.cloudbridge.capig.controlplane.service.DataSourceMigrationService;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class DataSourceMigrationService_Factory
implements Factory<DataSourceMigrationService> {
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<CapigDataMigrationServiceImpl> capigDataMigrationServiceImplProvider;

    public DataSourceMigrationService_Factory(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CapigDataMigrationServiceImpl> capigDataMigrationServiceImplProvider) {
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.capigDataMigrationServiceImplProvider = capigDataMigrationServiceImplProvider;
    }

    public DataSourceMigrationService get() {
        return DataSourceMigrationService_Factory.newInstance((AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (CapigDataMigrationServiceImpl)this.capigDataMigrationServiceImplProvider.get());
    }

    public static DataSourceMigrationService_Factory create(Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<CapigDataMigrationServiceImpl> capigDataMigrationServiceImplProvider) {
        return new DataSourceMigrationService_Factory(ahpConfigFeaturesProvider, capigDataMigrationServiceImplProvider);
    }

    public static DataSourceMigrationService newInstance(AHPConfigFeatures ahpConfigFeatures, CapigDataMigrationServiceImpl capigDataMigrationServiceImpl) {
        return new DataSourceMigrationService(ahpConfigFeatures, capigDataMigrationServiceImpl);
    }
}

