/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigHttpVerticle;
import com.facebook.business.cloudbridge.capig.main.CapigMainVerticle;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.solutions.BuiltinSolutionsManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigMainVerticle_Factory
implements Factory<CapigMainVerticle> {
    private final Provider<CapigHttpVerticle> capigHttpVerticleProvider;
    private final Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider;
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CapigMainVerticle_Factory(Provider<CapigHttpVerticle> capigHttpVerticleProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        this.capigHttpVerticleProvider = capigHttpVerticleProvider;
        this.builtinSolutionsManagerProvider = builtinSolutionsManagerProvider;
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CapigMainVerticle get() {
        return CapigMainVerticle_Factory.newInstance((CapigHttpVerticle)((Object)this.capigHttpVerticleProvider.get()), (BuiltinSolutionsManager)this.builtinSolutionsManagerProvider.get(), (ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CapigMainVerticle_Factory create(Provider<CapigHttpVerticle> capigHttpVerticleProvider, Provider<BuiltinSolutionsManager> builtinSolutionsManagerProvider, Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CapigMainVerticle_Factory(capigHttpVerticleProvider, builtinSolutionsManagerProvider, clusterMetadataProvider);
    }

    public static CapigMainVerticle newInstance(CapigHttpVerticle capigHttpVerticle, BuiltinSolutionsManager builtinSolutionsManager, ClusterMetadata clusterMetadata) {
        return new CapigMainVerticle(capigHttpVerticle, builtinSolutionsManager, clusterMetadata);
    }
}

