/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.DataBag
 *  com.facebook.business.cloudbridge.dataplane.databag.MergeDataBagsKt
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMeasurementTableDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AppDataDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AppDataFields
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AutomaticParametersData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AutomaticParametersDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ConversionValueData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ConversionValueDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomDataDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData$Companion
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventNameDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventTimeDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.TestEventCodeDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.UserAgentClientHints
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.UserData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContext
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContextDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.advancedmatching.AdvancedMatchingData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ActionSourceDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ConversionLeadsData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ConversionLeadsData$EventSource
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ConversionLeadsDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DataProcessingOptionsData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DataProcessingOptionsDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.FBPDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.NumItemsDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.OrderIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.PredictedLTVDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.RegistrationStatusDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.SearchStringDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.extensions;

import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.facebook.business.cloudbridge.dataplane.databag.MergeDataBagsKt;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMeasurementTableDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AppDataDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AppDataFields;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AutomaticParametersData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AutomaticParametersDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ConversionValueData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ConversionValueDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomDataDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventNameDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventTimeDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.TestEventCodeDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.UserAgentClientHints;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.UserData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContext;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContextDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.advancedmatching.AdvancedMatchingData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ActionSourceDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ConversionLeadsData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ConversionLeadsDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DataProcessingOptionsData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DataProcessingOptionsDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.DynamicProductAdsDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.FBPDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.NumItemsDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.OrderIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.PredictedLTVDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.RegistrationStatusDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.SearchStringDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagWriter;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.extensions.ServerSideEventToDataBagExtensionsKt;
import com.facebook.business.cloudbridge.service.eventbridge.data.util.CloudbridgeMapFilterKt;
import io.vertx.core.json.JsonObject;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000:\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00022\b\u0010\u0003\u001a\u0004\u0018\u00010\u0004\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u00052\b\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u001a\u0012\u0010\u0000\u001a\u00020\u0001*\u00020\b2\u0006\u0010\t\u001a\u00020\n\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u000b2\b\u0010\f\u001a\u0004\u0018\u00010\r\u001a\u0014\u0010\u0000\u001a\u00020\u0001*\u00020\u000e2\b\u0010\u000f\u001a\u0004\u0018\u00010\u0010\u00a8\u0006\u0011"}, d2={"toDataBag", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData$Companion;", "eventMetaInfoData", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData$Companion;", "appData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$Companion;", "event", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData$Companion;", "customData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData$Companion;", "userData", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nServerSideEventToDataBagExtensions.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSideEventToDataBagExtensions.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/extensions/ServerSideEventToDataBagExtensionsKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,231:1\n1#2:232\n*E\n"})
public final class ServerSideEventToDataBagExtensionsKt {
    @NotNull
    public static final DataBag toDataBag(@NotNull ServerSideEvent.Companion $this$toDataBag, @NotNull ServerSideEvent event) {
        Intrinsics.checkNotNullParameter((Object)$this$toDataBag, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        DataBag bag = new DataBag(null, null, 3, null);
        bag.set((DataBagWriter)EventNameDataBagItem.INSTANCE, (Object)event.getEventName());
        bag.set((DataBagWriter)EventIDDataBagItem.INSTANCE, (Object)event.getEventId());
        bag.set((DataBagWriter)EventTimeDataBagItem.INSTANCE, (Object)event.getEventTime());
        bag.set((DataBagWriter)WebsiteContextDataBagItem.INSTANCE, (Object)new WebsiteContext(event.getEventSourceUrl(), event.getReferrerUrl()));
        bag.set((DataBagWriter)ActionSourceDataBagItem.INSTANCE, (Object)event.getActionSource());
        bag.set((DataBagWriter)TestEventCodeDataBagItem.INSTANCE, (Object)event.getTestEventCode());
        bag.set((DataBagWriter)InstanceIDDataBagItem.INSTANCE, (Object)event.getCapigInstanceId());
        bag.set((DataBagWriter)DataProcessingOptionsDataBagItem.INSTANCE, (Object)new DataProcessingOptionsData(event.getDataProcessingOptions(), event.getDataProcessingOptionsCountry(), event.getDataProcessingOptionsState()));
        bag.set((DataBagWriter)AdvancedMeasurementTableDataBagItem.INSTANCE, (Object)event.getAdvancedMeasurementTable());
        ServerSideEvent.AutomaticParameters automaticParameters = event.getAutomaticParameters();
        String string = automaticParameters != null ? automaticParameters.getCurrency() : null;
        ServerSideEvent.AutomaticParameters automaticParameters2 = event.getAutomaticParameters();
        String string2 = automaticParameters2 != null ? automaticParameters2.getContents() : null;
        bag.set((DataBagWriter)AutomaticParametersDataBagItem.INSTANCE, (Object)new AutomaticParametersData(string2, string));
        DataBag appDataDataBag = ServerSideEventToDataBagExtensionsKt.toDataBag(ServerSideEvent.AppData.Companion, event.getAppData());
        DataBag customDataDataBag = ServerSideEventToDataBagExtensionsKt.toDataBag(ServerSideEvent.CustomData.Companion, event.getCustomData());
        DataBag userDataDataBag = ServerSideEventToDataBagExtensionsKt.toDataBag(ServerSideEvent.UserData.Companion, event.getUserData());
        DataBag eventMetaInfoDataBag = ServerSideEventToDataBagExtensionsKt.toDataBag(EventMetaInfoData.Companion, event.getEventMetaInfoData());
        DataBag[] dataBagArray = new DataBag[]{bag, appDataDataBag, customDataDataBag, userDataDataBag, eventMetaInfoDataBag};
        return MergeDataBagsKt.mergeDataBags((DataBag[])dataBagArray);
    }

    @NotNull
    public static final DataBag toDataBag(@NotNull ServerSideEvent.UserData.Companion $this$toDataBag, @Nullable ServerSideEvent.UserData userData) {
        DataBag bag;
        block9: {
            Intrinsics.checkNotNullParameter((Object)$this$toDataBag, (String)"<this>");
            bag = new DataBag(null, null, 3, null);
            Function1 transformToString2 = toDataBag.transformToString.1.INSTANCE;
            ServerSideEvent.UserData userData2 = userData;
            if (userData2 == null) break block9;
            ServerSideEvent.UserData it = userData2;
            boolean bl = false;
            UserData userDataMap = new UserData();
            List<String> email = userData.getEmail();
            boolean bl2 = false;
            userDataMap.put("email", (String)transformToString2.invoke(email));
            List<String> phone = userData.getPhone();
            boolean bl3 = false;
            userDataMap.put("phone", (String)transformToString2.invoke(phone));
            List<String> gender = userData.getGender();
            boolean bl4 = false;
            userDataMap.put("gender", (String)transformToString2.invoke(gender));
            List<String> lastName = userData.getLastName();
            boolean bl5 = false;
            userDataMap.put("lastName", (String)transformToString2.invoke(lastName));
            List<String> firstName = userData.getFirstName();
            boolean bl6 = false;
            userDataMap.put("firstName", (String)transformToString2.invoke(firstName));
            List<String> city = userData.getCity();
            boolean bl7 = false;
            userDataMap.put("city", (String)transformToString2.invoke(city));
            List<String> state = userData.getState();
            boolean bl8 = false;
            userDataMap.put("state", (String)transformToString2.invoke(state));
            List<String> zip = userData.getZip();
            boolean bl9 = false;
            userDataMap.put("zip", (String)transformToString2.invoke(zip));
            List<String> country = userData.getCountry();
            boolean bl10 = false;
            userDataMap.put("country", (String)transformToString2.invoke(country));
            String string = userData.getSubscriptionId();
            if (string != null) {
                String subscriptionId = string;
                boolean bl11 = false;
                userDataMap.put("subscription_id", subscriptionId);
            }
            String string2 = userData.getLeadId();
            if (string2 != null) {
                String leadId = string2;
                boolean bl12 = false;
                userDataMap.put("lead_id", leadId);
            }
            String string3 = userData.getFbLoginId();
            if (string3 != null) {
                String fbLoginId = string3;
                boolean bl13 = false;
                userDataMap.put("fb_login_id", fbLoginId);
            }
            List<String> dateOfBirth = userData.getDateOfBirth();
            boolean bl14 = false;
            userDataMap.put("dateOfBirth", (String)transformToString2.invoke(dateOfBirth));
            List<String> externalId = userData.getExternalId();
            boolean bl15 = false;
            userDataMap.put("external_id", (String)transformToString2.invoke(externalId));
            List<String> madid = userData.getMadId();
            boolean bl16 = false;
            userDataMap.put("madid", (String)transformToString2.invoke(madid));
            List<String> mobileCookie = userData.getMobileCookie();
            boolean bl17 = false;
            userDataMap.put("mobile_cookie", (String)transformToString2.invoke(mobileCookie));
            String string4 = userData.getAppUserId();
            if (string4 != null) {
                String appUserId = string4;
                boolean bl18 = false;
                userDataMap.put("app_user_id", appUserId);
            }
            String string5 = userData.getAnonid();
            if (string5 != null) {
                String anonid = string5;
                boolean bl19 = false;
                userDataMap.put("anon_id", anonid);
            }
            String string6 = userData.getPageScopedUserid();
            if (string6 != null) {
                String pageScopedUserid = string6;
                boolean bl20 = false;
                userDataMap.put("page_scoped_user_id", pageScopedUserid);
            }
            String string7 = userData.getPartnerName();
            if (string7 != null) {
                String partnerName = string7;
                boolean bl21 = false;
                userDataMap.put("partner_name", partnerName);
            }
            String string8 = userData.getPartnerId();
            if (string8 != null) {
                String partnerId = string8;
                boolean bl22 = false;
                userDataMap.put("partner_id", partnerId);
            }
            if (userData.getUserAgentClientHints() != null) {
                UserAgentClientHints userAgentClientHintsFromServerEvent = userData.getUserAgentClientHints();
                UserAgentClientHints userAgentClientHints = userAgentClientHintsFromServerEvent;
                ((Map)userDataMap).put("chmd", userAgentClientHints != null ? userAgentClientHints.getDeviceModel() : null);
                UserAgentClientHints userAgentClientHints2 = userAgentClientHintsFromServerEvent;
                ((Map)userDataMap).put("chpv", userAgentClientHints2 != null ? userAgentClientHints2.getPlatformVersion() : null);
                UserAgentClientHints userAgentClientHints3 = userAgentClientHintsFromServerEvent;
                ((Map)userDataMap).put("chfv", userAgentClientHints3 != null ? userAgentClientHints3.getBrowserFullVersion() : null);
            }
            bag.set((DataBagWriter)AdvancedMatchingDataBagItem.INSTANCE, (Object)AdvancedMatchingData.Companion.fromUserData(CloudbridgeMapFilterKt.filterNotNullValues((Map)userDataMap)));
            bag.set((DataBagWriter)ClickIDDataBagItem.INSTANCE, (Object)userData.getClickId());
            bag.set((DataBagWriter)FBPDataBagItem.INSTANCE, (Object)userData.getBrowserId());
        }
        return bag;
    }

    @NotNull
    public static final DataBag toDataBag(@NotNull ServerSideEvent.AppData.Companion $this$toDataBag, @Nullable ServerSideEvent.AppData appData) {
        DataBag bag;
        block0: {
            Intrinsics.checkNotNullParameter((Object)$this$toDataBag, (String)"<this>");
            bag = new DataBag(null, null, 3, null);
            ServerSideEvent.AppData appData2 = appData;
            if (appData2 == null) break block0;
            ServerSideEvent.AppData it = appData2;
            boolean bl = false;
            bag.set((DataBagWriter)AppDataDataBagItem.INSTANCE, (Object)new AppDataFields(appData.getAdvertiserTrackingEnabled(), appData.getApplicationTrackingEnabled(), appData.getConsiderViews(), appData.getIncludeDwellData(), appData.getIncludeVideoData(), appData.getInstallReferrer(), appData.getInstallerPackage(), appData.getReceiptData(), appData.getUrlSchemes(), appData.getExtendedDeviceInfo(), appData.getWindowsAttributionId(), appData.getAamKeys(), appData.getCampaignIds()));
        }
        return bag;
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final DataBag toDataBag(@NotNull ServerSideEvent.CustomData.Companion $this$toDataBag, @Nullable ServerSideEvent.CustomData customData) {
        DataBag bag;
        block2: {
            JsonObject jsonObject;
            Intrinsics.checkNotNullParameter((Object)$this$toDataBag, (String)"<this>");
            bag = new DataBag(null, null, 3, null);
            ServerSideEvent.CustomData customData2 = customData;
            if (customData2 == null) break block2;
            ServerSideEvent.CustomData it = customData2;
            boolean bl = false;
            String string = customData.getValue();
            bag.set((DataBagWriter)ConversionValueDataBagItem.INSTANCE, (Object)new ConversionValueData(string != null ? Double.valueOf(Double.parseDouble(string)) : null, customData.getCurrency()));
            bag.set((DataBagWriter)DynamicProductAdsDataBagItem.INSTANCE, (Object)new DynamicProductAdsData(customData.getContentType(), customData.getContentName(), customData.getDeliveryCategory(), customData.getContentCategory(), customData.getContentIds(), customData.getContents()));
            bag.set((DataBagWriter)SearchStringDataBagItem.INSTANCE, (Object)customData.getSearchString());
            bag.set((DataBagWriter)RegistrationStatusDataBagItem.INSTANCE, (Object)customData.getStatus());
            bag.set((DataBagWriter)NumItemsDataBagItem.INSTANCE, (Object)customData.getNumItems());
            String string2 = customData.getPredictedLtv();
            bag.set((DataBagWriter)PredictedLTVDataBagItem.INSTANCE, (Object)(string2 != null ? Double.valueOf(Double.parseDouble(string2)) : null));
            bag.set((DataBagWriter)OrderIDDataBagItem.INSTANCE, (Object)customData.getOrderId());
            DataBag dataBag = bag;
            DataBagWriter dataBagWriter = (DataBagWriter)CustomDataDataBagItem.INSTANCE;
            HashMap<String, Object> hashMap = customData.getCustomProperties();
            if (hashMap != null) {
                void customProperties;
                HashMap<String, Object> hashMap2 = hashMap;
                DataBagWriter dataBagWriter2 = dataBagWriter;
                DataBag dataBag2 = dataBag;
                boolean bl2 = false;
                JsonObject jsonObject2 = new JsonObject((Map)customProperties);
                dataBag = dataBag2;
                dataBagWriter = dataBagWriter2;
                jsonObject = jsonObject2;
            } else {
                jsonObject = null;
            }
            dataBag.set(dataBagWriter, jsonObject);
            bag.set((DataBagWriter)ConversionLeadsDataBagItem.INSTANCE, (Object)new ConversionLeadsData(customData.getLeadEventSource(), ConversionLeadsData.EventSource.Companion.from(customData.getEventSource())));
        }
        return bag;
    }

    @NotNull
    public static final DataBag toDataBag(@NotNull EventMetaInfoData.Companion $this$toDataBag, @Nullable EventMetaInfoData eventMetaInfoData) {
        DataBag bag;
        block1: {
            Intrinsics.checkNotNullParameter((Object)$this$toDataBag, (String)"<this>");
            bag = new DataBag(null, null, 3, null);
            EventMetaInfoData eventMetaInfoData2 = eventMetaInfoData;
            if (eventMetaInfoData2 == null) break block1;
            EventMetaInfoData it = eventMetaInfoData2;
            boolean bl = false;
            bag.set((DataBagWriter)EventMetaInfoDataBagItem.INSTANCE, (Object)new EventMetaInfoData(eventMetaInfoData.getSourceChannel(), eventMetaInfoData.getCsEst(), eventMetaInfoData.getEstSource(), eventMetaInfoData.getScriptVersion(), eventMetaInfoData.getReleaseSegment(), eventMetaInfoData.getConsentStatus(), eventMetaInfoData.getDatasetId(), eventMetaInfoData.getPixelSdkProfilingInfo(), eventMetaInfoData.getExperimentDetail(), eventMetaInfoData.getTriggerSource(), eventMetaInfoData.getIntegrationMethod(), eventMetaInfoData.getTags(), eventMetaInfoData.getCustomConversionsInfo(), null, null, null, null, 122880, null));
            String string = eventMetaInfoData.getSgwDataSourceId();
            if ((string != null ? StringsKt.toLongOrNull((String)string) : null) != null) {
                bag.set((DataBagWriter)PixelIDDataBagItem.INSTANCE, (Object)eventMetaInfoData.getSgwDataSourceId());
            }
        }
        return bag;
    }
}

