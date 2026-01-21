/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.audience.consumer;

import com.facebook.business.audience.consumer.AudienceConsumerHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerHelper_Factory
implements Factory<AudienceConsumerHelper> {
    public AudienceConsumerHelper get() {
        return AudienceConsumerHelper_Factory.newInstance();
    }

    public static AudienceConsumerHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AudienceConsumerHelper newInstance() {
        return new AudienceConsumerHelper();
    }

    private static final class InstanceHolder {
        private static final AudienceConsumerHelper_Factory INSTANCE = new AudienceConsumerHelper_Factory();

        private InstanceHolder() {
        }
    }
}

