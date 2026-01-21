/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.AbstractCoroutineContextElement
 *  kotlin.coroutines.CoroutineContext
 *  kotlin.coroutines.CoroutineContext$Key
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.Intrinsics
 *  kotlinx.coroutines.CoroutineExceptionHandler
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.commons.coroutine;

import com.facebook.business.cloudbridge.commons.coroutine.LoggingCoroutineExceptionHandler;
import kotlin.Metadata;
import kotlin.coroutines.AbstractCoroutineContextElement;
import kotlin.coroutines.CoroutineContext;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Intrinsics;
import kotlinx.coroutines.CoroutineExceptionHandler;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000*\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0003\n\u0000\b\u00c6\u0002\u0018\u00002\u00020\u00012\u00020\u0002B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0003J\u0018\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\rH\u0016R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007\u00a8\u0006\u000e"}, d2={"Lcom/facebook/business/cloudbridge/commons/coroutine/LoggingCoroutineExceptionHandler;", "Lkotlin/coroutines/AbstractCoroutineContextElement;", "Lkotlinx/coroutines/CoroutineExceptionHandler;", "()V", "logger", "Lmu/KLogger;", "getLogger", "()Lmu/KLogger;", "handleException", "", "context", "Lkotlin/coroutines/CoroutineContext;", "exception", "", "signals.cloudbridge.v2.libs.common.v2-common-kotlin-coroutine.jar-java17"})
public final class LoggingCoroutineExceptionHandler
extends AbstractCoroutineContextElement
implements CoroutineExceptionHandler {
    @NotNull
    public static final LoggingCoroutineExceptionHandler INSTANCE = new LoggingCoroutineExceptionHandler();
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)logger.1.INSTANCE);

    private LoggingCoroutineExceptionHandler() {
        super((CoroutineContext.Key)CoroutineExceptionHandler.Key);
    }

    @NotNull
    public final KLogger getLogger() {
        return logger;
    }

    public void handleException(@NotNull CoroutineContext context, @NotNull Throwable exception) {
        Intrinsics.checkNotNullParameter((Object)context, (String)"context");
        Intrinsics.checkNotNullParameter((Object)exception, (String)"exception");
        logger.error(exception, (Function0)new Function0<Object>(context){
            final /* synthetic */ CoroutineContext $context;
            {
                this.$context = $context;
                super(0);
            }

            public final Object invoke() {
                return "Got uncaught exceptions in context: " + this.$context;
            }
        });
    }
}

