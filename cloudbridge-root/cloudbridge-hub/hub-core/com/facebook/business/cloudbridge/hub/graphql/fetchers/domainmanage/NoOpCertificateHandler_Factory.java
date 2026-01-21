/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.NoOpCertificateHandler;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoOpCertificateHandler_Factory
implements Factory<NoOpCertificateHandler> {
    public NoOpCertificateHandler get() {
        return NoOpCertificateHandler_Factory.newInstance();
    }

    public static NoOpCertificateHandler_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpCertificateHandler newInstance() {
        return new NoOpCertificateHandler();
    }

    private static final class InstanceHolder {
        private static final NoOpCertificateHandler_Factory INSTANCE = new NoOpCertificateHandler_Factory();

        private InstanceHolder() {
        }
    }
}

