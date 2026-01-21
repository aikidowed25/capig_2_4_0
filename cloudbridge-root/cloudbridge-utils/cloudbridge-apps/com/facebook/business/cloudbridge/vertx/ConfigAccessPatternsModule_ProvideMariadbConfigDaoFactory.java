/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  io.vertx.core.Vertx
 *  javax.inject.Provider
 *  org.hibernate.SessionFactory
 */
package com.facebook.business.cloudbridge.vertx;

import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigDao;
import com.facebook.business.cloudbridge.vertx.ConfigAccessPatternsModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import io.vertx.core.Vertx;
import javax.inject.Provider;
import org.hibernate.SessionFactory;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory
implements Factory<TenantAwareConfigDao> {
    private final ConfigAccessPatternsModule module;
    private final Provider<Vertx> vertxProvider;
    private final Provider<SessionFactory> sessionFactoryProvider;

    public ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory(ConfigAccessPatternsModule module, Provider<Vertx> vertxProvider, Provider<SessionFactory> sessionFactoryProvider) {
        this.module = module;
        this.vertxProvider = vertxProvider;
        this.sessionFactoryProvider = sessionFactoryProvider;
    }

    public TenantAwareConfigDao get() {
        return ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory.provideMariadbConfigDao(this.module, (Vertx)this.vertxProvider.get(), (SessionFactory)this.sessionFactoryProvider.get());
    }

    public static ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory create(ConfigAccessPatternsModule module, Provider<Vertx> vertxProvider, Provider<SessionFactory> sessionFactoryProvider) {
        return new ConfigAccessPatternsModule_ProvideMariadbConfigDaoFactory(module, vertxProvider, sessionFactoryProvider);
    }

    public static TenantAwareConfigDao provideMariadbConfigDao(ConfigAccessPatternsModule instance, Vertx vertx2, SessionFactory sessionFactory) {
        return (TenantAwareConfigDao)Preconditions.checkNotNullFromProvides((Object)instance.provideMariadbConfigDao(vertx2, sessionFactory));
    }
}

