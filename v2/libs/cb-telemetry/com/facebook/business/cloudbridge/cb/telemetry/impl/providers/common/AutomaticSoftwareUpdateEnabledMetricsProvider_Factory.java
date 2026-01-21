/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common;

import com.facebook.business.cloudbridge.cb.telemetry.impl.providers.common.AutomaticSoftwareUpdateEnabledMetricsProvider;
import com.facebook.business.cloudbridge.infra.solutions.updates.AutomaticUpdateManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AutomaticSoftwareUpdateEnabledMetricsProvider_Factory
implements Factory<AutomaticSoftwareUpdateEnabledMetricsProvider> {
    private final Provider<AutomaticUpdateManager> automaticUpdateManagerProvider;

    public AutomaticSoftwareUpdateEnabledMetricsProvider_Factory(Provider<AutomaticUpdateManager> automaticUpdateManagerProvider) {
        this.automaticUpdateManagerProvider = automaticUpdateManagerProvider;
    }

    public AutomaticSoftwareUpdateEnabledMetricsProvider get() {
        return AutomaticSoftwareUpdateEnabledMetricsProvider_Factory.newInstance((AutomaticUpdateManager)this.automaticUpdateManagerProvider.get());
    }

    public static AutomaticSoftwareUpdateEnabledMetricsProvider_Factory create(Provider<AutomaticUpdateManager> automaticUpdateManagerProvider) {
        return new AutomaticSoftwareUpdateEnabledMetricsProvider_Factory(automaticUpdateManagerProvider);
    }

    public static AutomaticSoftwareUpdateEnabledMetricsProvider newInstance(AutomaticUpdateManager automaticUpdateManager) {
        return new AutomaticSoftwareUpdateEnabledMetricsProvider(automaticUpdateManager);
    }
}

