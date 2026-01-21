/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.webhook;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.webhook.GenericWebhookGetHandler;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GenericWebhookGetHandler_Factory
implements Factory<GenericWebhookGetHandler> {
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;
    private final Provider<AHPConfigFeatures> configFeaturesProvider;

    public GenericWebhookGetHandler_Factory(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AHPConfigFeatures> configFeaturesProvider) {
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
        this.configFeaturesProvider = configFeaturesProvider;
    }

    public GenericWebhookGetHandler get() {
        return GenericWebhookGetHandler_Factory.newInstance((DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get(), (AHPConfigFeatures)this.configFeaturesProvider.get());
    }

    public static GenericWebhookGetHandler_Factory create(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider, Provider<AHPConfigFeatures> configFeaturesProvider) {
        return new GenericWebhookGetHandler_Factory(dataSourceDbDaoProvider, dataSourceIdHelperProvider, configFeaturesProvider);
    }

    public static GenericWebhookGetHandler newInstance(DataSourceDbDaoCacheWrapper dataSourceDbDao, DataSourceIdHelper dataSourceIdHelper, AHPConfigFeatures configFeatures) {
        return new GenericWebhookGetHandler(dataSourceDbDao, dataSourceIdHelper, configFeatures);
    }
}

