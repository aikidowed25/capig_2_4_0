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

import com.facebook.business.cloudbridge.budget.impl.NoopBudgetService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopBudgetService_Factory
implements Factory<NoopBudgetService> {
    public NoopBudgetService get() {
        return NoopBudgetService_Factory.newInstance();
    }

    public static NoopBudgetService_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopBudgetService newInstance() {
        return new NoopBudgetService();
    }

    private static final class InstanceHolder {
        private static final NoopBudgetService_Factory INSTANCE = new NoopBudgetService_Factory();

        private InstanceHolder() {
        }
    }
}

