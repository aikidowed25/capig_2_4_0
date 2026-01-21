/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricDimension
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsMeters
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime
 *  com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker
 *  com.facebook.business.cloudbridge.metrics.ContextualCloudbridgeMetricsMeters
 *  com.facebook.business.cloudbridge.metrics.ContextualCloudbridgeMetricsTracker
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.impl;

import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricDimension;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetrics;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.ContextualCloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.ContextualCloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.impl.CachingCloudbridgeMetricsMeters;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricInfo;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsEnabledChecker;
import com.facebook.business.cloudbridge.metrics.impl.CloudbridgeMetricsMetersImpl;
import com.facebook.business.cloudbridge.metrics.impl.ContextualCloudbridgeMetricsMetersImpl;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\u0018\u00002\u00020\u0001B\u0017\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\b\u0010\u0007\u001a\u00020\bH\u0016J \u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016J\u0018\u0010\t\u001a\u00020\u00112\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\u0010H\u0016R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsImpl;", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "cache", "Lcom/facebook/business/cloudbridge/metrics/impl/CachingCloudbridgeMetricsMeters;", "checker", "Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsEnabledChecker;", "(Lcom/facebook/business/cloudbridge/metrics/impl/CachingCloudbridgeMetricsMeters;Lcom/facebook/business/cloudbridge/metrics/impl/CloudbridgeMetricsEnabledChecker;)V", "start", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime;", "tracker", "Lcom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsTracker;", "name", "", "contextDimension", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricDimension;", "defaultEnabled", "", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "signals.cloudbridge.v2.libs.cb-metrics.jar-java17"})
public final class CloudbridgeMetricsImpl
implements CloudbridgeMetrics {
    @NotNull
    private final CachingCloudbridgeMetricsMeters cache;
    @NotNull
    private final CloudbridgeMetricsEnabledChecker checker;

    @Inject
    public CloudbridgeMetricsImpl(@NotNull CachingCloudbridgeMetricsMeters cache, @NotNull CloudbridgeMetricsEnabledChecker checker) {
        Intrinsics.checkNotNullParameter((Object)cache, (String)"cache");
        Intrinsics.checkNotNullParameter((Object)checker, (String)"checker");
        this.cache = cache;
        this.checker = checker;
    }

    @NotNull
    public CloudbridgeMetricsTracker tracker(@NotNull String name, boolean defaultEnabled) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        return new CloudbridgeMetricsTracker((CloudbridgeMetricsMeters)new CloudbridgeMetricsMetersImpl(CloudbridgeMetricInfo.Companion.forName(CloudbridgeMetricDimension.INSTANCE, name), this.cache), (Function0)new Function0<Boolean>(this, name, defaultEnabled){
            final /* synthetic */ CloudbridgeMetricsImpl this$0;
            final /* synthetic */ String $name;
            final /* synthetic */ boolean $defaultEnabled;
            {
                this.this$0 = $receiver;
                this.$name = $name;
                this.$defaultEnabled = $defaultEnabled;
                super(0);
            }

            public final Boolean invoke() {
                return CloudbridgeMetricsImpl.access$getChecker$p(this.this$0).isEnabled(this.$name, this.$defaultEnabled);
            }
        });
    }

    @NotNull
    public ContextualCloudbridgeMetricsTracker tracker(@NotNull String name, @NotNull CloudbridgeMetricDimension contextDimension, boolean defaultEnabled) {
        Intrinsics.checkNotNullParameter((Object)name, (String)"name");
        Intrinsics.checkNotNullParameter((Object)contextDimension, (String)"contextDimension");
        return new ContextualCloudbridgeMetricsTracker((ContextualCloudbridgeMetricsMeters)new ContextualCloudbridgeMetricsMetersImpl(CloudbridgeMetricInfo.Companion.forName(contextDimension, name), this.cache), (Function0)new Function0<Boolean>(this, name, defaultEnabled){
            final /* synthetic */ CloudbridgeMetricsImpl this$0;
            final /* synthetic */ String $name;
            final /* synthetic */ boolean $defaultEnabled;
            {
                this.this$0 = $receiver;
                this.$name = $name;
                this.$defaultEnabled = $defaultEnabled;
                super(0);
            }

            public final Boolean invoke() {
                return CloudbridgeMetricsImpl.access$getChecker$p(this.this$0).isEnabled(this.$name, this.$defaultEnabled);
            }
        });
    }

    @NotNull
    public CloudbridgeMetricsTime start() {
        return CloudbridgeMetricsTime.Companion.cbMetricsTime(this.cache.clock());
    }

    public static final /* synthetic */ CloudbridgeMetricsEnabledChecker access$getChecker$p(CloudbridgeMetricsImpl $this) {
        return $this.checker;
    }
}

