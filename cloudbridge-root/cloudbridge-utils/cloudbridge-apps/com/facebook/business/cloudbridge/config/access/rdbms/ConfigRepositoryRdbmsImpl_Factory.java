/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.rdbms.ConfigRepositoryRdbmsImpl
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 *  org.hibernate.SessionFactory
 */
package com.facebook.business.cloudbridge.config.access.rdbms;

import com.facebook.business.cloudbridge.config.access.rdbms.ConfigRepositoryRdbmsImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.time.Clock;
import javax.inject.Provider;
import org.hibernate.SessionFactory;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ConfigRepositoryRdbmsImpl_Factory
implements Factory<ConfigRepositoryRdbmsImpl> {
    private final Provider<SessionFactory> sessionFactoryProvider;
    private final Provider<Clock> clockProvider;

    public ConfigRepositoryRdbmsImpl_Factory(Provider<SessionFactory> sessionFactoryProvider, Provider<Clock> clockProvider) {
        this.sessionFactoryProvider = sessionFactoryProvider;
        this.clockProvider = clockProvider;
    }

    public ConfigRepositoryRdbmsImpl get() {
        return ConfigRepositoryRdbmsImpl_Factory.newInstance((SessionFactory)this.sessionFactoryProvider.get(), (Clock)this.clockProvider.get());
    }

    public static ConfigRepositoryRdbmsImpl_Factory create(Provider<SessionFactory> sessionFactoryProvider, Provider<Clock> clockProvider) {
        return new ConfigRepositoryRdbmsImpl_Factory(sessionFactoryProvider, clockProvider);
    }

    public static ConfigRepositoryRdbmsImpl newInstance(SessionFactory sessionFactory, Clock clock) {
        return new ConfigRepositoryRdbmsImpl(sessionFactory, clock);
    }
}

