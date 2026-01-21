/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.telemetry.constants;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/constants/Constants;", "", "()V", "AT_SEND_STACK_TRACES_DISABLED", "", "ERROR_LOGS_PROCESSED", "LOG_PROCESSING_ERROR", "MINIDUMP_ENDPOINT", "TELEMETRY_ENDPOINT", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class Constants {
    @NotNull
    public static final Constants INSTANCE = new Constants();
    @NotNull
    public static final String AT_SEND_STACK_TRACES_DISABLED = "Active telemetry or Send Stack traces flag disabled";
    @NotNull
    public static final String ERROR_LOGS_PROCESSED = "Error logs processed";
    @NotNull
    public static final String LOG_PROCESSING_ERROR = "Error processing log";
    @NotNull
    public static final String TELEMETRY_ENDPOINT = "cloudbridge_logging_events";
    @NotNull
    public static final String MINIDUMP_ENDPOINT = "ahsdk_crashlogs";

    private Constants() {
    }
}

