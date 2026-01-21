/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.controlplane.account.headless;

import com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u0010\n\u0000\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0000\u001a\u0010\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001*\u00020\u0003\u00a8\u0006\u0004"}, d2={"getDefaultRoles", "", "", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public final class HeadlessClientManagementServiceKt {
    @NotNull
    public static final List<String> getDefaultRoles(@NotNull HeadlessClientManagementService $this$getDefaultRoles) {
        Intrinsics.checkNotNullParameter((Object)$this$getDefaultRoles, (String)"<this>");
        return CollectionsKt.listOf((Object)"cloudbridge-headless");
    }
}

