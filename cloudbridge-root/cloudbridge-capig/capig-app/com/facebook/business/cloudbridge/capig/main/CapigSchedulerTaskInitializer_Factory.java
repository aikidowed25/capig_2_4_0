/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.meta.business.cloudbridge.util.CronJobHashedHourProvider
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.main.CapigSchedulerTaskInitializer;
import com.meta.business.cloudbridge.util.CronJobHashedHourProvider;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata
@DaggerGenerated
public final class CapigSchedulerTaskInitializer_Factory
implements Factory<CapigSchedulerTaskInitializer> {
    private final Provider<CronJobHashedHourProvider> cronJobHashedHourProvider;

    public CapigSchedulerTaskInitializer_Factory(Provider<CronJobHashedHourProvider> cronJobHashedHourProvider) {
        this.cronJobHashedHourProvider = cronJobHashedHourProvider;
    }

    public CapigSchedulerTaskInitializer get() {
        return CapigSchedulerTaskInitializer_Factory.newInstance((CronJobHashedHourProvider)this.cronJobHashedHourProvider.get());
    }

    public static CapigSchedulerTaskInitializer_Factory create(Provider<CronJobHashedHourProvider> cronJobHashedHourProvider) {
        return new CapigSchedulerTaskInitializer_Factory(cronJobHashedHourProvider);
    }

    public static CapigSchedulerTaskInitializer newInstance(CronJobHashedHourProvider cronJobHashedHourProvider) {
        return new CapigSchedulerTaskInitializer(cronJobHashedHourProvider);
    }
}

