/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.tenant.TenantDbDao
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk;

import com.facebook.business.cloudbridge.capig.controlplane.web.gatewaysdk.AppSdkConfigHandler;
import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.tenant.TenantDbDao;
import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.pipeline.source.ahSdk.AhSdkService;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import com.facebook.business.cloudbridge.versioning.AhSdkApiVersioningHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AppSdkConfigHandler_Factory
implements Factory<AppSdkConfigHandler> {
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<AhSdkService> ahSdkServiceProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;
    private final Provider<ConfigAccessor> configAccessorProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;
    private final Provider<AhSdkApiVersioningHelper> versioningHelperProvider;
    private final Provider<TenantDbDao> tenantDBDaoProvider;

    public AppSdkConfigHandler_Factory(Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AhSdkService> ahSdkServiceProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhSdkApiVersioningHelper> versioningHelperProvider, Provider<TenantDbDao> tenantDBDaoProvider) {
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.ahSdkServiceProvider = ahSdkServiceProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.flagsProvider = flagsProvider;
        this.configAccessorProvider = configAccessorProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
        this.versioningHelperProvider = versioningHelperProvider;
        this.tenantDBDaoProvider = tenantDBDaoProvider;
    }

    public AppSdkConfigHandler get() {
        return AppSdkConfigHandler_Factory.newInstance((DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (AhSdkService)this.ahSdkServiceProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (CloudbridgeFlags)this.flagsProvider.get(), (ConfigAccessor)this.configAccessorProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get(), (AhSdkApiVersioningHelper)this.versioningHelperProvider.get(), (TenantDbDao)this.tenantDBDaoProvider.get());
    }

    public static AppSdkConfigHandler_Factory create(Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AhSdkService> ahSdkServiceProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeFlags> flagsProvider, Provider<ConfigAccessor> configAccessorProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider, Provider<AhSdkApiVersioningHelper> versioningHelperProvider, Provider<TenantDbDao> tenantDBDaoProvider) {
        return new AppSdkConfigHandler_Factory(dataSourceIdHelperProvider, ahSdkServiceProvider, domainHelperProvider, flagsProvider, configAccessorProvider, ahpConfigFeaturesProvider, versioningHelperProvider, tenantDBDaoProvider);
    }

    public static AppSdkConfigHandler newInstance(DataSourceIdHelper dataSourceIdHelper, AhSdkService ahSdkService, DomainHelper domainHelper, CloudbridgeFlags flags, ConfigAccessor configAccessor, AHPConfigFeatures ahpConfigFeatures, AhSdkApiVersioningHelper versioningHelper, TenantDbDao tenantDBDao) {
        return new AppSdkConfigHandler(dataSourceIdHelper, ahSdkService, domainHelper, flags, configAccessor, ahpConfigFeatures, versioningHelper, tenantDBDao);
    }
}

