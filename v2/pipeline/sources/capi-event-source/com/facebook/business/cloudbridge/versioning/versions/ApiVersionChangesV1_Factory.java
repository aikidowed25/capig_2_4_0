/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.versioning.versions;

import com.facebook.business.cloudbridge.versioning.versions.ApiVersionChangesV1;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ApiVersionChangesV1_Factory
implements Factory<ApiVersionChangesV1> {
    public ApiVersionChangesV1 get() {
        return ApiVersionChangesV1_Factory.newInstance();
    }

    public static ApiVersionChangesV1_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ApiVersionChangesV1 newInstance() {
        return new ApiVersionChangesV1();
    }

    private static final class InstanceHolder {
        private static final ApiVersionChangesV1_Factory INSTANCE = new ApiVersionChangesV1_Factory();

        private InstanceHolder() {
        }
    }
}

