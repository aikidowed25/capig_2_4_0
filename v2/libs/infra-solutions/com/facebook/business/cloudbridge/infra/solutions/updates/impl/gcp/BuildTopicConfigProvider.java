/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp;

import com.facebook.business.cloudbridge.infra.solutions.updates.impl.gcp.BuildTopicConfig;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u000e\u0010\u0002\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfigProvider;", "", "get", "Lcom/facebook/business/cloudbridge/infra/solutions/updates/impl/gcp/BuildTopicConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.infra-solutions.jar-java17"})
public interface BuildTopicConfigProvider {
    @Nullable
    public Object get(@NotNull Continuation<? super BuildTopicConfig> var1);
}

