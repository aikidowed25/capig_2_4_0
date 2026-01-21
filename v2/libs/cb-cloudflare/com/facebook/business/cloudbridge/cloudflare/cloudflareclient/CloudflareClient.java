/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.NoWhenBranchMatchedException
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  okhttp3.MediaType
 *  okhttp3.MultipartBody
 *  okhttp3.OkHttpClient
 *  okhttp3.Request
 *  okhttp3.Request$Builder
 *  okhttp3.RequestBody
 *  okhttp3.Response
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.cloudflare.cloudflareclient;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType;
import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import java.io.Closeable;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.NoWhenBranchMatchedException;
import kotlin.io.CloseableKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import okhttp3.MediaType;
import okhttp3.MultipartBody;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.RequestBody;
import okhttp3.Response;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u00002\u00020\u0001B\u000f\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J(\u0010\t\u001a\u00020\n2\u0006\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u000fH\u0002J&\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\u0006\u0010\u000e\u001a\u00020\u0013J*\u0010\u0014\u001a\u00020\u00112\u0006\u0010\u0012\u001a\u00020\u00062\u0006\u0010\u000b\u001a\u00020\u00062\u0006\u0010\f\u001a\u00020\r2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u0006R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082D\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;", "", "okHttpClient", "Lokhttp3/OkHttpClient;", "(Lokhttp3/OkHttpClient;)V", "apiUrl", "", "mediaType", "Lokhttp3/MediaType;", "buildRequest", "Lokhttp3/Request;", "apiToken", "requestType", "Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/RequestType;", "requestBody", "Lokhttp3/RequestBody;", "executeMultipartBodyRequest", "Lcom/facebook/business/cloudbridge/cloudflare/models/CloudflareResponse;", "relativeUriPath", "Lokhttp3/MultipartBody;", "executeRequest", "signals.cloudbridge.v2.libs.cb-cloudflare.jar-java17"})
public final class CloudflareClient {
    @NotNull
    private final OkHttpClient okHttpClient;
    @NotNull
    private final String apiUrl;
    @NotNull
    private final MediaType mediaType;

    @Inject
    public CloudflareClient(@NotNull OkHttpClient okHttpClient) {
        Intrinsics.checkNotNullParameter((Object)okHttpClient, (String)"okHttpClient");
        this.okHttpClient = okHttpClient;
        this.apiUrl = "https://api.cloudflare.com/client/v4/zones/";
        this.mediaType = MediaType.Companion.get("application/json");
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final CloudflareResponse executeRequest(@NotNull String relativeUriPath, @NotNull String apiToken, @NotNull RequestType requestType, @Nullable String requestBody) {
        CloudflareResponse cloudflareResponse;
        Intrinsics.checkNotNullParameter((Object)relativeUriPath, (String)"relativeUriPath");
        Intrinsics.checkNotNullParameter((Object)apiToken, (String)"apiToken");
        Intrinsics.checkNotNullParameter((Object)((Object)requestType), (String)"requestType");
        char[] cArray = new char[]{'/'};
        StringsKt.trimStart((String)relativeUriPath, (char[])cArray);
        String string = this.apiUrl + relativeUriPath;
        String string2 = requestBody;
        if (string2 == null) {
            string2 = "";
        }
        Request request = this.buildRequest(string, apiToken, requestType, RequestBody.Companion.create(string2, this.mediaType));
        Closeable closeable = (Closeable)this.okHttpClient.newCall(request).execute();
        Throwable throwable = null;
        try {
            Response res = (Response)closeable;
            boolean bl = false;
            cloudflareResponse = CloudflareResponse.Companion.fromResponse(res);
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
        }
        return cloudflareResponse;
    }

    public static /* synthetic */ CloudflareResponse executeRequest$default(CloudflareClient cloudflareClient, String string, String string2, RequestType requestType, String string3, int n, Object object) {
        if ((n & 8) != 0) {
            string3 = null;
        }
        return cloudflareClient.executeRequest(string, string2, requestType, string3);
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final CloudflareResponse executeMultipartBodyRequest(@NotNull String relativeUriPath, @NotNull String apiToken, @NotNull RequestType requestType, @NotNull MultipartBody requestBody) {
        CloudflareResponse cloudflareResponse;
        Intrinsics.checkNotNullParameter((Object)relativeUriPath, (String)"relativeUriPath");
        Intrinsics.checkNotNullParameter((Object)apiToken, (String)"apiToken");
        Intrinsics.checkNotNullParameter((Object)((Object)requestType), (String)"requestType");
        Intrinsics.checkNotNullParameter((Object)requestBody, (String)"requestBody");
        Request request = this.buildRequest(this.apiUrl + relativeUriPath, apiToken, requestType, (RequestBody)requestBody);
        Closeable closeable = (Closeable)this.okHttpClient.newCall(request).execute();
        Throwable throwable = null;
        try {
            Response res = (Response)closeable;
            boolean bl = false;
            cloudflareResponse = CloudflareResponse.Companion.fromResponse(res);
        }
        catch (Throwable throwable2) {
            throwable = throwable2;
            throw throwable2;
        }
        finally {
            CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
        }
        return cloudflareResponse;
    }

    private final Request buildRequest(String apiUrl, String apiToken, RequestType requestType, RequestBody requestBody) {
        Request.Builder request = new Request.Builder().url(apiUrl);
        request = switch (WhenMappings.$EnumSwitchMapping$0[requestType.ordinal()]) {
            case 1 -> request.get();
            case 2 -> Request.Builder.delete$default((Request.Builder)request, null, (int)1, null);
            case 3 -> request.post(requestBody);
            case 4 -> request.put(requestBody);
            case 5 -> request.patch(requestBody);
            default -> throw new NoWhenBranchMatchedException();
        };
        return request.addHeader("Authorization", "Bearer " + apiToken).build();
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public final class WhenMappings {
        public static final /* synthetic */ int[] $EnumSwitchMapping$0;

        static {
            int[] nArray = new int[RequestType.values().length];
            try {
                nArray[RequestType.GET.ordinal()] = 1;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[RequestType.DELETE.ordinal()] = 2;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[RequestType.POST.ordinal()] = 3;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[RequestType.PUT.ordinal()] = 4;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            try {
                nArray[RequestType.PATCH.ordinal()] = 5;
            }
            catch (NoSuchFieldError noSuchFieldError) {
                // empty catch block
            }
            $EnumSwitchMapping$0 = nArray;
        }
    }
}

