/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper
 *  com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDaoCacheWrapper;
import com.facebook.business.cloudbridge.dataplane.whatsapp.GatewayWhatsAppWebhookGetHandler;
import com.facebook.business.cloudbridge.pipeline.source.util.DataSourceIdHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GatewayWhatsAppWebhookGetHandler_Factory
implements Factory<GatewayWhatsAppWebhookGetHandler> {
    private final Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider;
    private final Provider<DataSourceIdHelper> dataSourceIdHelperProvider;

    public GatewayWhatsAppWebhookGetHandler_Factory(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider) {
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.dataSourceIdHelperProvider = dataSourceIdHelperProvider;
    }

    public GatewayWhatsAppWebhookGetHandler get() {
        return GatewayWhatsAppWebhookGetHandler_Factory.newInstance((DataSourceDbDaoCacheWrapper)this.dataSourceDbDaoProvider.get(), (DataSourceIdHelper)this.dataSourceIdHelperProvider.get());
    }

    public static GatewayWhatsAppWebhookGetHandler_Factory create(Provider<DataSourceDbDaoCacheWrapper> dataSourceDbDaoProvider, Provider<DataSourceIdHelper> dataSourceIdHelperProvider) {
        return new GatewayWhatsAppWebhookGetHandler_Factory(dataSourceDbDaoProvider, dataSourceIdHelperProvider);
    }

    public static GatewayWhatsAppWebhookGetHandler newInstance(DataSourceDbDaoCacheWrapper dataSourceDbDao, DataSourceIdHelper dataSourceIdHelper) {
        return new GatewayWhatsAppWebhookGetHandler(dataSourceDbDao, dataSourceIdHelper);
    }
}

