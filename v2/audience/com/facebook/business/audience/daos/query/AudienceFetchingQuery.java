/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.audience.infra.utils.TimestampUtilsKt
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.audience.daos.query;

import com.facebook.business.audience.infra.utils.TimestampUtilsKt;
import java.time.Instant;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\b\u00c6\u0002\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007J\u001e\u0010\t\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\u0007\u00a8\u0006\n"}, d2={"Lcom/facebook/business/audience/daos/query/AudienceFetchingQuery;", "", "()V", "getAllAudienceRecordQuery", "", "ruleId", "startTimestamp", "Ljava/time/Instant;", "endTimestamp", "getAudienceRecordDeltaQuery", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceFetchingQuery {
    @NotNull
    public static final AudienceFetchingQuery INSTANCE = new AudienceFetchingQuery();

    private AudienceFetchingQuery() {
    }

    @NotNull
    public final String getAllAudienceRecordQuery(@NotNull String ruleId, @NotNull Instant startTimestamp, @NotNull Instant endTimestamp) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)startTimestamp, (String)"startTimestamp");
        Intrinsics.checkNotNullParameter((Object)endTimestamp, (String)"endTimestamp");
        return StringsKt.trimIndent((String)("\n             SELECT *\n             FROM audience_snapshot\n             WHERE\n             rule_id = '" + ruleId + "' AND last_updated > " + TimestampUtilsKt.getMicroseconds((Instant)startTimestamp) + " AND last_updated <= " + TimestampUtilsKt.getMicroseconds((Instant)endTimestamp) + "\n             order by last_updated desc\n           "));
    }

    @NotNull
    public final String getAudienceRecordDeltaQuery(@NotNull String ruleId, @NotNull Instant startTimestamp, @NotNull Instant endTimestamp) {
        Intrinsics.checkNotNullParameter((Object)ruleId, (String)"ruleId");
        Intrinsics.checkNotNullParameter((Object)startTimestamp, (String)"startTimestamp");
        Intrinsics.checkNotNullParameter((Object)endTimestamp, (String)"endTimestamp");
        return StringsKt.trimIndent((String)("\n             SELECT *\n             FROM audience_delta\n             WHERE\n             rule_id = '" + ruleId + "' AND created_on > " + TimestampUtilsKt.getMicroseconds((Instant)startTimestamp) + " AND created_on <= " + TimestampUtilsKt.getMicroseconds((Instant)endTimestamp) + "\n             order by created_on desc\n           "));
    }
}

