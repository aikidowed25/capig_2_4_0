/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.netty.handler.codec.http.HttpStatusClass
 *  io.vertx.core.Future
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.core.json.JsonObject
 *  io.vertx.ext.web.client.HttpResponse
 *  io.vertx.kotlin.coroutines.VertxCoroutineKt
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.SetsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.Boxing
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Regex
 *  kotlin.text.StringsKt
 *  kotlinx.coroutines.DelayKt
 *  mu.KLogger
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.meta.business.cloudbridge.util;

import com.meta.business.cloudbridge.util.PipelineUtilsKt;
import io.netty.handler.codec.http.HttpStatusClass;
import io.vertx.core.Future;
import io.vertx.core.buffer.Buffer;
import io.vertx.core.json.JsonObject;
import io.vertx.ext.web.client.HttpResponse;
import io.vertx.kotlin.coroutines.VertxCoroutineKt;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.SetsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.Boxing;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Regex;
import kotlin.text.StringsKt;
import kotlinx.coroutines.DelayKt;
import mu.KLogger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000P\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\u0010\b\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\n\u0002\u0018\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\t\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u001a\u0010\u0010\u000b\u001a\u00020\u00012\b\u0010\f\u001a\u0004\u0018\u00010\u0001\u001a\u001c\u0010\r\u001a\u00020\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u001e\u0010\u0013\u001a\u0004\u0018\u00010\u00012\f\u0010\u000e\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0011\u001a\u00020\u0012\u001a\u0010\u0010\u0014\u001a\u00020\u00012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001\u001ab\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00100\u000f2\u0006\u0010\u0017\u001a\u00020\b2\u0012\u0010\u0018\u001a\u000e\u0012\u0004\u0012\u00020\b\u0012\u0004\u0012\u00020\u001a0\u00192\u0006\u0010\u001b\u001a\u00020\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u001f0\u001e2\u0018\u0010 \u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00100\u000f0!0\u001eH\u0086@\u00a2\u0006\u0002\u0010\"\"\u000e\u0010\u0000\u001a\u00020\u0001X\u0086T\u00a2\u0006\u0002\n\u0000\"\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0004\u0010\u0005\"\u0017\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\b0\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\n\u00a8\u0006#"}, d2={"DEFAULT_DOMAIN", "", "HOST_DOMAIN_REGEX", "Lkotlin/text/Regex;", "getHOST_DOMAIN_REGEX", "()Lkotlin/text/Regex;", "clientErrorCodes", "", "", "getClientErrorCodes", "()Ljava/util/Set;", "getEventName", "eventName", "getResponseErrorCode", "response", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "logger", "Lmu/KLogger;", "getResponseFbTraceId", "getWebsiteDomain", "websiteUrl", "requestWithRetry", "maxRetries", "needRetry", "Lkotlin/Function1;", "", "waitMilliseconds", "", "onRetrySuccess", "Lkotlin/Function0;", "", "retryAction", "Lio/vertx/core/Future;", "(ILkotlin/jvm/functions/Function1;JLkotlin/jvm/functions/Function0;Lkotlin/jvm/functions/Function0;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.v2-commons.jar-java17"})
public final class PipelineUtilsKt {
    @NotNull
    private static final Set<Integer> clientErrorCodes;
    @NotNull
    private static final Regex HOST_DOMAIN_REGEX;
    @NotNull
    public static final String DEFAULT_DOMAIN = "__MISSING_DOMAIN_NAME__";

    @NotNull
    public static final Set<Integer> getClientErrorCodes() {
        return clientErrorCodes;
    }

    @NotNull
    public static final Regex getHOST_DOMAIN_REGEX() {
        return HOST_DOMAIN_REGEX;
    }

    @NotNull
    public static final String getEventName(@Nullable String eventName) {
        CharSequence charSequence = eventName;
        return charSequence == null || StringsKt.isBlank((CharSequence)charSequence) ? "__MISSING_EVENT_NAME__" : eventName;
    }

    @NotNull
    public static final String getWebsiteDomain(@Nullable String websiteUrl) {
        String websiteDomain;
        String string;
        String string2;
        try {
            String string3;
            String string4;
            List list;
            String string5 = websiteUrl;
            if (string5 == null || (string5 = ((Object)StringsKt.trim((CharSequence)string5)).toString()) == null) {
                string5 = "";
            }
            if ((string2 = Regex.find$default((Regex)HOST_DOMAIN_REGEX, (CharSequence)string5, (int)0, (int)2, null)) != null && (list = string2.getGroupValues()) != null && (string4 = (String)list.get(1)) != null) {
                String string6 = string4;
                Locale locale = Locale.getDefault();
                Intrinsics.checkNotNullExpressionValue((Object)locale, (String)"getDefault(...)");
                String string7 = string6.toLowerCase(locale);
                string3 = string7;
                Intrinsics.checkNotNullExpressionValue((Object)string7, (String)"toLowerCase(...)");
            } else {
                string3 = null;
            }
            string2 = string3;
        }
        catch (Exception ex) {
            string2 = null;
        }
        if ((string = (websiteDomain = string2)) == null) {
            string = DEFAULT_DOMAIN;
        }
        return string;
    }

    @Nullable
    public static final String getResponseFbTraceId(@NotNull HttpResponse<Buffer> response, @NotNull KLogger logger2) {
        Intrinsics.checkNotNullParameter(response, (String)"response");
        Intrinsics.checkNotNullParameter((Object)logger2, (String)"logger");
        try {
            JsonObject errorObj;
            JsonObject responseBody = response.bodyAsJsonObject();
            if (responseBody.containsKey("fbtrace_id")) {
                return responseBody.getString("fbtrace_id");
            }
            if (responseBody.containsKey("error") && (errorObj = responseBody.getJsonObject("error")).containsKey("fbtrace_id")) {
                return errorObj.getString("fbtrace_id");
            }
        }
        catch (Exception e) {
            logger2.debug((Throwable)e, (Function0)getResponseFbTraceId.1.INSTANCE);
        }
        return null;
    }

    @NotNull
    public static final String getResponseErrorCode(@NotNull HttpResponse<Buffer> response, @NotNull KLogger logger2) {
        Intrinsics.checkNotNullParameter(response, (String)"response");
        Intrinsics.checkNotNullParameter((Object)logger2, (String)"logger");
        Object responseCode = "http." + response.statusCode();
        try {
            JsonObject errorObj;
            JsonObject responseBody = response.bodyAsJsonObject();
            if (responseBody.containsKey("error") && (errorObj = responseBody.getJsonObject("error")).containsKey("code")) {
                String string = errorObj.getString("code");
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getString(...)");
                responseCode = string;
                if (errorObj.containsKey("error_subcode")) {
                    String errorSubCode = errorObj.getString("error_subcode");
                    responseCode = (String)responseCode + "." + errorSubCode;
                }
            }
        }
        catch (Exception e) {
            logger2.debug((Throwable)e, (Function0)getResponseErrorCode.1.INSTANCE);
        }
        return responseCode;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public static final Object requestWithRetry(int var0, @NotNull Function1<? super Integer, Boolean> var1_1, long var2_2, @NotNull Function0<Unit> var4_3, @NotNull Function0<? extends Future<HttpResponse<Buffer>>> var5_4, @NotNull Continuation<? super HttpResponse<Buffer>> $completion) {
        if (!($completion instanceof requestWithRetry.1)) ** GOTO lbl-1000
        var10_6 = $completion;
        if ((var10_6.label & -2147483648) != 0) {
            var10_6.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl($completion){
                int I$0;
                int I$1;
                Object L$0;
                Object L$1;
                Object L$2;
                long J$0;
                /* synthetic */ Object result;
                int label;

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return PipelineUtilsKt.requestWithRetry(0, null, 0L, null, null, (Continuation<? super HttpResponse<Buffer>>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var11_8 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                retries = 0;
                $continuation.L$0 = needRetry;
                $continuation.L$1 = onRetrySuccess;
                $continuation.L$2 = retryAction;
                $continuation.I$0 = maxRetries;
                $continuation.J$0 = waitMilliseconds;
                $continuation.I$1 = retries;
                $continuation.label = 1;
                v0 = VertxCoroutineKt.coAwait((Future)((Future)retryAction.invoke()), (Continuation)$continuation);
                if (v0 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl33
            }
            case 1: {
                retries = $continuation.I$1;
                waitMilliseconds = $continuation.J$0;
                maxRetries = $continuation.I$0;
                retryAction = (Function0)$continuation.L$2;
                onRetrySuccess = (Function0)$continuation.L$1;
                needRetry = (Function1)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl33:
                // 2 sources

                result = (HttpResponse)v0;
lbl34:
                // 2 sources

                while (((Boolean)needRetry.invoke((Object)Boxing.boxInt((int)result.statusCode()))).booleanValue() && retries < maxRetries) {
                    $continuation.L$0 = needRetry;
                    $continuation.L$1 = onRetrySuccess;
                    $continuation.L$2 = retryAction;
                    $continuation.I$0 = maxRetries;
                    $continuation.J$0 = waitMilliseconds;
                    $continuation.I$1 = retries;
                    $continuation.label = 2;
                    v1 = DelayKt.delay((long)waitMilliseconds, (Continuation)$continuation);
                    if (v1 == var11_8) {
                        return var11_8;
                    }
                    ** GOTO lbl56
                }
                break;
            }
            case 2: {
                retries = $continuation.I$1;
                waitMilliseconds = $continuation.J$0;
                maxRetries = $continuation.I$0;
                retryAction = (Function0)$continuation.L$2;
                onRetrySuccess = (Function0)$continuation.L$1;
                needRetry = (Function1)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl56:
                // 2 sources

                $continuation.L$0 = needRetry;
                $continuation.L$1 = onRetrySuccess;
                $continuation.L$2 = retryAction;
                $continuation.I$0 = maxRetries;
                $continuation.J$0 = waitMilliseconds;
                $continuation.I$1 = retries;
                $continuation.label = 3;
                v2 = VertxCoroutineKt.coAwait((Future)((Future)retryAction.invoke()), (Continuation)$continuation);
                if (v2 == var11_8) {
                    return var11_8;
                }
                ** GOTO lbl76
            }
            case 3: {
                retries = $continuation.I$1;
                waitMilliseconds = $continuation.J$0;
                maxRetries = $continuation.I$0;
                retryAction = (Function0)$continuation.L$2;
                onRetrySuccess = (Function0)$continuation.L$1;
                needRetry = (Function1)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl76:
                // 2 sources

                result = (HttpResponse)v2;
                ++retries;
                ** GOTO lbl34
            }
        }
        if (retries != 0 && HttpStatusClass.SUCCESS.contains(result.statusCode())) {
            onRetrySuccess.invoke();
        }
        return result;
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public static /* synthetic */ Object requestWithRetry$default(int n, Function1 function1, long l, Function0 function0, Function0 function02, Continuation continuation, int n2, Object object) {
        if ((n2 & 8) != 0) {
            function0 = requestWithRetry.2.INSTANCE;
        }
        return PipelineUtilsKt.requestWithRetry(n, (Function1<? super Integer, Boolean>)function1, l, (Function0<Unit>)function0, (Function0<? extends Future<HttpResponse<Buffer>>>)function02, (Continuation<? super HttpResponse<Buffer>>)continuation);
    }

    static {
        Object[] objectArray = new Integer[]{408, 429};
        clientErrorCodes = SetsKt.setOf((Object[])objectArray);
        HOST_DOMAIN_REGEX = new Regex("^(?:https?://)?([^/:?#]+)");
    }
}

