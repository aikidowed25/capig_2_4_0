/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.impl.NoopCloudResourcesInfo;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopCloudResourcesInfo_Factory
implements Factory<NoopCloudResourcesInfo> {
    public NoopCloudResourcesInfo get() {
        return NoopCloudResourcesInfo_Factory.newInstance();
    }

    public static NoopCloudResourcesInfo_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopCloudResourcesInfo newInstance() {
        return new NoopCloudResourcesInfo();
    }

    private static final class InstanceHolder {
        private static final NoopCloudResourcesInfo_Factory INSTANCE = new NoopCloudResourcesInfo_Factory();

        private InstanceHolder() {
        }
    }
}

