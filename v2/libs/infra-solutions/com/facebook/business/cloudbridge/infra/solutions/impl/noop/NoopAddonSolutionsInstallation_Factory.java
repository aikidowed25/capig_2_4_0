/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.infra.solutions.impl.noop;

import com.facebook.business.cloudbridge.infra.solutions.impl.noop.NoopAddonSolutionsInstallation;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopAddonSolutionsInstallation_Factory
implements Factory<NoopAddonSolutionsInstallation> {
    public NoopAddonSolutionsInstallation get() {
        return NoopAddonSolutionsInstallation_Factory.newInstance();
    }

    public static NoopAddonSolutionsInstallation_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopAddonSolutionsInstallation newInstance() {
        return new NoopAddonSolutionsInstallation();
    }

    private static final class InstanceHolder {
        private static final NoopAddonSolutionsInstallation_Factory INSTANCE = new NoopAddonSolutionsInstallation_Factory();

        private InstanceHolder() {
        }
    }
}

