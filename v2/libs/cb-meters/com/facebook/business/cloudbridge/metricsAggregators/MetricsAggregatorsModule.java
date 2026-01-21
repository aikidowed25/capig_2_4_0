/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore
 *  com.facebook.business.cloudbridge.commons.web.WebClientFactory
 *  com.facebook.business.cloudbridge.eventMetrics.EventMetricsService
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  com.facebook.business.cloudbridge.infra.core.ClusterType
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.Counters
 *  com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule
 *  com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator
 *  dagger.Module
 *  dagger.Provides
 *  io.vertx.ext.web.client.WebClient
 *  javax.inject.Named
 *  javax.inject.Singleton
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metricsAggregators;

import com.facebook.business.cloudbridge.commons.annotation.CoverageIgnore;
import com.facebook.business.cloudbridge.commons.web.WebClientFactory;
import com.facebook.business.cloudbridge.eventMetrics.EventMetricsService;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import com.facebook.business.cloudbridge.infra.core.ClusterType;
import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.metrics.eventmetrics.Counters;
import com.facebook.business.cloudbridge.metrics.eventmetrics.CountersModule;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.MetricsAggregatorsModule;
import com.facebook.business.cloudbridge.metricsAggregators.inMemory.InMemoryMetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.PrometheusMetricsAggregator;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClient;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientAMP;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientCacheWrapper;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientGCP;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.client.PrometheusClientK8S;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries.PrometheusQueries;
import com.facebook.business.cloudbridge.metricsAggregators.prometheus.queries.PrometheusQueriesImp;
import dagger.Module;
import dagger.Provides;
import io.vertx.ext.web.client.WebClient;
import javax.inject.Named;
import javax.inject.Singleton;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@CoverageIgnore(reason="Module code tested during build.")
@Module(includes={CountersModule.class})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\b\u0007\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J(\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000eH\u0007J\u001a\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\f2\b\b\u0001\u0010\u0011\u001a\u00020\u0012H\u0007J\u0018\u0010\u0013\u001a\u00020\n2\u0006\u0010\u0014\u001a\u00020\u00102\u0006\u0010\u000b\u001a\u00020\fH\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregatorsModule;", "", "meterConfig", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "(Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;)V", "provideMetricsAggregator", "Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregator;", "counters", "Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "prometheusQueries", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/queries/PrometheusQueries;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "eventMetricsService", "Lcom/facebook/business/cloudbridge/eventMetrics/EventMetricsService;", "providePrometheusClient", "Lcom/facebook/business/cloudbridge/metricsAggregators/prometheus/client/PrometheusClientCacheWrapper;", "webClientFactory", "Lcom/facebook/business/cloudbridge/commons/web/WebClientFactory;", "providePrometheusQuery", "prometheusClient", "Companion", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class MetricsAggregatorsModule {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final MeterConfig meterConfig;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    public MetricsAggregatorsModule(@NotNull MeterConfig meterConfig) {
        Intrinsics.checkNotNullParameter((Object)meterConfig, (String)"meterConfig");
        this.meterConfig = meterConfig;
    }

    @Provides
    @Singleton
    @NotNull
    public final PrometheusClientCacheWrapper providePrometheusClient(@NotNull ClusterMetadata clusterMetadata, @Named(value="WebClientFactory Internal") @NotNull WebClientFactory webClientFactory) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)webClientFactory, (String)"webClientFactory");
        WebClient webClient2 = WebClientFactory.build$default((WebClientFactory)webClientFactory, null, (Function1)providePrometheusClient.webClient.1.INSTANCE, (int)1, null);
        PrometheusClient client = switch (WhenMappings.$EnumSwitchMapping$0[clusterMetadata.getClusterType().ordinal()]) {
            case 1 -> {
                String v0 = this.meterConfig.getAmpQueryEndpoint();
                Intrinsics.checkNotNull((Object)v0);
                yield new PrometheusClientAMP(v0, clusterMetadata.getClusterRegion());
            }
            case 2 -> new PrometheusClientGCP(webClient2, clusterMetadata.getProjectID());
            default -> {
                String v2 = this.meterConfig.getPromHost();
                if (v2 == null) {
                    v2 = "prom-prometheus";
                }
                yield new PrometheusClientK8S(webClient2, v2, this.meterConfig.getPromPort());
            }
        };
        return new PrometheusClientCacheWrapper(client);
    }

    @Provides
    @Singleton
    @NotNull
    public final PrometheusQueries providePrometheusQuery(@NotNull PrometheusClientCacheWrapper prometheusClient, @NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)prometheusClient, (String)"prometheusClient");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        return new PrometheusQueriesImp(prometheusClient, clusterMetadata);
    }

    @Provides
    @Singleton
    @NotNull
    public final MetricsAggregator provideMetricsAggregator(@NotNull Counters counters, @NotNull PrometheusQueries prometheusQueries, @NotNull ClusterMetadata clusterMetadata, @NotNull EventMetricsService eventMetricsService) {
        Intrinsics.checkNotNullParameter((Object)counters, (String)"counters");
        Intrinsics.checkNotNullParameter((Object)prometheusQueries, (String)"prometheusQueries");
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        Intrinsics.checkNotNullParameter((Object)eventMetricsService, (String)"eventMetricsService");
        CharSequence charSequence = this.meterConfig.getAmpQueryEndpoint();
        if (!(charSequence == null || StringsKt.isBlank((CharSequence)charSequence)) || !((charSequence = (CharSequence)this.meterConfig.getPromHost()) == null || StringsKt.isBlank((CharSequence)charSequence)) || this.meterConfig.getPromEnabled()) {
            logger.info((Function0)provideMetricsAggregator.1.INSTANCE);
            return new PrometheusMetricsAggregator(counters, prometheusQueries, clusterMetadata, eventMetricsService);
        }
        logger.info((Function0)provideMetricsAggregator.2.INSTANCE);
        return new InMemoryMetricsAggregator(counters);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/metricsAggregators/MetricsAggregatorsModule$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[ClusterType.values().length];
            try {
                nArray[ClusterType.AWS_APPRUNNER.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[ClusterType.GCP_GKE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

