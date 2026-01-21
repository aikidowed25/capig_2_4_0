/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.metrics.eventmetrics;

import java.util.Map;
import java.util.Set;
import java.util.concurrent.atomic.AtomicLong;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000:\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\"\n\u0002\b\u0003\n\u0002\u0010\b\n\u0002\b\u0005\n\u0002\u0010\t\n\u0002\b\u0006\n\u0002\u0010\u0002\n\u0002\b\u0019\bf\u0018\u0000 22\u00020\u0001:\u00012J\u0010\u0010\u000f\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J\u0010\u0010\u0011\u001a\u00020\u00042\u0006\u0010\u0010\u001a\u00020\u0004H\u0016J \u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H&J \u0010\u0017\u001a\u00020\u00132\u0006\u0010\u0014\u001a\u00020\u00042\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H&J\u0018\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0018\u0010\u001c\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0018\u0010\u001d\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H&J\b\u0010\u001f\u001a\u00020\u001aH&J\u0018\u0010 \u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H&J\b\u0010!\u001a\u00020\u001aH&J\u0018\u0010\"\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H&J\u0018\u0010#\u001a\u00020\u001a2\u0006\u0010\u001e\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H&J\u0018\u0010$\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0018\u0010&\u001a\u00020\u001a2\u0006\u0010%\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0018\u0010'\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0018\u0010(\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0018\u0010)\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H&J\u0018\u0010*\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u0004H&J\u0018\u0010+\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H&J\u0018\u0010,\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0018\u0010-\u001a\u00020\u001a2\u0006\u0010\u0015\u001a\u00020\u00042\u0006\u0010\u001b\u001a\u00020\u0004H&J\u0018\u0010.\u001a\u00020\u001a2\u0006\u0010/\u001a\u00020\u00042\u0006\u0010\u0018\u001a\u00020\u0004H&J\u000e\u00100\u001a\b\u0012\u0004\u0012\u00020\u00040\tH&J\u0014\u00101\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u0003H&R\u001e\u0010\u0002\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00050\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u0006\u0010\u0007R\u0018\u0010\b\u001a\b\u0012\u0004\u0012\u00020\u00040\tX\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\n\u0010\u000bR\u001e\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\r0\u0003X\u00a6\u0004\u00a2\u0006\u0006\u001a\u0004\b\u000e\u0010\u0007\u00a8\u00063"}, d2={"Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters;", "", "lastFiredTimes", "", "", "Ljava/util/concurrent/atomic/AtomicLong;", "getLastFiredTimes", "()Ljava/util/Map;", "pixelCategoryDomains", "", "getPixelCategoryDomains", "()Ljava/util/Set;", "pixelCategoryEventNameCounter", "", "getPixelCategoryEventNameCounter", "decode", "data", "encode", "getPixelDomainCount", "", "category", "pixelID", "domainName", "getPixelEventCount", "eventName", "incConversionsAPIPublishSuccess", "", "code", "incConversionsAPIResponseErrorCode", "incEventPublishFailed", "id", "incEventPublishToQueueFailed", "incEventReceived", "incEventReceivedByProducer", "incEventRetriesInQueue", "incEventSent", "incHttpPublishSuccess", "destId", "incHttpResponseErrorCode", "incKinesisPublishSuccess", "incKinesisResponseErrorCode", "incPixelDomainEventReceived", "incPixelDomainEventSent", "incPixelEventPolicyDropped", "incPixelSourceEventError", "incSDKSourceEventError", "incWebhookEventReceived", "webhookId", "readAndResetPixelCategoryDomains", "readAndResetPixelCategoryEventNameCounter", "Companion", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
public interface Counters {
    @NotNull
    public static final Companion Companion = com.facebook.business.cloudbridge.metrics.eventmetrics.Counters$Companion.$$INSTANCE;
    @NotNull
    public static final String RECEIVED_KEY = "received";
    @NotNull
    public static final String RECEIVED_BY_PRODUCER_KEY = "received_by_producer";
    @NotNull
    public static final String SENT_KEY = "sent";
    @NotNull
    public static final String PUBLISH_FAILED_KEY = "publish_failed";
    @NotNull
    public static final String PUBLISH_TO_QUEUE_FAILED_KEY = "publish_to_queue_failed";
    @NotNull
    public static final String RETRIED_IN_QUEUE_KEY = "retried_in_queue";
    @NotNull
    public static final String DROPPED_POLICY_KEY = "dropped_policy";
    @NotNull
    public static final String HTTP_ERROR = "http_error";
    @NotNull
    public static final String CAPI_RESPONSE_ERROR = "capi_response_error";
    @NotNull
    public static final String CAPI_PUBLISH_SUCCESS = "capi_publish_success";
    @NotNull
    public static final String SDK_SOURCE_ERROR = "sdk_source_error";
    @NotNull
    public static final String PIXEL_SOURCE_ERROR = "pixel_source_error";
    @NotNull
    public static final String KINESIS_RESPONSE_ERROR = "kinesis_response_error";
    @NotNull
    public static final String KINESIS_PUBLISH_SUCCESS = "kinesis_publish_success";
    @NotNull
    public static final String HTTP_RESPONSE_ERROR = "http_response_error";
    @NotNull
    public static final String HTTP_PUBLISH_SUCCESS = "http_publish_success";
    @NotNull
    public static final String WEBHOOK_RECEIVED_KEY = "webhook_received";
    @NotNull
    public static final String CAPI_ENDPOINT = "capi_endpoint";
    @NotNull
    public static final String EVENTS_ENDPOINT = "events_endpoint";
    @NotNull
    public static final String IMG_ENDPOINT = "img_endpoint";
    @NotNull
    public static final String CAPI_ENDPOINT_BATCH_UPLOAD = "capi_endpoint_batch_upload";
    @NotNull
    public static final String APP_SDK_REQUEST = "app_sdk_request";
    @NotNull
    public static final String BROWSER_SDK_ENDPOINT = "browser_sdk_endpoint";
    @NotNull
    public static final String HUB_PREFIX = "hub_";
    @NotNull
    public static final String ENDPOINT_ERROR = "_error";
    @NotNull
    public static final String ENDPOINT_TOTAL = "_total";

    @NotNull
    public Map<String, AtomicLong> getLastFiredTimes();

    @NotNull
    public Set<String> getPixelCategoryDomains();

    @NotNull
    public Map<String, Integer> getPixelCategoryEventNameCounter();

    @NotNull
    public Set<String> readAndResetPixelCategoryDomains();

    @NotNull
    public Map<String, Integer> readAndResetPixelCategoryEventNameCounter();

    public void incEventReceived(@NotNull String var1, @NotNull String var2);

    public void incPixelEventPolicyDropped(@NotNull String var1, @NotNull String var2);

    public void incEventPublishFailed(@NotNull String var1, @NotNull String var2);

    public void incEventSent(@NotNull String var1, @NotNull String var2);

    public void incEventReceivedByProducer();

    public void incEventPublishToQueueFailed();

    public void incSDKSourceEventError(@NotNull String var1, @NotNull String var2);

    public void incPixelSourceEventError(@NotNull String var1, @NotNull String var2);

    public void incConversionsAPIPublishSuccess(@NotNull String var1, @NotNull String var2);

    public void incConversionsAPIResponseErrorCode(@NotNull String var1, @NotNull String var2);

    public void incKinesisPublishSuccess(@NotNull String var1, @NotNull String var2);

    public void incKinesisResponseErrorCode(@NotNull String var1, @NotNull String var2);

    public void incHttpPublishSuccess(@NotNull String var1, @NotNull String var2);

    public void incHttpResponseErrorCode(@NotNull String var1, @NotNull String var2);

    public void incPixelDomainEventReceived(@NotNull String var1, @NotNull String var2);

    public void incPixelDomainEventSent(@NotNull String var1, @NotNull String var2);

    public long getPixelEventCount(@NotNull String var1, @NotNull String var2, @NotNull String var3);

    public long getPixelDomainCount(@NotNull String var1, @NotNull String var2, @NotNull String var3);

    public void incEventRetriesInQueue(@NotNull String var1, @NotNull String var2);

    public void incWebhookEventReceived(@NotNull String var1, @NotNull String var2);

    @NotNull
    public String encode(@NotNull String var1);

    @NotNull
    public String decode(@NotNull String var1);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010\u0011\n\u0002\b \b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\b\u0010\tR\u000e\u0010\u000b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\r\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000e\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u000f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0010\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0011\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0012\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0013\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0014\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0015\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u0017\u0010\tR\u000e\u0010\u0018\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0019\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001a\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001b\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u001c\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u0019\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\n\n\u0002\u0010\n\u001a\u0004\b\u001e\u0010\tR\u000e\u0010\u001f\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010 \u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010!\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\"\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010#\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010$\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010%\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010&\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/metrics/eventmetrics/Counters$Companion;", "", "()V", "APP_SDK_REQUEST", "", "BROWSER_SDK_ENDPOINT", "CAPIG_ENDPOINTS", "", "getCAPIG_ENDPOINTS", "()[Ljava/lang/String;", "[Ljava/lang/String;", "CAPI_ENDPOINT", "CAPI_ENDPOINT_BATCH_UPLOAD", "CAPI_PUBLISH_SUCCESS", "CAPI_RESPONSE_ERROR", "DROPPED_POLICY_KEY", "ENDPOINT_ERROR", "ENDPOINT_TOTAL", "EVENTS_ENDPOINT", "HTTP_ERROR", "HTTP_PUBLISH_SUCCESS", "HTTP_RESPONSE_ERROR", "HUB_MT_ENDPOINTS", "getHUB_MT_ENDPOINTS", "HUB_PREFIX", "IMG_ENDPOINT", "KINESIS_PUBLISH_SUCCESS", "KINESIS_RESPONSE_ERROR", "PIXEL_SOURCE_ERROR", "PRODUCER_ENDPOINTS", "getPRODUCER_ENDPOINTS", "PUBLISH_FAILED_KEY", "PUBLISH_TO_QUEUE_FAILED_KEY", "RECEIVED_BY_PRODUCER_KEY", "RECEIVED_KEY", "RETRIED_IN_QUEUE_KEY", "SDK_SOURCE_ERROR", "SENT_KEY", "WEBHOOK_RECEIVED_KEY", "signals.cloudbridge.v2.services.cb-metrics-api.jar-java17"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        public static final String RECEIVED_KEY = "received";
        @NotNull
        public static final String RECEIVED_BY_PRODUCER_KEY = "received_by_producer";
        @NotNull
        public static final String SENT_KEY = "sent";
        @NotNull
        public static final String PUBLISH_FAILED_KEY = "publish_failed";
        @NotNull
        public static final String PUBLISH_TO_QUEUE_FAILED_KEY = "publish_to_queue_failed";
        @NotNull
        public static final String RETRIED_IN_QUEUE_KEY = "retried_in_queue";
        @NotNull
        public static final String DROPPED_POLICY_KEY = "dropped_policy";
        @NotNull
        public static final String HTTP_ERROR = "http_error";
        @NotNull
        public static final String CAPI_RESPONSE_ERROR = "capi_response_error";
        @NotNull
        public static final String CAPI_PUBLISH_SUCCESS = "capi_publish_success";
        @NotNull
        public static final String SDK_SOURCE_ERROR = "sdk_source_error";
        @NotNull
        public static final String PIXEL_SOURCE_ERROR = "pixel_source_error";
        @NotNull
        public static final String KINESIS_RESPONSE_ERROR = "kinesis_response_error";
        @NotNull
        public static final String KINESIS_PUBLISH_SUCCESS = "kinesis_publish_success";
        @NotNull
        public static final String HTTP_RESPONSE_ERROR = "http_response_error";
        @NotNull
        public static final String HTTP_PUBLISH_SUCCESS = "http_publish_success";
        @NotNull
        public static final String WEBHOOK_RECEIVED_KEY = "webhook_received";
        @NotNull
        public static final String CAPI_ENDPOINT = "capi_endpoint";
        @NotNull
        public static final String EVENTS_ENDPOINT = "events_endpoint";
        @NotNull
        public static final String IMG_ENDPOINT = "img_endpoint";
        @NotNull
        public static final String CAPI_ENDPOINT_BATCH_UPLOAD = "capi_endpoint_batch_upload";
        @NotNull
        public static final String APP_SDK_REQUEST = "app_sdk_request";
        @NotNull
        public static final String BROWSER_SDK_ENDPOINT = "browser_sdk_endpoint";
        @NotNull
        public static final String HUB_PREFIX = "hub_";
        @NotNull
        public static final String ENDPOINT_ERROR = "_error";
        @NotNull
        public static final String ENDPOINT_TOTAL = "_total";
        @NotNull
        private static final String[] CAPIG_ENDPOINTS;
        @NotNull
        private static final String[] HUB_MT_ENDPOINTS;
        @NotNull
        private static final String[] PRODUCER_ENDPOINTS;

        private Companion() {
        }

        @NotNull
        public final String[] getCAPIG_ENDPOINTS() {
            return CAPIG_ENDPOINTS;
        }

        @NotNull
        public final String[] getHUB_MT_ENDPOINTS() {
            return HUB_MT_ENDPOINTS;
        }

        @NotNull
        public final String[] getPRODUCER_ENDPOINTS() {
            return PRODUCER_ENDPOINTS;
        }

        static {
            $$INSTANCE = new Companion();
            String[] stringArray = new String[]{"capi_endpoint", "events_endpoint", "img_endpoint", "capi_endpoint_batch_upload", "browser_sdk_endpoint"};
            CAPIG_ENDPOINTS = stringArray;
            HUB_MT_ENDPOINTS = new String[0];
            stringArray = new String[]{"events_endpoint"};
            PRODUCER_ENDPOINTS = stringArray;
        }
    }

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        @NotNull
        public static String encode(@NotNull Counters $this, @NotNull String data) {
            Intrinsics.checkNotNullParameter((Object)data, (String)"data");
            return StringsKt.replace$default((String)StringsKt.replace$default((String)data, (String)"~", (String)"~0", (boolean)false, (int)4, null), (String)".", (String)"~1", (boolean)false, (int)4, null);
        }

        @NotNull
        public static String decode(@NotNull Counters $this, @NotNull String data) {
            Intrinsics.checkNotNullParameter((Object)data, (String)"data");
            return StringsKt.replace$default((String)StringsKt.replace$default((String)data, (String)"~1", (String)".", (boolean)false, (int)4, null), (String)"~0", (String)"~", (boolean)false, (int)4, null);
        }
    }
}

