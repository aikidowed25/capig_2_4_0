/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.RemoveInvalidFieldsPipelineProcessor;
import com.facebook.business.cloudbridge.storage.config.TenantAwareConfigAccessor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class RemoveInvalidFieldsPipelineProcessor_Factory
implements Factory<RemoveInvalidFieldsPipelineProcessor> {
    private final Provider<TenantAwareConfigAccessor> configAccessorProvider;

    public RemoveInvalidFieldsPipelineProcessor_Factory(Provider<TenantAwareConfigAccessor> configAccessorProvider) {
        this.configAccessorProvider = configAccessorProvider;
    }

    public RemoveInvalidFieldsPipelineProcessor get() {
        return RemoveInvalidFieldsPipelineProcessor_Factory.newInstance((TenantAwareConfigAccessor)this.configAccessorProvider.get());
    }

    public static RemoveInvalidFieldsPipelineProcessor_Factory create(Provider<TenantAwareConfigAccessor> configAccessorProvider) {
        return new RemoveInvalidFieldsPipelineProcessor_Factory(configAccessorProvider);
    }

    public static RemoveInvalidFieldsPipelineProcessor newInstance(TenantAwareConfigAccessor configAccessor) {
        return new RemoveInvalidFieldsPipelineProcessor(configAccessor);
    }
}

