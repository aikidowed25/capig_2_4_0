/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.db;

import com.facebook.business.audience.infra.db.Query;
import com.facebook.business.audience.infra.db.QueryResults;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Illegal identifiers - consider using --renameillegalidents true
 */
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00008\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\r\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J.\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\t2\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\t2\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00a6@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u000f2\u0006\u0010\u0010\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\u0011J6\u0010\u0012\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\t2\u0006\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0016\u0010\u0017J0\u0010\u0018\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u0019\u0010\u001aJ8\u0010\u001b\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u00142\b\b\u0002\u0010\u001c\u001a\u00020\fH&\u00f8\u0001\u0000\u00a2\u0006\u0004\b\u001d\u0010\u001eJ0\u0010\u001f\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0010\u001a\u00020\t2\b\b\u0002\u0010\u0013\u001a\u00020\u00142\b\b\u0002\u0010\u0015\u001a\u00020\u0014H&\u00f8\u0001\u0000\u00a2\u0006\u0004\b \u0010\u001a\u0082\u0002\u0007\n\u0005\b\u00a1\u001e0\u0001\u00a8\u0006!"}, d2={"Lcom/facebook/business/audience/infra/db/Connection;", "Ljava/lang/AutoCloseable;", "executeQuery", "Lcom/facebook/business/audience/infra/db/QueryResults;", "query", "Lcom/facebook/business/audience/infra/db/Query;", "(Lcom/facebook/business/audience/infra/db/Query;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getQueryResult", "executionId", "", "pageToken", "pageSize", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasTable", "", "tableName", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "newCreateTableQuery", "pollInterval", "Lkotlin/time/Duration;", "maxQueryTime", "newCreateTableQuery-VTINZ0E", "(Ljava/lang/String;Ljava/lang/String;JJ)Lcom/facebook/business/audience/infra/db/Query;", "newOptimizeTableQuery", "newOptimizeTableQuery-5qebJ5I", "(Ljava/lang/String;JJ)Lcom/facebook/business/audience/infra/db/Query;", "newQuery", "maxResultSize", "newQuery-vLdBGDU", "(Ljava/lang/String;JJI)Lcom/facebook/business/audience/infra/db/Query;", "newVacuumTableQuery", "newVacuumTableQuery-5qebJ5I", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public interface Connection
extends AutoCloseable {
    @NotNull
    public Query newQuery-vLdBGDU(@NotNull String var1, long var2, long var4, int var6);

    @NotNull
    public Query newCreateTableQuery-VTINZ0E(@NotNull String var1, @NotNull String var2, long var3, long var5);

    @Nullable
    public Query newOptimizeTableQuery-5qebJ5I(@NotNull String var1, long var2, long var4);

    @Nullable
    public Query newVacuumTableQuery-5qebJ5I(@NotNull String var1, long var2, long var4);

    @Nullable
    public Object executeQuery(@NotNull Query var1, @NotNull Continuation<? super QueryResults> var2);

    @Nullable
    public Object getQueryResult(@NotNull String var1, @Nullable String var2, @Nullable Integer var3, @NotNull Continuation<? super QueryResults> var4);

    @Nullable
    public Object hasTable(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    /*
     * Illegal identifiers - consider using --renameillegalidents true
     */
    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Query newQuery-vLdBGDU$default(Connection connection, String string, long l, long l2, int n, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newQuery-vLdBGDU");
            }
            if ((n2 & 2) != 0) {
                l = Query.Companion.getDEFAULT_POLL_INTERVAL-UwyO8pc();
            }
            if ((n2 & 4) != 0) {
                l2 = Query.Companion.getDEFAULT_MAX_QUERY_TIME-UwyO8pc();
            }
            if ((n2 & 8) != 0) {
                n = Query.Companion.getDEFAULT_MAX_RESULT_SIZE();
            }
            return connection.newQuery-vLdBGDU(string, l, l2, n);
        }

        public static /* synthetic */ Query newCreateTableQuery-VTINZ0E$default(Connection connection, String string, String string2, long l, long l2, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newCreateTableQuery-VTINZ0E");
            }
            if ((n & 4) != 0) {
                l = Query.Companion.getDEFAULT_POLL_INTERVAL-UwyO8pc();
            }
            if ((n & 8) != 0) {
                l2 = Query.Companion.getDEFAULT_MAX_QUERY_TIME-UwyO8pc();
            }
            return connection.newCreateTableQuery-VTINZ0E(string, string2, l, l2);
        }

        public static /* synthetic */ Query newOptimizeTableQuery-5qebJ5I$default(Connection connection, String string, long l, long l2, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newOptimizeTableQuery-5qebJ5I");
            }
            if ((n & 2) != 0) {
                l = Query.Companion.getDEFAULT_POLL_INTERVAL-UwyO8pc();
            }
            if ((n & 4) != 0) {
                l2 = Query.Companion.getDEFAULT_MAX_QUERY_TIME-UwyO8pc();
            }
            return connection.newOptimizeTableQuery-5qebJ5I(string, l, l2);
        }

        public static /* synthetic */ Query newVacuumTableQuery-5qebJ5I$default(Connection connection, String string, long l, long l2, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: newVacuumTableQuery-5qebJ5I");
            }
            if ((n & 2) != 0) {
                l = Query.Companion.getDEFAULT_POLL_INTERVAL-UwyO8pc();
            }
            if ((n & 4) != 0) {
                l2 = Query.Companion.getDEFAULT_MAX_QUERY_TIME-UwyO8pc();
            }
            return connection.newVacuumTableQuery-5qebJ5I(string, l, l2);
        }

        public static /* synthetic */ Object getQueryResult$default(Connection connection, String string, String string2, Integer n, Continuation continuation, int n2, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getQueryResult");
            }
            if ((n2 & 2) != 0) {
                string2 = null;
            }
            if ((n2 & 4) != 0) {
                n = Query.Companion.getDEFAULT_MAX_RESULT_SIZE();
            }
            return connection.getQueryResult(string, string2, n, (Continuation<? super QueryResults>)continuation);
        }
    }
}

