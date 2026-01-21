/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.infra.core.impl.cloudrun;

import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/EventDescriptions;", "", "()V", "Companion", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
public final class EventDescriptions {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static final Map<String, String> PURCHASE_PARAMS;
    @NotNull
    private static final Map<String, String> MAIN_BODY_PARAMS;
    @NotNull
    private static final Map<String, String> CUSTOMER_INFO_PARAMS;
    @NotNull
    private static final Map<String, String> SERVER_EVENT_PARAMS;
    @NotNull
    private static final Map<String, String> CUSTOM_DATA_PARAMS;
    @NotNull
    private static final Map<String, String> APP_DATA_PARAMS;
    @NotNull
    private static final Map<String, String> STORE_DATA_PARAMS;
    @NotNull
    private static final Map<String, String> ORIGINAL_EVENT_DATA_PARAMS;
    @NotNull
    private static final List<Map<String, String>> ALL_PARAMS;

    static {
        Object[] objectArray = new Pair[]{TuplesKt.to((Object)"event_name", (Object)"A standard event or custom event name"), TuplesKt.to((Object)"event_id", (Object)"This ID can be any unique string chosen by the advertiser"), TuplesKt.to((Object)"event_time", (Object)"A Unix timestamp in seconds indicating when the actual event occurred"), TuplesKt.to((Object)"action_source", (Object)"This field allows you to specify where your conversions occurred"), TuplesKt.to((Object)"data_processing_options_country", (Object)"A country that you want to associate to this data processing option"), TuplesKt.to((Object)"em", (Object)"Email"), TuplesKt.to((Object)"ph", (Object)"Phone Number"), TuplesKt.to((Object)"fn", (Object)"First Name"), TuplesKt.to((Object)"ln", (Object)"Last Name"), TuplesKt.to((Object)"ge", (Object)"Gender"), TuplesKt.to((Object)"db", (Object)"Date of Birth"), TuplesKt.to((Object)"ct", (Object)"City"), TuplesKt.to((Object)"st", (Object)"State"), TuplesKt.to((Object)"zp", (Object)"Zip Code"), TuplesKt.to((Object)"country", (Object)"Country"), TuplesKt.to((Object)"client_ip_address", (Object)"Client IP Address"), TuplesKt.to((Object)"client_user_agent", (Object)"Client User Agent"), TuplesKt.to((Object)"fbc", (Object)"Click ID"), TuplesKt.to((Object)"fbp", (Object)"Browser ID"), TuplesKt.to((Object)"page_id", (Object)"Page ID"), TuplesKt.to((Object)"content_name", (Object)"Name of the page or product"), TuplesKt.to((Object)"value", (Object)"The monetary value of the event or transaction"), TuplesKt.to((Object)"currency", (Object)"ISO 4127 code for currency"), TuplesKt.to((Object)"content_type", (Object)"Type of content"), TuplesKt.to((Object)"order_id", (Object)"A unique identifier for an order or purchase"), TuplesKt.to((Object)"num_items", (Object)"number of items at checkout initation"), TuplesKt.to((Object)"status", (Object)"Status of an order, item, or service"), TuplesKt.to((Object)"search_string", (Object)"The user-entered string for search"), TuplesKt.to((Object)"delivery_category", (Object)"The delivery method for online purchases"), TuplesKt.to((Object)"event_source", (Object)"The origin of the event data"), TuplesKt.to((Object)"content_ids", (Object)"Unique ID or array of multiple ids of the products or content"), TuplesKt.to((Object)"contents", (Object)"A list of content objects that represent relevant products in a web event with product information")};
        PURCHASE_PARAMS = MapsKt.mapOf((Pair[])objectArray);
        MAIN_BODY_PARAMS = MapsKt.mapOf((Pair)TuplesKt.to((Object)"data", (Object)"An array of server event objects"));
        objectArray = new Pair[]{TuplesKt.to((Object)"em", (Object)"Email"), TuplesKt.to((Object)"ph", (Object)"Phone Number"), TuplesKt.to((Object)"fn", (Object)"First Name"), TuplesKt.to((Object)"ln", (Object)"Last Name"), TuplesKt.to((Object)"ge", (Object)"Gender"), TuplesKt.to((Object)"db", (Object)"Date of Birth"), TuplesKt.to((Object)"ct", (Object)"City"), TuplesKt.to((Object)"st", (Object)"State"), TuplesKt.to((Object)"zp", (Object)"Zip Code"), TuplesKt.to((Object)"country", (Object)"Country"), TuplesKt.to((Object)"external_id", (Object)"External ID"), TuplesKt.to((Object)"client_ip_address", (Object)"Client IP Address"), TuplesKt.to((Object)"client_user_agent", (Object)"Client User Agent"), TuplesKt.to((Object)"fbc", (Object)"Click ID"), TuplesKt.to((Object)"fbp", (Object)"Browser ID"), TuplesKt.to((Object)"subscription_id", (Object)"Subscription ID"), TuplesKt.to((Object)"fb_login_id", (Object)"Facebook Login ID"), TuplesKt.to((Object)"lead_id", (Object)"Lead ID"), TuplesKt.to((Object)"anon_id", (Object)"Install ID"), TuplesKt.to((Object)"madid", (Object)"Mobile Advertiser ID"), TuplesKt.to((Object)"page_id", (Object)"Page ID"), TuplesKt.to((Object)"page_scoped_user_id", (Object)"Page scoped user ID"), TuplesKt.to((Object)"ctwa_clid", (Object)"Click to WhatsApp ID"), TuplesKt.to((Object)"ig_account_id", (Object)"IG account ID"), TuplesKt.to((Object)"ig_sid", (Object)"Click to Instagram ID"), TuplesKt.to((Object)"mobile_cookie", (Object)"A unique identifier for the user's mobile device"), TuplesKt.to((Object)"app_user_id", (Object)"A unique identifier for the user within the specific app"), TuplesKt.to((Object)"partner_name", (Object)"The name of a partner associated with the event"), TuplesKt.to((Object)"partner_id", (Object)"A unique identifier for the partner"), TuplesKt.to((Object)"user_agent_client_hints", (Object)""), TuplesKt.to((Object)"whatsapp_business_account_id", (Object)"A unique identifier for a WhatsApp Business account")};
        CUSTOMER_INFO_PARAMS = MapsKt.mapOf((Pair[])objectArray);
        objectArray = new Pair[]{TuplesKt.to((Object)"event_name", (Object)"A standard event or custom event name"), TuplesKt.to((Object)"event_time", (Object)"A Unix timestamp in seconds indicating when the actual event occurred"), TuplesKt.to((Object)"user_data", (Object)"A map that contains customer information data"), TuplesKt.to((Object)"custom_data", (Object)"A map that includes additional business data about the event"), TuplesKt.to((Object)"event_source_url", (Object)"The browser URL where the event happened"), TuplesKt.to((Object)"opt_out", (Object)"A flag that indicates we should not use this event for ads delivery optimization"), TuplesKt.to((Object)"event_id", (Object)"This ID can be any unique string chosen by the advertiser"), TuplesKt.to((Object)"action_source", (Object)"This field allows you to specify where your conversions occurred"), TuplesKt.to((Object)"data_processing_options", (Object)"Processing options you would like to enable for a specific event"), TuplesKt.to((Object)"data_processing_options_country", (Object)"A country that you want to associate to this data processing option"), TuplesKt.to((Object)"data_processing_options_state", (Object)"A state that you want to associate to this data processing option"), TuplesKt.to((Object)"referrer_url", (Object)"The HTTP referrer header as observed by the page triggering the Conversions API or Meta Pixel event"), TuplesKt.to((Object)"customer_segmentation", (Object)"Allows advertisers to specify the user segment that the user performing the event belongs to. One of the following: new_customer_to_business, new_customer_to_business_line, new_customer_to_product_area, new_customer_to_medium, existing_customer_to_business, existing_customer_to_business_line, existing_customer_to_product_area, existing_customer_to_medium, customer_in_loyalty_program"), TuplesKt.to((Object)"advanced_measurement_table", (Object)""), TuplesKt.to((Object)"test_event_code", (Object)"Code used to verify that your server events are received correctly by Facebook"), TuplesKt.to((Object)"capig_instance_id", (Object)"The ID of the Conversions API Gateway instance"), TuplesKt.to((Object)"platforms", (Object)"The platforms on which the event occurred"), TuplesKt.to((Object)"messaging_channel", (Object)"The messaging platform that triggered the event")};
        SERVER_EVENT_PARAMS = MapsKt.mapOf((Pair[])objectArray);
        objectArray = new Pair[]{TuplesKt.to((Object)"value", (Object)"The monetary value of the event or transaction"), TuplesKt.to((Object)"currency", (Object)"ISO 4127 code for currency"), TuplesKt.to((Object)"content_name", (Object)"Name of the page or product"), TuplesKt.to((Object)"content_category", (Object)"Category of the page/product"), TuplesKt.to((Object)"content_ids", (Object)"Unique ID or array of multiple ids of the products or content"), TuplesKt.to((Object)"contents", (Object)"A list of content objects that represent relevant products in a web event with product information"), TuplesKt.to((Object)"content_type", (Object)"Type of content"), TuplesKt.to((Object)"order_id", (Object)"A unique identifier for an order or purchase"), TuplesKt.to((Object)"predicted_ltv", (Object)"The predicted lifetime value of a customer or account"), TuplesKt.to((Object)"num_items", (Object)"number of items at checkout initation"), TuplesKt.to((Object)"status", (Object)"Status of an order, item, or service"), TuplesKt.to((Object)"search_string", (Object)"The user-entered string for search"), TuplesKt.to((Object)"item_number", (Object)""), TuplesKt.to((Object)"delivery_category", (Object)"The delivery method for online purchases"), TuplesKt.to((Object)"lead_event_source", (Object)"The source of a lead"), TuplesKt.to((Object)"event_source", (Object)"The origin of the event data"), TuplesKt.to((Object)"sgw_entity_id", (Object)"Signals Gateway entity ID")};
        CUSTOM_DATA_PARAMS = MapsKt.mapOf((Pair[])objectArray);
        objectArray = new Pair[]{TuplesKt.to((Object)"advertiser_tracking_enabled", (Object)"Use this field to specify ATT permission on an iOS 14.5+ device, 0 for disabled and 1 for enabled"), TuplesKt.to((Object)"application_tracking_enabled", (Object)"A person can choose to enable ad tracking on an app level"), TuplesKt.to((Object)"extinfo", (Object)"Extended device information, such as screen width and height"), TuplesKt.to((Object)"campaign_ids", (Object)"An encrypted string and non-user metadata appended to the outbound URL (for example, ad_destination_url) or deep link (for App Aggregated Event Manager) when a user clicked on a link from Facebook"), TuplesKt.to((Object)"install_referrer", (Object)"Third party install referrer, currently available for Android only"), TuplesKt.to((Object)"installer_package", (Object)"Used internally by the Android SDKs"), TuplesKt.to((Object)"url_schemes", (Object)"Used internally by the iOS and Android SDKs"), TuplesKt.to((Object)"windows_attribution_id", (Object)"Attribution token used for Windows 10"), TuplesKt.to((Object)"anon_id", (Object)"Install ID"), TuplesKt.to((Object)"madid", (Object)"Mobile Advertiser ID"), TuplesKt.to((Object)"vendor_id", (Object)"Vendor ID"), TuplesKt.to((Object)"consider_views", (Object)""), TuplesKt.to((Object)"include_dwell_data", (Object)""), TuplesKt.to((Object)"include_video_data", (Object)""), TuplesKt.to((Object)"receipt_data", (Object)"Information related to transaction receipts"), TuplesKt.to((Object)"aam_keys", (Object)"Keys used for Audience and Account Management"), TuplesKt.to((Object)"operational_parameters", (Object)"Parameters that define operational settings or configurations")};
        APP_DATA_PARAMS = MapsKt.mapOf((Pair[])objectArray);
        objectArray = new Pair[]{TuplesKt.to((Object)"brand_page_id", (Object)"ID of the page associated with the brand"), TuplesKt.to((Object)"store_code", (Object)"A unique identifier for the store"), TuplesKt.to((Object)"store_page_id", (Object)"ID of the page associated with the store")};
        STORE_DATA_PARAMS = MapsKt.mapOf((Pair[])objectArray);
        objectArray = new Pair[]{TuplesKt.to((Object)"event_name", (Object)"A standard event or custom event name"), TuplesKt.to((Object)"event_time", (Object)"A Unix timestamp in seconds indicating when the actual event occurred"), TuplesKt.to((Object)"order_id", (Object)"The order ID for this transaction as a string"), TuplesKt.to((Object)"event_id", (Object)"This ID can be any unique string chosen by the advertiser")};
        ORIGINAL_EVENT_DATA_PARAMS = MapsKt.mapOf((Pair[])objectArray);
        objectArray = new Map[]{MAIN_BODY_PARAMS, CUSTOMER_INFO_PARAMS, SERVER_EVENT_PARAMS, CUSTOM_DATA_PARAMS, APP_DATA_PARAMS, STORE_DATA_PARAMS, ORIGINAL_EVENT_DATA_PARAMS};
        ALL_PARAMS = CollectionsKt.listOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001c\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010 \n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\r\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R#\u0010\u0003\u001a\u0014\u0012\u0010\u0012\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u00050\u0004\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u001a\u0010\t\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\n\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\f\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\r\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001d\u0010\u000e\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u001a\u0010\u0011\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u001a\u0010\u0012\u001a\u000e\u0012\u0004\u0012\u00020\u0006\u0012\u0004\u0012\u00020\u00060\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/infra/core/impl/cloudrun/EventDescriptions$Companion;", "", "()V", "ALL_PARAMS", "", "", "", "getALL_PARAMS", "()Ljava/util/List;", "APP_DATA_PARAMS", "CUSTOMER_INFO_PARAMS", "CUSTOM_DATA_PARAMS", "MAIN_BODY_PARAMS", "ORIGINAL_EVENT_DATA_PARAMS", "PURCHASE_PARAMS", "getPURCHASE_PARAMS", "()Ljava/util/Map;", "SERVER_EVENT_PARAMS", "STORE_DATA_PARAMS", "signals.cloudbridge.v2.libs.infra-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        @NotNull
        public final Map<String, String> getPURCHASE_PARAMS() {
            return PURCHASE_PARAMS;
        }

        @NotNull
        public final List<Map<String, String>> getALL_PARAMS() {
            return ALL_PARAMS;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

