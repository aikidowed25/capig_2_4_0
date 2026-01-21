/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.dataplane.processors.AhUnwantedDataFilteringProcessor;
import com.facebook.business.cloudbridge.dataplane.processors.AhintegrityProcessorUtil;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class AhUnwantedDataFilteringProcessor_Factory
implements Factory<AhUnwantedDataFilteringProcessor> {
    private final Provider<AhintegrityProcessorUtil> ahIntegrityProcessorUtilProvider;

    public AhUnwantedDataFilteringProcessor_Factory(Provider<AhintegrityProcessorUtil> ahIntegrityProcessorUtilProvider) {
        this.ahIntegrityProcessorUtilProvider = ahIntegrityProcessorUtilProvider;
    }

    public AhUnwantedDataFilteringProcessor get() {
        return AhUnwantedDataFilteringProcessor_Factory.newInstance((AhintegrityProcessorUtil)this.ahIntegrityProcessorUtilProvider.get());
    }

    public static AhUnwantedDataFilteringProcessor_Factory create(Provider<AhintegrityProcessorUtil> ahIntegrityProcessorUtilProvider) {
        return new AhUnwantedDataFilteringProcessor_Factory(ahIntegrityProcessorUtilProvider);
    }

    public static AhUnwantedDataFilteringProcessor newInstance(AhintegrityProcessorUtil ahIntegrityProcessorUtil) {
        return new AhUnwantedDataFilteringProcessor(ahIntegrityProcessorUtil);
    }
}

