/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList;

import com.facebook.business.cloudbridge.cb.telemetry.impl.eventProviderList.LCSEventProviderList;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class LCSEventProviderList_Factory
implements Factory<LCSEventProviderList> {
    public LCSEventProviderList get() {
        return LCSEventProviderList_Factory.newInstance();
    }

    public static LCSEventProviderList_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static LCSEventProviderList newInstance() {
        return new LCSEventProviderList();
    }

    private static final class InstanceHolder {
        private static final LCSEventProviderList_Factory INSTANCE = new LCSEventProviderList_Factory();

        private InstanceHolder() {
        }
    }
}

