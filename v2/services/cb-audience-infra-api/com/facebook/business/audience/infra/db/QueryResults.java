/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra.db;

import com.facebook.business.audience.infra.db.ExecutionDetails;
import com.facebook.business.audience.infra.db.Value;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0002\b\u0004\n\u0002\u0010\u000b\n\u0002\b\u0004\n\u0002\u0010\u0002\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u0010\u0010\u0006\u001a\u00020\u00072\u0006\u0010\b\u001a\u00020\tH&J\u0010\u0010\n\u001a\u00020\u00072\u0006\u0010\u000b\u001a\u00020\fH&J\u0010\u0010\r\u001a\u00020\t2\u0006\u0010\u000e\u001a\u00020\fH&J\u000e\u0010\u000f\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H&J\u000e\u0010\u0011\u001a\b\u0012\u0004\u0012\u00020\f0\u0010H&J\b\u0010\u0012\u001a\u00020\fH&J\n\u0010\u0013\u001a\u0004\u0018\u00010\fH&J\b\u0010\u0014\u001a\u00020\u0015H&J\b\u0010\u0016\u001a\u00020\u0015H&J\u000e\u0010\u0017\u001a\u00020\u0015H\u00a6@\u00a2\u0006\u0002\u0010\u0018J\u0016\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u001b\u001a\u00020\u0000H\u00a6@\u00a2\u0006\u0002\u0010\u001cR\u0014\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0004\u0010\u0005\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/audience/infra/db/QueryResults;", "", "executionDetails", "Lcom/facebook/business/audience/infra/db/ExecutionDetails;", "getExecutionDetails", "()Lcom/facebook/business/audience/infra/db/ExecutionDetails;", "get", "Lcom/facebook/business/audience/infra/db/Value;", "index", "", "getByName", "name", "", "getColumnIndex", "columnName", "getColumnNames", "", "getColumnTypes", "getExecutionId", "getNextPageToken", "hasNextPage", "", "isEndOfPage", "next", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "outputQueryResults", "", "results", "(Lcom/facebook/business/audience/infra/db/QueryResults;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public interface QueryResults {
    @Nullable
    public ExecutionDetails getExecutionDetails();

    @NotNull
    public List<String> getColumnNames();

    @NotNull
    public List<String> getColumnTypes();

    public int getColumnIndex(@NotNull String var1);

    @NotNull
    public Value get(int var1);

    @NotNull
    public Value getByName(@NotNull String var1);

    @Nullable
    public Object next(@NotNull Continuation<? super Boolean> var1);

    @Nullable
    public Object outputQueryResults(@NotNull QueryResults var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public String getNextPageToken();

    @NotNull
    public String getExecutionId();

    public boolean isEndOfPage();

    public boolean hasNextPage();
}

