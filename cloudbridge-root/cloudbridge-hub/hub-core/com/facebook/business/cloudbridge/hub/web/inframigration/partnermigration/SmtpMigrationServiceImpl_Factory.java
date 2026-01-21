/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteInstanceClient;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationServiceImpl;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SmtpMigrationServiceImpl_Factory
implements Factory<SmtpMigrationServiceImpl> {
    private final Provider<RemoteInstanceClient> remoteInstanceClientProvider;
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;

    public SmtpMigrationServiceImpl_Factory(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<ConfigDao> configDaoProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider) {
        this.remoteInstanceClientProvider = remoteInstanceClientProvider;
        this.configDaoProvider = configDaoProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
    }

    public SmtpMigrationServiceImpl get() {
        return SmtpMigrationServiceImpl_Factory.newInstance((RemoteInstanceClient)this.remoteInstanceClientProvider.get(), (ConfigDao)this.configDaoProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get());
    }

    public static SmtpMigrationServiceImpl_Factory create(Provider<RemoteInstanceClient> remoteInstanceClientProvider, Provider<ConfigDao> configDaoProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider) {
        return new SmtpMigrationServiceImpl_Factory(remoteInstanceClientProvider, configDaoProvider, infraMigrationConfigDbDaoProvider);
    }

    public static SmtpMigrationServiceImpl newInstance(RemoteInstanceClient remoteInstanceClient, ConfigDao configDao, InfraMigrationConfigDbDao infraMigrationConfigDbDao) {
        return new SmtpMigrationServiceImpl(remoteInstanceClient, configDao, infraMigrationConfigDbDao);
    }
}

