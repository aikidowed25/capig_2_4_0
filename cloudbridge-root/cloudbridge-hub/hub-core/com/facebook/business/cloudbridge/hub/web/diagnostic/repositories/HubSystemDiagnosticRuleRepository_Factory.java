/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.hub.web.diagnostic.repositories;

import com.facebook.business.cloudbridge.hub.web.diagnostic.repositories.HubSystemDiagnosticRuleRepository;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class HubSystemDiagnosticRuleRepository_Factory
implements Factory<HubSystemDiagnosticRuleRepository> {
    public HubSystemDiagnosticRuleRepository get() {
        return HubSystemDiagnosticRuleRepository_Factory.newInstance();
    }

    public static HubSystemDiagnosticRuleRepository_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static HubSystemDiagnosticRuleRepository newInstance() {
        return new HubSystemDiagnosticRuleRepository();
    }

    private static final class InstanceHolder {
        private static final HubSystemDiagnosticRuleRepository_Factory INSTANCE = new HubSystemDiagnosticRuleRepository_Factory();

        private InstanceHolder() {
        }
    }
}

