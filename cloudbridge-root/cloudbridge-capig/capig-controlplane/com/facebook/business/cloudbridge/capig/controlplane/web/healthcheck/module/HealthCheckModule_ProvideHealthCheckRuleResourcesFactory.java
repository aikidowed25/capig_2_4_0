/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.Preconditions
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.module;

import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.module.HealthCheckModule;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.AccessTokenCheck;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.rules.DataSourceBasedCheck;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.Preconditions;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HealthCheckModule_ProvideHealthCheckRuleResourcesFactory
implements Factory<List<DataSourceBasedCheck>> {
    private final HealthCheckModule module;
    private final Provider<AccessTokenCheck> accessTokenCheckProvider;

    public HealthCheckModule_ProvideHealthCheckRuleResourcesFactory(HealthCheckModule module, Provider<AccessTokenCheck> accessTokenCheckProvider) {
        this.module = module;
        this.accessTokenCheckProvider = accessTokenCheckProvider;
    }

    public List<DataSourceBasedCheck> get() {
        return HealthCheckModule_ProvideHealthCheckRuleResourcesFactory.provideHealthCheckRuleResources(this.module, (AccessTokenCheck)this.accessTokenCheckProvider.get());
    }

    public static HealthCheckModule_ProvideHealthCheckRuleResourcesFactory create(HealthCheckModule module, Provider<AccessTokenCheck> accessTokenCheckProvider) {
        return new HealthCheckModule_ProvideHealthCheckRuleResourcesFactory(module, accessTokenCheckProvider);
    }

    public static List<DataSourceBasedCheck> provideHealthCheckRuleResources(HealthCheckModule instance, AccessTokenCheck accessTokenCheck) {
        return (List)Preconditions.checkNotNullFromProvides(instance.provideHealthCheckRuleResources(accessTokenCheck));
    }
}

