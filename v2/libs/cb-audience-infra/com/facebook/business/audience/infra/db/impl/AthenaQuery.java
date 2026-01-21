/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.db.Query
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.infra.db.impl;

import com.facebook.business.audience.infra.db.Query;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\n\u0018\u00002\u00020\u0001B%\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\u0006\u0010\u0007\u001a\u00020\b\u00a2\u0006\u0002\u0010\tR\u001c\u0010\u0006\u001a\u00020\u0005X\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\n\u0010\u000bR\u0014\u0010\u0007\u001a\u00020\bX\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u001c\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\f\u001a\u0004\b\u000f\u0010\u000bR\u0014\u0010\u0002\u001a\u00020\u0003X\u0096\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaQuery;", "Lcom/facebook/business/audience/infra/db/Query;", "query", "", "pollInterval", "Lkotlin/time/Duration;", "maxQueryTime", "maxResultSize", "", "(Ljava/lang/String;JJILkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMaxQueryTime-UwyO8pc", "()J", "J", "getMaxResultSize", "()Ljava/lang/Integer;", "getPollInterval-UwyO8pc", "getQuery", "()Ljava/lang/String;", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class AthenaQuery
implements Query {
    @NotNull
    private final String query;
    private final long pollInterval;
    private final long maxQueryTime;
    private final int maxResultSize;

    private AthenaQuery(String query, long pollInterval, long maxQueryTime, int maxResultSize) {
        Intrinsics.checkNotNullParameter((Object)query, (String)"query");
        this.query = query;
        this.pollInterval = pollInterval;
        this.maxQueryTime = maxQueryTime;
        this.maxResultSize = maxResultSize;
    }

    @NotNull
    public String getQuery() {
        return this.query;
    }

    public long getPollInterval-UwyO8pc() {
        return this.pollInterval;
    }

    public long getMaxQueryTime-UwyO8pc() {
        return this.maxQueryTime;
    }

    @NotNull
    public Integer getMaxResultSize() {
        return this.maxResultSize;
    }

    public /* synthetic */ AthenaQuery(String query, long pollInterval, long maxQueryTime, int maxResultSize, DefaultConstructorMarker $constructor_marker) {
        this(query, pollInterval, maxQueryTime, maxResultSize);
    }
}

