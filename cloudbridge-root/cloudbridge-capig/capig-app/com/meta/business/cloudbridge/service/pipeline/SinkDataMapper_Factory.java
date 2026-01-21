/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.cloudbridge.service.pipeline.SinkDataMapper
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.meta.business.cloudbridge.service.pipeline.SinkDataMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SinkDataMapper_Factory
implements Factory<SinkDataMapper> {
    public SinkDataMapper get() {
        return SinkDataMapper_Factory.newInstance();
    }

    public static SinkDataMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static SinkDataMapper newInstance() {
        return new SinkDataMapper();
    }

    private static final class InstanceHolder {
        private static final SinkDataMapper_Factory INSTANCE = new SinkDataMapper_Factory();

        private InstanceHolder() {
        }
    }
}

