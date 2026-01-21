/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.impl;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsListImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class SolutionsListImpl_Factory
implements Factory<SolutionsListImpl> {
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;

    public SolutionsListImpl_Factory(Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider) {
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
    }

    public SolutionsListImpl get() {
        return SolutionsListImpl_Factory.newInstance((BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get());
    }

    public static SolutionsListImpl_Factory create(Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider) {
        return new SolutionsListImpl_Factory(builtinSolutionsManagerProvider);
    }

    public static SolutionsListImpl newInstance(BuiltinSolutionsManager builtinSolutionsManager) {
        return new SolutionsListImpl(builtinSolutionsManager);
    }
}

