/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.telemetry;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\r\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/telemetry/FunnelEventName;", "", "()V", "AUTO_CONFIG_APPLY", "", "AUTO_CONFIG_SGW_PIXEL_SESSION_ID", "DESTINATION_CREATE", "DIAGNOSTIC_CAPI_ACCESS_TOKEN_ERROR", "DIAGNOSTIC_NO_INB0UND_TRAFFIC", "PIPELINE_COMPLETE_SETUP", "PIPELINE_CREATE", "PIPELINE_DELETE", "PIPELINE_MULTIPLE_CREATE", "SIGNAL_CONFIG_CAPI_PUBLISH_UPDATE", "SIGNAL_CONFIG_EVENTBRIDGE_UPDATE", "SOURCE_CREATE", "SOURCE_DELETE", "signals.cloudbridge.v2.libs.common.v2-common-telemetry.jar-java17"})
public final class FunnelEventName {
    @NotNull
    public static final FunnelEventName INSTANCE = new FunnelEventName();
    @NotNull
    public static final String AUTO_CONFIG_SGW_PIXEL_SESSION_ID = "auto_config_sgw_pixel_session_id";
    @NotNull
    public static final String DIAGNOSTIC_CAPI_ACCESS_TOKEN_ERROR = "diagnostic_capi_access_token_error";
    @NotNull
    public static final String DIAGNOSTIC_NO_INB0UND_TRAFFIC = "diagnostic_no_inbound_traffic";
    @NotNull
    public static final String PIPELINE_CREATE = "pipeline_create";
    @NotNull
    public static final String PIPELINE_COMPLETE_SETUP = "pipeline_complete_setup";
    @NotNull
    public static final String PIPELINE_MULTIPLE_CREATE = "pipeline_multiple_create";
    @NotNull
    public static final String PIPELINE_DELETE = "pipeline_delete";
    @NotNull
    public static final String DESTINATION_CREATE = "destination_create";
    @NotNull
    public static final String SOURCE_CREATE = "source_create";
    @NotNull
    public static final String SOURCE_DELETE = "source_delete";
    @NotNull
    public static final String AUTO_CONFIG_APPLY = "auto_config_apply";
    @NotNull
    public static final String SIGNAL_CONFIG_EVENTBRIDGE_UPDATE = "signal_config_eventbridge_update";
    @NotNull
    public static final String SIGNAL_CONFIG_CAPI_PUBLISH_UPDATE = "signal_config_capi_publish_update";

    private FunnelEventName() {
    }
}

