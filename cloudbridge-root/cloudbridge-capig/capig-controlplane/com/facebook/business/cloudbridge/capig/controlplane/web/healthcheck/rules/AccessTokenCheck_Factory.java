/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClient
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules;

import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.AccessTokenCheck;
import com.facebook.business.cloudbridge.dao.dataset.DataSetHealthCheckDbDao;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClient;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AccessTokenCheck_Factory
implements Factory<AccessTokenCheck> {
    private final Provider<OpenBridgeClient> openBridgeConfigurationClientProvider;
    private final Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public AccessTokenCheck_Factory(Provider<OpenBridgeClient> openBridgeConfigurationClientProvider, Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.openBridgeConfigurationClientProvider = openBridgeConfigurationClientProvider;
        this.dataSetHealthCheckDbDaoProvider = dataSetHealthCheckDbDaoProvider;
        this.flagsProvider = flagsProvider;
    }

    public AccessTokenCheck get() {
        return AccessTokenCheck_Factory.newInstance((OpenBridgeClient)this.openBridgeConfigurationClientProvider.get(), (DataSetHealthCheckDbDao)this.dataSetHealthCheckDbDaoProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static AccessTokenCheck_Factory create(Provider<OpenBridgeClient> openBridgeConfigurationClientProvider, Provider<DataSetHealthCheckDbDao> dataSetHealthCheckDbDaoProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new AccessTokenCheck_Factory(openBridgeConfigurationClientProvider, dataSetHealthCheckDbDaoProvider, flagsProvider);
    }

    public static AccessTokenCheck newInstance(OpenBridgeClient openBridgeConfigurationClient, DataSetHealthCheckDbDao dataSetHealthCheckDbDao, CloudbridgeFlags flags) {
        return new AccessTokenCheck(openBridgeConfigurationClient, dataSetHealthCheckDbDao, flags);
    }
}

