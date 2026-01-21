/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule
 *  com.facebook.business.cloudbridge.queue.QueueServiceModule
 *  com.facebook.business.cloudbridge.ratelimit.RateLimitModule
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppComponentMixin
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppComponentMixin$BuilderMixin
 *  com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule
 *  com.facebook.business.cloudbridge.vertx.WebClientModule
 *  dagger.Component
 *  dagger.Component$Builder
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.producer.main;

import com.facebook.business.cloudbridge.eventMetrics.EventMetricsServiceModule;
import com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.producer.main.ProducerModule;
import com.facebook.business.cloudbridge.queue.QueueServiceModule;
import com.facebook.business.cloudbridge.ratelimit.RateLimitModule;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppComponentMixin;
import com.facebook.business.cloudbridge.vertx.CloudbridgeAppSupportModule;
import com.facebook.business.cloudbridge.vertx.WebClientModule;
import dagger.Component;
import javax.inject.Singleton;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Singleton
@Component(modules={CloudbridgeAppSupportModule.class, EventMetricsServiceModule.class, MetricsAggregatorsModule.class, ProducerModule.class, CountersModule.class, WebClientModule.class, QueueServiceModule.class, RateLimitModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\bg\u0018\u00002\u00020\u0001:\u0001\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerComponent;", "Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppComponentMixin;", "Builder", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
public interface ProducerComponent
extends CloudbridgeAppComponentMixin {

    @Component.Builder
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0016\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\b\u0012\u0004\u0012\u00020\u00000\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\u0010\u0010\u0004\u001a\u00020\u00002\u0006\u0010\u0004\u001a\u00020\u0005H&\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/producer/main/ProducerComponent$Builder;", "Lcom/facebook/business/cloudbridge/vertx/CloudbridgeAppComponentMixin$BuilderMixin;", "build", "Lcom/facebook/business/cloudbridge/producer/main/ProducerComponent;", "metricsAggregatorsModule", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregatorsModule;", "signals.cloudbridge.cloudbridge-root.cloudbridge-producer.producer-app.jar-java17"})
    public static interface Builder
    extends CloudbridgeAppComponentMixin.BuilderMixin<Builder> {
        @NotNull
        public Builder metricsAggregatorsModule(@NotNull MetricsAggregatorsModule var1);

        @NotNull
        public ProducerComponent build();
    }
}

