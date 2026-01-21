/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account;

import kotlin.Metadata;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0014\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0006"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/ControlPlaneURLPaths;", "", "()V", "ACCOUNT_ROOT_URL", "", "HUB_ROOT_URL", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class ControlPlaneURLPaths {
    @NotNull
    public static final ControlPlaneURLPaths INSTANCE = new ControlPlaneURLPaths();
    @NotNull
    public static final String ACCOUNT_ROOT_URL = "/auth";
    @NotNull
    public static final String HUB_ROOT_URL = "/hub";

    private ControlPlaneURLPaths() {
    }
}

