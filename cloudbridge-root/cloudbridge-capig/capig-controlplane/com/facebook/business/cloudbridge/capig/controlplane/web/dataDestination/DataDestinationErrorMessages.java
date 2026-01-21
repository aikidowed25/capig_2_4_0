/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.dataDestination;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0013\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/dataDestination/DataDestinationErrorMessages;", "", "()V", "AUDIENCE_STORAGE_DISABLED", "", "AUTH_PARAMETER_ERROR", "CLOUD_METADATA_HEADER_NOT_ALLOWED", "CONNECTION_ERROR", "CONNECTOR_LIMIT_REACHED", "DUPLICATE_DESTINATION_TYPE", "EMPTY_NAME", "GOOGLE_BQ_PLUGIN_DISABLED", "INVALID_DESTINATION_TYPE", "INVALID_HEADER_NAME", "INVALID_HEADER_VALUE", "INVALID_URL_HTTPS", "INVALID_URL_IP", "META_CAPI_ADD_DISABLED", "META_CAPI_CONFIG_DISABLED", "META_CAPI_PLUGIN_DISABLED", "ONLY_META_DISCONNECT", "RESTRICTED_HEADER", "UNSUPPORTED_DESTINATION_TYPE", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataDestinationErrorMessages {
    @NotNull
    public static final DataDestinationErrorMessages INSTANCE = new DataDestinationErrorMessages();
    @NotNull
    public static final String EMPTY_NAME = "Cannot create data destination with empty name";
    @NotNull
    public static final String META_CAPI_PLUGIN_DISABLED = "Cannot create META_CONVERSIONS_API data destination when Meta Conversions API plugin is not enabled";
    @NotNull
    public static final String GOOGLE_BQ_PLUGIN_DISABLED = "Cannot create GOOGLE_BIGQUERY_API data destination when Google Big Query plugin is not enabled";
    @NotNull
    public static final String AUDIENCE_STORAGE_DISABLED = "Cannot create Audience Storage data destination when Audiences feature is disabled";
    @NotNull
    public static final String CONNECTOR_LIMIT_REACHED = "The pipeline already reaches the maximum number of open destination connectors, cannot create more data destination.";
    @NotNull
    public static final String DUPLICATE_DESTINATION_TYPE = "The pipeline already has a data destination with %s type.";
    @NotNull
    public static final String INVALID_URL_HTTPS = "Invalid URL: Destination endpoint must start with 'https://'.";
    @NotNull
    public static final String INVALID_URL_IP = "Invalid URL: Destination endpoint must not be a IP address.";
    @NotNull
    public static final String RESTRICTED_HEADER = "Restricted Header: Header %s is restricted.";
    @NotNull
    public static final String INVALID_HEADER_NAME = "Invalid Header: Header name %s is invalid.";
    @NotNull
    public static final String INVALID_HEADER_VALUE = "Invalid Header: Header value %s is invalid.";
    @NotNull
    public static final String AUTH_PARAMETER_ERROR = "Error in the Auth parameters";
    @NotNull
    public static final String CONNECTION_ERROR = "Error connecting Signal Gateway server with custom destination: %s";
    @NotNull
    public static final String UNSUPPORTED_DESTINATION_TYPE = "Unsupported data destination type: %s";
    @NotNull
    public static final String META_CAPI_CONFIG_DISABLED = "Cannot configure META_CONVERSIONS_API data destination when Meta Conversions API plugin is not enabled";
    @NotNull
    public static final String INVALID_DESTINATION_TYPE = "Cannot configure this data destination because it's not a META_CONVERSIONS_API data destination";
    @NotNull
    public static final String META_CAPI_ADD_DISABLED = "Cannot add META_CONVERSIONS_API data destination when Meta Conversions API plugin is disabled";
    @NotNull
    public static final String ONLY_META_DISCONNECT = "Currently only meta destinations support disconnection.";
    @NotNull
    public static final String CLOUD_METADATA_HEADER_NOT_ALLOWED = "%s is not allowed for the API key.";

    private DataDestinationErrorMessages() {
    }
}

