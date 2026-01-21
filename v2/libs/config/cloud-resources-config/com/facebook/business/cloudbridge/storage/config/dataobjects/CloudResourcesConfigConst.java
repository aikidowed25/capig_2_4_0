/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/CloudResourcesConfigConst;", "", "()V", "DEFAULT_DATA_MGMT_QUERY_PER_HOUR", "", "DEFAULT_IMAGE_TAG", "", "signals.cloudbridge.v2.libs.config.cloud-resources-config.jar-java17"})
public final class CloudResourcesConfigConst {
    @NotNull
    public static final CloudResourcesConfigConst INSTANCE = new CloudResourcesConfigConst();
    @NotNull
    public static final String DEFAULT_IMAGE_TAG = "latest";
    public static final int DEFAULT_DATA_MGMT_QUERY_PER_HOUR = 6;

    private CloudResourcesConfigConst() {
    }
}

