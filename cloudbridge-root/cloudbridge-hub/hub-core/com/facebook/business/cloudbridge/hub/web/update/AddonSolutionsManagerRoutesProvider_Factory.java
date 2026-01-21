/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation
 *  com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.update;

import com.facebook.business.cloudbridge.hub.web.update.AddonSolutionsManagerRoutesProvider;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsInstallation;
import com.facebook.business.cloudbridge.infra.solutions.AddonSolutionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AddonSolutionsManagerRoutesProvider_Factory
implements Factory<AddonSolutionsManagerRoutesProvider> {
    private final Provider<AddonSolutionsManager> solutionsManagerProvider;
    private final Provider<AddonSolutionsInstallation> solutionsInstallationProvider;

    public AddonSolutionsManagerRoutesProvider_Factory(Provider<AddonSolutionsManager> solutionsManagerProvider, Provider<AddonSolutionsInstallation> solutionsInstallationProvider) {
        this.solutionsManagerProvider = solutionsManagerProvider;
        this.solutionsInstallationProvider = solutionsInstallationProvider;
    }

    public AddonSolutionsManagerRoutesProvider get() {
        return AddonSolutionsManagerRoutesProvider_Factory.newInstance((AddonSolutionsManager)this.solutionsManagerProvider.get(), (AddonSolutionsInstallation)this.solutionsInstallationProvider.get());
    }

    public static AddonSolutionsManagerRoutesProvider_Factory create(Provider<AddonSolutionsManager> solutionsManagerProvider, Provider<AddonSolutionsInstallation> solutionsInstallationProvider) {
        return new AddonSolutionsManagerRoutesProvider_Factory(solutionsManagerProvider, solutionsInstallationProvider);
    }

    public static AddonSolutionsManagerRoutesProvider newInstance(AddonSolutionsManager solutionsManager, AddonSolutionsInstallation solutionsInstallation) {
        return new AddonSolutionsManagerRoutesProvider(solutionsManager, solutionsInstallation);
    }
}

