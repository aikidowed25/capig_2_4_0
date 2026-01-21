/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.cloudflare.cloudflareclient;

import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\b\u0005\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u000e\u0010\n\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareConstants;", "", "()V", "CLOUDFLARE_OUTAGE_MESSAGE", "", "FALLBACK_DOMAIN_CREATION_FAILURE_MESSAGE", "RECORD_EXISTS_MSG", "", "getRECORD_EXISTS_MSG", "()Ljava/util/List;", "TOKEN_INVALID_MESSAGE", "ZONE_SETTINGS_PERMISSION_MESSAGE", "signals.cloudbridge.v2.libs.cb-cloudflare.jar-java17"})
public final class CloudflareConstants {
    @NotNull
    public static final CloudflareConstants INSTANCE = new CloudflareConstants();
    @NotNull
    public static final String CLOUDFLARE_OUTAGE_MESSAGE = "Could not get the status of fallback domain creation. Cloudflare might be down. Please try after some time.";
    @NotNull
    public static final String FALLBACK_DOMAIN_CREATION_FAILURE_MESSAGE = "Please make sure you have enabled Cloudflare for SaaS by following the instructions in https://developers.cloudflare.com/cloudflare-for-platforms/cloudflare-for-saas/start/enable/";
    @NotNull
    public static final String TOKEN_INVALID_MESSAGE = "Could not verify the token. Please refresh the token.";
    @NotNull
    public static final String ZONE_SETTINGS_PERMISSION_MESSAGE = "Could not get the status of encryption mode. Please make sure you have provided 'Zone -> Zone Settings -> Edit' permission to your token";
    @NotNull
    private static final List<String> RECORD_EXISTS_MSG;

    private CloudflareConstants() {
    }

    @NotNull
    public final List<String> getRECORD_EXISTS_MSG() {
        return RECORD_EXISTS_MSG;
    }

    static {
        Object[] objectArray = new String[]{"Record already exists", "An A, AAAA, or CNAME record with that host already exists"};
        RECORD_EXISTS_MSG = CollectionsKt.listOf((Object[])objectArray);
    }
}

