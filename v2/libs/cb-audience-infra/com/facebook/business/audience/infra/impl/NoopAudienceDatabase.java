/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.AudienceDatabase
 *  com.facebook.business.audience.infra.db.Connection
 *  com.facebook.business.audience.infra.db.DbException
 *  com.facebook.business.cloudbridge.infra.core.ClusterMetadata
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.impl;

import com.facebook.business.audience.infra.AudienceDatabase;
import com.facebook.business.audience.infra.db.Connection;
import com.facebook.business.audience.infra.db.DbException;
import com.facebook.business.cloudbridge.infra.core.ClusterMetadata;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u000e\u0010\b\u001a\u00020\tH\u0096@\u00a2\u0006\u0002\u0010\u0007R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\n"}, d2={"Lcom/facebook/business/audience/infra/impl/NoopAudienceDatabase;", "Lcom/facebook/business/audience/infra/AudienceDatabase;", "clusterMetadata", "Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;", "(Lcom/facebook/business/cloudbridge/infra/core/ClusterMetadata;)V", "connect", "Lcom/facebook/business/audience/infra/db/Connection;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasDatabase", "", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class NoopAudienceDatabase
implements AudienceDatabase {
    @NotNull
    private final ClusterMetadata clusterMetadata;

    @Inject
    public NoopAudienceDatabase(@NotNull ClusterMetadata clusterMetadata) {
        Intrinsics.checkNotNullParameter((Object)clusterMetadata, (String)"clusterMetadata");
        this.clusterMetadata = clusterMetadata;
    }

    @Nullable
    public Object connect(@NotNull Continuation<? super Connection> $completion) {
        throw new DbException("AudienceDatabase is not supported in " + this.clusterMetadata.getClusterType(), null, 2, null);
    }

    @Nullable
    public Object hasDatabase(@NotNull Continuation<? super Boolean> $completion) {
        return Boxing.boxBoolean((boolean)false);
    }
}

