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
import com.facebook.business.cloudbridge.dataplane.sources.BrowserIWLParametersTransformer;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class BrowserIWLParametersTransformer_Factory
implements Factory<BrowserIWLParametersTransformer> {
    private final Provider<ESTUtils> estUtilsProvider;

    public BrowserIWLParametersTransformer_Factory(Provider<ESTUtils> estUtilsProvider) {
        this.estUtilsProvider = estUtilsProvider;
    }

    public BrowserIWLParametersTransformer get() {
        return BrowserIWLParametersTransformer_Factory.newInstance((ESTUtils)this.estUtilsProvider.get());
    }

    public static BrowserIWLParametersTransformer_Factory create(Provider<ESTUtils> estUtilsProvider) {
        return new BrowserIWLParametersTransformer_Factory(estUtilsProvider);
    }

    public static BrowserIWLParametersTransformer newInstance(ESTUtils estUtils) {
        return new BrowserIWLParametersTransformer(estUtils);
    }
}

