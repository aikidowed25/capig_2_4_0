/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.DataBag
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMeasurementTableDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AppDataDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AppDataFields
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AutomaticParametersData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.AutomaticParametersDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ConversionValueData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.ConversionValueDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomConversionsInfo
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomDataDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData$Companion
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventNameDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.EventTimeDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.OneTrustCookieDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.OneTrustIdDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelSDKProfilingInfoData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.Platform
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.UserAgentClientHints
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.UserDataDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContext
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.WebsiteContextDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.advancedmatching.AdvancedMatchingData
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ActionSourceDataBagItem
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.fbpixel.ConversionLeadsData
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
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagAccessor
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountry
 *  com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsState
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.collections.CollectionsKt
 *  kotlin.collections.MapsKt
 *  kotlin.collections.SetsKt
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data.extensions;

import com.facebook.business.cloudbridge.dataplane.databag.DataBag;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMatchingDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AdvancedMeasurementTableDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AppDataDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AppDataFields;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AutomaticParametersData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.AutomaticParametersDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ClickIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ConversionValueData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.ConversionValueDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomConversionsInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.CustomDataDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.DataBagHttpRequestInfo;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventExperimentDetail;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventMetaInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventNameDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.EventTimeDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.HttpRequestInfoDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.InstanceIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.OneTrustCookieDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.OneTrustIdDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelIDDataBagItem;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.PixelSDKProfilingInfoData;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.Platform;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.UserAgentClientHints;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.UserDataDataBagItem;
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
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagAccessor;
import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagReader;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountry;
import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsState;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.facebook.business.cloudbridge.service.eventbridge.data.textprocessors.TextEscaper;
import com.facebook.business.cloudbridge.service.eventbridge.data.util.CloudbridgeMapFilterKt;
import io.vertx.core.json.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.collections.CollectionsKt;
import kotlin.collections.MapsKt;
import kotlin.collections.SetsKt;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=2, xi=48, d1={"\u0000F\n\u0000\n\u0002\u0010\"\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\u001a\u0014\u0010\u0005\u001a\u0004\u0018\u00010\u0006*\u00020\u00072\u0006\u0010\b\u001a\u00020\t\u001a\u0014\u0010\u0005\u001a\u0004\u0018\u00010\n*\u00020\u000b2\u0006\u0010\b\u001a\u00020\t\u001a\u0014\u0010\u0005\u001a\u0004\u0018\u00010\f*\u00020\r2\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\u0005\u001a\u00020\u000e*\u00020\u000f2\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\u0005\u001a\u00020\u0010*\u00020\u00112\u0006\u0010\b\u001a\u00020\t\u001a\u0012\u0010\u0005\u001a\u00020\u0012*\u00020\u00132\u0006\u0010\b\u001a\u00020\t\"\u0017\u0010\u0000\u001a\b\u0012\u0004\u0012\u00020\u00020\u0001\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0003\u0010\u0004\u00a8\u0006\u0014"}, d2={"DEFINED_CUSTOM_KEYS", "", "", "getDEFINED_CUSTOM_KEYS", "()Ljava/util/Set;", "from", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData;", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/EventMetaInfoData$Companion;", "bag", "Lcom/facebook/business/cloudbridge/dataplane/databag/DataBag;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AppData$Companion;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$AutomaticParameters$Companion;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$Companion;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$CustomData$Companion;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent$UserData$Companion;", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
@SourceDebugExtension(value={"SMAP\nServerSideEventFromDataBagExtension.kt\nKotlin\n*S Kotlin\n*F\n+ 1 ServerSideEventFromDataBagExtension.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/extensions/ServerSideEventFromDataBagExtensionKt\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n+ 4 ArraysJVM.kt\nkotlin/collections/ArraysKt__ArraysJVMKt\n*L\n1#1,282:1\n1#2:283\n774#3:284\n865#3,2:285\n1557#3:287\n1628#3,3:288\n37#4,2:291\n*S KotlinDebug\n*F\n+ 1 ServerSideEventFromDataBagExtension.kt\ncom/facebook/business/cloudbridge/service/eventbridge/data/extensions/ServerSideEventFromDataBagExtensionKt\n*L\n267#1:284\n267#1:285,2\n270#1:287\n270#1:288,3\n276#1:291,2\n*E\n"})
public final class ServerSideEventFromDataBagExtensionKt {
    @NotNull
    private static final Set<String> DEFINED_CUSTOM_KEYS;

    @NotNull
    public static final Set<String> getDEFINED_CUSTOM_KEYS() {
        return DEFINED_CUSTOM_KEYS;
    }

    @NotNull
    public static final ServerSideEvent from(@NotNull ServerSideEvent.Companion $this$from, @NotNull DataBag bag) {
        String string;
        List list;
        String it;
        String sourceChannel;
        EventMetaInfoData eventMetaInfoData;
        Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)bag, (String)"bag");
        Object object = bag.get((DataBagReader)EventNameDataBagItem.INSTANCE);
        Intrinsics.checkNotNull((Object)object);
        String eventName = (String)object;
        String eventID = (String)bag.get((DataBagReader)EventIDDataBagItem.INSTANCE);
        WebsiteContext websiteContext = (WebsiteContext)bag.get((DataBagReader)WebsiteContextDataBagItem.INSTANCE);
        ActionSource actionSource = (ActionSource)bag.get((DataBagReader)ActionSourceDataBagItem.INSTANCE);
        DataProcessingOptionsData dataProcessingOptions = (DataProcessingOptionsData)bag.get((DataBagReader)DataProcessingOptionsDataBagItem.INSTANCE);
        String capigInstanceId = (String)bag.get((DataBagReader)InstanceIDDataBagItem.INSTANCE);
        EventMetaInfoData eventMetaInfoData2 = eventMetaInfoData = ServerSideEventFromDataBagExtensionKt.from(EventMetaInfoData.Companion, bag);
        String string2 = sourceChannel = eventMetaInfoData2 != null ? eventMetaInfoData2.getSourceChannel() : null;
        if (string2 != null) {
            it = string2;
            boolean bl = false;
            list = CollectionsKt.listOf((Object)new Platform(it, "SOURCE", null, 4, null));
        } else {
            list = null;
        }
        List platforms = list;
        Object object2 = ServerSideEventFromDataBagExtensionKt.from(ServerSideEvent.CustomData.Companion, bag);
        WebsiteContext websiteContext2 = websiteContext;
        CharSequence bl = websiteContext2 != null ? websiteContext2.getLocation() : null;
        if (!(bl == null || StringsKt.isBlank((CharSequence)bl))) {
            WebsiteContext websiteContext3 = websiteContext;
            string = websiteContext3 != null ? websiteContext3.getLocation() : null;
        } else {
            WebsiteContext websiteContext4 = websiteContext;
            string = websiteContext4 != null ? websiteContext4.getReferrer() : null;
        }
        it = string;
        WebsiteContext websiteContext5 = websiteContext;
        bl = websiteContext5 != null ? websiteContext5.getReferrer() : null;
        ServerSideEvent.UserData userData = ServerSideEventFromDataBagExtensionKt.from(ServerSideEvent.UserData.Companion, bag);
        DataProcessingOptionsData dataProcessingOptionsData = dataProcessingOptions;
        List list2 = dataProcessingOptionsData != null ? dataProcessingOptionsData.getDataProcessingOptions() : null;
        DataProcessingOptionsData dataProcessingOptionsData2 = dataProcessingOptions;
        DataProcessingOptionsCountry dataProcessingOptionsCountry = dataProcessingOptionsData2 != null ? dataProcessingOptionsData2.getDataProcessingOptionsCountry() : null;
        DataProcessingOptionsData dataProcessingOptionsData3 = dataProcessingOptions;
        DataProcessingOptionsState dataProcessingOptionsState = dataProcessingOptionsData3 != null ? dataProcessingOptionsData3.getDataProcessingOptionsState() : null;
        ServerSideEvent.AppData appData = ServerSideEventFromDataBagExtensionKt.from(ServerSideEvent.AppData.Companion, bag);
        String string3 = (String)bag.get((DataBagReader)AdvancedMeasurementTableDataBagItem.INSTANCE);
        EventMetaInfoData eventMetaInfoData3 = ServerSideEventFromDataBagExtensionKt.from(EventMetaInfoData.Companion, bag);
        ServerSideEvent.AutomaticParameters automaticParameters = ServerSideEventFromDataBagExtensionKt.from(ServerSideEvent.AutomaticParameters.Companion, bag);
        Object $this$from_u24lambda_u241 = object2 = new ServerSideEvent(eventName, userData, (ServerSideEvent.CustomData)object2, it, (String)bl, null, eventID, actionSource, list2, dataProcessingOptionsCountry, dataProcessingOptionsState, appData, string3, eventMetaInfoData3, null, null, capigInstanceId, platforms, automaticParameters, null, null, null, false, null, 16302112, null);
        boolean bl2 = false;
        ((ServerSideEvent)$this$from_u24lambda_u241).setEventTime((String)bag.get((DataBagReader)EventTimeDataBagItem.INSTANCE));
        ((ServerSideEvent)$this$from_u24lambda_u241).setEventTimeMillis(System.currentTimeMillis());
        return object2;
    }

    @NotNull
    public static final ServerSideEvent.UserData from(@NotNull ServerSideEvent.UserData.Companion $this$from, @NotNull DataBag bag) {
        UserAgentClientHints userAgentClientHints;
        Object object;
        Object object2;
        Object object3;
        AdvancedMatchingData advancedMatchingData;
        Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)bag, (String)"bag");
        if (bag.contains((DataBagAccessor)AdvancedMatchingDataBagItem.INSTANCE)) {
            Object object4 = bag.get((DataBagReader)AdvancedMatchingDataBagItem.INSTANCE);
            Intrinsics.checkNotNull((Object)object4);
            advancedMatchingData = (AdvancedMatchingData)object4;
        } else if (bag.contains((DataBagAccessor)UserDataDataBagItem.INSTANCE)) {
            Object object5 = bag.get((DataBagReader)UserDataDataBagItem.INSTANCE);
            Intrinsics.checkNotNull((Object)object5);
            advancedMatchingData = AdvancedMatchingData.Companion.fromUserData(CloudbridgeMapFilterKt.filterNotNullValues((Map)object5));
        } else {
            advancedMatchingData = null;
        }
        AdvancedMatchingData advancedMatchingData2 = advancedMatchingData;
        DataBagHttpRequestInfo httpInfo = (DataBagHttpRequestInfo)bag.get((DataBagReader)HttpRequestInfoDataBagItem.INSTANCE);
        if (advancedMatchingData2 != null && (advancedMatchingData2.getClientHintDeviceModel() != null || advancedMatchingData2.getClientHintPlatformVersion() != null || advancedMatchingData2.getClientHintBrowserFullVersion() != null)) {
            object3 = advancedMatchingData2.getClientHintDeviceModel();
            object2 = advancedMatchingData2.getClientHintPlatformVersion();
            object = advancedMatchingData2.getClientHintBrowserFullVersion();
            userAgentClientHints = new UserAgentClientHints((String)object2, (String)object3, (String)object);
        } else {
            userAgentClientHints = null;
        }
        UserAgentClientHints userAgentClientHints2 = userAgentClientHints;
        AdvancedMatchingData advancedMatchingData3 = advancedMatchingData2;
        object3 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData3 != null ? advancedMatchingData3.getEmail() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData4 = advancedMatchingData2;
        object2 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData4 != null ? advancedMatchingData4.getPhone() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData5 = advancedMatchingData2;
        object = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData5 != null ? advancedMatchingData5.getGender() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData6 = advancedMatchingData2;
        List list = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData6 != null ? advancedMatchingData6.getLastName() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData7 = advancedMatchingData2;
        List list2 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData7 != null ? advancedMatchingData7.getFirstName() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData8 = advancedMatchingData2;
        List list3 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData8 != null ? advancedMatchingData8.getCity() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData9 = advancedMatchingData2;
        List list4 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData9 != null ? advancedMatchingData9.getState() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData10 = advancedMatchingData2;
        List list5 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData10 != null ? advancedMatchingData10.getZip() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData11 = advancedMatchingData2;
        List list6 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData11 != null ? advancedMatchingData11.getCountry() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData12 = advancedMatchingData2;
        String string = advancedMatchingData12 != null ? advancedMatchingData12.getSubscriptionId() : null;
        AdvancedMatchingData advancedMatchingData13 = advancedMatchingData2;
        String string2 = advancedMatchingData13 != null ? advancedMatchingData13.getLeadId() : null;
        AdvancedMatchingData advancedMatchingData14 = advancedMatchingData2;
        String string3 = advancedMatchingData14 != null ? advancedMatchingData14.getFbLoginId() : null;
        AdvancedMatchingData advancedMatchingData15 = advancedMatchingData2;
        List list7 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData15 != null ? advancedMatchingData15.getDateOfBirth() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData16 = advancedMatchingData2;
        List list8 = (advancedMatchingData16 != null ? advancedMatchingData16.getExternalId() : null) != null ? TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData2.getExternalId(), null, 2, null) : CollectionsKt.emptyList();
        DataBagHttpRequestInfo dataBagHttpRequestInfo = httpInfo;
        String string4 = dataBagHttpRequestInfo != null ? dataBagHttpRequestInfo.getUserAgent() : null;
        DataBagHttpRequestInfo dataBagHttpRequestInfo2 = httpInfo;
        String string5 = dataBagHttpRequestInfo2 != null ? dataBagHttpRequestInfo2.getIpAddress() : null;
        String string6 = (String)bag.get((DataBagReader)ClickIDDataBagItem.INSTANCE);
        String string7 = (String)bag.get((DataBagReader)FBPDataBagItem.INSTANCE);
        AdvancedMatchingData advancedMatchingData17 = advancedMatchingData2;
        List list9 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData17 != null ? advancedMatchingData17.getMadid() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData18 = advancedMatchingData2;
        List list10 = TextEscaper.splitOrEmptyList$default(TextEscaper.INSTANCE, advancedMatchingData18 != null ? advancedMatchingData18.getMobileCookie() : null, null, 2, null);
        AdvancedMatchingData advancedMatchingData19 = advancedMatchingData2;
        String string8 = advancedMatchingData19 != null ? advancedMatchingData19.getAppUserId() : null;
        AdvancedMatchingData advancedMatchingData20 = advancedMatchingData2;
        String string9 = advancedMatchingData20 != null ? advancedMatchingData20.getAnonid() : null;
        AdvancedMatchingData advancedMatchingData21 = advancedMatchingData2;
        String string10 = advancedMatchingData21 != null ? advancedMatchingData21.getPageScopedUserid() : null;
        AdvancedMatchingData advancedMatchingData22 = advancedMatchingData2;
        String string11 = advancedMatchingData22 != null ? advancedMatchingData22.getPartnerName() : null;
        AdvancedMatchingData advancedMatchingData23 = advancedMatchingData2;
        String string12 = advancedMatchingData23 != null ? advancedMatchingData23.getPartnerId() : null;
        return new ServerSideEvent.UserData((List)object3, (List)object2, (List)object, list, list2, list3, list4, list5, list6, list7, list9, list10, string8, string9, string10, string11, string12, list8, string5, string4, string6, string7, string, string2, string3, userAgentClientHints2, null, null, 0xC000000, null);
    }

    @Nullable
    public static final ServerSideEvent.AppData from(@NotNull ServerSideEvent.AppData.Companion $this$from, @NotNull DataBag bag) {
        ServerSideEvent.AppData appData;
        Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)bag, (String)"bag");
        AppDataFields appDataFields = (AppDataFields)bag.get((DataBagReader)AppDataDataBagItem.INSTANCE);
        if (appDataFields != null) {
            AppDataFields appData2;
            AppDataFields it = appDataFields;
            boolean bl = false;
            AppDataFields appDataFields2 = appData2 = (AppDataFields)bag.get((DataBagReader)AppDataDataBagItem.INSTANCE);
            AppDataFields appDataFields3 = appData2;
            AppDataFields appDataFields4 = appData2;
            AppDataFields appDataFields5 = appData2;
            AppDataFields appDataFields6 = appData2;
            AppDataFields appDataFields7 = appData2;
            AppDataFields appDataFields8 = appData2;
            AppDataFields appDataFields9 = appData2;
            AppDataFields appDataFields10 = appData2;
            AppDataFields appDataFields11 = appData2;
            AppDataFields appDataFields12 = appData2;
            AppDataFields appDataFields13 = appData2;
            AppDataFields appDataFields14 = appData2;
            appData = new ServerSideEvent.AppData(appDataFields2 != null ? appDataFields2.getAdvertiserTrackingEnabled() : null, appDataFields3 != null ? appDataFields3.getApplicationTrackingEnabled() : null, appDataFields4 != null ? appDataFields4.getConsiderViews() : null, appDataFields5 != null ? appDataFields5.getIncludeDwellData() : null, appDataFields6 != null ? appDataFields6.getIncludeVideoData() : null, appDataFields7 != null ? appDataFields7.getInstallReferrer() : null, appDataFields8 != null ? appDataFields8.getInstallerPackage() : null, appDataFields9 != null ? appDataFields9.getReceiptData() : null, appDataFields10 != null ? appDataFields10.getUrlSchemes() : null, appDataFields11 != null ? appDataFields11.getExtendedDeviceInfo() : null, appDataFields12 != null ? appDataFields12.getWindowsAttributionId() : null, appDataFields13 != null ? appDataFields13.getAamKeys() : null, appDataFields14 != null ? appDataFields14.getCampaignIds() : null, null, 8192, null);
        } else {
            appData = null;
        }
        return appData;
    }

    @Nullable
    public static final EventMetaInfoData from(@NotNull EventMetaInfoData.Companion $this$from, @NotNull DataBag bag) {
        Object object;
        Object object2;
        CharSequence charSequence;
        Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)bag, (String)"bag");
        if (bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE) == null && ((charSequence = (CharSequence)bag.get((DataBagReader)OneTrustIdDataBagItem.INSTANCE)) == null || StringsKt.isBlank((CharSequence)charSequence)) && ((charSequence = (CharSequence)bag.get((DataBagReader)OneTrustCookieDataBagItem.INSTANCE)) == null || StringsKt.isBlank((CharSequence)charSequence))) {
            return null;
        }
        Object object3 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        if (object3 == null || (object3 = object3.getSgwDataSourceId()) == null) {
            object3 = (String)bag.get((DataBagReader)PixelIDDataBagItem.INSTANCE);
        }
        if (object3 != null) {
            Object it = object2 = object3;
            boolean bl = false;
            object = StringsKt.toLongOrNull((String)it) != null ? object2 : null;
        } else {
            object = null;
        }
        Object sgwDataSourceId = object;
        EventMetaInfoData eventMetaInfoData = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        String string = eventMetaInfoData != null ? eventMetaInfoData.getSourceChannel() : null;
        EventMetaInfoData eventMetaInfoData2 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        object2 = eventMetaInfoData2 != null ? eventMetaInfoData2.getCsEst() : null;
        EventMetaInfoData eventMetaInfoData3 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        String string2 = eventMetaInfoData3 != null ? eventMetaInfoData3.getEstSource() : null;
        EventMetaInfoData eventMetaInfoData4 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        String string3 = eventMetaInfoData4 != null ? eventMetaInfoData4.getScriptVersion() : null;
        EventMetaInfoData eventMetaInfoData5 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        String string4 = eventMetaInfoData5 != null ? eventMetaInfoData5.getReleaseSegment() : null;
        EventMetaInfoData eventMetaInfoData6 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        String string5 = eventMetaInfoData6 != null ? eventMetaInfoData6.getConsentStatus() : null;
        EventMetaInfoData eventMetaInfoData7 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        String string6 = eventMetaInfoData7 != null ? eventMetaInfoData7.getDatasetId() : null;
        EventMetaInfoData eventMetaInfoData8 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        PixelSDKProfilingInfoData pixelSDKProfilingInfoData = eventMetaInfoData8 != null ? eventMetaInfoData8.getPixelSdkProfilingInfo() : null;
        String string7 = (String)bag.get((DataBagReader)OneTrustIdDataBagItem.INSTANCE);
        String string8 = (String)bag.get((DataBagReader)OneTrustCookieDataBagItem.INSTANCE);
        EventMetaInfoData eventMetaInfoData9 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        EventExperimentDetail eventExperimentDetail = eventMetaInfoData9 != null ? eventMetaInfoData9.getExperimentDetail() : null;
        EventMetaInfoData eventMetaInfoData10 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        String string9 = eventMetaInfoData10 != null ? eventMetaInfoData10.getTriggerSource() : null;
        EventMetaInfoData eventMetaInfoData11 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        String string10 = eventMetaInfoData11 != null ? eventMetaInfoData11.getIntegrationMethod() : null;
        Object object4 = (EventMetaInfoData)bag.get((DataBagReader)EventMetaInfoDataBagItem.INSTANCE);
        if (object4 == null || (object4 = object4.getTags()) == null) {
            object4 = new LinkedHashSet();
        }
        Object object5 = object4;
        CustomConversionsInfo customConversionsInfo = CustomConversionsInfo.Companion.getPixelCCInfo(bag);
        return new EventMetaInfoData(string, (Boolean)object2, string2, string3, string4, string5, string6, pixelSDKProfilingInfoData, eventExperimentDetail, string9, string10, (Set)object5, customConversionsInfo, (String)sgwDataSourceId, string7, string8, null, 65536, null);
    }

    @Nullable
    public static final ServerSideEvent.AutomaticParameters from(@NotNull ServerSideEvent.AutomaticParameters.Companion $this$from, @NotNull DataBag bag) {
        Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)bag, (String)"bag");
        AutomaticParametersData automaticParametersData = (AutomaticParametersData)bag.get((DataBagReader)AutomaticParametersDataBagItem.INSTANCE);
        if (automaticParametersData == null) {
            return null;
        }
        AutomaticParametersData automaticParametersData2 = automaticParametersData;
        String string = automaticParametersData2.getContents();
        String string2 = automaticParametersData2.getCurrency();
        return new ServerSideEvent.AutomaticParameters(string2, string);
    }

    /*
     * WARNING - void declaration
     */
    @NotNull
    public static final ServerSideEvent.CustomData from(@NotNull ServerSideEvent.CustomData.Companion $this$from, @NotNull DataBag bag) {
        HashMap hashMap;
        Intrinsics.checkNotNullParameter((Object)$this$from, (String)"<this>");
        Intrinsics.checkNotNullParameter((Object)bag, (String)"bag");
        DynamicProductAdsData dynamicProductAdsData = (DynamicProductAdsData)bag.get((DataBagReader)DynamicProductAdsDataBagItem.INSTANCE);
        ConversionValueData conversionValueData = (ConversionValueData)bag.get((DataBagReader)ConversionValueDataBagItem.INSTANCE);
        ConversionLeadsData conversionLeadsData = (ConversionLeadsData)bag.get((DataBagReader)ConversionLeadsDataBagItem.INSTANCE);
        Object object = conversionValueData;
        Object object2 = object != null && (object = object.getValue()) != null ? ((Double)object).toString() : null;
        ConversionValueData conversionValueData2 = conversionValueData;
        String string = conversionValueData2 != null ? conversionValueData2.getCurrency() : null;
        DynamicProductAdsData dynamicProductAdsData2 = dynamicProductAdsData;
        String string2 = dynamicProductAdsData2 != null ? dynamicProductAdsData2.getContentName() : null;
        DynamicProductAdsData dynamicProductAdsData3 = dynamicProductAdsData;
        String string3 = dynamicProductAdsData3 != null ? dynamicProductAdsData3.getContentCategory() : null;
        Object object3 = dynamicProductAdsData;
        Object object4 = object3 != null && (object3 = object3.getContentIds()) != null ? CollectionsKt.toMutableList((Collection)((Collection)object3)) : null;
        Object object5 = dynamicProductAdsData;
        List list = object5 != null && (object5 = object5.getContents()) != null ? CollectionsKt.toMutableList((Collection)((Collection)object5)) : null;
        DynamicProductAdsData dynamicProductAdsData4 = dynamicProductAdsData;
        String string4 = dynamicProductAdsData4 != null ? dynamicProductAdsData4.getContentType() : null;
        DynamicProductAdsData dynamicProductAdsData5 = dynamicProductAdsData;
        String string5 = dynamicProductAdsData5 != null ? dynamicProductAdsData5.getDeliveryCategory() : null;
        String string6 = (String)bag.get((DataBagReader)SearchStringDataBagItem.INSTANCE);
        String string7 = (String)bag.get((DataBagReader)RegistrationStatusDataBagItem.INSTANCE);
        Object object6 = (String)bag.get((DataBagReader)NumItemsDataBagItem.INSTANCE);
        Double d = (Double)bag.get((DataBagReader)PredictedLTVDataBagItem.INSTANCE);
        String string8 = d != null ? d.toString() : null;
        String string9 = (String)bag.get((DataBagReader)OrderIDDataBagItem.INSTANCE);
        ConversionLeadsData conversionLeadsData2 = conversionLeadsData;
        Iterator iterator = conversionLeadsData2 != null ? conversionLeadsData2.getLeadEventSource() : null;
        ConversionLeadsData conversionLeadsData3 = conversionLeadsData;
        String string10 = conversionLeadsData3 != null && (conversionLeadsData3 = conversionLeadsData3.getEventSource()) != null ? conversionLeadsData3.toString() : null;
        Object $this$from_u24lambda_u247 = object2 = new ServerSideEvent.CustomData((String)object2, string, string2, string3, (List)object4, list, string4, string9, string8, (String)object6, string7, string6, null, string5, (String)((Object)iterator), string10, null, 69632, null);
        boolean bl = false;
        Object object7 = $this$from_u24lambda_u247;
        JsonObject jsonObject = (JsonObject)bag.get((DataBagReader)CustomDataDataBagItem.INSTANCE);
        if (jsonObject != null) {
            void $this$toTypedArray$iv;
            void $this$mapTo$iv$iv;
            String field;
            Iterable $this$filterTo$iv$iv;
            void obj;
            string3 = jsonObject;
            object4 = object7;
            boolean bl2 = false;
            Set set = obj.fieldNames();
            Intrinsics.checkNotNullExpressionValue((Object)set, (String)"fieldNames(...)");
            Iterable $this$filter$iv = set;
            boolean $i$f$filter = false;
            object6 = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                field = (String)element$iv$iv;
                boolean bl3 = false;
                if (!(!DEFINED_CUSTOM_KEYS.contains(field) && obj.getValue(field) != null)) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            Iterable $this$map$iv = (List)destination$iv$iv;
            boolean $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                field = (String)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl4 = false;
                collection.add(new Pair((Object)field, obj.getValue(field)));
            }
            $this$map$iv = (List)destination$iv$iv;
            boolean $i$f$toTypedArray = false;
            void thisCollection$iv = $this$toTypedArray$iv;
            Pair[] pairArray = thisCollection$iv.toArray(new Pair[0]);
            Map map = MapsKt.mapOf((Pair[])Arrays.copyOf(pairArray, pairArray.length));
            hashMap = new HashMap(map);
            object7 = object4;
        } else {
            hashMap = null;
        }
        ((ServerSideEvent.CustomData)object7).setCustomProperties(hashMap);
        return object2;
    }

    static {
        Object[] objectArray = new String[]{"content_category", "content_name", "content_type", "currency", "delivery_category", "contents", "num_items", "order_id", "predicted_ltv", "search_string", "status", "value", "content_ids"};
        DEFINED_CUSTOM_KEYS = SetsKt.setOf((Object[])objectArray);
    }
}

