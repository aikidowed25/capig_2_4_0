/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.utils;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u000f\n\u0002\u0010\t\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0014X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/utils/Constants;", "", "()V", "APP_CRASH_MINIDUMP", "", "APP_CRASH_MINIDUMP_WITH_VERSION", "APP_CRASH_SHIELD", "APP_CRASH_SHIELD_WITH_VERSION", "APP_EVENTS_DEFERRAL_LINK", "APP_EVENTS_INGRESS_PATH", "APP_EVENTS_INGRESS_PATH_WITH_VERSION", "CAPI_EVENTS_INGRESS_PATH", "DATASOURCE_ID_MISSING_ERROR", "DATA_SOURCE_ID_REQ_CTX_KEY", "DATA_SOURCE_TYPE_ERROR", "IP_ADDRESS_MISSING_ERROR", "META_DEFERRAL_LINK_PATH", "NO_META_DESTINATION_ERROR", "PIPELINE_ERROR", "RETRY_INTERVAL", "", "TENANT_ID_ERROR", "signals.cloudbridge.v2.pipeline.sources.capi-event-source.jar-java17"})
public final class Constants {
    @NotNull
    public static final Constants INSTANCE = new Constants();
    @NotNull
    public static final String CAPI_EVENTS_INGRESS_PATH = "/capi/:dataset_id/events";
    @NotNull
    public static final String APP_EVENTS_INGRESS_PATH = "/ds/app/events";
    @NotNull
    public static final String APP_CRASH_SHIELD = "/ds/app/instrument";
    @NotNull
    public static final String APP_CRASH_MINIDUMP = "/ds/app/minidump";
    @NotNull
    public static final String APP_EVENTS_DEFERRAL_LINK = "/ds/app/deferral_link";
    @NotNull
    public static final String APP_EVENTS_INGRESS_PATH_WITH_VERSION = "/ds/app/events/:version";
    @NotNull
    public static final String APP_CRASH_SHIELD_WITH_VERSION = "/ds/app/instrument/:version";
    @NotNull
    public static final String APP_CRASH_MINIDUMP_WITH_VERSION = "/ds/app/minidump/:version";
    @NotNull
    public static final String META_DEFERRAL_LINK_PATH = "sgw_install_deferral_link";
    @NotNull
    public static final String IP_ADDRESS_MISSING_ERROR = "Unable to extract IP address.";
    @NotNull
    public static final String DATASOURCE_ID_MISSING_ERROR = "Datasource Id parameter is missing.";
    @NotNull
    public static final String TENANT_ID_ERROR = "No tenant is associated with this datasource id.";
    @NotNull
    public static final String PIPELINE_ERROR = "Please make sure there is a SGW pipeline associated with this datasource id.";
    @NotNull
    public static final String NO_META_DESTINATION_ERROR = "The pipeline associted with this datasource id has no Meta destination.";
    @NotNull
    public static final String DATA_SOURCE_TYPE_ERROR = "Data Source must be of SDK type.";
    public static final long RETRY_INTERVAL = 1000L;
    @NotNull
    public static final String DATA_SOURCE_ID_REQ_CTX_KEY = "cb-data-source-id";

    private Constants() {
    }
}

