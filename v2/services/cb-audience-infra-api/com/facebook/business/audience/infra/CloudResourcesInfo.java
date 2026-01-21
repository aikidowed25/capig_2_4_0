/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.infra;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\bf\u0018\u00002\u00020\u0001J\b\u0010\u0002\u001a\u00020\u0003H&J\b\u0010\u0004\u001a\u00020\u0003H&J\b\u0010\u0005\u001a\u00020\u0003H&J\u0010\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0007\u001a\u00020\u0003H&\u00a8\u0006\b"}, d2={"Lcom/facebook/business/audience/infra/CloudResourcesInfo;", "", "getAudienceDeliveryStreamName", "", "getDatabaseLocation", "getDatabaseName", "getTableLocation", "tableName", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public interface CloudResourcesInfo {
    @NotNull
    public String getAudienceDeliveryStreamName();

    @NotNull
    public String getDatabaseName();

    @NotNull
    public String getDatabaseLocation();

    @NotNull
    public String getTableLocation(@NotNull String var1);
}

