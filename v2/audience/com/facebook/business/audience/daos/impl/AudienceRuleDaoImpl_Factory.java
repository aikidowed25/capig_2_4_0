/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.audience.daos.impl;

import com.facebook.business.audience.daos.impl.AudienceRuleDaoImpl;
import com.facebook.business.cloudbridge.config.access.AudienceRuleAccessPatterns;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AudienceRuleDaoImpl_Factory
implements Factory<AudienceRuleDaoImpl> {
    private final Provider<AudienceRuleAccessPatterns> accessPatternsProvider;

    public AudienceRuleDaoImpl_Factory(Provider<AudienceRuleAccessPatterns> accessPatternsProvider) {
        this.accessPatternsProvider = accessPatternsProvider;
    }

    public AudienceRuleDaoImpl get() {
        return AudienceRuleDaoImpl_Factory.newInstance((AudienceRuleAccessPatterns)this.accessPatternsProvider.get());
    }

    public static AudienceRuleDaoImpl_Factory create(Provider<AudienceRuleAccessPatterns> accessPatternsProvider) {
        return new AudienceRuleDaoImpl_Factory(accessPatternsProvider);
    }

    public static AudienceRuleDaoImpl newInstance(AudienceRuleAccessPatterns accessPatterns) {
        return new AudienceRuleDaoImpl(accessPatterns);
    }
}

