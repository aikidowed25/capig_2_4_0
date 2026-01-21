/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.consumer.daos.impls;

import com.facebook.business.audience.consumer.daos.impls.AudienceConsumerPublishDAOImpl;
import com.facebook.business.cloudbridge.config.access.AudienceConsumerPublishStatusAccessPatterns;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConsumerPublishDAOImpl_Factory
implements Factory<AudienceConsumerPublishDAOImpl> {
    private final Provider<AudienceConsumerPublishStatusAccessPatterns> accessPatternsProvider;

    public AudienceConsumerPublishDAOImpl_Factory(Provider<AudienceConsumerPublishStatusAccessPatterns> accessPatternsProvider) {
        this.accessPatternsProvider = accessPatternsProvider;
    }

    public AudienceConsumerPublishDAOImpl get() {
        return AudienceConsumerPublishDAOImpl_Factory.newInstance((AudienceConsumerPublishStatusAccessPatterns)this.accessPatternsProvider.get());
    }

    public static AudienceConsumerPublishDAOImpl_Factory create(Provider<AudienceConsumerPublishStatusAccessPatterns> accessPatternsProvider) {
        return new AudienceConsumerPublishDAOImpl_Factory(accessPatternsProvider);
    }

    public static AudienceConsumerPublishDAOImpl newInstance(AudienceConsumerPublishStatusAccessPatterns accessPatterns) {
        return new AudienceConsumerPublishDAOImpl(accessPatterns);
    }
}

