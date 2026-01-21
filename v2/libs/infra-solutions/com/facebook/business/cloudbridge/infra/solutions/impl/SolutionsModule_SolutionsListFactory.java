/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.SolutionsList
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.solutions.SolutionsList;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsListImpl;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class SolutionsModule_SolutionsListFactory
implements Factory<SolutionsList> {
    private final SolutionsModule module;
    private final Provider<SolutionsListImpl> solutionsListImplProvider;

    public SolutionsModule_SolutionsListFactory(SolutionsModule module, Provider<SolutionsListImpl> solutionsListImplProvider) {
        this.module = module;
        this.solutionsListImplProvider = solutionsListImplProvider;
    }

    public SolutionsList get() {
        return SolutionsModule_SolutionsListFactory.solutionsList(this.module, (SolutionsListImpl)this.solutionsListImplProvider.get());
    }

    public static SolutionsModule_SolutionsListFactory create(SolutionsModule module, Provider<SolutionsListImpl> solutionsListImplProvider) {
        return new SolutionsModule_SolutionsListFactory(module, solutionsListImplProvider);
    }

    public static SolutionsList solutionsList(SolutionsModule instance, SolutionsListImpl solutionsListImpl) {
        return (SolutionsList)Preconditions.checkNotNullFromProvides((Object)instance.solutionsList(solutionsListImpl));
    }
}

