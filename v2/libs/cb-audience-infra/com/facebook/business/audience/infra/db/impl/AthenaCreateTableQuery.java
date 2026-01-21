/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.db.Query
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.db.impl;

import com.facebook.business.audience.infra.db.Query;
import com.facebook.business.audience.infra.impl.AWSCloudResourcesInfo;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\r\u0018\u00002\u00020\u0001B9\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0005\u0012\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\u0006\u0010\t\u001a\u00020\u0003\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\b\u0010\u0017\u001a\u00020\u0003H\u0002R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001c\u0010\u0006\u001a\u00020\u0005X\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\r\u0010\u000eR\u0018\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0096\u0004\u00a2\u0006\n\n\u0002\u0010\u0012\u001a\u0004\b\u0010\u0010\u0011R\u001c\u0010\u0004\u001a\u00020\u0005X\u0096\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\u000f\u001a\u0004\b\u0013\u0010\u000eR\u0014\u0010\u0014\u001a\u00020\u00038VX\u0096\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0015\u0010\u0016R\u000e\u0010\t\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0018"}, d2={"Lcom/facebook/business/audience/infra/db/impl/AthenaCreateTableQuery;", "Lcom/facebook/business/audience/infra/db/Query;", "_query", "", "pollInterval", "Lkotlin/time/Duration;", "maxQueryTime", "maxResultSize", "", "tableName", "cloudResourcesInfo", "Lcom/facebook/business/audience/infra/impl/AWSCloudResourcesInfo;", "(Ljava/lang/String;JJLjava/lang/Integer;Ljava/lang/String;Lcom/facebook/business/audience/infra/impl/AWSCloudResourcesInfo;Lkotlin/jvm/internal/DefaultConstructorMarker;)V", "getMaxQueryTime-UwyO8pc", "()J", "J", "getMaxResultSize", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getPollInterval-UwyO8pc", "query", "getQuery", "()Ljava/lang/String;", "genQuery", "signals.cloudbridge.v2.libs.cb-audience-infra.jar-java17"})
public final class AthenaCreateTableQuery
implements Query {
    @NotNull
    private final String _query;
    private final long pollInterval;
    private final long maxQueryTime;
    @Nullable
    private final Integer maxResultSize;
    @NotNull
    private final String tableName;
    @NotNull
    private final AWSCloudResourcesInfo cloudResourcesInfo;

    private AthenaCreateTableQuery(String _query, long pollInterval, long maxQueryTime, Integer maxResultSize, String tableName, AWSCloudResourcesInfo cloudResourcesInfo) {
        Intrinsics.checkNotNullParameter((Object)_query, (String)"_query");
        Intrinsics.checkNotNullParameter((Object)tableName, (String)"tableName");
        Intrinsics.checkNotNullParameter((Object)cloudResourcesInfo, (String)"cloudResourcesInfo");
        this._query = _query;
        this.pollInterval = pollInterval;
        this.maxQueryTime = maxQueryTime;
        this.maxResultSize = maxResultSize;
        this.tableName = tableName;
        this.cloudResourcesInfo = cloudResourcesInfo;
    }

    public /* synthetic */ AthenaCreateTableQuery(String string, long l, long l2, Integer n, String string2, AWSCloudResourcesInfo aWSCloudResourcesInfo, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 8) != 0) {
            n = 0;
        }
        this(string, l, l2, n, string2, aWSCloudResourcesInfo, null);
    }

    public long getPollInterval-UwyO8pc() {
        return this.pollInterval;
    }

    public long getMaxQueryTime-UwyO8pc() {
        return this.maxQueryTime;
    }

    @Nullable
    public Integer getMaxResultSize() {
        return this.maxResultSize;
    }

    private final String genQuery() {
        return StringsKt.trimIndent((String)("\n               " + this._query + "\n               LOCATION '" + this.cloudResourcesInfo.getTableLocation(this.tableName) + "'\n               TBLPROPERTIES (\n                 'table_type'='ICEBERG',\n                 'format'='parquet',\n                 'vacuum_max_snapshot_age_seconds'='43200',\n                 'vacuum_max_metadata_files_to_keep'='10'\n               )\n           "));
    }

    @NotNull
    public String getQuery() {
        return this.genQuery();
    }

    public /* synthetic */ AthenaCreateTableQuery(String _query, long pollInterval, long maxQueryTime, Integer maxResultSize, String tableName, AWSCloudResourcesInfo cloudResourcesInfo, DefaultConstructorMarker $constructor_marker) {
        this(_query, pollInterval, maxQueryTime, maxResultSize, tableName, cloudResourcesInfo);
    }
}

