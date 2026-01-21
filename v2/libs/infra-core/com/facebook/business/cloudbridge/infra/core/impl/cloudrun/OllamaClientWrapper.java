/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.google.api.client.http.ByteArrayContent
 *  com.google.api.client.http.GenericUrl
 *  com.google.api.client.http.HttpContent
 *  com.google.api.client.http.HttpRequest
 *  com.google.api.client.http.HttpRequestInitializer
 *  com.google.api.client.http.HttpResponse
 *  com.google.api.client.http.HttpTransport
 *  com.google.api.client.http.javanet.NetHttpTransport
 *  com.google.auth.Credentials
 *  com.google.auth.http.HttpCredentialsAdapter
 *  com.google.auth.oauth2.IdTokenCredentials
 *  io.netty.handler.codec.http.HttpResponseStatus
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.Charsets
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.infra.core.impl.cloudrun;

import com.google.api.client.http.ByteArrayContent;
import com.google.api.client.http.GenericUrl;
import com.google.api.client.http.HttpContent;
import com.google.api.client.http.HttpRequest;
import com.google.api.client.http.HttpRequestInitializer;
import com.google.api.client.http.HttpResponse;
import com.google.api.client.http.HttpTransport;
import com.google.api.client.http.javanet.NetHttpTransport;
import com.google.auth.Credentials;
import com.google.auth.http.HttpCredentialsAdapter;
import com.google.auth.oauth2.IdTokenCredentials;
import io.netty.handler.codec.http.HttpResponseStatus;
import io.vertx.core.json.JsonObject;
import java.io.InputStream;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.Charsets;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u0015\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\b\u001a\u00020\t2\u0006\u0010\n\u001a\u00020\u000bH\u0086@\u00a2\u0006\u0002\u0010\fR\u000e\u0010\u0007\u001a\u00020\u0005X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/OllamaClientWrapper;", "", "tokenCredential", "Lcom/google/auth/oauth2/IdTokenCredentials;", "url", "", "(Lcom/google/auth/oauth2/IdTokenCredentials;Ljava/lang/String;)V", "contentType", "makePostRequest", "Ljava/io/InputStream;", "payload", "Lio/vertx/core/json/JsonObject;", "(Lio/vertx/core/json/JsonObject;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class OllamaClientWrapper {
    @NotNull
    private final IdTokenCredentials tokenCredential;
    @NotNull
    private final String url;
    @NotNull
    private final String contentType;

    public OllamaClientWrapper(@NotNull IdTokenCredentials tokenCredential, @NotNull String url) {
        Intrinsics.checkNotNullParameter((Object)tokenCredential, (String)"tokenCredential");
        Intrinsics.checkNotNullParameter((Object)url, (String)"url");
        this.tokenCredential = tokenCredential;
        this.url = url;
        this.contentType = "application/json";
    }

    @Nullable
    public final Object makePostRequest(@NotNull JsonObject payload, @NotNull Continuation<? super InputStream> $completion) {
        GenericUrl genericUrl = new GenericUrl(this.url);
        HttpCredentialsAdapter adapter = new HttpCredentialsAdapter((Credentials)this.tokenCredential);
        HttpTransport transport = (HttpTransport)new NetHttpTransport();
        String string = payload.encode();
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"encode(...)");
        String string2 = string;
        byte[] byArray = string2.getBytes(Charsets.UTF_8);
        Intrinsics.checkNotNullExpressionValue((Object)byArray, (String)"getBytes(...)");
        byte[] byteArray = byArray;
        HttpContent content = (HttpContent)new ByteArrayContent(this.contentType, byteArray);
        HttpRequest httpRequest = transport.createRequestFactory((HttpRequestInitializer)adapter).buildPostRequest(genericUrl, content);
        Intrinsics.checkNotNullExpressionValue((Object)httpRequest, (String)"buildPostRequest(...)");
        HttpRequest request = httpRequest;
        HttpResponse response = request.execute();
        if (response.getStatusCode() != HttpResponseStatus.OK.code()) {
            throw new Exception("Error receiving Ollama response: " + response.getContent() + ". Incorrect status code: " + response.getContent() + ".");
        }
        InputStream inputStream = response.getContent();
        Intrinsics.checkNotNullExpressionValue((Object)inputStream, (String)"getContent(...)");
        return inputStream;
    }
}

