/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.kotlin.micrometer.MicrometerMetricsOptionsKt
 *  io.vertx.micrometer.Label
 *  io.vertx.micrometer.MetricsDomain
 *  io.vertx.micrometer.MicrometerMetricsOptions
 *  kotlin.Metadata
 *  kotlin.collections.SetsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.meters;

import io.vertx.kotlin.micrometer.MicrometerMetricsOptionsKt;
import io.vertx.micrometer.Label;
import io.vertx.micrometer.MetricsDomain;
import io.vertx.micrometer.MicrometerMetricsOptions;
import java.util.EnumSet;
import java.util.Set;
import kotlin.Metadata;
import kotlin.collections.SetsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0006\u0010\u0003\u001a\u00020\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/meters/MeterUtils;", "", "()V", "getDefaultMetricsOptions", "Lio/vertx/micrometer/MicrometerMetricsOptions;", "signals.cloudbridge.v2.libs.cb-meters.jar-java17"})
public final class MeterUtils {
    @NotNull
    public static final MeterUtils INSTANCE = new MeterUtils();

    private MeterUtils() {
    }

    @NotNull
    public final MicrometerMetricsOptions getDefaultMetricsOptions() {
        EnumSet<Enum> enumSet = EnumSet.of((Enum)Label.EB_ADDRESS, (Enum)Label.HTTP_PATH);
        Object[] objectArray = new String[]{MetricsDomain.HTTP_CLIENT.toCategory(), MetricsDomain.HTTP_SERVER.toCategory()};
        Set set = SetsKt.setOf((Object[])objectArray);
        return MicrometerMetricsOptionsKt.micrometerMetricsOptionsOf$default((Boolean)true, (Iterable)set, null, (Iterable)enumSet, null, null, null, null, null, (Boolean)true, null, null, null, (int)7668, null);
    }
}

