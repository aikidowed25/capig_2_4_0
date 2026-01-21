/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.DataSourceIdPathParamHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceIdPathParamHandler_Factory
implements Factory<DataSourceIdPathParamHandler> {
    public DataSourceIdPathParamHandler get() {
        return DataSourceIdPathParamHandler_Factory.newInstance();
    }

    public static DataSourceIdPathParamHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DataSourceIdPathParamHandler newInstance() {
        return new DataSourceIdPathParamHandler();
    }

    private static final class InstanceHolder {
        private static final DataSourceIdPathParamHandler_Factory INSTANCE = new DataSourceIdPathParamHandler_Factory();

        private InstanceHolder() {
        }
    }
}

