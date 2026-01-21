/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.enums.EnumEntries
 *  kotlin.enums.EnumEntriesKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import kotlin.Metadata;
import kotlin.enums.EnumEntries;
import kotlin.enums.EnumEntriesKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0000\n\u0002\u0010\u000e\n\u0002\bO\b\u0086\u0081\u0002\u0018\u0000 Q2\b\u0012\u0004\u0012\u00020\u00000\u0001:\u0001QB\u000f\b\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006j\u0002\b\u0007j\u0002\b\bj\u0002\b\tj\u0002\b\nj\u0002\b\u000bj\u0002\b\fj\u0002\b\rj\u0002\b\u000ej\u0002\b\u000fj\u0002\b\u0010j\u0002\b\u0011j\u0002\b\u0012j\u0002\b\u0013j\u0002\b\u0014j\u0002\b\u0015j\u0002\b\u0016j\u0002\b\u0017j\u0002\b\u0018j\u0002\b\u0019j\u0002\b\u001aj\u0002\b\u001bj\u0002\b\u001cj\u0002\b\u001dj\u0002\b\u001ej\u0002\b\u001fj\u0002\b j\u0002\b!j\u0002\b\"j\u0002\b#j\u0002\b$j\u0002\b%j\u0002\b&j\u0002\b'j\u0002\b(j\u0002\b)j\u0002\b*j\u0002\b+j\u0002\b,j\u0002\b-j\u0002\b.j\u0002\b/j\u0002\b0j\u0002\b1j\u0002\b2j\u0002\b3j\u0002\b4j\u0002\b5j\u0002\b6j\u0002\b7j\u0002\b8j\u0002\b9j\u0002\b:j\u0002\b;j\u0002\b<j\u0002\b=j\u0002\b>j\u0002\b?j\u0002\b@j\u0002\bAj\u0002\bBj\u0002\bCj\u0002\bDj\u0002\bEj\u0002\bFj\u0002\bGj\u0002\bHj\u0002\bIj\u0002\bJj\u0002\bKj\u0002\bLj\u0002\bMj\u0002\bNj\u0002\bOj\u0002\bP\u00a8\u0006R"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType;", "", "type", "", "(Ljava/lang/String;ILjava/lang/String;)V", "getType", "()Ljava/lang/String;", "ARTICLE_CONTENT_TIER", "CONTENT_CATEGORY", "CONTENT_IDS", "CONTENT_NAME", "CONTENT_TYPE", "CONTENTS", "DELIVERY_CATEGORY", "IS_SUBSCRIBER", "CURRENCY", "NUM_ITEMS", "OFFER_CODE", "ORDER_ID", "PREDICTED_LTV", "SEARCH_STRING", "STATUS", "SURFACE", "VALUE", "SUBSCRIPTION_TIME", "ITEM_NUMBER", "ATTRIBUTION_DATA", "DESCRIPTION", "LEVEL", "MAX_RATING_VALUE", "PAYMENT_INFO_AVAILABLE", "REGISTRATION_METHOD", "SUCCESS", "ID", "ITEM_PRICE", "QUANTITY", "ANONYMOUS_ID", "CLIENT_IP_ADDRESS", "CLIENT_USER_AGENT", "CITY", "COUNTRY", "DATE_OF_BIRTH", "DATE_OF_BIRTH_DAY", "DATE_OF_BIRTH_MONTH", "DATE_OF_BIRTH_YEAR", "EMAIL", "EXTERNAL_ID", "EXTENDED_DEVICE_INFO", "LEAD_ID", "FB_LOGIN_ID", "FBC", "FBP", "FIRST_NAME", "FIRST_INITIAL", "FIRST_5_FIRST_NAME", "FIRST_5_LAST_NAME", "GENDER", "LAST_NAME", "LONG_FORM_EMAIL", "LONG_FORM_EXTERNAL_ID", "LONG_FORM_GENDER", "LONG_FORM_PHONE", "LONG_FORM_ZIP", "LONG_FORM_DATE_OF_BIRTH", "NAMESPACE_ID", "MOBILE_ADVERTISER_ID", "MOBILE_ATTRIBUTION_ID", "PAGE_ID", "PAGE_SCOPED_USER_ID", "PARTNER_ID", "PARTNER_NAME", "PHONE", "STATE", "SUBSCRIPTION_ID", "ZIP", "APP_USER_ID", "CTWA_CLID", "LOGGING_TARGET", "AD_TYPE", "IG_ACCOUNT_ID", "IG_SID", "Companion", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
public final class IWLParameterType
extends Enum<IWLParameterType> {
    @NotNull
    public static final Companion Companion;
    @NotNull
    private final String type;
    public static final /* enum */ IWLParameterType ARTICLE_CONTENT_TIER;
    public static final /* enum */ IWLParameterType CONTENT_CATEGORY;
    public static final /* enum */ IWLParameterType CONTENT_IDS;
    public static final /* enum */ IWLParameterType CONTENT_NAME;
    public static final /* enum */ IWLParameterType CONTENT_TYPE;
    public static final /* enum */ IWLParameterType CONTENTS;
    public static final /* enum */ IWLParameterType DELIVERY_CATEGORY;
    public static final /* enum */ IWLParameterType IS_SUBSCRIBER;
    public static final /* enum */ IWLParameterType CURRENCY;
    public static final /* enum */ IWLParameterType NUM_ITEMS;
    public static final /* enum */ IWLParameterType OFFER_CODE;
    public static final /* enum */ IWLParameterType ORDER_ID;
    public static final /* enum */ IWLParameterType PREDICTED_LTV;
    public static final /* enum */ IWLParameterType SEARCH_STRING;
    public static final /* enum */ IWLParameterType STATUS;
    public static final /* enum */ IWLParameterType SURFACE;
    public static final /* enum */ IWLParameterType VALUE;
    public static final /* enum */ IWLParameterType SUBSCRIPTION_TIME;
    public static final /* enum */ IWLParameterType ITEM_NUMBER;
    public static final /* enum */ IWLParameterType ATTRIBUTION_DATA;
    public static final /* enum */ IWLParameterType DESCRIPTION;
    public static final /* enum */ IWLParameterType LEVEL;
    public static final /* enum */ IWLParameterType MAX_RATING_VALUE;
    public static final /* enum */ IWLParameterType PAYMENT_INFO_AVAILABLE;
    public static final /* enum */ IWLParameterType REGISTRATION_METHOD;
    public static final /* enum */ IWLParameterType SUCCESS;
    public static final /* enum */ IWLParameterType ID;
    public static final /* enum */ IWLParameterType ITEM_PRICE;
    public static final /* enum */ IWLParameterType QUANTITY;
    public static final /* enum */ IWLParameterType ANONYMOUS_ID;
    public static final /* enum */ IWLParameterType CLIENT_IP_ADDRESS;
    public static final /* enum */ IWLParameterType CLIENT_USER_AGENT;
    public static final /* enum */ IWLParameterType CITY;
    public static final /* enum */ IWLParameterType COUNTRY;
    public static final /* enum */ IWLParameterType DATE_OF_BIRTH;
    public static final /* enum */ IWLParameterType DATE_OF_BIRTH_DAY;
    public static final /* enum */ IWLParameterType DATE_OF_BIRTH_MONTH;
    public static final /* enum */ IWLParameterType DATE_OF_BIRTH_YEAR;
    public static final /* enum */ IWLParameterType EMAIL;
    public static final /* enum */ IWLParameterType EXTERNAL_ID;
    public static final /* enum */ IWLParameterType EXTENDED_DEVICE_INFO;
    public static final /* enum */ IWLParameterType LEAD_ID;
    public static final /* enum */ IWLParameterType FB_LOGIN_ID;
    public static final /* enum */ IWLParameterType FBC;
    public static final /* enum */ IWLParameterType FBP;
    public static final /* enum */ IWLParameterType FIRST_NAME;
    public static final /* enum */ IWLParameterType FIRST_INITIAL;
    public static final /* enum */ IWLParameterType FIRST_5_FIRST_NAME;
    public static final /* enum */ IWLParameterType FIRST_5_LAST_NAME;
    public static final /* enum */ IWLParameterType GENDER;
    public static final /* enum */ IWLParameterType LAST_NAME;
    public static final /* enum */ IWLParameterType LONG_FORM_EMAIL;
    public static final /* enum */ IWLParameterType LONG_FORM_EXTERNAL_ID;
    public static final /* enum */ IWLParameterType LONG_FORM_GENDER;
    public static final /* enum */ IWLParameterType LONG_FORM_PHONE;
    public static final /* enum */ IWLParameterType LONG_FORM_ZIP;
    public static final /* enum */ IWLParameterType LONG_FORM_DATE_OF_BIRTH;
    public static final /* enum */ IWLParameterType NAMESPACE_ID;
    public static final /* enum */ IWLParameterType MOBILE_ADVERTISER_ID;
    public static final /* enum */ IWLParameterType MOBILE_ATTRIBUTION_ID;
    public static final /* enum */ IWLParameterType PAGE_ID;
    public static final /* enum */ IWLParameterType PAGE_SCOPED_USER_ID;
    public static final /* enum */ IWLParameterType PARTNER_ID;
    public static final /* enum */ IWLParameterType PARTNER_NAME;
    public static final /* enum */ IWLParameterType PHONE;
    public static final /* enum */ IWLParameterType STATE;
    public static final /* enum */ IWLParameterType SUBSCRIPTION_ID;
    public static final /* enum */ IWLParameterType ZIP;
    public static final /* enum */ IWLParameterType APP_USER_ID;
    public static final /* enum */ IWLParameterType CTWA_CLID;
    public static final /* enum */ IWLParameterType LOGGING_TARGET;
    public static final /* enum */ IWLParameterType AD_TYPE;
    public static final /* enum */ IWLParameterType IG_ACCOUNT_ID;
    public static final /* enum */ IWLParameterType IG_SID;
    private static final /* synthetic */ IWLParameterType[] $VALUES;
    private static final /* synthetic */ EnumEntries $ENTRIES;

    private IWLParameterType(String type) {
        this.type = type;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    public static IWLParameterType[] values() {
        return (IWLParameterType[])$VALUES.clone();
    }

    public static IWLParameterType valueOf(String value) {
        return Enum.valueOf(IWLParameterType.class, value);
    }

    @NotNull
    public static EnumEntries<IWLParameterType> getEntries() {
        return $ENTRIES;
    }

    static {
        ARTICLE_CONTENT_TIER = new IWLParameterType("article_content_tier");
        CONTENT_CATEGORY = new IWLParameterType("content_category");
        CONTENT_IDS = new IWLParameterType("content_ids");
        CONTENT_NAME = new IWLParameterType("content_name");
        CONTENT_TYPE = new IWLParameterType("content_type");
        CONTENTS = new IWLParameterType("contents");
        DELIVERY_CATEGORY = new IWLParameterType("delivery_category");
        IS_SUBSCRIBER = new IWLParameterType("is_subscriber");
        CURRENCY = new IWLParameterType("currency");
        NUM_ITEMS = new IWLParameterType("num_items");
        OFFER_CODE = new IWLParameterType("offer_code");
        ORDER_ID = new IWLParameterType("order_id");
        PREDICTED_LTV = new IWLParameterType("predicted_ltv");
        SEARCH_STRING = new IWLParameterType("search_string");
        STATUS = new IWLParameterType("status");
        SURFACE = new IWLParameterType("surface");
        VALUE = new IWLParameterType("value");
        SUBSCRIPTION_TIME = new IWLParameterType("subscription_time");
        ITEM_NUMBER = new IWLParameterType("item_number");
        ATTRIBUTION_DATA = new IWLParameterType("attribution_data");
        DESCRIPTION = new IWLParameterType("description");
        LEVEL = new IWLParameterType("level");
        MAX_RATING_VALUE = new IWLParameterType("max_rating_value");
        PAYMENT_INFO_AVAILABLE = new IWLParameterType("payment_info_available");
        REGISTRATION_METHOD = new IWLParameterType("registration_method");
        SUCCESS = new IWLParameterType("success");
        ID = new IWLParameterType("id");
        ITEM_PRICE = new IWLParameterType("item_price");
        QUANTITY = new IWLParameterType("quantity");
        ANONYMOUS_ID = new IWLParameterType("anon_id");
        CLIENT_IP_ADDRESS = new IWLParameterType("client_ip_address");
        CLIENT_USER_AGENT = new IWLParameterType("client_user_agent");
        CITY = new IWLParameterType("ct");
        COUNTRY = new IWLParameterType("country");
        DATE_OF_BIRTH = new IWLParameterType("db");
        DATE_OF_BIRTH_DAY = new IWLParameterType("dobd");
        DATE_OF_BIRTH_MONTH = new IWLParameterType("dobm");
        DATE_OF_BIRTH_YEAR = new IWLParameterType("doby");
        EMAIL = new IWLParameterType("em");
        EXTERNAL_ID = new IWLParameterType("external_id");
        EXTENDED_DEVICE_INFO = new IWLParameterType("extinfo");
        LEAD_ID = new IWLParameterType("lead_id");
        FB_LOGIN_ID = new IWLParameterType("fb_login_id");
        FBC = new IWLParameterType("fbc");
        FBP = new IWLParameterType("fbp");
        FIRST_NAME = new IWLParameterType("fn");
        FIRST_INITIAL = new IWLParameterType("fi");
        FIRST_5_FIRST_NAME = new IWLParameterType("f5first");
        FIRST_5_LAST_NAME = new IWLParameterType("f5last");
        GENDER = new IWLParameterType("ge");
        LAST_NAME = new IWLParameterType("ln");
        LONG_FORM_EMAIL = new IWLParameterType("email");
        LONG_FORM_EXTERNAL_ID = new IWLParameterType("extern_id");
        LONG_FORM_GENDER = new IWLParameterType("gen");
        LONG_FORM_PHONE = new IWLParameterType("phone");
        LONG_FORM_ZIP = new IWLParameterType("zip");
        LONG_FORM_DATE_OF_BIRTH = new IWLParameterType("dob");
        NAMESPACE_ID = new IWLParameterType("namespace");
        MOBILE_ADVERTISER_ID = new IWLParameterType("madid");
        MOBILE_ATTRIBUTION_ID = new IWLParameterType("mobile_cookie");
        PAGE_ID = new IWLParameterType("page_id");
        PAGE_SCOPED_USER_ID = new IWLParameterType("page_scoped_user_id");
        PARTNER_ID = new IWLParameterType("partner_id");
        PARTNER_NAME = new IWLParameterType("partner_name");
        PHONE = new IWLParameterType("ph");
        STATE = new IWLParameterType("st");
        SUBSCRIPTION_ID = new IWLParameterType("subscription_id");
        ZIP = new IWLParameterType("zp");
        APP_USER_ID = new IWLParameterType("app_user_id");
        CTWA_CLID = new IWLParameterType("ctwa_clid");
        LOGGING_TARGET = new IWLParameterType("logging_target");
        AD_TYPE = new IWLParameterType("ad_type");
        IG_ACCOUNT_ID = new IWLParameterType("ig_account_id");
        IG_SID = new IWLParameterType("ig_sid");
        $VALUES = iWLParameterTypeArray = new IWLParameterType[]{IWLParameterType.ARTICLE_CONTENT_TIER, IWLParameterType.CONTENT_CATEGORY, IWLParameterType.CONTENT_IDS, IWLParameterType.CONTENT_NAME, IWLParameterType.CONTENT_TYPE, IWLParameterType.CONTENTS, IWLParameterType.DELIVERY_CATEGORY, IWLParameterType.IS_SUBSCRIBER, IWLParameterType.CURRENCY, IWLParameterType.NUM_ITEMS, IWLParameterType.OFFER_CODE, IWLParameterType.ORDER_ID, IWLParameterType.PREDICTED_LTV, IWLParameterType.SEARCH_STRING, IWLParameterType.STATUS, IWLParameterType.SURFACE, IWLParameterType.VALUE, IWLParameterType.SUBSCRIPTION_TIME, IWLParameterType.ITEM_NUMBER, IWLParameterType.ATTRIBUTION_DATA, IWLParameterType.DESCRIPTION, IWLParameterType.LEVEL, IWLParameterType.MAX_RATING_VALUE, IWLParameterType.PAYMENT_INFO_AVAILABLE, IWLParameterType.REGISTRATION_METHOD, IWLParameterType.SUCCESS, IWLParameterType.ID, IWLParameterType.ITEM_PRICE, IWLParameterType.QUANTITY, IWLParameterType.ANONYMOUS_ID, IWLParameterType.CLIENT_IP_ADDRESS, IWLParameterType.CLIENT_USER_AGENT, IWLParameterType.CITY, IWLParameterType.COUNTRY, IWLParameterType.DATE_OF_BIRTH, IWLParameterType.DATE_OF_BIRTH_DAY, IWLParameterType.DATE_OF_BIRTH_MONTH, IWLParameterType.DATE_OF_BIRTH_YEAR, IWLParameterType.EMAIL, IWLParameterType.EXTERNAL_ID, IWLParameterType.EXTENDED_DEVICE_INFO, IWLParameterType.LEAD_ID, IWLParameterType.FB_LOGIN_ID, IWLParameterType.FBC, IWLParameterType.FBP, IWLParameterType.FIRST_NAME, IWLParameterType.FIRST_INITIAL, IWLParameterType.FIRST_5_FIRST_NAME, IWLParameterType.FIRST_5_LAST_NAME, IWLParameterType.GENDER, IWLParameterType.LAST_NAME, IWLParameterType.LONG_FORM_EMAIL, IWLParameterType.LONG_FORM_EXTERNAL_ID, IWLParameterType.LONG_FORM_GENDER, IWLParameterType.LONG_FORM_PHONE, IWLParameterType.LONG_FORM_ZIP, IWLParameterType.LONG_FORM_DATE_OF_BIRTH, IWLParameterType.NAMESPACE_ID, IWLParameterType.MOBILE_ADVERTISER_ID, IWLParameterType.MOBILE_ATTRIBUTION_ID, IWLParameterType.PAGE_ID, IWLParameterType.PAGE_SCOPED_USER_ID, IWLParameterType.PARTNER_ID, IWLParameterType.PARTNER_NAME, IWLParameterType.PHONE, IWLParameterType.STATE, IWLParameterType.SUBSCRIPTION_ID, IWLParameterType.ZIP, IWLParameterType.APP_USER_ID, IWLParameterType.CTWA_CLID, IWLParameterType.LOGGING_TARGET, IWLParameterType.AD_TYPE, IWLParameterType.IG_ACCOUNT_ID, IWLParameterType.IG_SID};
        $ENTRIES = EnumEntriesKt.enumEntries((Enum[])$VALUES);
        Companion = new Companion(null);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0010\u0010\u0003\u001a\u0004\u0018\u00010\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType$Companion;", "", "()V", "fromType", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType;", "type", "", "signals.cloudbridge.v2.libs.config.gateway-pixel-config.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nIWLParameter.kt\nKotlin\n*S Kotlin\n*F\n+ 1 IWLParameter.kt\ncom/facebook/business/cloudbridge/storage/config/dataobjects/IWLParameterType$Companion\n+ 2 fake.kt\nkotlin/jvm/internal/FakeKt\n*L\n1#1,168:1\n1#2:169\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final IWLParameterType fromType(@NotNull String type) {
            IWLParameterType iWLParameterType;
            block1: {
                Intrinsics.checkNotNullParameter((Object)type, (String)"type");
                IWLParameterType[] iWLParameterTypeArray = IWLParameterType.values();
                int n = iWLParameterTypeArray.length;
                for (int i = 0; i < n; ++i) {
                    IWLParameterType iWLParameterType2;
                    IWLParameterType it = iWLParameterType2 = iWLParameterTypeArray[i];
                    boolean bl = false;
                    if (!Intrinsics.areEqual((Object)it.getType(), (Object)type)) continue;
                    iWLParameterType = iWLParameterType2;
                    break block1;
                }
                iWLParameterType = null;
            }
            return iWLParameterType;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

