/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.config.access.dataset.usage;

import com.facebook.business.cloudbridge.config.access.dataset.usage.DataSetUsageAccessDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSetUsageAccessDaoImpl_Factory
implements Factory<DataSetUsageAccessDaoImpl> {
    public DataSetUsageAccessDaoImpl get() {
        return DataSetUsageAccessDaoImpl_Factory.newInstance();
    }

    public static DataSetUsageAccessDaoImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DataSetUsageAccessDaoImpl newInstance() {
        return new DataSetUsageAccessDaoImpl();
    }

    private static final class InstanceHolder {
        private static final DataSetUsageAccessDaoImpl_Factory INSTANCE = new DataSetUsageAccessDaoImpl_Factory();

        private InstanceHolder() {
        }
    }
}

