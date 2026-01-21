/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.core.impl.lcs;

import com.facebook.business.cloudbridge.infra.core.impl.lcs.LcsIngressDomainService;
import com.facebook.business.cloudbridge.storage.config.ConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LcsIngressDomainService_Factory
implements Factory<LcsIngressDomainService> {
    private final Provider<ConfigAccessor> configAccessorProvider;

    public LcsIngressDomainService_Factory(Provider<ConfigAccessor> configAccessorProvider) {
        this.configAccessorProvider = configAccessorProvider;
    }

    public LcsIngressDomainService get() {
        return LcsIngressDomainService_Factory.newInstance((ConfigAccessor)this.configAccessorProvider.get());
    }

    public static LcsIngressDomainService_Factory create(Provider<ConfigAccessor> configAccessorProvider) {
        return new LcsIngressDomainService_Factory(configAccessorProvider);
    }

    public static LcsIngressDomainService newInstance(ConfigAccessor configAccessor) {
        return new LcsIngressDomainService(configAccessor);
    }
}

