/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.features.AHPConfigFeatures
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.controlplane.account.partner.consent;

import com.facebook.business.cloudbridge.config.features.AHPConfigFeatures;
import com.facebook.business.cloudbridge.controlplane.account.AuthzEngine;
import com.facebook.business.cloudbridge.controlplane.account.partner.consent.RedirectingPartnerConsentHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RedirectingPartnerConsentHandler_Factory
implements Factory<RedirectingPartnerConsentHandler> {
    private final Provider<ConfigDao> configDaoProvider;
    private final Provider<AuthzEngine> authzEngineProvider;
    private final Provider<AHPConfigFeatures> ahpConfigFeaturesProvider;

    public RedirectingPartnerConsentHandler_Factory(Provider<ConfigDao> configDaoProvider, Provider<AuthzEngine> authzEngineProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        this.configDaoProvider = configDaoProvider;
        this.authzEngineProvider = authzEngineProvider;
        this.ahpConfigFeaturesProvider = ahpConfigFeaturesProvider;
    }

    public RedirectingPartnerConsentHandler get() {
        return RedirectingPartnerConsentHandler_Factory.newInstance((ConfigDao)this.configDaoProvider.get(), (AuthzEngine)this.authzEngineProvider.get(), (AHPConfigFeatures)this.ahpConfigFeaturesProvider.get());
    }

    public static RedirectingPartnerConsentHandler_Factory create(Provider<ConfigDao> configDaoProvider, Provider<AuthzEngine> authzEngineProvider, Provider<AHPConfigFeatures> ahpConfigFeaturesProvider) {
        return new RedirectingPartnerConsentHandler_Factory(configDaoProvider, authzEngineProvider, ahpConfigFeaturesProvider);
    }

    public static RedirectingPartnerConsentHandler newInstance(ConfigDao configDao, AuthzEngine authzEngine, AHPConfigFeatures ahpConfigFeatures) {
        return new RedirectingPartnerConsentHandler(configDao, authzEngine, ahpConfigFeatures);
    }
}

