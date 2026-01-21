/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.ModifyEventTimePipelineProcessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ModifyEventTimePipelineProcessor_Factory
implements Factory<ModifyEventTimePipelineProcessor> {
    public ModifyEventTimePipelineProcessor get() {
        return ModifyEventTimePipelineProcessor_Factory.newInstance();
    }

    public static ModifyEventTimePipelineProcessor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ModifyEventTimePipelineProcessor newInstance() {
        return new ModifyEventTimePipelineProcessor();
    }

    private static final class InstanceHolder {
        private static final ModifyEventTimePipelineProcessor_Factory INSTANCE = new ModifyEventTimePipelineProcessor_Factory();

        private InstanceHolder() {
        }
    }
}

