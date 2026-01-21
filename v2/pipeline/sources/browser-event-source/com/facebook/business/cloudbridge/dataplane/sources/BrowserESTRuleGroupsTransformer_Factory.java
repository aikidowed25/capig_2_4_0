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
package com.facebook.business.cloudbridge.dataplane.sources;

import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import com.facebook.business.cloudbridge.dataplane.sources.BrowserESTRuleGroupsTransformer;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserESTRuleGroupsTransformer_Factory
implements Factory<BrowserESTRuleGroupsTransformer> {
    private final Provider<ESTUtils> estUtilsProvider;

    public BrowserESTRuleGroupsTransformer_Factory(Provider<ESTUtils> estUtilsProvider) {
        this.estUtilsProvider = estUtilsProvider;
    }

    public BrowserESTRuleGroupsTransformer get() {
        return BrowserESTRuleGroupsTransformer_Factory.newInstance((ESTUtils)this.estUtilsProvider.get());
    }

    public static BrowserESTRuleGroupsTransformer_Factory create(Provider<ESTUtils> estUtilsProvider) {
        return new BrowserESTRuleGroupsTransformer_Factory(estUtilsProvider);
    }

    public static BrowserESTRuleGroupsTransformer newInstance(ESTUtils estUtils) {
        return new BrowserESTRuleGroupsTransformer(estUtils);
    }
}

