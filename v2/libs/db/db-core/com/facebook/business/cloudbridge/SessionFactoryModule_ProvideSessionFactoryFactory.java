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
 *  org.hibernate.SessionFactory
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
import org.hibernate.SessionFactory;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SessionFactoryModule_ProvideSessionFactoryFactory
implements Factory<SessionFactory> {
    private final SessionFactoryModule module;
    private final Provider<JdbcMetadata> jdbcConfigProvider;
    private final Provider<DataSource> dataSourceProvider;

    public SessionFactoryModule_ProvideSessionFactoryFactory(SessionFactoryModule module, Provider<JdbcMetadata> jdbcConfigProvider, Provider<DataSource> dataSourceProvider) {
        this.module = module;
        this.jdbcConfigProvider = jdbcConfigProvider;
        this.dataSourceProvider = dataSourceProvider;
    }

    public SessionFactory get() {
        return SessionFactoryModule_ProvideSessionFactoryFactory.provideSessionFactory(this.module, (JdbcMetadata)this.jdbcConfigProvider.get(), (DataSource)this.dataSourceProvider.get());
    }

    public static SessionFactoryModule_ProvideSessionFactoryFactory create(SessionFactoryModule module, Provider<JdbcMetadata> jdbcConfigProvider, Provider<DataSource> dataSourceProvider) {
        return new SessionFactoryModule_ProvideSessionFactoryFactory(module, jdbcConfigProvider, dataSourceProvider);
    }

    public static SessionFactory provideSessionFactory(SessionFactoryModule instance, JdbcMetadata jdbcConfig, DataSource dataSource) {
        return (SessionFactory)Preconditions.checkNotNullFromProvides((Object)instance.provideSessionFactory(jdbcConfig, dataSource));
    }
}

