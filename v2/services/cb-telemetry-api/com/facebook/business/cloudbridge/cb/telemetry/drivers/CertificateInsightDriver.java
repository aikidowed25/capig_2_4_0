/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cb.telemetry.drivers;

import java.util.Map;
import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\bf\u0018\u00002\u00020\u0001J\u0014\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003H&J\u0014\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00070\u0003H&\u00a8\u0006\b"}, d2={"Lcom/facebook/business/cloudbridge/cb/telemetry/drivers/CertificateInsightDriver;", "", "getActivationStatus", "", "", "", "getDaysBeforeExpiration", "", "signals.cloudbridge.v2.services.cb-telemetry-api.jar-java17"})
public interface CertificateInsightDriver {
    @NotNull
    public Map<String, Boolean> getActivationStatus();

    @NotNull
    public Map<String, Integer> getDaysBeforeExpiration();
}

