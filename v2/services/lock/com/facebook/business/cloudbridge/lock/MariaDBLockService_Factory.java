/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.lock;

import com.facebook.business.cloudbridge.lock.MariaDBLockService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;
import javax.sql.DataSource;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class MariaDBLockService_Factory
implements Factory<MariaDBLockService> {
    private final Provider<DataSource> dataSourceProvider;

    public MariaDBLockService_Factory(Provider<DataSource> dataSourceProvider) {
        this.dataSourceProvider = dataSourceProvider;
    }

    public MariaDBLockService get() {
        return MariaDBLockService_Factory.newInstance((DataSource)this.dataSourceProvider.get());
    }

    public static MariaDBLockService_Factory create(Provider<DataSource> dataSourceProvider) {
        return new MariaDBLockService_Factory(dataSourceProvider);
    }

    public static MariaDBLockService newInstance(DataSource dataSource) {
        return new MariaDBLockService(dataSource);
    }
}

