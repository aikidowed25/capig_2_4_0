/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.AudienceModule
 *  com.facebook.business.audience.infra.impl.AudienceInfraModule
 *  com.facebook.business.cloudbridge.DynamoDBModule
 *  com.facebook.business.cloudbridge.FirehoseModule
 *  com.facebook.business.cloudbridge.FirestoreDBModule
 *  com.facebook.business.cloudbridge.auth.AuthModule
 *  com.facebook.business.cloudbridge.aws.AwsInfraCoreModule
 *  com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.DiagnosticsModule
 *  com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.module.HealthCheckModule
 *  com.facebook.business.cloudbridge.cb.telemetry.impl.TelemetryModule
 *  com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule
 *  com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneSubcomponentModule
 *  com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule
 *  com.facebook.business.cloudbridge.email.EmailServiceModule
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule
 *  com.facebook.business.cloudbridge.graphql.controlplane.ControlPlaneGraphQLModule
 *  com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule
 *  com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule
 *  com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule
 *  com.facebook.business.cloudbridge.jinja.JinjaModule
 *  com.facebook.business.cloudbridge.jobs.AsyncJobTriggerServiceModule
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule
 *  com.facebook.business.cloudbridge.notification.NotificationServiceModule
 *  com.facebook.business.cloudbridge.openbridge.OpenBridgeClientModule
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule
 *  com.facebook.business.cloudbridge.ratelimit.RateLimitModule
 *  com.facebook.business.cloudbridge.scheduler.task.SchedulerTask
 *  com.facebook.business.cloudbridge.scheduler.task.impl.SchedulerTaskModule
 *  com.facebook.business.cloudbridge.service.FeatureFlagQueryModule
 *  com.facebook.business.cloudbridge.testEvent.TestEventServiceModule
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppComponentMixin
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppComponentMixin$BuilderMixin
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule
 *  com.facebook.business.cloudbridge.vertx.WebClientModule
 *  com.facebook.business.pltv.PltvModule
 *  com.meta.business.cloudbridge.idgenerator.impl.PipelineServiceIdGeneratorModule
 *  dagger.BindsInstance
 *  dagger.Component
 *  dagger.Component$Builder
 *  io.vertx.core.DeploymentOptions
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.main;

import com.facebook.business.audience.AudienceModule;
import com.facebook.business.audience.infra.impl.AudienceInfraModule;
import com.facebook.business.cloudbridge.DynamoDBModule;
import com.facebook.business.cloudbridge.FirehoseModule;
import com.facebook.business.cloudbridge.FirestoreDBModule;
import com.facebook.business.cloudbridge.auth.AuthModule;
import com.facebook.business.cloudbridge.aws.AwsInfraCoreModule;
import com.facebook.business.cloudbridge.capig.controlplane.web.diagnostics.DiagnosticsModule;
import com.facebook.business.cloudbridge.capig.controlplane.web.healthcheck.module.HealthCheckModule;
import com.facebook.business.cloudbridge.capig.main.CapigBootstrap;
import com.facebook.business.cloudbridge.capig.main.CapigModule;
import com.facebook.business.cloudbridge.cb.telemetry.impl.TelemetryModule;
import com.facebook.business.cloudbridge.controlplane.account.AccountAuthProviderModule;
import com.facebook.business.cloudbridge.dataplane.daggers.DataPlaneSubcomponentModule;
import com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule;
import com.facebook.business.cloudbridge.email.EmailServiceModule;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule;
import com.facebook.business.cloudbridge.graphql.controlplane.ControlPlaneGraphQLModule;
import com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import com.facebook.business.cloudbridge.infra.solutions.impl.SolutionsModule;
import com.facebook.business.cloudbridge.jinja.JinjaModule;
import com.facebook.business.cloudbridge.jobs.AsyncJobTriggerServiceModule;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.notification.NotificationServiceModule;
import com.facebook.business.cloudbridge.openbridge.OpenBridgeClientModule;
import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import com.facebook.business.cloudbridge.ratelimit.RateLimitModule;
import com.facebook.business.cloudbridge.scheduler.task.SchedulerTask;
import com.facebook.business.cloudbridge.scheduler.task.impl.SchedulerTaskModule;
import com.facebook.business.cloudbridge.service.FeatureFlagQueryModule;
import com.facebook.business.cloudbridge.testEvent.TestEventServiceModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppComponentMixin;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import com.facebook.business.pltv.PltvModule;
import com.meta.business.cloudbridge.idgenerator.impl.PipelineServiceIdGeneratorModule;
import dagger.BindsInstance;
import dagger.Component;
import io.vertx.core.DeploymentOptions;
import java.util.List;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Singleton
@Component(modules={CloudbridgeAppSupportModule.class, CapigModule.class, ControlPlaneGraphQLModule.class, SchedulerTaskModule.class, DataPlaneSubcomponentModule.class, MetricsAggregatorsModule.class, AuthModule.class, AccountAuthProviderModule.class, InfraCoreModule.class, AwsInfraCoreModule.class, SolutionsModule.class, FeatureFlagQueryModule.class, HealthCheckModule.class, PipelineServiceIdGeneratorModule.class, NotificationServiceModule.class, DiagnosticsModule.class, TelemetryModule.class, TestEventServiceModule.class, EventMetricsServiceModule.class, WebClientModule.class, EmailServiceModule.class, AsyncJobTriggerServiceModule.class, OpenBridgeClientModule.class, AudienceModule.class, PltvModule.class, JinjaModule.class, FirehoseModule.class, AudienceInfraModule.class, DomainManagementModule.class, FirestoreDBModule.class, DynamoDBModule.class, QueueServiceModule.class, CloudStorageModule.class, RateLimitModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigComponent;", "Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppComponentMixin;", "bootstrapService", "Lcom/facebook/business/cloudbridge/capig/main/CapigBootstrap;", "Builder", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public interface CapigComponent
extends CloudbridgeAppComponentMixin {
    @NotNull
    public CapigBootstrap bootstrapService();

    @Component.Builder
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\u0012\u0010\u0002\u001a\u00020\u00002\b\b\u0001\u0010\u0003\u001a\u00020\u0004H'J\b\u0010\u0005\u001a\u00020\u0006H&J\u0012\u0010\u0007\u001a\u00020\u00002\b\b\u0001\u0010\u0007\u001a\u00020\u0004H'J\u0012\u0010\b\u001a\u00020\u00002\b\b\u0001\u0010\b\u001a\u00020\tH'J\u0012\u0010\n\u001a\u00020\u00002\b\b\u0001\u0010\n\u001a\u00020\u0004H'J\u0012\u0010\u000b\u001a\u00020\u00002\b\b\u0001\u0010\u000b\u001a\u00020\u0004H'J\u0012\u0010\f\u001a\u00020\u00002\b\b\u0001\u0010\f\u001a\u00020\rH'J\u0010\u0010\u000e\u001a\u00020\u00002\u0006\u0010\u000e\u001a\u00020\u000fH&J\u0010\u0010\u0010\u001a\u00020\u00002\u0006\u0010\u0011\u001a\u00020\u0012H'J\u0018\u0010\u0013\u001a\u00020\u00002\u000e\b\u0001\u0010\u0013\u001a\b\u0012\u0004\u0012\u00020\u00150\u0014H'\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/main/CapigComponent$Builder;", "Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppComponentMixin$BuilderMixin;", "appSecret", "secret", "", "build", "Lcom/facebook/business/cloudbridge/capig/main/CapigComponent;", "capiBasePublisherPath", "capiBasePublisherPathSslEnabled", "", "graphAPIURL", "httpHost", "httpPort", "", "metricsAggregatorsModule", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregatorsModule;", "pipelineDeploymentOptions", "options", "Lio/vertx/core/DeploymentOptions;", "schedulerTasks", "", "Lcom/facebook/business/cloudbridge/scheduler/task/SchedulerTask;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
    public static interface Builder
    extends CloudbridgeAppComponentMixin.BuilderMixin<Builder> {
        @NotNull
        public Builder metricsAggregatorsModule(@NotNull MetricsAggregatorsModule var1);

        @BindsInstance
        @NotNull
        public Builder httpHost(@Named(value="http host") @NotNull String var1);

        @BindsInstance
        @NotNull
        public Builder schedulerTasks(@Named(value="scheduler task list") @NotNull List<SchedulerTask> var1);

        @BindsInstance
        @NotNull
        public Builder httpPort(@Named(value="http port") int var1);

        @BindsInstance
        @NotNull
        public Builder appSecret(@Named(value="app secret") @NotNull String var1);

        @BindsInstance
        @NotNull
        public Builder pipelineDeploymentOptions(@NotNull DeploymentOptions var1);

        @NotNull
        public CapigComponent build();

        @BindsInstance
        @NotNull
        public Builder graphAPIURL(@Named(value="graph api base url") @NotNull String var1);

        @BindsInstance
        @NotNull
        public Builder capiBasePublisherPath(@Named(value="capi base publisher path") @NotNull String var1);

        @BindsInstance
        @NotNull
        public Builder capiBasePublisherPathSslEnabled(@Named(value="capi base publisher path ssl enabled") boolean var1);
    }
}

