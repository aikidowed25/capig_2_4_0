/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  dagger.Binds
 *  dagger.Module
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsImpl;
import com.facebook.business.cloudbridge.metrics.impl.LateBindingCloudbridgeMetricsEnabledChecker;
import dagger.Binds;
import dagger.Module;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Module
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\bg\u0018\u00002\u00020\u0001J\u0010\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H'J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\u0004\u001a\u00020\bH'\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsImplModule;", "", "bindEnabledChecker", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsEnabledChecker;", "impl", "Lcom/facebook/business/cloudbridge/metrics/impl/LateBindingCloudbridgeMetricsEnabledChecker;", "bindMetrics", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsImpl;", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public interface CloudbridgeMetricsImplModule {
    @Binds
    @NotNull
    public CloudbridgeMetrics bindMetrics(@NotNull CloudbridgeMetricsImpl var1);

    @Binds
    @NotNull
    public CloudbridgeMetricsEnabledChecker bindEnabledChecker(@NotNull LateBindingCloudbridgeMetricsEnabledChecker var1);
}

