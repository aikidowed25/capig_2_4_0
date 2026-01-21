/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.noop;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.noop.NoOpSolutionUpdates;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoOpSolutionUpdates_Factory
implements Factory<NoOpSolutionUpdates> {
    public NoOpSolutionUpdates get() {
        return NoOpSolutionUpdates_Factory.newInstance();
    }

    public static NoOpSolutionUpdates_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoOpSolutionUpdates newInstance() {
        return new NoOpSolutionUpdates();
    }

    private static final class InstanceHolder {
        private static final NoOpSolutionUpdates_Factory INSTANCE = new NoOpSolutionUpdates_Factory();

        private InstanceHolder() {
        }
    }
}

