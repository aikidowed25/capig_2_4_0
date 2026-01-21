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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.GCPSolutionVersionsResolver;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.UpdateRunner;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class GCPSolutionVersionsResolver_Factory
implements Factory<GCPSolutionVersionsResolver> {
    private final Provider<VersionResolver> versionResolverProvider;
    private final Provider<UpdateRunner> gcpUpdateRunnerProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;

    public GCPSolutionVersionsResolver_Factory(Provider<VersionResolver> versionResolverProvider, Provider<UpdateRunner> gcpUpdateRunnerProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider) {
        this.versionResolverProvider = versionResolverProvider;
        this.gcpUpdateRunnerProvider = gcpUpdateRunnerProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
    }

    public GCPSolutionVersionsResolver get() {
        return GCPSolutionVersionsResolver_Factory.newInstance((VersionResolver)this.versionResolverProvider.get(), (UpdateRunner)this.gcpUpdateRunnerProvider.get(), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get());
    }

    public static GCPSolutionVersionsResolver_Factory create(Provider<VersionResolver> versionResolverProvider, Provider<UpdateRunner> gcpUpdateRunnerProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider) {
        return new GCPSolutionVersionsResolver_Factory(versionResolverProvider, gcpUpdateRunnerProvider, builtinSolutionsManagerProvider);
    }

    public static GCPSolutionVersionsResolver newInstance(VersionResolver versionResolver, UpdateRunner gcpUpdateRunner, BuiltinSolutionsManager builtinSolutionsManager) {
        return new GCPSolutionVersionsResolver(versionResolver, gcpUpdateRunner, builtinSolutionsManager);
    }
}

