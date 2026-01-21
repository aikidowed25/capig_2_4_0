/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.DynamoDBModule
 *  com.facebook.business.cloudbridge.FirestoreDBModule
 *  com.facebook.business.cloudbridge.aws.AwsInfraCoreModule
 *  com.facebook.business.cloudbridge.commons.kover.CoverageIgnore
 *  com.facebook.business.cloudbridge.dataplane.FileEventsHandlerModule
 *  com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule
 *  com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule
 *  com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule
 *  com.facebook.business.cloudbridge.service.FeatureFlagQueryModule
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule
 *  com.facebook.business.cloudbridge.vertx.WebClientModule
 *  com.facebook.business.pipeline.health.PipelineHealthMetricsModule
 *  dagger.Component
 *  dagger.Component$Builder
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.jobs;

import com.facebook.business.cloudbridge.DynamoDBModule;
import com.facebook.business.cloudbridge.FirestoreDBModule;
import com.facebook.business.cloudbridge.aws.AwsInfraCoreModule;
import com.facebook.business.cloudbridge.capig.jobs.CapigJobExecutionService;
import com.facebook.business.cloudbridge.commons.kover.CoverageIgnore;
import com.facebook.business.cloudbridge.dataplane.FileEventsHandlerModule;
import com.facebook.business.cloudbridge.domainmanagement.DomainManagementModule;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule;
import com.facebook.business.cloudbridge.infra.core.impl.CloudStorageModule;
import com.facebook.business.cloudbridge.infra.core.impl.InfraCoreModule;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.service.FeatureFlagQueryModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import com.facebook.business.pipeline.health.PipelineHealthMetricsModule;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Singleton
@Component(modules={PipelineHealthMetricsModule.class, CloudbridgeAppSupportModule.class, InfraCoreModule.class, AwsInfraCoreModule.class, FeatureFlagQueryModule.class, FileEventsHandlerModule.class, DomainManagementModule.class, DynamoDBModule.class, FirestoreDBModule.class, WebClientModule.class, CloudStorageModule.class, MetricsAggregatorsModule.class, EventMetricsServiceModule.class})
@CoverageIgnore(reason="This class is just initializing dagger component, will be tested with integration tests")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0004J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/capig/jobs/CapigJobsComponent;", "", "jobExecutionService", "Lcom/facebook/business/cloudbridge/capig/jobs/CapigJobExecutionService;", "Builder", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
public interface CapigJobsComponent {
    @NotNull
    public CapigJobExecutionService jobExecutionService();

    @Component.Builder
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0005\u001a\u00020\u0006H&J\u0010\u0010\u0007\u001a\u00020\u00002\u0006\u0010\u0007\u001a\u00020\bH&\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/capig/jobs/CapigJobsComponent$Builder;", "", "build", "Lcom/facebook/business/cloudbridge/capig/jobs/CapigJobsComponent;", "cloudbridgeAppSupportModule", "appSupportModule", "Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppSupportModule;", "metricsAggregatorsModule", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregatorsModule;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-app.jar-java17"})
    public static interface Builder {
        @NotNull
        public Builder cloudbridgeAppSupportModule(@NotNull CloudbridgeAppSupportModule var1);

        @NotNull
        public Builder metricsAggregatorsModule(@NotNull MetricsAggregatorsModule var1);

        @NotNull
        public CapigJobsComponent build();
    }
}

