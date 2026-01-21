/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.Firehose
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.impl.AudienceStreamManagerImpl;
import com.facebook.business.cloudbridge.Firehose;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceStreamManagerImpl_Factory
implements Factory<AudienceStreamManagerImpl> {
    private final Provider<Firehose> firehoseProvider;

    public AudienceStreamManagerImpl_Factory(Provider<Firehose> firehoseProvider) {
        this.firehoseProvider = firehoseProvider;
    }

    public AudienceStreamManagerImpl get() {
        return AudienceStreamManagerImpl_Factory.newInstance((Firehose)this.firehoseProvider.get());
    }

    public static AudienceStreamManagerImpl_Factory create(Provider<Firehose> firehoseProvider) {
        return new AudienceStreamManagerImpl_Factory(firehoseProvider);
    }

    public static AudienceStreamManagerImpl newInstance(Firehose firehose) {
        return new AudienceStreamManagerImpl(firehose);
    }
}

