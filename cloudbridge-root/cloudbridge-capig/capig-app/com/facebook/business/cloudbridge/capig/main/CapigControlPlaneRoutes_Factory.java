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
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigControlPlaneRoutes;
import com.facebook.business.cloudbridge.capig.main.CapigInternalRoutes;
import com.facebook.business.cloudbridge.capig.main.CapigPublicRoutes;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigControlPlaneRoutes_Factory
implements Factory<CapigControlPlaneRoutes> {
    private final Provider<CapigInternalRoutes> capigInternalRoutesProvider;
    private final Provider<CapigPublicRoutes> capigPublicRoutesProvider;

    public CapigControlPlaneRoutes_Factory(Provider<CapigInternalRoutes> capigInternalRoutesProvider, Provider<CapigPublicRoutes> capigPublicRoutesProvider) {
        this.capigInternalRoutesProvider = capigInternalRoutesProvider;
        this.capigPublicRoutesProvider = capigPublicRoutesProvider;
    }

    public CapigControlPlaneRoutes get() {
        return CapigControlPlaneRoutes_Factory.newInstance((CapigInternalRoutes)this.capigInternalRoutesProvider.get(), (CapigPublicRoutes)this.capigPublicRoutesProvider.get());
    }

    public static CapigControlPlaneRoutes_Factory create(Provider<CapigInternalRoutes> capigInternalRoutesProvider, Provider<CapigPublicRoutes> capigPublicRoutesProvider) {
        return new CapigControlPlaneRoutes_Factory(capigInternalRoutesProvider, capigPublicRoutesProvider);
    }

    public static CapigControlPlaneRoutes newInstance(CapigInternalRoutes capigInternalRoutes, CapigPublicRoutes capigPublicRoutes) {
        return new CapigControlPlaneRoutes(capigInternalRoutes, capigPublicRoutes);
    }
}

