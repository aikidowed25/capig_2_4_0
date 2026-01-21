/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.meters.MeterOptionsProvider
 *  com.facebook.business.cloudbridge.metrics.otlp.OtlpConfig
 *  com.facebook.business.cloudbridge.metrics.otlp.OtlpConfig$DefaultImpls
 *  com.facebook.business.cloudbridge.metrics.otlp.OtlpMeterRegistry
 *  io.micrometer.core.instrument.MeterRegistry
 *  io.micrometer.core.instrument.config.validate.Validated
 *  io.vertx.micrometer.MicrometerMetricsOptions
 *  io.vertx.micrometer.backends.BackendRegistries
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  software.amazon.awssdk.services.s3.S3Client
 */
package com.facebook.business.cloudbridge.meters.otlp;

import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import com.facebook.business.cloudbridge.meters.MeterUtils;
import com.facebook.business.cloudbridge.meters.otlp.OtlpMetricsOptions;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpConfig;
import com.facebook.business.cloudbridge.metrics.otlp.OtlpMeterRegistry;
import io.micrometer.core.instrument.MeterRegistry;
import io.micrometer.core.instrument.config.validate.Validated;
import io.vertx.micrometer.MicrometerMetricsOptions;
import io.vertx.micrometer.backends.BackendRegistries;
import java.time.Duration;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import software.amazon.awssdk.services.s3.S3Client;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\bH\u0016R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/meters/otlp/OtlpMetricsOptions;", "Lcom/facebook/business/cloudbridge/meters/MeterOptionsProvider;", "()V", "logger", "Lmu/KLogger;", "getMeterMetricsOptions", "Lio/vertx/micrometer/MicrometerMetricsOptions;", "meterConfig", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class OtlpMetricsOptions
implements MeterOptionsProvider {
    @NotNull
    private final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    @Inject
    public OtlpMetricsOptions() {
    }

    @NotNull
    public MicrometerMetricsOptions getMeterMetricsOptions(@NotNull MeterConfig meterConfig) {
        Intrinsics.checkNotNullParameter((Object)meterConfig, (String)"meterConfig");
        MicrometerMetricsOptions metricsOptions = MeterUtils.INSTANCE.getDefaultMetricsOptions();
        this.logger.info((Function0)getMeterMetricsOptions.1.INSTANCE);
        OtlpConfig config2 = new OtlpConfig(meterConfig){
            private final Map<String, String> configMap;
            {
                Pair[] pairArray = new Pair[3];
                pairArray[0] = TuplesKt.to((Object)"otlp.step", (Object)Duration.ofMinutes(10L).toString());
                String string = $meterConfig.getOtlpS3Bucket();
                Intrinsics.checkNotNull((Object)string);
                pairArray[1] = TuplesKt.to((Object)"otlp.s3Bucket", (Object)string);
                String string2 = $meterConfig.getOtlpContainerID();
                if (string2 == null) {
                    string2 = "";
                }
                pairArray[2] = TuplesKt.to((Object)"otlp.containerID", (Object)string2);
                this.configMap = MapsKt.mapOf((Pair[])pairArray);
            }

            public final Map<String, String> getConfigMap() {
                return this.configMap;
            }

            public String get(String key) {
                Intrinsics.checkNotNullParameter((Object)key, (String)"key");
                return this.configMap.get(key);
            }

            public String containerID() {
                return OtlpConfig.DefaultImpls.containerID((OtlpConfig)this);
            }

            public String prefix() {
                return OtlpConfig.DefaultImpls.prefix((OtlpConfig)this);
            }

            public String s3Bucket() {
                return OtlpConfig.DefaultImpls.s3Bucket((OtlpConfig)this);
            }

            public Validated<?> validate() {
                return OtlpConfig.DefaultImpls.validate((OtlpConfig)this);
            }
        };
        S3Client client = (S3Client)S3Client.builder().build();
        OtlpConfig otlpConfig = config2;
        Intrinsics.checkNotNull((Object)client);
        OtlpMeterRegistry registry2 = new OtlpMeterRegistry(otlpConfig, null, client, 2, null);
        BackendRegistries.setupBackend((MicrometerMetricsOptions)metricsOptions, (MeterRegistry)((MeterRegistry)registry2));
        return metricsOptions;
    }
}

