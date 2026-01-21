/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.managers.impls;

import com.facebook.business.audience.managers.impls.AudienceConditionEvaluatorFactory;
import com.facebook.business.audience.managers.impls.AudienceRuleMatcher;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceRuleMatcher_Factory
implements Factory<AudienceRuleMatcher> {
    private final Provider<AudienceConditionEvaluatorFactory> evaluatorFactoryProvider;

    public AudienceRuleMatcher_Factory(Provider<AudienceConditionEvaluatorFactory> evaluatorFactoryProvider) {
        this.evaluatorFactoryProvider = evaluatorFactoryProvider;
    }

    public AudienceRuleMatcher get() {
        return AudienceRuleMatcher_Factory.newInstance((AudienceConditionEvaluatorFactory)this.evaluatorFactoryProvider.get());
    }

    public static AudienceRuleMatcher_Factory create(Provider<AudienceConditionEvaluatorFactory> evaluatorFactoryProvider) {
        return new AudienceRuleMatcher_Factory(evaluatorFactoryProvider);
    }

    public static AudienceRuleMatcher newInstance(AudienceConditionEvaluatorFactory evaluatorFactory) {
        return new AudienceRuleMatcher(evaluatorFactory);
    }
}

