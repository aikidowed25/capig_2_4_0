/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool;

import com.facebook.business.cloudbridge.dataplane.routes.eventSetupTool.ESTUtils;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class ESTUtils_Factory
implements Factory<ESTUtils> {
    public ESTUtils get() {
        return ESTUtils_Factory.newInstance();
    }

    public static ESTUtils_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static ESTUtils newInstance() {
        return new ESTUtils();
    }

    private static final class InstanceHolder {
        private static final ESTUtils_Factory INSTANCE = new ESTUtils_Factory();

        private InstanceHolder() {
        }
    }
}

