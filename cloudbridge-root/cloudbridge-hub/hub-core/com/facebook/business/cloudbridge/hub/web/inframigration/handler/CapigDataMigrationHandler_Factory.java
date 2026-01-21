/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.data.portability.CapigDataMigrationService
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.handler;

import com.facebook.business.capig.data.portability.CapigDataMigrationService;
import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
import com.facebook.business.cloudbridge.hub.web.inframigration.handler.CapigDataMigrationHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigDataMigrationHandler_Factory
implements Factory<CapigDataMigrationHandler> {
    private final Provider<CapigDataMigrationService> capigDataMigrationServiceProvider;
    private final Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider;

    public CapigDataMigrationHandler_Factory(Provider<CapigDataMigrationService> capigDataMigrationServiceProvider, Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider) {
        this.capigDataMigrationServiceProvider = capigDataMigrationServiceProvider;
        this.dataMigrationAuthServiceProvider = dataMigrationAuthServiceProvider;
    }

    public CapigDataMigrationHandler get() {
        return CapigDataMigrationHandler_Factory.newInstance((CapigDataMigrationService)this.capigDataMigrationServiceProvider.get(), (DataMigrationAuthService)this.dataMigrationAuthServiceProvider.get());
    }

    public static CapigDataMigrationHandler_Factory create(Provider<CapigDataMigrationService> capigDataMigrationServiceProvider, Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider) {
        return new CapigDataMigrationHandler_Factory(capigDataMigrationServiceProvider, dataMigrationAuthServiceProvider);
    }

    public static CapigDataMigrationHandler newInstance(CapigDataMigrationService capigDataMigrationService, DataMigrationAuthService dataMigrationAuthService) {
        return new CapigDataMigrationHandler(capigDataMigrationService, dataMigrationAuthService);
    }
}

