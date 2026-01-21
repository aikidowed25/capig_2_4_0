/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.MeterConfig
 *  com.facebook.business.cloudbridge.meters.MeterOptionsProvider
 *  dagger.Module
 *  dagger.Provides
 *  javax.inject.Provider
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.meters;

import com.facebook.business.cloudbridge.infra.core.MeterConfig;
import com.facebook.business.cloudbridge.meters.MeterOptionsProvider;
import com.facebook.business.cloudbridge.meters.otlp.OtlpMetricsOptions;
import com.facebook.business.cloudbridge.meters.prometheus.PromethuesMetricsOptions;
import com.facebook.business.cloudbridge.meters.simple.SimpleMetricsOptions;
import dagger.Module;
import dagger.Provides;
import javax.inject.Provider;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0007\u0018\u00002\u00020\u0001B\u0005\u00a2\u0006\u0002\u0010\u0002J:\u0010\u0003\u001a\u00020\u00042\f\u0010\u0005\u001a\b\u0012\u0004\u0012\u00020\u00070\u00062\f\u0010\b\u001a\b\u0012\u0004\u0012\u00020\t0\u00062\f\u0010\n\u001a\b\u0012\u0004\u0012\u00020\u000b0\u00062\u0006\u0010\f\u001a\u00020\rH\u0007\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/meters/MeterModule;", "", "()V", "provideMetricsOptions", "Lcom/facebook/business/cloudbridge/meters/MeterOptionsProvider;", "promethuesMetricsOptions", "Ljavax/inject/Provider;", "Lcom/facebook/business/cloudbridge/meters/prometheus/PromethuesMetricsOptions;", "simpleMetricsOptions", "Lcom/facebook/business/cloudbridge/meters/simple/SimpleMetricsOptions;", "otlpMetricsOptions", "Lcom/facebook/business/cloudbridge/meters/otlp/OtlpMetricsOptions;", "meterConfig", "Lcom/facebook/business/cloudbridge/infra/core/MeterConfig;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class MeterModule {
    @Provides
    @NotNull
    public final MeterOptionsProvider provideMetricsOptions(@NotNull Provider<PromethuesMetricsOptions> promethuesMetricsOptions, @NotNull Provider<SimpleMetricsOptions> simpleMetricsOptions, @NotNull Provider<OtlpMetricsOptions> otlpMetricsOptions, @NotNull MeterConfig meterConfig) {
        MeterOptionsProvider meterOptionsProvider;
        Intrinsics.checkNotNullParameter(promethuesMetricsOptions, (String)"promethuesMetricsOptions");
        Intrinsics.checkNotNullParameter(simpleMetricsOptions, (String)"simpleMetricsOptions");
        Intrinsics.checkNotNullParameter(otlpMetricsOptions, (String)"otlpMetricsOptions");
        Intrinsics.checkNotNullParameter((Object)meterConfig, (String)"meterConfig");
        if (meterConfig.getPromEnabled()) {
            Object object = promethuesMetricsOptions.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            meterOptionsProvider = (MeterOptionsProvider)object;
        } else if (meterConfig.getAmpEnabled()) {
            Object object = otlpMetricsOptions.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            meterOptionsProvider = (MeterOptionsProvider)object;
        } else {
            Object object = simpleMetricsOptions.get();
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
            meterOptionsProvider = (MeterOptionsProvider)object;
        }
        return meterOptionsProvider;
    }
}

