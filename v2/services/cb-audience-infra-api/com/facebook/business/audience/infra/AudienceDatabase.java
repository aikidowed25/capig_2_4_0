/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.infra;

import com.facebook.business.audience.infra.db.Connection;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J\u000e\u0010\u0005\u001a\u00020\u0006H\u00a6@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/audience/infra/AudienceDatabase;", "", "connect", "Lcom/facebook/business/audience/infra/db/Connection;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "hasDatabase", "", "signals.cloudbridge.v2.services.cb-audience-infra-api.jar-java17"})
public interface AudienceDatabase {
    @Nullable
    public Object connect(@NotNull Continuation<? super Connection> var1);

    @Nullable
    public Object hasDatabase(@NotNull Continuation<? super Boolean> var1);
}

