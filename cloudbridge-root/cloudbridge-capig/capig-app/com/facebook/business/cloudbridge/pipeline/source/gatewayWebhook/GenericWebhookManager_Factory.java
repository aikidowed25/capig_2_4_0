/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao
 *  com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook;

import com.facebook.business.cloudbridge.dao.datasource.DataSourceDbDao;
import com.facebook.business.cloudbridge.infra.core.impl.db.ClusterEncryptionService;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWebhook.GenericWebhookManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GenericWebhookManager_Factory
implements Factory<GenericWebhookManager> {
    private final Provider<DataSourceDbDao> dataSourceDbDaoProvider;
    private final Provider<ClusterEncryptionService> encryptionServiceProvider;

    public GenericWebhookManager_Factory(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<ClusterEncryptionService> encryptionServiceProvider) {
        this.dataSourceDbDaoProvider = dataSourceDbDaoProvider;
        this.encryptionServiceProvider = encryptionServiceProvider;
    }

    public GenericWebhookManager get() {
        return GenericWebhookManager_Factory.newInstance((DataSourceDbDao)this.dataSourceDbDaoProvider.get(), (ClusterEncryptionService)this.encryptionServiceProvider.get());
    }

    public static GenericWebhookManager_Factory create(Provider<DataSourceDbDao> dataSourceDbDaoProvider, Provider<ClusterEncryptionService> encryptionServiceProvider) {
        return new GenericWebhookManager_Factory(dataSourceDbDaoProvider, encryptionServiceProvider);
    }

    public static GenericWebhookManager newInstance(DataSourceDbDao dataSourceDbDao, ClusterEncryptionService encryptionService) {
        return new GenericWebhookManager(dataSourceDbDao, encryptionService);
    }
}

