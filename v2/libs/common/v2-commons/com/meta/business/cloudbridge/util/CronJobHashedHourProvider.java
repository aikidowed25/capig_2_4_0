/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.meta.business.cloudbridge.util;

import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import java.util.concurrent.atomic.AtomicInteger;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u0006\u0010\u000b\u001a\u00020\bR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\f"}, d2={"Lcom/meta/business/cloudbridge/util/CronJobHashedHourProvider;", "", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "getClusterMetadata", "()Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "instanceHash", "", "offset", "Ljava/util/concurrent/atomic/AtomicInteger;", "getNextHashedHour", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class CronJobHashedHourProvider {
    @NotNull
    private final ClusterMetadata clusterMetadata;
    @NotNull
    private AtomicInteger offset;
    private final int instanceHash;

    @Inject
    public CronJobHashedHourProvider(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.clusterMetadata = clusterMetadata;
        this.offset = new AtomicInteger(0);
        this.instanceHash = this.clusterMetadata.getInstanceId().hashCode();
    }

    @NotNull
    public final ClusterMetadata getClusterMetadata() {
        return this.clusterMetadata;
    }

    public final int getNextHashedHour() {
        int currentOffset = this.offset.getAndIncrement();
        int n = this.instanceHash + currentOffset;
        int n2 = 24;
        int n3 = n % n2;
        return n3 + (n2 & ((n3 ^ n2) & (n3 | -n3)) >> 31);
    }
}

