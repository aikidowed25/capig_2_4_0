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

import com.facebook.business.audience.managers.impls.AudienceConditionEvaluatorFactory;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceConditionEvaluatorFactory_Factory
implements Factory<AudienceConditionEvaluatorFactory> {
    public AudienceConditionEvaluatorFactory get() {
        return AudienceConditionEvaluatorFactory_Factory.newInstance();
    }

    public static AudienceConditionEvaluatorFactory_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static AudienceConditionEvaluatorFactory newInstance() {
        return new AudienceConditionEvaluatorFactory();
    }

    private static final class InstanceHolder {
        private static final AudienceConditionEvaluatorFactory_Factory INSTANCE = new AudienceConditionEvaluatorFactory_Factory();

        private InstanceHolder() {
        }
    }
}

