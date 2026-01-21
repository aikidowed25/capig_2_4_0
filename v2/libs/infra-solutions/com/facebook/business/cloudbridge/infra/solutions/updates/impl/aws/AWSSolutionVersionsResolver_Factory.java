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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.aws.AWSSolutionVersionsResolver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AWSSolutionVersionsResolver_Factory
implements Factory<AWSSolutionVersionsResolver> {
    private final Provider<VersionResolver> versionResolverProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;

    public AWSSolutionVersionsResolver_Factory(Provider<VersionResolver> versionResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider) {
        this.versionResolverProvider = versionResolverProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
    }

    public AWSSolutionVersionsResolver get() {
        return AWSSolutionVersionsResolver_Factory.newInstance((VersionResolver)this.versionResolverProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get());
    }

    public static AWSSolutionVersionsResolver_Factory create(Provider<VersionResolver> versionResolverProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider) {
        return new AWSSolutionVersionsResolver_Factory(versionResolverProvider, builtinSolutionsManagerProvider);
    }

    public static AWSSolutionVersionsResolver newInstance(VersionResolver versionResolver, BuiltinSolutionsManager builtinSolutionsManager) {
        return new AWSSolutionVersionsResolver(versionResolver, builtinSolutionsManager);
    }
}

