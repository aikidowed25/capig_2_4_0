/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.micrometer.core.instrument.Meter
 *  kotlin.Metadata
 */
package com.facebook.business.cloudbridge.metrics.otlp;

import io.micrometer.core.instrument.Meter;
import kotlin.Metadata;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0000\b`\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/metrics/otlp/StartTimeAwareMeter;", "Lio/micrometer/core/instrument/Meter;", "getStartTimeNanos", "", "signals.cloudbridge.v2.services.extension.service.extension-service-meters.jar-java17"})
public interface StartTimeAwareMeter
extends Meter {
    public long getStartTimeNanos();
}

