/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.AddonSolutionsProvider;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AddonSolutionsProvider_Factory
implements Factory<AddonSolutionsProvider> {
    private final Provider<AddonSolutionsManager> solutionsManagerProvider;

    public AddonSolutionsProvider_Factory(Provider<AddonSolutionsManager> solutionsManagerProvider) {
        this.solutionsManagerProvider = solutionsManagerProvider;
    }

    public AddonSolutionsProvider get() {
        return AddonSolutionsProvider_Factory.newInstance((AddonSolutionsManager)this.solutionsManagerProvider.get());
    }

    public static AddonSolutionsProvider_Factory create(Provider<AddonSolutionsManager> solutionsManagerProvider) {
        return new AddonSolutionsProvider_Factory(solutionsManagerProvider);
    }

    public static AddonSolutionsProvider newInstance(AddonSolutionsManager solutionsManager) {
        return new AddonSolutionsProvider(solutionsManager);
    }
}

