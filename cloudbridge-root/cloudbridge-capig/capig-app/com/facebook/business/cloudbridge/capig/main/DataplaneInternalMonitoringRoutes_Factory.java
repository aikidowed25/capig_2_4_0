/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics.EventMetricsHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryHandler
 *  com.facebook.business.cloudbridge.capig.controlplane.web.scheduler.CapigSchedulerTriggerHandler
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTask
 *  dagger.internal.DaggerGenerated
 *  dagger.internal.Factory
 *  dagger.internal.QualifierMetadata
 *  dagger.internal.ScopeMetadata
 *  javax.inject.Provider
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.cloudbridge.capig.controlplane.web.eventMetrics.EventMetricsHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.profileTelemetry.ProfileTelemetryHandler;
import com.facebook.business.cloudbridge.capig.controlplane.web.scheduler.CapigSchedulerTriggerHandler;
import com.facebook.business.cloudbridge.capig.main.DataplaneInternalMonitoringRoutes;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTask;
import dagger.internal.DaggerGenerated;
import dagger.internal.Factory;
import dagger.internal.QualifierMetadata;
import dagger.internal.ScopeMetadata;
import java.util.List;
import javax.inject.Provider;

@ScopeMetadata
@QualifierMetadata(value={"javax.inject.Named"})
@DaggerGenerated
public final class DataplaneInternalMonitoringRoutes_Factory
implements Factory<DataplaneInternalMonitoringRoutes> {
    private final Provider<EventMetricsHandler> eventMetricsHandlerProvider;
    private final Provider<ProfileTelemetryHandler> profileTelemetryHandlerProvider;
    private final Provider<CapigSchedulerTriggerHandler> schedulerTriggerHandlerProvider;
    private final Provider<List<SchedulerTask>> schedulerTasksProvider;

    public DataplaneInternalMonitoringRoutes_Factory(Provider<EventMetricsHandler> eventMetricsHandlerProvider, Provider<ProfileTelemetryHandler> profileTelemetryHandlerProvider, Provider<CapigSchedulerTriggerHandler> schedulerTriggerHandlerProvider, Provider<List<SchedulerTask>> schedulerTasksProvider) {
        this.eventMetricsHandlerProvider = eventMetricsHandlerProvider;
        this.profileTelemetryHandlerProvider = profileTelemetryHandlerProvider;
        this.schedulerTriggerHandlerProvider = schedulerTriggerHandlerProvider;
        this.schedulerTasksProvider = schedulerTasksProvider;
    }

    public DataplaneInternalMonitoringRoutes get() {
        return DataplaneInternalMonitoringRoutes_Factory.newInstance((EventMetricsHandler)this.eventMetricsHandlerProvider.get(), (ProfileTelemetryHandler)this.profileTelemetryHandlerProvider.get(), (CapigSchedulerTriggerHandler)this.schedulerTriggerHandlerProvider.get(), (List)this.schedulerTasksProvider.get());
    }

    public static DataplaneInternalMonitoringRoutes_Factory create(Provider<EventMetricsHandler> eventMetricsHandlerProvider, Provider<ProfileTelemetryHandler> profileTelemetryHandlerProvider, Provider<CapigSchedulerTriggerHandler> schedulerTriggerHandlerProvider, Provider<List<SchedulerTask>> schedulerTasksProvider) {
        return new DataplaneInternalMonitoringRoutes_Factory(eventMetricsHandlerProvider, profileTelemetryHandlerProvider, schedulerTriggerHandlerProvider, schedulerTasksProvider);
    }

    public static DataplaneInternalMonitoringRoutes newInstance(EventMetricsHandler eventMetricsHandler, ProfileTelemetryHandler profileTelemetryHandler, CapigSchedulerTriggerHandler schedulerTriggerHandler, List<SchedulerTask> schedulerTasks) {
        return new DataplaneInternalMonitoringRoutes(eventMetricsHandler, profileTelemetryHandler, schedulerTriggerHandler, schedulerTasks);
    }
}

