/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.ext.web.client.HttpResponse
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 */
package com.meta.business.cloudbridge.service.pipeline;

import io.vertx.core.buffer.Buffer;
import io.vertx.ext.web.client.HttpResponse;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001a\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u00002\u00060\u0001j\u0002`\u0002B\u0013\u0012\f\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\u0002\u0010\u0006R\u0017\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\b\u00a8\u0006\t"}, d2={"Lcom/meta/business/cloudbridge/service/pipeline/PublishFailureException;", "Ljava/lang/RuntimeException;", "Lkotlin/RuntimeException;", "response", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "(Lio/vertx/ext/web/client/HttpResponse;)V", "getResponse", "()Lio/vertx/ext/web/client/HttpResponse;", "signals.cloudbridge.v2.pipeline.sinks.pipeline-sinks-common.jar-java17"})
public final class PublishFailureException
extends RuntimeException {
    @NotNull
    private final HttpResponse<Buffer> response;

    public PublishFailureException(@NotNull HttpResponse<Buffer> response) {
        Intrinsics.checkNotNullParameter(response, (String)"response");
        this.response = response;
    }

    @NotNull
    public final HttpResponse<Buffer> getResponse() {
        return this.response;
    }
}

