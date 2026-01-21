/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.budget.impl;

import com.facebook.business.cloudbridge.budget.impl.NoopCostService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopCostService_Factory
implements Factory<NoopCostService> {
    public NoopCostService get() {
        return NoopCostService_Factory.newInstance();
    }

    public static NoopCostService_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopCostService newInstance() {
        return new NoopCostService();
    }

    private static final class InstanceHolder {
        private static final NoopCostService_Factory INSTANCE = new NoopCostService_Factory();

        private InstanceHolder() {
        }
    }
}

