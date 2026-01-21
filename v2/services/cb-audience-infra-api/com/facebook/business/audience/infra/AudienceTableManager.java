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
package com.facebook.business.audience.infra;

import com.facebook.business.audience.infra.TableVersion;
import com.facebook.business.audience.infra.db.Table;
import java.util.List;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010\b\n\u0000\n\u0002\u0018\u0002\n\u0000\bf\u0018\u00002\u00020\u0001J\u001c\u0010\u0002\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u00a6@\u00a2\u0006\u0002\u0010\fJ\u001c\u0010\r\u001a\u00020\u00032\f\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0007J\u001c\u0010\u000e\u001a\u00020\u000f2\f\u0010\u0010\u001a\b\u0012\u0004\u0012\u00020\u00110\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/audience/infra/AudienceTableManager;", "", "createAudienceTables", "", "tables", "", "Lcom/facebook/business/audience/infra/db/Table;", "(Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasTable", "", "tableName", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "optimizeAudienceTables", "updateTableVersion", "", "versions", "Lcom/facebook/business/audience/infra/TableVersion;", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public interface AudienceTableManager {
    @Nullable
    public Object createAudienceTables(@NotNull List<Table> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object optimizeAudienceTables(@NotNull List<Table> var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object hasTable(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object updateTableVersion(@NotNull List<TableVersion> var1, @NotNull Continuation<? super Integer> var2);
}

