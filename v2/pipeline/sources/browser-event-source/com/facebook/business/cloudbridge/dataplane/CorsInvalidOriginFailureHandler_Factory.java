/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.dataplane;

import com.facebook.business.cloudbridge.dataplane.CorsInvalidOriginFailureHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CorsInvalidOriginFailureHandler_Factory
implements Factory<CorsInvalidOriginFailureHandler> {
    public CorsInvalidOriginFailureHandler get() {
        return CorsInvalidOriginFailureHandler_Factory.newInstance();
    }

    public static CorsInvalidOriginFailureHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static CorsInvalidOriginFailureHandler newInstance() {
        return new CorsInvalidOriginFailureHandler();
    }

    private static final class InstanceHolder {
        private static final CorsInvalidOriginFailureHandler_Factory INSTANCE = new CorsInvalidOriginFailureHandler_Factory();

        private InstanceHolder() {
        }
    }
}

