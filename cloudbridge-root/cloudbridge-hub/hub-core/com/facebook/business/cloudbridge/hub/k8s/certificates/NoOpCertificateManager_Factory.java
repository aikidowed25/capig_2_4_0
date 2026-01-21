/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.hub.k8s.certificates;

import com.facebook.business.cloudbridge.hub.k8s.certificates.NoOpCertificateManager;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoOpCertificateManager_Factory
implements Factory<NoOpCertificateManager> {
    public NoOpCertificateManager get() {
        return NoOpCertificateManager_Factory.newInstance();
    }

    public static NoOpCertificateManager_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpCertificateManager newInstance() {
        return new NoOpCertificateManager();
    }

    private static final class InstanceHolder {
        private static final NoOpCertificateManager_Factory INSTANCE = new NoOpCertificateManager_Factory();

        private InstanceHolder() {
        }
    }
}

