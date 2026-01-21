/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.capig.extension.service.meters.Meters
 *  com.facebook.business.cloudbridge.controlplane.account.AuthzEngine
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation;

import com.facebook.business.capig.extension.service.meters.Meters;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.graphql.controlplane.common.instrumentation.HeadlessInstrumentation;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HeadlessInstrumentation_Factory
implements Factory<HeadlessInstrumentation> {
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<Meters> metersProvider;

    public HeadlessInstrumentation_Factory(Provider<AuthzEngine> authzEngineProvider, Provider<Meters> metersProvider) {
        this.authzEngineProvider = authzEngineProvider;
        this.metersProvider = metersProvider;
    }

    public HeadlessInstrumentation get() {
        return HeadlessInstrumentation_Factory.newInstance((AuthzEngine)this.authzEngineProvider.get(), (Meters)this.metersProvider.get());
    }

    public static HeadlessInstrumentation_Factory create(Provider<AuthzEngine> authzEngineProvider, Provider<Meters> metersProvider) {
        return new HeadlessInstrumentation_Factory(authzEngineProvider, metersProvider);
    }

    public static HeadlessInstrumentation newInstance(AuthzEngine authzEngine, Meters meters) {
        return new HeadlessInstrumentation(authzEngine, meters);
    }
}

