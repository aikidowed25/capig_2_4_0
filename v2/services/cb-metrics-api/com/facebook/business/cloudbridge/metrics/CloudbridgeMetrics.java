/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics;

import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricDimension;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTime;
import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import com.facebook.business.cloudbridge.metrics.ContextualCloudbridgeMetricsTracker;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\"\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\t2\b\b\u0002\u0010\n\u001a\u00020\u000bH&J\u001a\u0010\u0004\u001a\u00020\f2\u0006\u0010\u0006\u001a\u00020\u00072\b\b\u0002\u0010\n\u001a\u00020\u000bH&\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetrics;", "", "start", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTime;", "tracker", "Lcom/facebook/business/cloudbridge/metrics/ContextualCloudbridgeMetricsTracker;", "name", "", "contextDimension", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricDimension;", "defaultEnabled", "", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
public interface CloudbridgeMetrics {
    @NotNull
    public CloudbridgeMetricsTracker tracker(@NotNull String var1, boolean var2);

    @NotNull
    public ContextualCloudbridgeMetricsTracker tracker(@NotNull String var1, @NotNull CloudbridgeMetricDimension var2, boolean var3);

    @NotNull
    public CloudbridgeMetricsTime start();

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ CloudbridgeMetricsTracker tracker$default(CloudbridgeMetrics cloudbridgeMetrics, String string, boolean bl, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tracker");
            }
            if ((n & 2) != 0) {
                bl = true;
            }
            return cloudbridgeMetrics.tracker(string, bl);
        }

        public static /* synthetic */ ContextualCloudbridgeMetricsTracker tracker$default(CloudbridgeMetrics cloudbridgeMetrics, String string, CloudbridgeMetricDimension cloudbridgeMetricDimension, boolean bl, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: tracker");
            }
            if ((n & 4) != 0) {
                bl = true;
            }
            return cloudbridgeMetrics.tracker(string, cloudbridgeMetricDimension, bl);
        }
    }
}

