/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.JvmInline
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.metrics;

import com.facebook.business.cloudbridge.metrics.CloudbridgeMetricsTracker;
import kotlin.Metadata;
import kotlin.jvm.JvmInline;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@JvmInline
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\b\u0003\n\u0002\u0010\u0006\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u0087@\u0018\u00002\u00020\u0001B\u0011\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0004\b\u0004\u0010\u0005J\u001a\u0010\u0006\u001a\u00020\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003\u00a2\u0006\u0004\b\t\u0010\nJ\u0010\u0010\u000b\u001a\u00020\fH\u00d6\u0001\u00a2\u0006\u0004\b\r\u0010\u000eJ\u0010\u0010\u000f\u001a\u00020\u0010H\u0086\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0012J\u0018\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0013\u001a\u00020\u0014H\u0086\u0002\u00a2\u0006\u0004\b\u0011\u0010\u0015J\u0010\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001\u00a2\u0006\u0004\b\u0018\u0010\u0019R\u0010\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0088\u0001\u0002\u0092\u0001\u0004\u0018\u00010\u0003\u00a8\u0006\u001a"}, d2={"Lcom/facebook/business/cloudbridge/metrics/UsageTracker;", "", "tracker", "Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "constructor-impl", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;)Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;", "equals", "", "other", "equals-impl", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;Ljava/lang/Object;)Z", "hashCode", "", "hashCode-impl", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;)I", "invoke", "", "invoke-impl", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;)V", "v", "", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;D)V", "toString", "", "toString-impl", "(Lcom/facebook/business/cloudbridge/metrics/CloudbridgeMetricsTracker;)Ljava/lang/String;", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
public final class UsageTracker {
    @Nullable
    private final CloudbridgeMetricsTracker tracker;

    public static final void invoke-impl(CloudbridgeMetricsTracker arg0) {
        block0: {
            Object object = arg0;
            if (object == null || (object = ((CloudbridgeMetricsTracker)object).getMeters()) == null || (object = object.usageCounter()) == null) break block0;
            object.increment();
        }
    }

    public static final void invoke-impl(CloudbridgeMetricsTracker arg0, double v) {
        block0: {
            Object object = arg0;
            if (object == null || (object = ((CloudbridgeMetricsTracker)object).getMeters()) == null || (object = object.usageCounter()) == null) break block0;
            object.increment(v);
        }
    }

    public static String toString-impl(CloudbridgeMetricsTracker arg0) {
        return "UsageTracker(tracker=" + arg0 + ")";
    }

    public String toString() {
        return UsageTracker.toString-impl(this.tracker);
    }

    public static int hashCode-impl(CloudbridgeMetricsTracker arg0) {
        CloudbridgeMetricsTracker cloudbridgeMetricsTracker = arg0;
        return cloudbridgeMetricsTracker == null ? 0 : cloudbridgeMetricsTracker.hashCode();
    }

    public int hashCode() {
        return UsageTracker.hashCode-impl(this.tracker);
    }

    public static boolean equals-impl(CloudbridgeMetricsTracker arg0, Object other) {
        if (!(other instanceof UsageTracker)) {
            return false;
        }
        return Intrinsics.areEqual((Object)arg0, (Object)((UsageTracker)other).unbox-impl());
    }

    public boolean equals(Object other) {
        return UsageTracker.equals-impl(this.tracker, other);
    }

    private /* synthetic */ UsageTracker(CloudbridgeMetricsTracker tracker) {
        this.tracker = tracker;
    }

    @NotNull
    public static CloudbridgeMetricsTracker constructor-impl(@Nullable CloudbridgeMetricsTracker tracker) {
        return tracker;
    }

    public static final /* synthetic */ UsageTracker box-impl(CloudbridgeMetricsTracker v) {
        return new UsageTracker(v);
    }

    public final /* synthetic */ CloudbridgeMetricsTracker unbox-impl() {
        return this.tracker;
    }

    public static final boolean equals-impl0(CloudbridgeMetricsTracker p1, CloudbridgeMetricsTracker p2) {
        return Intrinsics.areEqual((Object)p1, (Object)p2);
    }
}

