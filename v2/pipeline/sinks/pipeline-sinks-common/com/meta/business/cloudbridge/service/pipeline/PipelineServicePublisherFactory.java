/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.service.pipeline;

import com.facebook.business.cloudbridge.service.eventbridge.pipeline.EventsPublisher;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\bf\u0018\u0000 \b2\u00020\u0001:\u0001\bJ\u001e\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0006\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0007\u00a8\u0006\t"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PipelineServicePublisherFactory;", "", "getPublisher", "Lcom/facebook/business/cloudbridge/service/eventbridge/pipeline/EventsPublisher;", "tenantId", "", "destinationId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
public interface PipelineServicePublisherFactory {
    @NotNull
    public static final Companion Companion = com.meta.business.cloudbridge.service.pipeline.PipelineServicePublisherFactory$Companion.$$INSTANCE;
    public static final int MAX_HTTP_POOL = 30;

    @Nullable
    public Object getPublisher(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super EventsPublisher> var3);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PipelineServicePublisherFactory$Companion;", "", "()V", "MAX_HTTP_POOL", "", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        public static final int MAX_HTTP_POOL = 30;

        private Companion() {
        }

        static {
            $$INSTANCE = new Companion();
        }
    }
}

