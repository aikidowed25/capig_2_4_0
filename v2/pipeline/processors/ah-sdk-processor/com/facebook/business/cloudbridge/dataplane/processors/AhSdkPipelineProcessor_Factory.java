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

import com.facebook.business.cloudbridge.dataplane.processors.AhSdkPipelineProcessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhSdkPipelineProcessor_Factory
implements Factory<AhSdkPipelineProcessor> {
    public AhSdkPipelineProcessor get() {
        return AhSdkPipelineProcessor_Factory.newInstance();
    }

    public static AhSdkPipelineProcessor_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AhSdkPipelineProcessor newInstance() {
        return new AhSdkPipelineProcessor();
    }

    private static final class InstanceHolder {
        private static final AhSdkPipelineProcessor_Factory INSTANCE = new AhSdkPipelineProcessor_Factory();

        private InstanceHolder() {
        }
    }
}

