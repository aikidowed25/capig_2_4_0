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
package com.facebook.business.cloudbridge.hub.web.diagnostic.repositories;

import com.facebook.business.cloudbridge.hub.web.diagnostic.repositories.HubTenantDiagnosticRuleRepository;
import com.facebook.business.cloudbridge.hub.web.diagnostic.rules.tenant.HubTenant1PDomainSetupRule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HubTenantDiagnosticRuleRepository_Factory
implements Factory<HubTenantDiagnosticRuleRepository> {
    private final Provider<HubTenant1PDomainSetupRule> hubTenant1PDomainSetupRuleProvider;

    public HubTenantDiagnosticRuleRepository_Factory(Provider<HubTenant1PDomainSetupRule> hubTenant1PDomainSetupRuleProvider) {
        this.hubTenant1PDomainSetupRuleProvider = hubTenant1PDomainSetupRuleProvider;
    }

    public HubTenantDiagnosticRuleRepository get() {
        return HubTenantDiagnosticRuleRepository_Factory.newInstance((HubTenant1PDomainSetupRule)this.hubTenant1PDomainSetupRuleProvider.get());
    }

    public static HubTenantDiagnosticRuleRepository_Factory create(Provider<HubTenant1PDomainSetupRule> hubTenant1PDomainSetupRuleProvider) {
        return new HubTenantDiagnosticRuleRepository_Factory(hubTenant1PDomainSetupRuleProvider);
    }

    public static HubTenantDiagnosticRuleRepository newInstance(HubTenant1PDomainSetupRule hubTenant1PDomainSetupRule) {
        return new HubTenantDiagnosticRuleRepository(hubTenant1PDomainSetupRule);
    }
}

