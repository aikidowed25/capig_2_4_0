/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.flags.CloudbridgeFlags
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.infra.solutions.executor.dual;

import com.facebook.business.cloudbridge.flags.CloudbridgeFlags;
import com.facebook.business.cloudbridge.infra.solutions.executor.CloudExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.LocalExecutor;
import com.facebook.business.cloudbridge.infra.solutions.executor.dual.DualExecutor;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DualExecutor_Factory
implements Factory<DualExecutor> {
    private final Provider<LocalExecutor> localExecutorProvider;
    private final Provider<CloudExecutor> cloudExecutorProvider;
    private final Provider<CloudbridgeFlags> flagsProvider;

    public DualExecutor_Factory(Provider<LocalExecutor> localExecutorProvider, Provider<CloudExecutor> cloudExecutorProvider, Provider<CloudbridgeFlags> flagsProvider) {
        this.localExecutorProvider = localExecutorProvider;
        this.cloudExecutorProvider = cloudExecutorProvider;
        this.flagsProvider = flagsProvider;
    }

    public DualExecutor get() {
        return DualExecutor_Factory.newInstance((LocalExecutor)this.localExecutorProvider.get(), (CloudExecutor)this.cloudExecutorProvider.get(), (CloudbridgeFlags)this.flagsProvider.get());
    }

    public static DualExecutor_Factory create(Provider<LocalExecutor> localExecutorProvider, Provider<CloudExecutor> cloudExecutorProvider, Provider<CloudbridgeFlags> flagsProvider) {
        return new DualExecutor_Factory(localExecutorProvider, cloudExecutorProvider, flagsProvider);
    }

    public static DualExecutor newInstance(LocalExecutor localExecutor, CloudExecutor cloudExecutor, CloudbridgeFlags flags) {
        return new DualExecutor(localExecutor, cloudExecutor, flags);
    }
}

