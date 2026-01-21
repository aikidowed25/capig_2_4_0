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

import com.facebook.business.cloudbridge.dataplane.DataSourceIdPayloadParamHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DataSourceIdPayloadParamHandler_Factory
implements Factory<DataSourceIdPayloadParamHandler> {
    public DataSourceIdPayloadParamHandler get() {
        return DataSourceIdPayloadParamHandler_Factory.newInstance();
    }

    public static DataSourceIdPayloadParamHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DataSourceIdPayloadParamHandler newInstance() {
        return new DataSourceIdPayloadParamHandler();
    }

    private static final class InstanceHolder {
        private static final DataSourceIdPayloadParamHandler_Factory INSTANCE = new DataSourceIdPayloadParamHandler_Factory();

        private InstanceHolder() {
        }
    }
}

