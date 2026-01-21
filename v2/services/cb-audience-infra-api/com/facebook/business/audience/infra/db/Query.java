/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.time.DurationKt
 *  kotlin.time.DurationUnit
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.db;

import kotlin.Metadata;
import kotlin.time.DurationKt;
import kotlin.time.DurationUnit;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010R\u0018\u0010\u0002\u001a\u00020\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005R\u0014\u0010\u0006\u001a\u0004\u0018\u00010\u0007X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\b\u0010\tR\u0018\u0010\n\u001a\u00020\u0003X\u00a6\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\u0006\u001a\u0004\b\u000b\u0010\u0005R\u0012\u0010\f\u001a\u00020\rX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u000f\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/audience/infra/db/Query;", "", "maxQueryTime", "Lkotlin/time/Duration;", "getMaxQueryTime-UwyO8pc", "()J", "maxResultSize", "", "getMaxResultSize", "()Ljava/lang/Integer;", "pollInterval", "getPollInterval-UwyO8pc", "query", "", "getQuery", "()Ljava/lang/String;", "Companion", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public interface Query {
    @NotNull
    public static final Companion Companion = com.facebook.business.audience.infra.db.Query$Companion.$$INSTANCE;

    @NotNull
    public String getQuery();

    public long getPollInterval-UwyO8pc();

    public long getMaxQueryTime-UwyO8pc();

    @Nullable
    public Integer getMaxResultSize();

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0005\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u0019\u0010\u0003\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\u0005\u0010\u0006R\u0014\u0010\b\u001a\u00020\tX\u0086D\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0019\u0010\f\u001a\u00020\u0004\u00f8\u0001\u0000\u00f8\u0001\u0001\u00a2\u0006\n\n\u0002\u0010\u0007\u001a\u0004\b\r\u0010\u0006\u0082\u0002\u000b\n\u0005\b\u00a1\u001e0\u0001\n\u0002\b!\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/audience/infra/db/Query$Companion;", "", "()V", "DEFAULT_MAX_QUERY_TIME", "Lkotlin/time/Duration;", "getDEFAULT_MAX_QUERY_TIME-UwyO8pc", "()J", "J", "DEFAULT_MAX_RESULT_SIZE", "", "getDEFAULT_MAX_RESULT_SIZE", "()I", "DEFAULT_POLL_INTERVAL", "getDEFAULT_POLL_INTERVAL-UwyO8pc", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        private static final long DEFAULT_POLL_INTERVAL;
        private static final long DEFAULT_MAX_QUERY_TIME;
        private static final int DEFAULT_MAX_RESULT_SIZE;

        private Companion() {
        }

        public final long getDEFAULT_POLL_INTERVAL-UwyO8pc() {
            return DEFAULT_POLL_INTERVAL;
        }

        public final long getDEFAULT_MAX_QUERY_TIME-UwyO8pc() {
            return DEFAULT_MAX_QUERY_TIME;
        }

        public final int getDEFAULT_MAX_RESULT_SIZE() {
            return DEFAULT_MAX_RESULT_SIZE;
        }

        static {
            $$INSTANCE = new Companion();
            DEFAULT_POLL_INTERVAL = DurationKt.toDuration((int)2, (DurationUnit)DurationUnit.SECONDS);
            DEFAULT_MAX_QUERY_TIME = DurationKt.toDuration((int)5, (DurationUnit)DurationUnit.MINUTES);
            DEFAULT_MAX_RESULT_SIZE = 1000;
        }
    }
}

