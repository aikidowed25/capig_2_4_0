/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils;

import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.utils.DiagnosticHelper;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class DiagnosticHelper_Factory
implements Factory<DiagnosticHelper> {
    public DiagnosticHelper get() {
        return DiagnosticHelper_Factory.newInstance();
    }

    public static DiagnosticHelper_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static DiagnosticHelper newInstance() {
        return new DiagnosticHelper();
    }

    private static final class InstanceHolder {
        private static final DiagnosticHelper_Factory INSTANCE = new DiagnosticHelper_Factory();

        private InstanceHolder() {
        }
    }
}

