/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.commons.web;

import com.facebook.business.cloudbridge.commons.web.WebRequestScreenerImpl;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata(value="javax.inject.Singleton")
@QualifierMetadata
@DaggerGenerated
public final class WebRequestScreenerImpl_Factory
implements Factory<WebRequestScreenerImpl> {
    public WebRequestScreenerImpl get() {
        return WebRequestScreenerImpl_Factory.newInstance();
    }

    public static WebRequestScreenerImpl_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static WebRequestScreenerImpl newInstance() {
        return new WebRequestScreenerImpl();
    }

    private static final class InstanceHolder {
        private static final WebRequestScreenerImpl_Factory INSTANCE = new WebRequestScreenerImpl_Factory();

        private InstanceHolder() {
        }
    }
}

