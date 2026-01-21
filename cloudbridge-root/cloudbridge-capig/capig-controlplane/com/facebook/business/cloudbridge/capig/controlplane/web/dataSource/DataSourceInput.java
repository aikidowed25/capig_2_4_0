/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.capig.controlplane.web.dataSource;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0015\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0016\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0017\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/web/dataSource/DataSourceInput;", "", "()V", "AAM_FIELDS", "", "API_KEY_AUTH", "APP_ID", "APP_SECRET", "AUTHENTICATION_TYPE", "CONFIG", "CUSTOM_INTEGRITY_SCRIPT", "DATASOURCE_ID", "IS_AAM_ENABLED", "IS_ACTIVE", "IS_AUTOMATIC_FORK_ENABLED", "IS_FIRST_PARTY_COOKIE_ENABLED", "IS_HASHED_PII_ENABLED", "KEYWORD_LIST", "META_PIXEL_ID", "PIXEL_ID", "TEMPLATE", "TENANT_ID", "VERIFY_TOKEN", "WEBHOOK_NAME", "WEBHOOK_URL", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class DataSourceInput {
    @NotNull
    public static final DataSourceInput INSTANCE = new DataSourceInput();
    @NotNull
    public static final String PIXEL_ID = "pixelId";
    @NotNull
    public static final String META_PIXEL_ID = "metaPixelId";
    @NotNull
    public static final String TENANT_ID = "tenantId";
    @NotNull
    public static final String CONFIG = "config";
    @NotNull
    public static final String IS_AAM_ENABLED = "enableAam";
    @NotNull
    public static final String AAM_FIELDS = "aamFields";
    @NotNull
    public static final String IS_FIRST_PARTY_COOKIE_ENABLED = "enableFirstPartyCookie";
    @NotNull
    public static final String IS_AUTOMATIC_FORK_ENABLED = "enableAutomaticForkMetaPixelEvent";
    @NotNull
    public static final String IS_HASHED_PII_ENABLED = "enableContactDataHash";
    @NotNull
    public static final String CUSTOM_INTEGRITY_SCRIPT = "customIntegrityScript";
    @NotNull
    public static final String DATASOURCE_ID = "dataSourceId";
    @NotNull
    public static final String VERIFY_TOKEN = "verifyToken";
    @NotNull
    public static final String APP_SECRET = "appSecret";
    @NotNull
    public static final String APP_ID = "appId";
    @NotNull
    public static final String KEYWORD_LIST = "keywordList";
    @NotNull
    public static final String WEBHOOK_NAME = "webhookName";
    @NotNull
    public static final String WEBHOOK_URL = "webhookUrl";
    @NotNull
    public static final String IS_ACTIVE = "isActive";
    @NotNull
    public static final String TEMPLATE = "template";
    @NotNull
    public static final String AUTHENTICATION_TYPE = "authenticationType";
    @NotNull
    public static final String API_KEY_AUTH = "apiKeyAuth";

    private DataSourceInput() {
    }
}

