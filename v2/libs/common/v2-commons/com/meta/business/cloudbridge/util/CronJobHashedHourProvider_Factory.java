/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.meta.business.cloudbridge.util;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.meta.business.cloudbridge.util.CronJobHashedHourProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CronJobHashedHourProvider_Factory
implements Factory<CronJobHashedHourProvider> {
    private final Provider<ClusterMetadata> clusterMetadataProvider;

    public CronJobHashedHourProvider_Factory(Provider<ClusterMetadata> clusterMetadataProvider) {
        this.clusterMetadataProvider = clusterMetadataProvider;
    }

    public CronJobHashedHourProvider get() {
        return CronJobHashedHourProvider_Factory.newInstance((ClusterMetadata)this.clusterMetadataProvider.get());
    }

    public static CronJobHashedHourProvider_Factory create(Provider<ClusterMetadata> clusterMetadataProvider) {
        return new CronJobHashedHourProvider_Factory(clusterMetadataProvider);
    }

    public static CronJobHashedHourProvider newInstance(ClusterMetadata clusterMetadata) {
        return new CronJobHashedHourProvider(clusterMetadata);
    }
}

