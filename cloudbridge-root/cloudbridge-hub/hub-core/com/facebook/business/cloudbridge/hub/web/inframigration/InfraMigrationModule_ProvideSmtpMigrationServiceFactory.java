/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.inframigration;

import com.facebook.business.cloudbridge.hub.web.inframigration.InfraMigrationModule;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationService;
import com.facebook.business.cloudbridge.hub.web.inframigration.partnermigration.SmtpMigrationServiceImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class InfraMigrationModule_ProvideSmtpMigrationServiceFactory
implements Factory<SmtpMigrationService> {
    private final InfraMigrationModule module;
    private final Provider<SmtpMigrationServiceImpl> smtpMigrationServiceProvider;

    public InfraMigrationModule_ProvideSmtpMigrationServiceFactory(InfraMigrationModule module, Provider<SmtpMigrationServiceImpl> smtpMigrationServiceProvider) {
        this.module = module;
        this.smtpMigrationServiceProvider = smtpMigrationServiceProvider;
    }

    public SmtpMigrationService get() {
        return InfraMigrationModule_ProvideSmtpMigrationServiceFactory.provideSmtpMigrationService(this.module, this.smtpMigrationServiceProvider);
    }

    public static InfraMigrationModule_ProvideSmtpMigrationServiceFactory create(InfraMigrationModule module, Provider<SmtpMigrationServiceImpl> smtpMigrationServiceProvider) {
        return new InfraMigrationModule_ProvideSmtpMigrationServiceFactory(module, smtpMigrationServiceProvider);
    }

    public static SmtpMigrationService provideSmtpMigrationService(InfraMigrationModule instance, Provider<SmtpMigrationServiceImpl> smtpMigrationService) {
        return (SmtpMigrationService)Preconditions.checkNotNullFromProvides((Object)instance.provideSmtpMigrationService(smtpMigrationService));
    }
}

