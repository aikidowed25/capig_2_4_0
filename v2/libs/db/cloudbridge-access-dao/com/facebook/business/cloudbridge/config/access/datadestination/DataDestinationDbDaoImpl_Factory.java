/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.DataDestinationAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.datadestination;

import com.facebook.business.cloudbridge.config.access.DataDestinationAccessPatterns;
import com.facebook.business.cloudbridge.config.access.datadestination.DataDestinationDbDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataDestinationDbDaoImpl_Factory
implements Factory<DataDestinationDbDaoImpl> {
    private final Provider<DataDestinationAccessPatterns> dataDestinationAccessPatternsProvider;

    public DataDestinationDbDaoImpl_Factory(Provider<DataDestinationAccessPatterns> dataDestinationAccessPatternsProvider) {
        this.dataDestinationAccessPatternsProvider = dataDestinationAccessPatternsProvider;
    }

    public DataDestinationDbDaoImpl get() {
        return DataDestinationDbDaoImpl_Factory.newInstance((DataDestinationAccessPatterns)this.dataDestinationAccessPatternsProvider.get());
    }

    public static DataDestinationDbDaoImpl_Factory create(Provider<DataDestinationAccessPatterns> dataDestinationAccessPatternsProvider) {
        return new DataDestinationDbDaoImpl_Factory(dataDestinationAccessPatternsProvider);
    }

    public static DataDestinationDbDaoImpl newInstance(DataDestinationAccessPatterns dataDestinationAccessPatterns) {
        return new DataDestinationDbDaoImpl(dataDestinationAccessPatterns);
    }
}

