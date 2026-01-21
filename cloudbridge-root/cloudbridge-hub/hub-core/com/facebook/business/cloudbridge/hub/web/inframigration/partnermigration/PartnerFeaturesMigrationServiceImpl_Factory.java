/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration;

import com.facebook.business.cloudbridge.dao.inframigration.InfraMigrationConfigDbDao;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.DomainMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.PartnerFeaturesMigrationServiceImpl;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerFeaturesMigrationServiceImpl_Factory
implements Factory<PartnerFeaturesMigrationServiceImpl> {
    private final Provider<SmtpMigrationService> smtpMigrationServiceProvider;
    private final Provider<DomainMigrationService> domainMigrationServiceProvider;
    private final Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider;

    public PartnerFeaturesMigrationServiceImpl_Factory(Provider<SmtpMigrationService> smtpMigrationServiceProvider, Provider<DomainMigrationService> domainMigrationServiceProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider) {
        this.smtpMigrationServiceProvider = smtpMigrationServiceProvider;
        this.domainMigrationServiceProvider = domainMigrationServiceProvider;
        this.infraMigrationConfigDbDaoProvider = infraMigrationConfigDbDaoProvider;
    }

    public PartnerFeaturesMigrationServiceImpl get() {
        return PartnerFeaturesMigrationServiceImpl_Factory.newInstance((SmtpMigrationService)this.smtpMigrationServiceProvider.get(), (DomainMigrationService)this.domainMigrationServiceProvider.get(), (InfraMigrationConfigDbDao)this.infraMigrationConfigDbDaoProvider.get());
    }

    public static PartnerFeaturesMigrationServiceImpl_Factory create(Provider<SmtpMigrationService> smtpMigrationServiceProvider, Provider<DomainMigrationService> domainMigrationServiceProvider, Provider<InfraMigrationConfigDbDao> infraMigrationConfigDbDaoProvider) {
        return new PartnerFeaturesMigrationServiceImpl_Factory(smtpMigrationServiceProvider, domainMigrationServiceProvider, infraMigrationConfigDbDaoProvider);
    }

    public static PartnerFeaturesMigrationServiceImpl newInstance(SmtpMigrationService smtpMigrationService, DomainMigrationService domainMigrationService, InfraMigrationConfigDbDao infraMigrationConfigDbDao) {
        return new PartnerFeaturesMigrationServiceImpl(smtpMigrationService, domainMigrationService, infraMigrationConfigDbDao);
    }
}

