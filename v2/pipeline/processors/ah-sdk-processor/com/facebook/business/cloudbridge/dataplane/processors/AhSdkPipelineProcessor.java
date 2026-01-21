/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$AppData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$CustomData
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor
 *  com.facebook.business.pipeline.api.PipelineSinkProcessor$DefaultImpls
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.jackson.DatabindCodec
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.processors;

import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.ProcessableEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.pipeline.api.PipelineSinkProcessor;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.jackson.DatabindCodec;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.coroutines.Continuation;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0003\u0018\u0000 \u00112\u00020\u0001:\u0001\u0011B\u0007\b\u0007\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\u0003\u001a\b\u0012\u0004\u0012\u00020\u00050\u00042\u0006\u0010\u0006\u001a\u00020\u0005H\u0096@\u00a2\u0006\u0002\u0010\u0007J\u0010\u0010\b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0002J\u0010\u0010\u000b\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\nH\u0002J,\u0010\f\u001a\u00020\t2\u0006\u0010\u0006\u001a\u00020\n2\u0012\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u000f\u0012\u0004\u0012\u00020\u000f0\u000e2\u0006\u0010\u0010\u001a\u00020\u000fH\u0002\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/AhSdkPipelineProcessor;", "Lcom/facebook/business/pipeline/api/PipelineSinkProcessor;", "()V", "process", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;", "event", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/ProcessableEvent;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "renameCustomDataParam", "", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "renameEventName", "renameOperationalDataParam", "operationalMap", "", "", "operationalParameterKey", "Companion", "signals.cloudbridge.v2.pipeline.processors.ah-sdk-processor.jar-java17"})
@SourceDebugExtension(value={"SMAP\nAhSdkPipelineProcessor.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AhSdkPipelineProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/AhSdkPipelineProcessor\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n*L\n1#1,202:1\n216#2,2:203\n216#2,2:205\n*S KotlinDebug\n*F\n+ 1 AhSdkPipelineProcessor.kt\ncom/facebook/business/cloudbridge/dataplane/processors/AhSdkPipelineProcessor\n*L\n163#1:203,2\n191#1:205,2\n*E\n"})
public final class AhSdkPipelineProcessor
implements PipelineSinkProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final Map<String, String> eventNameMap;
    @NotNull
    private static final Map<String, String> customDataParamMap;
    @NotNull
    private static final Map<String, String> iapOperationalDataParamMap;
    @NotNull
    private static final Map<String, String> measurementOperationalDataParamMap;
    @NotNull
    public static final String IAP_OPERATIONAL_PARAMETERS = "iap_parameters";
    @NotNull
    public static final String MEASUREMENT_OPERATIONAL_PARAMETERS = "measurement_parameters";

    @Inject
    public AhSdkPipelineProcessor() {
    }

    @Nullable
    public Object process(@NotNull ProcessableEvent event, @NotNull Continuation<? super List<ProcessableEvent>> $completion) {
        if (event.getServerSideEvent().getActionSource() == ActionSource.APP) {
            this.renameEventName(event.getServerSideEvent());
            this.renameCustomDataParam(event.getServerSideEvent());
            this.renameOperationalDataParam(event.getServerSideEvent(), iapOperationalDataParamMap, IAP_OPERATIONAL_PARAMETERS);
            this.renameOperationalDataParam(event.getServerSideEvent(), measurementOperationalDataParamMap, MEASUREMENT_OPERATIONAL_PARAMETERS);
        }
        return CollectionsKt.listOf((Object)event);
    }

    private final void renameEventName(ServerSideEvent event) {
        String eventName;
        if (event.getEventName() != null && eventNameMap.containsKey(eventName = event.getEventName())) {
            event.setOriginalEventName(eventName);
            event.setEventName(eventNameMap.get(eventName));
        }
    }

    private final void renameCustomDataParam(ServerSideEvent event) {
        if (event.getCustomData() != null) {
            ObjectMapper mapper = DatabindCodec.mapper();
            JsonObject deserializedData = JsonObject.mapFrom((Object)event.getCustomData());
            Map<String, String> $this$forEach$iv = customDataParamMap;
            boolean $i$f$forEach = false;
            Iterator<Map.Entry<String, String>> iterator = $this$forEach$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, String> element$iv;
                Map.Entry<String, String> it = element$iv = iterator.next();
                boolean bl = false;
                if (!deserializedData.containsKey(it.getKey())) continue;
                Object value = deserializedData.getValue(it.getKey());
                deserializedData.put(it.getValue(), value);
                deserializedData.remove(it.getKey());
            }
            event.setCustomData((ServerSideEvent.CustomData)mapper.readValue(deserializedData.encode(), ServerSideEvent.CustomData.class));
        }
    }

    private final void renameOperationalDataParam(ServerSideEvent event, Map<String, String> operationalMap, String operationalParameterKey) {
        block4: {
            Object object = event.getAppData();
            boolean bl = object != null && (object = object.getOperationalParameters()) != null ? !((Map)object).isEmpty() : false;
            if (!bl) break block4;
            ServerSideEvent.AppData appData = event.getAppData();
            JsonObject deserializedData = JsonObject.mapFrom((Object)(appData != null ? appData.getOperationalParameters() : null));
            if (deserializedData == null || deserializedData.isEmpty()) {
                return;
            }
            JsonObject operationalParametersMap = JsonObject.mapFrom((Object)deserializedData.getValue(operationalParameterKey));
            if (operationalParametersMap == null || operationalParametersMap.isEmpty()) {
                return;
            }
            Map<String, String> $this$forEach$iv = operationalMap;
            boolean $i$f$forEach = false;
            Iterator<Map.Entry<String, String>> iterator = $this$forEach$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, String> element$iv;
                Map.Entry<String, String> it = element$iv = iterator.next();
                boolean bl2 = false;
                if (!operationalParametersMap.containsKey(it.getKey())) continue;
                Object value = operationalParametersMap.getValue(it.getKey());
                operationalParametersMap.put(it.getValue(), value);
                operationalParametersMap.remove(it.getKey());
            }
            Object object2 = event.getAppData();
            if (object2 != null && (object2 = object2.getOperationalParameters()) != null) {
                ((HashMap)object2).put(operationalParameterKey, operationalParametersMap);
            }
        }
    }

    @NotNull
    public String getName() {
        return PipelineSinkProcessor.DefaultImpls.getName((PipelineSinkProcessor)this);
    }

    @Nullable
    public Object stop(@NotNull Continuation<? super Unit> $completion) {
        return PipelineSinkProcessor.DefaultImpls.stop((PipelineSinkProcessor)this, $completion);
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"AchievementUnblocked", (Object)"fb_mobile_achievement_unlocked"), TuplesKt.to((Object)"ActivateApp", (Object)"fb_mobile_activate_app"), TuplesKt.to((Object)"DeactivateApp", (Object)"fb_mobile_deactivate_app"), TuplesKt.to((Object)"AddPaymentInfo", (Object)"fb_mobile_add_payment_info"), TuplesKt.to((Object)"AddToCart", (Object)"fb_mobile_add_to_cart"), TuplesKt.to((Object)"AddToWishlist", (Object)"fb_mobile_add_to_wishlist"), TuplesKt.to((Object)"CompleteRegistration", (Object)"fb_mobile_complete_registration"), TuplesKt.to((Object)"ViewContent", (Object)"fb_mobile_content_view"), TuplesKt.to((Object)"InitiatedCheckout", (Object)"fb_mobile_initiated_checkout"), TuplesKt.to((Object)"LevelAchieved", (Object)"fb_mobile_level_achieved"), TuplesKt.to((Object)"Purchase", (Object)"fb_mobile_purchase"), TuplesKt.to((Object)"PurchaseFailed", (Object)"fb_mobile_purchase_failed"), TuplesKt.to((Object)"Rate", (Object)"fb_mobile_rate"), TuplesKt.to((Object)"Search", (Object)"fb_mobile_search"), TuplesKt.to((Object)"SpendCredits", (Object)"fb_mobile_spent_credits"), TuplesKt.to((Object)"TutorialCompletion", (Object)"fb_mobile_tutorial_completion"), TuplesKt.to((Object)"SDKInitialize", (Object)"fb_sdk_initialize"), TuplesKt.to((Object)"SDKSettingsChanged", (Object)"fb_sdk_settings_changed"), TuplesKt.to((Object)"ObtainPushToken", (Object)"fb_mobile_obtain_push_token"), TuplesKt.to((Object)"AppLinkAutoSetupOptIn", (Object)"fb_mobile_aem_auto_setup_opt_in"), TuplesKt.to((Object)"AppLinkAutoSetupOptOut", (Object)"fb_mobile_aem_auto_setup_opt_out"), TuplesKt.to((Object)"ATEStatus", (Object)"fb_mobile_ate_status"), TuplesKt.to((Object)"AppLinkAutoSetupException", (Object)"fb_mobile_auto_setup_exception")};
        eventNameMap = MapsKt.mapOf((Pair[])pairArray);
        pairArray = new Pair[]{TuplesKt.to((Object)"city", (Object)"fb_city"), TuplesKt.to((Object)"content_category", (Object)"fb_content_category"), TuplesKt.to((Object)"content_ids", (Object)"fb_content_ids"), TuplesKt.to((Object)"content_id", (Object)"fb_content_id"), TuplesKt.to((Object)"content_name", (Object)"fb_content_name"), TuplesKt.to((Object)"content_type", (Object)"fb_content_type"), TuplesKt.to((Object)"contents", (Object)"fb_contents"), TuplesKt.to((Object)"country", (Object)"fb_country"), TuplesKt.to((Object)"currency", (Object)"fb_currency"), TuplesKt.to((Object)"registration_method", (Object)"fb_registration_method"), TuplesKt.to((Object)"search_string", (Object)"fb_search_string"), TuplesKt.to((Object)"success", (Object)"fb_success"), TuplesKt.to((Object)"max_rating_value", (Object)"fb_max_rating_value"), TuplesKt.to((Object)"payment_info_available", (Object)"fb_payment_info_available"), TuplesKt.to((Object)"num_items", (Object)"fb_num_items"), TuplesKt.to((Object)"level", (Object)"fb_level"), TuplesKt.to((Object)"description", (Object)"fb_description"), TuplesKt.to((Object)"order_id", (Object)"fb_order_id"), TuplesKt.to((Object)"push_campaign", (Object)"fb_push_campaign"), TuplesKt.to((Object)"push_action", (Object)"fb_push_action"), TuplesKt.to((Object)"iap_product_type", (Object)"fb_iap_product_type"), TuplesKt.to((Object)"content_title", (Object)"fb_content_title"), TuplesKt.to((Object)"transaction_id", (Object)"fb_transaction_id"), TuplesKt.to((Object)"transaction_date", (Object)"fb_transaction_date"), TuplesKt.to((Object)"iap_subs_period", (Object)"fb_iap_subs_period"), TuplesKt.to((Object)"iap_is_start_trial", (Object)"fb_iap_is_start_trial"), TuplesKt.to((Object)"iap_has_free_trial", (Object)"fb_iap_has_free_trial"), TuplesKt.to((Object)"iap_trial_period", (Object)"fb_iap_trial_period"), TuplesKt.to((Object)"iap_trial_price", (Object)"fb_iap_trial_price"), TuplesKt.to((Object)"iap_client_library_version", (Object)"fb_iap_client_library_version"), TuplesKt.to((Object)"iap_product_classification", (Object)"fb_iap_product_classification"), TuplesKt.to((Object)"iap_validation_result", (Object)"fb_iap_validation_result"), TuplesKt.to((Object)"iap_actual_dedup_result", (Object)"fb_iap_actual_dedup_result"), TuplesKt.to((Object)"iap_actual_dedup_key_used", (Object)"fb_iap_actual_dedup_key_used"), TuplesKt.to((Object)"iap_non_deduped_event_time", (Object)"fb_iap_non_deduped_event_time"), TuplesKt.to((Object)"app_interruptions", (Object)"fb_mobile_app_interruptions"), TuplesKt.to((Object)"time_between_sessions", (Object)"fb_mobile_time_between_sessions"), TuplesKt.to((Object)"launch_source", (Object)"fb_mobile_launch_source"), TuplesKt.to((Object)"push_payload", (Object)"fb_push_payload"), TuplesKt.to((Object)"product_category", (Object)"fb_product_category"), TuplesKt.to((Object)"applink_ios_url", (Object)"fb_product_applink_ios_url"), TuplesKt.to((Object)"applink_ios_app_store_id", (Object)"fb_product_applink_ios_app_store_id"), TuplesKt.to((Object)"applink_ios_app_name", (Object)"fb_product_applink_ios_app_name"), TuplesKt.to((Object)"applink_iphone_url", (Object)"fb_product_applink_iphone_url"), TuplesKt.to((Object)"applink_iphone_app_store_id", (Object)"fb_product_applink_iphone_app_store_id"), TuplesKt.to((Object)"applink_iphone_app_name", (Object)"fb_product_applink_iphone_app_name"), TuplesKt.to((Object)"applink_ipad_url", (Object)"fb_product_applink_ipad_url"), TuplesKt.to((Object)"applink_ipad_app_store_id", (Object)"fb_product_applink_ipad_app_store_id"), TuplesKt.to((Object)"value", (Object)"fb_value"), TuplesKt.to((Object)"predicted_ltv", (Object)"fb_predicted_ltv"), TuplesKt.to((Object)"status", (Object)"fb_status"), TuplesKt.to((Object)"delivery_category", (Object)"fb_delivery_category")};
        customDataParamMap = MapsKt.mapOf((Pair[])pairArray);
        pairArray = new Pair[]{TuplesKt.to((Object)"content_ids", (Object)"fb_content_ids"), TuplesKt.to((Object)"content_id", (Object)"fb_content_id"), TuplesKt.to((Object)"iap_is_start_trial", (Object)"fb_iap_is_start_trial"), TuplesKt.to((Object)"iap_client_library_version", (Object)"fb_iap_client_library_version"), TuplesKt.to((Object)"iap_product_classification", (Object)"fb_iap_product_classification"), TuplesKt.to((Object)"iap_product_type", (Object)"fb_iap_product_type"), TuplesKt.to((Object)"iap_subs_period", (Object)"fb_iap_subs_period"), TuplesKt.to((Object)"iap_validation_result", (Object)"fb_iap_validation_result"), TuplesKt.to((Object)"original_transaction_date", (Object)"fb_original_transaction_date"), TuplesKt.to((Object)"original_transaction_id", (Object)"fb_original_transaction_id"), TuplesKt.to((Object)"transaction_date", (Object)"fb_transaction_date"), TuplesKt.to((Object)"transaction_id", (Object)"fb_transaction_id"), TuplesKt.to((Object)"iap_actual_dedup_result", (Object)"fb_iap_actual_dedup_result"), TuplesKt.to((Object)"iap_actual_dedup_key_used", (Object)"fb_iap_actual_dedup_key_used"), TuplesKt.to((Object)"iap_non_deduped_event_time", (Object)"fb_iap_non_deduped_event_time"), TuplesKt.to((Object)"iap_dedupe_event_source", (Object)"fb_iap_dedupe_event_source")};
        iapOperationalDataParamMap = MapsKt.mapOf((Pair[])pairArray);
        measurementOperationalDataParamMap = MapsKt.mapOf((Pair)TuplesKt.to((Object)"pii_source", (Object)"fb_pii_source"));
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0006\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0004\u0012\u0004\u0012\u00020\u00040\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\r"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/processors/AhSdkPipelineProcessor$Companion;", "", "()V", "IAP_OPERATIONAL_PARAMETERS", "", "MEASUREMENT_OPERATIONAL_PARAMETERS", "customDataParamMap", "", "eventNameMap", "getEventNameMap", "()Ljava/util/Map;", "iapOperationalDataParamMap", "measurementOperationalDataParamMap", "signals.cloudbridge.v2.pipeline.processors.ah-sdk-processor.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Map<String, String> getEventNameMap() {
            return eventNameMap;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

