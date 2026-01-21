/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.AddonSolutionDataAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl.db;

import com.facebook.business.cloudbridge.config.access.AddonSolutionDataAccessPatterns;
import com.facebook.business.cloudbridge.infra.solutions.impl.db.DbAddonSolutionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DbAddonSolutionsManager_Factory
implements Factory<DbAddonSolutionsManager> {
    private final Provider<AddonSolutionDataAccessPatterns> solutionsDataAccessPatternsProvider;

    public DbAddonSolutionsManager_Factory(Provider<AddonSolutionDataAccessPatterns> solutionsDataAccessPatternsProvider) {
        this.solutionsDataAccessPatternsProvider = solutionsDataAccessPatternsProvider;
    }

    public DbAddonSolutionsManager get() {
        return DbAddonSolutionsManager_Factory.newInstance((AddonSolutionDataAccessPatterns)this.solutionsDataAccessPatternsProvider.get());
    }

    public static DbAddonSolutionsManager_Factory create(Provider<AddonSolutionDataAccessPatterns> solutionsDataAccessPatternsProvider) {
        return new DbAddonSolutionsManager_Factory(solutionsDataAccessPatternsProvider);
    }

    public static DbAddonSolutionsManager newInstance(AddonSolutionDataAccessPatterns solutionsDataAccessPatterns) {
        return new DbAddonSolutionsManager(solutionsDataAccessPatterns);
    }
}

