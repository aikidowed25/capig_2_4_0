/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.commons.logview.LogviewLoggerResult
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.logview.logger;

import com.facebook.business.cloudbridge.commons.logview.LogviewLoggerResult;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\t\n\u0002\b\u0002\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/logview/logger/LogviewLoggerService;", "", "processLogs", "Lcom/facebook/business/cloudbridge/commons/logview/LogviewLoggerResult;", "minutesTimeFrame", "", "(JLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.services.logview-logger-api.jar-java17"})
public interface LogviewLoggerService {
    @Nullable
    public Object processLogs(long var1, @NotNull Continuation<? super LogviewLoggerResult> var3);
}

