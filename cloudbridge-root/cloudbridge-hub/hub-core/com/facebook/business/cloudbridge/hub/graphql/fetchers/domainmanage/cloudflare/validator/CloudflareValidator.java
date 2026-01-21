/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.io.CloseableKt
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  okhttp3.OkHttpClient
 *  okhttp3.Request
 *  okhttp3.Request$Builder
 *  okhttp3.Response
 *  okhttp3.ResponseBody
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.validator;

import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareValidationResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareValidationStatus;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.ZoneResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.ZoneResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.validator.CloudflareValidator;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.io.Closeable;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.io.CloseableKt;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import okhttp3.ResponseBody;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0004\u0018\u0000 \u00102\u00020\u0001:\u0001\u0010B\u0019\b\u0007\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0018\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nH\u0002J\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\n2\u0006\u0010\u000e\u001a\u00020\nJ\u000e\u0010\u000f\u001a\u00020\r2\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0011"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/validator/CloudflareValidator;", "", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "httpClient", "Lokhttp3/OkHttpClient;", "(Lcom/fasterxml/jackson/databind/ObjectMapper;Lokhttp3/OkHttpClient;)V", "buildRequest", "Lokhttp3/Request;", "apiUrl", "", "token", "checkCloudflareWebsiteStatus", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareValidationResult;", "zoneId", "isTokenValid", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareValidator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ObjectMapper objectMapper;
    @NotNull
    private final OkHttpClient httpClient;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudflareValidator(@Named(value="ConfiguredObjectMapper") @NotNull ObjectMapper objectMapper, @NotNull OkHttpClient httpClient) {
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        Intrinsics.checkNotNullParameter((Object)httpClient, (String)"httpClient");
        this.objectMapper = objectMapper;
        this.httpClient = httpClient;
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final CloudflareValidationResult checkCloudflareWebsiteStatus(@NotNull String token, @NotNull String zoneId) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        String apiUrl = "https://api.cloudflare.com/client/v4/zones/" + zoneId;
        Request request = this.buildRequest(apiUrl, token);
        try {
            Closeable closeable = (Closeable)this.httpClient.newCall(request).execute();
            Throwable throwable = null;
            try {
                Response response = (Response)closeable;
                boolean bl = false;
                if (response.isSuccessful()) {
                    ZoneResponse zoneResponse;
                    String responseStr;
                    ResponseBody responseBody = response.body();
                    String string = responseStr = responseBody != null ? responseBody.string() : null;
                    if (responseStr != null && (zoneResponse = (ZoneResponse)this.objectMapper.readValue(responseStr, ZoneResponse.class)).getSuccess()) {
                        ZoneResult zoneResult = zoneResponse.getResult();
                        Intrinsics.checkNotNull((Object)zoneResult);
                        if (Intrinsics.areEqual((Object)zoneResult.getStatus(), (Object)"active")) {
                            CloudflareValidationResult cloudflareValidationResult = new CloudflareValidationResult(CloudflareValidationStatus.SUCCESS, "");
                            return cloudflareValidationResult;
                        }
                    }
                    logger.info("Cloudflare website with Zone ID " + zoneId + " is not active");
                }
                String errMessage = "Cloudflare website with Zone ID " + zoneId + " is not active. Received HTTP error code " + response.code();
                logger.info(errMessage);
                CloudflareValidationResult cloudflareValidationResult = new CloudflareValidationResult(CloudflareValidationStatus.WEBSITE_NOT_ACTIVE, errMessage);
                return cloudflareValidationResult;
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
            }
        }
        catch (Exception e) {
            logger.error("Error while calling cloudflare", (Throwable)e);
            return new CloudflareValidationResult(CloudflareValidationStatus.WEBSITE_NOT_ACTIVE, "Exception while calling Cloudflare, " + e.getMessage());
        }
    }

    /*
     * WARNING - Removed try catching itself - possible behaviour change.
     */
    @NotNull
    public final CloudflareValidationResult isTokenValid(@NotNull String token) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        String apiUrl = "https://api.cloudflare.com/client/v4/zones?per_page=1";
        Request request = this.buildRequest(apiUrl, token);
        try {
            Closeable closeable = (Closeable)this.httpClient.newCall(request).execute();
            Throwable throwable = null;
            try {
                Response response = (Response)closeable;
                boolean bl = false;
                if (response.isSuccessful()) {
                    CloudflareValidationResult cloudflareValidationResult = new CloudflareValidationResult(CloudflareValidationStatus.SUCCESS, "");
                    return cloudflareValidationResult;
                }
                String errMessage = "Cloudflare API token is not valid. Received HTTP error code " + response.code();
                logger.warn(errMessage);
                CloudflareValidationResult cloudflareValidationResult = new CloudflareValidationResult(CloudflareValidationStatus.TOKEN_NOT_VALID, errMessage);
                return cloudflareValidationResult;
            }
            catch (Throwable throwable2) {
                throwable = throwable2;
                throw throwable2;
            }
            finally {
                CloseableKt.closeFinally((Closeable)closeable, (Throwable)throwable);
            }
        }
        catch (Exception e) {
            logger.error("Error while calling cloudflare", (Throwable)e);
            return new CloudflareValidationResult(CloudflareValidationStatus.TOKEN_NOT_VALID, "Exception while calling Cloudflare, " + e.getMessage());
        }
    }

    private final Request buildRequest(String apiUrl, String token) {
        return new Request.Builder().url(apiUrl).addHeader("Authorization", "Bearer " + token).addHeader("Content-Type", "application/json").build();
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/validator/CloudflareValidator$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

