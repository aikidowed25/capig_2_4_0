/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.constants;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000$\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\t\n\u0002\b\b\n\u0002\u0010\b\n\u0002\b\u000e\b\u00c6\u0002\u0018\u00002\u00020\u0001:\u0002\u001d\u001eB\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0011X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/commons/constants/Constants;", "", "()V", "AHSDK_USER_AGENT", "", "CLOUDBRIDGE_BACKUP_FILE_NAME", "CLOUDBRIDGE_RESTORE_KEY_FILE_NAME", "CUSTOM_CONNECTOR_DEFAULT_TIMEOUT", "", "DEFAULT_PRIVATE_CAPI_DESTINATION_ID", "DEFAULT_PRIVATE_CAPI_PIPELINE_ID", "DEFAULT_TENANT_NAME", "DYNAMODB_CHANGELOG_TABLE_NAME_PREFIX", "DYNAMODB_CONFIG_TABLE_NAME_PREFIX", "EVENT_FILTER_PROCESSOR_CONFIG_NAME", "GOOGLE_BIGQUERY_PLUGIN", "MAX_HEADER_SIZE", "", "META_CAPI_PLUGIN", "META_DFCA_PLUGIN", "META_GRAPH_API_APP_ID", "META_GRAPH_API_BASE_URL", "META_GRAPH_API_CLIENT_TOKEN", "META_GRAPH_API_VERSION", "PARTNER_INTEGRATION_PLUGIN", "PASSWORD_WRONG_MESSAGE", "SYSTEM_TENANT_FOR_PIXEL_AGNOSTIC_PIPELINE", "TIMESTREAM_DB_NAME_PREFIX", "TIMESTREAM_TABLE_NAME_PREFIX", "EventNames", "WorkerPools", "signals.cloudbridge.v2.libs.common.v2-common-constants.jar-java17"})
public final class Constants {
    @NotNull
    public static final Constants INSTANCE = new Constants();
    @NotNull
    public static final String DEFAULT_TENANT_NAME = "Bootstrap Tenant";
    public static final int MAX_HEADER_SIZE = 16384;
    @NotNull
    public static final String AHSDK_USER_AGENT = "AHiOSSDK";
    @NotNull
    public static final String DYNAMODB_CONFIG_TABLE_NAME_PREFIX = "config_table_";
    @NotNull
    public static final String DYNAMODB_CHANGELOG_TABLE_NAME_PREFIX = "changelog_table_";
    @NotNull
    public static final String TIMESTREAM_TABLE_NAME_PREFIX = "metrics_table_";
    @NotNull
    public static final String TIMESTREAM_DB_NAME_PREFIX = "metrics_db_";
    @NotNull
    public static final String META_GRAPH_API_BASE_URL = "https://graph.facebook.com/";
    @NotNull
    public static final String META_GRAPH_API_VERSION = "v21.0";
    @NotNull
    public static final String META_GRAPH_API_CLIENT_TOKEN = "533664028219413|d8ab15d291ab172ae52b2f3519c74703";
    @NotNull
    public static final String META_GRAPH_API_APP_ID = "533664028219413";
    @NotNull
    public static final String EVENT_FILTER_PROCESSOR_CONFIG_NAME = "P-PipelineServiceEventFilterProcessor";
    @NotNull
    public static final String META_CAPI_PLUGIN = "META_CAPI_PLUGIN";
    @NotNull
    public static final String META_DFCA_PLUGIN = "META_DFCA_PLUGIN";
    @NotNull
    public static final String PARTNER_INTEGRATION_PLUGIN = "PARTNER_INTEGRATION_PLUGIN";
    @NotNull
    public static final String GOOGLE_BIGQUERY_PLUGIN = "GOOGLE_BIGQUERY_PLUGIN";
    @NotNull
    public static final String PASSWORD_WRONG_MESSAGE = "The email or password you entered was incorrect. Please try again.";
    public static final long CUSTOM_CONNECTOR_DEFAULT_TIMEOUT = 5000L;
    @NotNull
    public static final String SYSTEM_TENANT_FOR_PIXEL_AGNOSTIC_PIPELINE = "DefaultSystemTenant";
    @NotNull
    public static final String DEFAULT_PRIVATE_CAPI_PIPELINE_ID = "DefaultPrivateCAPIPipelineID";
    @NotNull
    public static final String DEFAULT_PRIVATE_CAPI_DESTINATION_ID = "DefaultPrivateCAPIDestinationID";
    @NotNull
    public static final String CLOUDBRIDGE_BACKUP_FILE_NAME = "capig-backup";
    @NotNull
    public static final String CLOUDBRIDGE_RESTORE_KEY_FILE_NAME = "capig-restore-key";

    private Constants() {
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/commons/constants/Constants$EventNames;", "", "()V", "INPUT_DATA", "", "MICRODATA", "SUBSCRIBED_BUTTON_CLICK", "signals.cloudbridge.v2.libs.common.v2-common-constants.jar-java17"})
    public static final class EventNames {
        @NotNull
        public static final EventNames INSTANCE = new EventNames();
        @NotNull
        public static final String SUBSCRIBED_BUTTON_CLICK = "SubscribedButtonClick";
        @NotNull
        public static final String MICRODATA = "Microdata";
        @NotNull
        public static final String INPUT_DATA = "InputData";

        private EventNames() {
        }
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/commons/constants/Constants$WorkerPools;", "", "()V", "PIPELINE_WORKER_POOL", "", "signals.cloudbridge.v2.libs.common.v2-common-constants.jar-java17"})
    public static final class WorkerPools {
        @NotNull
        public static final WorkerPools INSTANCE = new WorkerPools();
        @NotNull
        public static final String PIPELINE_WORKER_POOL = "pipeline_workers";

        private WorkerPools() {
        }
    }
}

