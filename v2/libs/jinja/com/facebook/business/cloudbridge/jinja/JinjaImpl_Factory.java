/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.jinja;

import com.facebook.business.cloudbridge.jinja.JinjaImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class JinjaImpl_Factory
implements Factory<JinjaImpl> {
    public JinjaImpl get() {
        return JinjaImpl_Factory.newInstance();
    }

    public static JinjaImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static JinjaImpl newInstance() {
        return new JinjaImpl();
    }

    private static final class InstanceHolder {
        private static final JinjaImpl_Factory INSTANCE = new JinjaImpl_Factory();

        private InstanceHolder() {
        }
    }
}

