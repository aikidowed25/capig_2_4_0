/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.JdbcMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge;

import com.facebook.business.cloudbridge.SessionFactoryModule;
import com.facebook.business.cloudbridge.infra.core.JdbcMetadata;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import javax.sql.DataSource;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SessionFactoryModule_ProvideDataSourceFactory
implements Factory<DataSource> {
    private final SessionFactoryModule module;
    private final Provider<JdbcMetadata> jdbcConfigProvider;

    public SessionFactoryModule_ProvideDataSourceFactory(SessionFactoryModule module, Provider<JdbcMetadata> jdbcConfigProvider) {
        this.module = module;
        this.jdbcConfigProvider = jdbcConfigProvider;
    }

    public DataSource get() {
        return SessionFactoryModule_ProvideDataSourceFactory.provideDataSource(this.module, (JdbcMetadata)this.jdbcConfigProvider.get());
    }

    public static SessionFactoryModule_ProvideDataSourceFactory create(SessionFactoryModule module, Provider<JdbcMetadata> jdbcConfigProvider) {
        return new SessionFactoryModule_ProvideDataSourceFactory(module, jdbcConfigProvider);
    }

    public static DataSource provideDataSource(SessionFactoryModule instance, JdbcMetadata jdbcConfig) {
        return (DataSource)Preconditions.checkNotNullFromProvides((Object)instance.provideDataSource(jdbcConfig));
    }
}

