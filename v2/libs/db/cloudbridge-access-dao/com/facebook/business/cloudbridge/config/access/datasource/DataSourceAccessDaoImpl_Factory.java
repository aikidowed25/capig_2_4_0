/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.datasource;

import com.facebook.business.cloudbridge.config.access.DataSourceAccessPatterns;
import com.facebook.business.cloudbridge.config.access.datasource.DataSourceAccessDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceAccessDaoImpl_Factory
implements Factory<DataSourceAccessDaoImpl> {
    private final Provider<DataSourceAccessPatterns> dataSourceAccessPatternsProvider;

    public DataSourceAccessDaoImpl_Factory(Provider<DataSourceAccessPatterns> dataSourceAccessPatternsProvider) {
        this.dataSourceAccessPatternsProvider = dataSourceAccessPatternsProvider;
    }

    public DataSourceAccessDaoImpl get() {
        return DataSourceAccessDaoImpl_Factory.newInstance((DataSourceAccessPatterns)this.dataSourceAccessPatternsProvider.get());
    }

    public static DataSourceAccessDaoImpl_Factory create(Provider<DataSourceAccessPatterns> dataSourceAccessPatternsProvider) {
        return new DataSourceAccessDaoImpl_Factory(dataSourceAccessPatternsProvider);
    }

    public static DataSourceAccessDaoImpl newInstance(DataSourceAccessPatterns dataSourceAccessPatterns) {
        return new DataSourceAccessDaoImpl(dataSourceAccessPatterns);
    }
}

