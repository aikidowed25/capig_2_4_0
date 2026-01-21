/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.handler;

import com.facebook.business.cloudbridge.controlplane.account.inframigration.DataMigrationAuthService;
import com.facebook.business.cloudbridge.hub.web.backup.userData.UserDataBackupService;
import com.facebook.business.cloudbridge.hub.web.inframigration.handler.PartnerDataHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerDataHandler_Factory
implements Factory<PartnerDataHandler> {
    private final Provider<UserDataBackupService> userDataBackupServiceProvider;
    private final Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider;

    public PartnerDataHandler_Factory(Provider<UserDataBackupService> userDataBackupServiceProvider, Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider) {
        this.userDataBackupServiceProvider = userDataBackupServiceProvider;
        this.dataMigrationAuthServiceProvider = dataMigrationAuthServiceProvider;
    }

    public PartnerDataHandler get() {
        return PartnerDataHandler_Factory.newInstance((UserDataBackupService)this.userDataBackupServiceProvider.get(), (DataMigrationAuthService)this.dataMigrationAuthServiceProvider.get());
    }

    public static PartnerDataHandler_Factory create(Provider<UserDataBackupService> userDataBackupServiceProvider, Provider<DataMigrationAuthService> dataMigrationAuthServiceProvider) {
        return new PartnerDataHandler_Factory(userDataBackupServiceProvider, dataMigrationAuthServiceProvider);
    }

    public static PartnerDataHandler newInstance(UserDataBackupService userDataBackupService, DataMigrationAuthService dataMigrationAuthService) {
        return new PartnerDataHandler(userDataBackupService, dataMigrationAuthService);
    }
}

