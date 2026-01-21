/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core;

import com.facebook.business.cloudbridge.infra.core.ClusterType;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000\u000e\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u000e\u0010\u0000\u001a\u00020\u00012\u0006\u0010\u0002\u001a\u00020\u0003\u00a8\u0006\u0004"}, d2={"isLocalCluster", "", "clusterType", "Lcom/facebook/business/cloudbridge/infra/core/ClusterType;", "signals.cloudbridge.v2.services.infra-core-api.jar-java17"})
public final class ClusterTypeUtilKt {
    public static final boolean isLocalCluster(@NotNull ClusterType clusterType) {
        Intrinsics.checkNotNullParameter((Object)((Object)clusterType), (String)"clusterType");
        return clusterType == ClusterType.CBDEV || clusterType == ClusterType.SKAFFOLD;
    }
}

