/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.audience.consumer.mapping;

import com.facebook.business.audience.consumer.mapping.AudienceConsumerObjectMapper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerObjectMapper_Factory
implements Factory<AudienceConsumerObjectMapper> {
    public AudienceConsumerObjectMapper get() {
        return AudienceConsumerObjectMapper_Factory.newInstance();
    }

    public static AudienceConsumerObjectMapper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AudienceConsumerObjectMapper newInstance() {
        return new AudienceConsumerObjectMapper();
    }

    private static final class InstanceHolder {
        private static final AudienceConsumerObjectMapper_Factory INSTANCE = new AudienceConsumerObjectMapper_Factory();

        private InstanceHolder() {
        }
    }
}

