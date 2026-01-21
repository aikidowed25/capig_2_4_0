/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.domainmanagement.DomainHelper
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic.rules.tenant;

import com.facebook.business.cloudbridge.domainmanagement.DomainHelper;
import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.hub.web.diagnostic.rules.tenant.HubTenant1PDomainSetupRule;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HubTenant1PDomainSetupRule_Factory
implements Factory<HubTenant1PDomainSetupRule> {
    private final Provider<DomainHandler> domainHandlerProvider;
    private final Provider<DomainHelper> domainHelperProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public HubTenant1PDomainSetupRule_Factory(Provider<DomainHandler> domainHandlerProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.domainHandlerProvider = domainHandlerProvider;
        this.domainHelperProvider = domainHelperProvider;
        this.flagsProvider = flagsProvider;
    }

    public HubTenant1PDomainSetupRule get() {
        return HubTenant1PDomainSetupRule_Factory.newInstance((DomainHandler)this.domainHandlerProvider.get(), (DomainHelper)this.domainHelperProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static HubTenant1PDomainSetupRule_Factory create(Provider<DomainHandler> domainHandlerProvider, Provider<DomainHelper> domainHelperProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new HubTenant1PDomainSetupRule_Factory(domainHandlerProvider, domainHelperProvider, flagsProvider);
    }

    public static HubTenant1PDomainSetupRule newInstance(DomainHandler domainHandler, DomainHelper domainHelper, CloudbridgeFlags flags) {
        return new HubTenant1PDomainSetupRule(domainHandler, domainHelper, flags);
    }
}

