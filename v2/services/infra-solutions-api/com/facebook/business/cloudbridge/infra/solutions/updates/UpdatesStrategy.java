/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates;

import com.facebook.business.cloudbridge.infra.solutions.updates.SolutionVersions;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0002\u0010\u000e\n\u0002\b\u0003\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004J$\u0010\u0005\u001a\u0010\u0012\u0004\u0012\u00020\u0007\u0012\u0006\u0012\u0004\u0018\u00010\b0\u00062\u0006\u0010\t\u001a\u00020\bH\u00a6@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/UpdatesStrategy;", "", "getVersions", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/SolutionVersions;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "startVersionInstallation", "Lkotlin/Pair;", "", "", "targetVersionId", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.infra-solutions-api.jar-java17"})
public interface UpdatesStrategy {
    @Nullable
    public Object getVersions(@NotNull Continuation<? super SolutionVersions> var1);

    @Nullable
    public Object startVersionInstallation(@NotNull String var1, @NotNull Continuation<? super Pair<Boolean, String>> var2);
}

