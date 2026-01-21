/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.openbridge.CreateOBModel;
import com.facebook.business.cloudbridge.openbridge.UpdateOBModel;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\u00032\u0006\u0010\b\u001a\u00020\tH\u00a6@\u00a2\u0006\u0002\u0010\n\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClientDomainService;", "", "createOB", "", "createOBModel", "Lcom/facebook/business/cloudbridge/openbridge/CreateOBModel;", "(Lcom/facebook/business/cloudbridge/openbridge/CreateOBModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOB", "updateOBModel", "Lcom/facebook/business/cloudbridge/openbridge/UpdateOBModel;", "(Lcom/facebook/business/cloudbridge/openbridge/UpdateOBModel;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
public interface OpenBridgeClientDomainService {
    @Nullable
    public Object updateOB(@NotNull UpdateOBModel var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object createOB(@NotNull CreateOBModel var1, @NotNull Continuation<? super Boolean> var2);
}

