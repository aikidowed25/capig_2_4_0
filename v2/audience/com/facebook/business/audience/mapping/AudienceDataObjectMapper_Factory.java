/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.audience.mapping;

import com.facebook.business.audience.mapping.AudienceDataObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceDataObjectMapper_Factory
implements Factory<AudienceDataObjectMapper> {
    public AudienceDataObjectMapper get() {
        return AudienceDataObjectMapper_Factory.newInstance();
    }

    public static AudienceDataObjectMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AudienceDataObjectMapper newInstance() {
        return new AudienceDataObjectMapper();
    }

    private static final class InstanceHolder {
        private static final AudienceDataObjectMapper_Factory INSTANCE = new AudienceDataObjectMapper_Factory();

        private InstanceHolder() {
        }
    }
}

