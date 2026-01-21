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
package com.facebook.business.cloudbridge.infra.solutions.updates.impl;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.UpdatePlanConfigProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.impl.VersionResolver;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class VersionResolver_Factory
implements Factory<VersionResolver> {
    private final Provider<UpdatePlanConfigProvider> updatePlanConfigProvider;

    public VersionResolver_Factory(Provider<UpdatePlanConfigProvider> updatePlanConfigProvider) {
        this.updatePlanConfigProvider = updatePlanConfigProvider;
    }

    public VersionResolver get() {
        return VersionResolver_Factory.newInstance((UpdatePlanConfigProvider)this.updatePlanConfigProvider.get());
    }

    public static VersionResolver_Factory create(Provider<UpdatePlanConfigProvider> updatePlanConfigProvider) {
        return new VersionResolver_Factory(updatePlanConfigProvider);
    }

    public static VersionResolver newInstance(UpdatePlanConfigProvider updatePlanConfigProvider) {
        return new VersionResolver(updatePlanConfigProvider);
    }
}

