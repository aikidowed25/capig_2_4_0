/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.config.access.partner.PartnerAccessPatterns
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.config.access.partner;

import com.facebook.business.cloudbridge.config.access.partner.PartnerAccessPatterns;
import com.facebook.business.cloudbridge.config.access.partner.PartnerUsageAccessDaoImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class PartnerUsageAccessDaoImpl_Factory
implements Factory<PartnerUsageAccessDaoImpl> {
    private final Provider<PartnerAccessPatterns> partnerAccessPatternsProvider;

    public PartnerUsageAccessDaoImpl_Factory(Provider<PartnerAccessPatterns> partnerAccessPatternsProvider) {
        this.partnerAccessPatternsProvider = partnerAccessPatternsProvider;
    }

    public PartnerUsageAccessDaoImpl get() {
        return PartnerUsageAccessDaoImpl_Factory.newInstance((PartnerAccessPatterns)this.partnerAccessPatternsProvider.get());
    }

    public static PartnerUsageAccessDaoImpl_Factory create(Provider<PartnerAccessPatterns> partnerAccessPatternsProvider) {
        return new PartnerUsageAccessDaoImpl_Factory(partnerAccessPatternsProvider);
    }

    public static PartnerUsageAccessDaoImpl newInstance(PartnerAccessPatterns partnerAccessPatterns) {
        return new PartnerUsageAccessDaoImpl(partnerAccessPatterns);
    }
}

