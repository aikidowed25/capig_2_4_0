/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 */
package com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection;

import com.facebook.business.cloudbridge.eventMetrics.eventMetricsCollection.NoopEventMetricsCollectionService;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class NoopEventMetricsCollectionService_Factory
implements Factory<NoopEventMetricsCollectionService> {
    public NoopEventMetricsCollectionService get() {
        return NoopEventMetricsCollectionService_Factory.newInstance();
    }

    public static NoopEventMetricsCollectionService_Factory create() {
        return InstanceHolder.INSTANCE;
    }

    public static NoopEventMetricsCollectionService newInstance() {
        return new NoopEventMetricsCollectionService();
    }

    private static final class InstanceHolder {
        private static final NoopEventMetricsCollectionService_Factory INSTANCE = new NoopEventMetricsCollectionService_Factory();

        private InstanceHolder() {
        }
    }
}

