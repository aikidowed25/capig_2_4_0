/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.managers.impls.AudienceIngestionHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceIngestionHelper_Factory
implements Factory<AudienceIngestionHelper> {
    public AudienceIngestionHelper get() {
        return AudienceIngestionHelper_Factory.newInstance();
    }

    public static AudienceIngestionHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AudienceIngestionHelper newInstance() {
        return new AudienceIngestionHelper();
    }

    private static final class InstanceHolder {
        private static final AudienceIngestionHelper_Factory INSTANCE = new AudienceIngestionHelper_Factory();

        private InstanceHolder() {
        }
    }
}

