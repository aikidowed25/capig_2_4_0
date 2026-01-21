/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.solutions.updates;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\tX\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/Constants;", "", "()V", "DEFAULT_VERSION_NUMBER", "", "FEATURE_FLAG_AUTOMATIC_UPDATE_BLOCK_ENABLED", "FEATURE_FLAG_FORCE_LOCAL_EXECUTOR", "FEATURE_SET_AUTOMATIC_UPDATE", "MAX_ROLLOUT_BUCKET_INDEX", "", "MIN_ROLLOUT_BUCKET_INDEX", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public final class Constants {
    @NotNull
    public static final Constants INSTANCE = new Constants();
    @NotNull
    public static final String DEFAULT_VERSION_NUMBER = "v0.3.0";
    public static final int MIN_ROLLOUT_BUCKET_INDEX = 1;
    public static final int MAX_ROLLOUT_BUCKET_INDEX = 10;
    @NotNull
    public static final String FEATURE_SET_AUTOMATIC_UPDATE = "automatic_update";
    @NotNull
    public static final String FEATURE_FLAG_AUTOMATIC_UPDATE_BLOCK_ENABLED = "automatic_update_block_enabled";
    @NotNull
    public static final String FEATURE_FLAG_FORCE_LOCAL_EXECUTOR = "force_local_executor_enabled";

    private Constants() {
    }
}

