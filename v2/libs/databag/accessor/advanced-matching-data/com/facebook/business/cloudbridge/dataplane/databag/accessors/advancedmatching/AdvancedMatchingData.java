/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagObjectMapper
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  com.fasterxml.jackson.core.json.JsonReadFeature
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  io.vertx.core.json.JsonObject
 *  io.vertx.core.json.jackson.DatabindCodec
 *  kotlin.Metadata
 *  kotlin.Pair
 *  kotlin.TuplesKt
 *  kotlin.collections.MapsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.databag.accessors.advancedmatching;

import com.facebook.business.cloudbridge.dataplane.databag.accessors.types.DataBagObjectMapper;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.core.json.JsonReadFeature;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.vertx.core.json.JsonObject;
import io.vertx.core.json.jackson.DatabindCodec;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Pair;
import kotlin.TuplesKt;
import kotlin.collections.MapsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\bd\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0003\b\u0087\b\u0018\u0000 m2\u00020\u0001:\u0001mB\u00a5\u0002\u0012\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u001bJ\u000b\u0010N\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Y\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Z\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010`\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010c\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010d\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00a9\u0002\u0010f\u001a\u00020\u00002\n\b\u0003\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0003\u0010\u001a\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010g\u001a\u00020h2\b\u0010i\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010j\u001a\u00020kH\u00d6\u0001J\t\u0010l\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u001d\"\u0004\b\u001e\u0010\u001fR\u001c\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010\u001d\"\u0004\b!\u0010\u001fR\u001c\u0010\b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010\u001fR\u001c\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b$\u0010\u001d\"\u0004\b%\u0010\u001fR\u001c\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010\u001d\"\u0004\b'\u0010\u001fR\u001c\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b(\u0010\u001d\"\u0004\b)\u0010\u001fR\u001c\u0010\u000b\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b*\u0010\u001d\"\u0004\b+\u0010\u001fR\u001c\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010\u001d\"\u0004\b-\u0010\u001fR\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b.\u0010\u001d\"\u0004\b/\u0010\u001fR\u001c\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b0\u0010\u001d\"\u0004\b1\u0010\u001fR\u001c\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u0010\u001d\"\u0004\b3\u0010\u001fR\u001c\u0010\u0007\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b4\u0010\u001d\"\u0004\b5\u0010\u001fR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b6\u0010\u001d\"\u0004\b7\u0010\u001fR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b8\u0010\u001d\"\u0004\b9\u0010\u001fR\u001c\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u001d\"\u0004\b;\u0010\u001fR\u001c\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b<\u0010\u001d\"\u0004\b=\u0010\u001fR\u001c\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b>\u0010\u001d\"\u0004\b?\u0010\u001fR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u001d\"\u0004\bA\u0010\u001fR\u001c\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bB\u0010\u001d\"\u0004\bC\u0010\u001fR\u001c\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bD\u0010\u001d\"\u0004\bE\u0010\u001fR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u001d\"\u0004\bG\u0010\u001fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bH\u0010\u001d\"\u0004\bI\u0010\u001fR\u001c\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bJ\u0010\u001d\"\u0004\bK\u0010\u001fR\u001c\u0010\n\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u001d\"\u0004\bM\u0010\u001f\u00a8\u0006n"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/advancedmatching/AdvancedMatchingData;", "", "email", "", "phone", "gender", "lastName", "firstName", "city", "state", "zip", "country", "externalId", "subscriptionId", "leadId", "fbLoginId", "dateOfBirth", "madid", "mobileCookie", "appUserId", "anonid", "pageScopedUserid", "partnerName", "partnerId", "clientHintDeviceModel", "clientHintPlatformVersion", "clientHintBrowserFullVersion", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getAnonid", "()Ljava/lang/String;", "setAnonid", "(Ljava/lang/String;)V", "getAppUserId", "setAppUserId", "getCity", "setCity", "getClientHintBrowserFullVersion", "setClientHintBrowserFullVersion", "getClientHintDeviceModel", "setClientHintDeviceModel", "getClientHintPlatformVersion", "setClientHintPlatformVersion", "getCountry", "setCountry", "getDateOfBirth", "setDateOfBirth", "getEmail", "setEmail", "getExternalId", "setExternalId", "getFbLoginId", "setFbLoginId", "getFirstName", "setFirstName", "getGender", "setGender", "getLastName", "setLastName", "getLeadId", "setLeadId", "getMadid", "setMadid", "getMobileCookie", "setMobileCookie", "getPageScopedUserid", "setPageScopedUserid", "getPartnerId", "setPartnerId", "getPartnerName", "setPartnerName", "getPhone", "setPhone", "getState", "setState", "getSubscriptionId", "setSubscriptionId", "getZip", "setZip", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "equals", "", "other", "hashCode", "", "toString", "Companion", "signals.cloudbridge.v2.libs.databag.accessor.advanced-matching-data.jar-java17"})
public final class AdvancedMatchingData {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private String email;
    @Nullable
    private String phone;
    @Nullable
    private String gender;
    @Nullable
    private String lastName;
    @Nullable
    private String firstName;
    @Nullable
    private String city;
    @Nullable
    private String state;
    @Nullable
    private String zip;
    @Nullable
    private String country;
    @Nullable
    private String externalId;
    @Nullable
    private String subscriptionId;
    @Nullable
    private String leadId;
    @Nullable
    private String fbLoginId;
    @Nullable
    private String dateOfBirth;
    @Nullable
    private String madid;
    @Nullable
    private String mobileCookie;
    @Nullable
    private String appUserId;
    @Nullable
    private String anonid;
    @Nullable
    private String pageScopedUserid;
    @Nullable
    private String partnerName;
    @Nullable
    private String partnerId;
    @Nullable
    private String clientHintDeviceModel;
    @Nullable
    private String clientHintPlatformVersion;
    @Nullable
    private String clientHintBrowserFullVersion;
    @NotNull
    public static final String SEPARATOR = ",";
    @NotNull
    private static final Map<String, String> NORMALIZE_KEY_MAP;
    @NotNull
    private static final ObjectMapper objectMapper;

    public AdvancedMatchingData(@JsonProperty(value="em") @Nullable String email, @JsonProperty(value="ph") @Nullable String phone, @JsonProperty(value="ge") @Nullable String gender, @JsonProperty(value="ln") @Nullable String lastName, @JsonProperty(value="fn") @Nullable String firstName, @JsonProperty(value="ct") @Nullable String city, @JsonProperty(value="st") @Nullable String state, @JsonProperty(value="zp") @Nullable String zip, @JsonProperty(value="country") @Nullable String country, @JsonProperty(value="external_id") @Nullable String externalId, @JsonProperty(value="subscription_id") @Nullable String subscriptionId, @JsonProperty(value="lead_id") @Nullable String leadId, @JsonProperty(value="fb_login_id") @Nullable String fbLoginId, @JsonProperty(value="db") @Nullable String dateOfBirth, @JsonProperty(value="madid") @Nullable String madid, @JsonProperty(value="mobile_cookie") @Nullable String mobileCookie, @JsonProperty(value="app_user_id") @Nullable String appUserId, @JsonProperty(value="anon_id") @Nullable String anonid, @JsonProperty(value="page_scoped_user_id") @Nullable String pageScopedUserid, @JsonProperty(value="partner_name") @Nullable String partnerName, @JsonProperty(value="partner_id") @Nullable String partnerId, @JsonProperty(value="chmd") @Nullable String clientHintDeviceModel, @JsonProperty(value="chpv") @Nullable String clientHintPlatformVersion, @JsonProperty(value="chfv") @Nullable String clientHintBrowserFullVersion) {
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.lastName = lastName;
        this.firstName = firstName;
        this.city = city;
        this.state = state;
        this.zip = zip;
        this.country = country;
        this.externalId = externalId;
        this.subscriptionId = subscriptionId;
        this.leadId = leadId;
        this.fbLoginId = fbLoginId;
        this.dateOfBirth = dateOfBirth;
        this.madid = madid;
        this.mobileCookie = mobileCookie;
        this.appUserId = appUserId;
        this.anonid = anonid;
        this.pageScopedUserid = pageScopedUserid;
        this.partnerName = partnerName;
        this.partnerId = partnerId;
        this.clientHintDeviceModel = clientHintDeviceModel;
        this.clientHintPlatformVersion = clientHintPlatformVersion;
        this.clientHintBrowserFullVersion = clientHintBrowserFullVersion;
    }

    public /* synthetic */ AdvancedMatchingData(String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, String string19, String string20, String string21, String string22, String string23, String string24, int n, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n & 1) != 0) {
            string = null;
        }
        if ((n & 2) != 0) {
            string2 = null;
        }
        if ((n & 4) != 0) {
            string3 = null;
        }
        if ((n & 8) != 0) {
            string4 = null;
        }
        if ((n & 0x10) != 0) {
            string5 = null;
        }
        if ((n & 0x20) != 0) {
            string6 = null;
        }
        if ((n & 0x40) != 0) {
            string7 = null;
        }
        if ((n & 0x80) != 0) {
            string8 = null;
        }
        if ((n & 0x100) != 0) {
            string9 = null;
        }
        if ((n & 0x200) != 0) {
            string10 = null;
        }
        if ((n & 0x400) != 0) {
            string11 = null;
        }
        if ((n & 0x800) != 0) {
            string12 = null;
        }
        if ((n & 0x1000) != 0) {
            string13 = null;
        }
        if ((n & 0x2000) != 0) {
            string14 = null;
        }
        if ((n & 0x4000) != 0) {
            string15 = null;
        }
        if ((n & 0x8000) != 0) {
            string16 = null;
        }
        if ((n & 0x10000) != 0) {
            string17 = null;
        }
        if ((n & 0x20000) != 0) {
            string18 = null;
        }
        if ((n & 0x40000) != 0) {
            string19 = null;
        }
        if ((n & 0x80000) != 0) {
            string20 = null;
        }
        if ((n & 0x100000) != 0) {
            string21 = null;
        }
        if ((n & 0x200000) != 0) {
            string22 = null;
        }
        if ((n & 0x400000) != 0) {
            string23 = null;
        }
        if ((n & 0x800000) != 0) {
            string24 = null;
        }
        this(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, string20, string21, string22, string23, string24);
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    public final void setEmail(@Nullable String string) {
        this.email = string;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    public final void setPhone(@Nullable String string) {
        this.phone = string;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    public final void setGender(@Nullable String string) {
        this.gender = string;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
    }

    public final void setLastName(@Nullable String string) {
        this.lastName = string;
    }

    @Nullable
    public final String getFirstName() {
        return this.firstName;
    }

    public final void setFirstName(@Nullable String string) {
        this.firstName = string;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    public final void setCity(@Nullable String string) {
        this.city = string;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    public final void setState(@Nullable String string) {
        this.state = string;
    }

    @Nullable
    public final String getZip() {
        return this.zip;
    }

    public final void setZip(@Nullable String string) {
        this.zip = string;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    public final void setCountry(@Nullable String string) {
        this.country = string;
    }

    @Nullable
    public final String getExternalId() {
        return this.externalId;
    }

    public final void setExternalId(@Nullable String string) {
        this.externalId = string;
    }

    @Nullable
    public final String getSubscriptionId() {
        return this.subscriptionId;
    }

    public final void setSubscriptionId(@Nullable String string) {
        this.subscriptionId = string;
    }

    @Nullable
    public final String getLeadId() {
        return this.leadId;
    }

    public final void setLeadId(@Nullable String string) {
        this.leadId = string;
    }

    @Nullable
    public final String getFbLoginId() {
        return this.fbLoginId;
    }

    public final void setFbLoginId(@Nullable String string) {
        this.fbLoginId = string;
    }

    @Nullable
    public final String getDateOfBirth() {
        return this.dateOfBirth;
    }

    public final void setDateOfBirth(@Nullable String string) {
        this.dateOfBirth = string;
    }

    @Nullable
    public final String getMadid() {
        return this.madid;
    }

    public final void setMadid(@Nullable String string) {
        this.madid = string;
    }

    @Nullable
    public final String getMobileCookie() {
        return this.mobileCookie;
    }

    public final void setMobileCookie(@Nullable String string) {
        this.mobileCookie = string;
    }

    @Nullable
    public final String getAppUserId() {
        return this.appUserId;
    }

    public final void setAppUserId(@Nullable String string) {
        this.appUserId = string;
    }

    @Nullable
    public final String getAnonid() {
        return this.anonid;
    }

    public final void setAnonid(@Nullable String string) {
        this.anonid = string;
    }

    @Nullable
    public final String getPageScopedUserid() {
        return this.pageScopedUserid;
    }

    public final void setPageScopedUserid(@Nullable String string) {
        this.pageScopedUserid = string;
    }

    @Nullable
    public final String getPartnerName() {
        return this.partnerName;
    }

    public final void setPartnerName(@Nullable String string) {
        this.partnerName = string;
    }

    @Nullable
    public final String getPartnerId() {
        return this.partnerId;
    }

    public final void setPartnerId(@Nullable String string) {
        this.partnerId = string;
    }

    @Nullable
    public final String getClientHintDeviceModel() {
        return this.clientHintDeviceModel;
    }

    public final void setClientHintDeviceModel(@Nullable String string) {
        this.clientHintDeviceModel = string;
    }

    @Nullable
    public final String getClientHintPlatformVersion() {
        return this.clientHintPlatformVersion;
    }

    public final void setClientHintPlatformVersion(@Nullable String string) {
        this.clientHintPlatformVersion = string;
    }

    @Nullable
    public final String getClientHintBrowserFullVersion() {
        return this.clientHintBrowserFullVersion;
    }

    public final void setClientHintBrowserFullVersion(@Nullable String string) {
        this.clientHintBrowserFullVersion = string;
    }

    @Nullable
    public final String component1() {
        return this.email;
    }

    @Nullable
    public final String component2() {
        return this.phone;
    }

    @Nullable
    public final String component3() {
        return this.gender;
    }

    @Nullable
    public final String component4() {
        return this.lastName;
    }

    @Nullable
    public final String component5() {
        return this.firstName;
    }

    @Nullable
    public final String component6() {
        return this.city;
    }

    @Nullable
    public final String component7() {
        return this.state;
    }

    @Nullable
    public final String component8() {
        return this.zip;
    }

    @Nullable
    public final String component9() {
        return this.country;
    }

    @Nullable
    public final String component10() {
        return this.externalId;
    }

    @Nullable
    public final String component11() {
        return this.subscriptionId;
    }

    @Nullable
    public final String component12() {
        return this.leadId;
    }

    @Nullable
    public final String component13() {
        return this.fbLoginId;
    }

    @Nullable
    public final String component14() {
        return this.dateOfBirth;
    }

    @Nullable
    public final String component15() {
        return this.madid;
    }

    @Nullable
    public final String component16() {
        return this.mobileCookie;
    }

    @Nullable
    public final String component17() {
        return this.appUserId;
    }

    @Nullable
    public final String component18() {
        return this.anonid;
    }

    @Nullable
    public final String component19() {
        return this.pageScopedUserid;
    }

    @Nullable
    public final String component20() {
        return this.partnerName;
    }

    @Nullable
    public final String component21() {
        return this.partnerId;
    }

    @Nullable
    public final String component22() {
        return this.clientHintDeviceModel;
    }

    @Nullable
    public final String component23() {
        return this.clientHintPlatformVersion;
    }

    @Nullable
    public final String component24() {
        return this.clientHintBrowserFullVersion;
    }

    @NotNull
    public final AdvancedMatchingData copy(@JsonProperty(value="em") @Nullable String email, @JsonProperty(value="ph") @Nullable String phone, @JsonProperty(value="ge") @Nullable String gender, @JsonProperty(value="ln") @Nullable String lastName, @JsonProperty(value="fn") @Nullable String firstName, @JsonProperty(value="ct") @Nullable String city, @JsonProperty(value="st") @Nullable String state, @JsonProperty(value="zp") @Nullable String zip, @JsonProperty(value="country") @Nullable String country, @JsonProperty(value="external_id") @Nullable String externalId, @JsonProperty(value="subscription_id") @Nullable String subscriptionId, @JsonProperty(value="lead_id") @Nullable String leadId, @JsonProperty(value="fb_login_id") @Nullable String fbLoginId, @JsonProperty(value="db") @Nullable String dateOfBirth, @JsonProperty(value="madid") @Nullable String madid, @JsonProperty(value="mobile_cookie") @Nullable String mobileCookie, @JsonProperty(value="app_user_id") @Nullable String appUserId, @JsonProperty(value="anon_id") @Nullable String anonid, @JsonProperty(value="page_scoped_user_id") @Nullable String pageScopedUserid, @JsonProperty(value="partner_name") @Nullable String partnerName, @JsonProperty(value="partner_id") @Nullable String partnerId, @JsonProperty(value="chmd") @Nullable String clientHintDeviceModel, @JsonProperty(value="chpv") @Nullable String clientHintPlatformVersion, @JsonProperty(value="chfv") @Nullable String clientHintBrowserFullVersion) {
        return new AdvancedMatchingData(email, phone, gender, lastName, firstName, city, state, zip, country, externalId, subscriptionId, leadId, fbLoginId, dateOfBirth, madid, mobileCookie, appUserId, anonid, pageScopedUserid, partnerName, partnerId, clientHintDeviceModel, clientHintPlatformVersion, clientHintBrowserFullVersion);
    }

    public static /* synthetic */ AdvancedMatchingData copy$default(AdvancedMatchingData advancedMatchingData, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, String string19, String string20, String string21, String string22, String string23, String string24, int n, Object object) {
        if ((n & 1) != 0) {
            string = advancedMatchingData.email;
        }
        if ((n & 2) != 0) {
            string2 = advancedMatchingData.phone;
        }
        if ((n & 4) != 0) {
            string3 = advancedMatchingData.gender;
        }
        if ((n & 8) != 0) {
            string4 = advancedMatchingData.lastName;
        }
        if ((n & 0x10) != 0) {
            string5 = advancedMatchingData.firstName;
        }
        if ((n & 0x20) != 0) {
            string6 = advancedMatchingData.city;
        }
        if ((n & 0x40) != 0) {
            string7 = advancedMatchingData.state;
        }
        if ((n & 0x80) != 0) {
            string8 = advancedMatchingData.zip;
        }
        if ((n & 0x100) != 0) {
            string9 = advancedMatchingData.country;
        }
        if ((n & 0x200) != 0) {
            string10 = advancedMatchingData.externalId;
        }
        if ((n & 0x400) != 0) {
            string11 = advancedMatchingData.subscriptionId;
        }
        if ((n & 0x800) != 0) {
            string12 = advancedMatchingData.leadId;
        }
        if ((n & 0x1000) != 0) {
            string13 = advancedMatchingData.fbLoginId;
        }
        if ((n & 0x2000) != 0) {
            string14 = advancedMatchingData.dateOfBirth;
        }
        if ((n & 0x4000) != 0) {
            string15 = advancedMatchingData.madid;
        }
        if ((n & 0x8000) != 0) {
            string16 = advancedMatchingData.mobileCookie;
        }
        if ((n & 0x10000) != 0) {
            string17 = advancedMatchingData.appUserId;
        }
        if ((n & 0x20000) != 0) {
            string18 = advancedMatchingData.anonid;
        }
        if ((n & 0x40000) != 0) {
            string19 = advancedMatchingData.pageScopedUserid;
        }
        if ((n & 0x80000) != 0) {
            string20 = advancedMatchingData.partnerName;
        }
        if ((n & 0x100000) != 0) {
            string21 = advancedMatchingData.partnerId;
        }
        if ((n & 0x200000) != 0) {
            string22 = advancedMatchingData.clientHintDeviceModel;
        }
        if ((n & 0x400000) != 0) {
            string23 = advancedMatchingData.clientHintPlatformVersion;
        }
        if ((n & 0x800000) != 0) {
            string24 = advancedMatchingData.clientHintBrowserFullVersion;
        }
        return advancedMatchingData.copy(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, string20, string21, string22, string23, string24);
    }

    @NotNull
    public String toString() {
        return "AdvancedMatchingData(email=" + this.email + ", phone=" + this.phone + ", gender=" + this.gender + ", lastName=" + this.lastName + ", firstName=" + this.firstName + ", city=" + this.city + ", state=" + this.state + ", zip=" + this.zip + ", country=" + this.country + ", externalId=" + this.externalId + ", subscriptionId=" + this.subscriptionId + ", leadId=" + this.leadId + ", fbLoginId=" + this.fbLoginId + ", dateOfBirth=" + this.dateOfBirth + ", madid=" + this.madid + ", mobileCookie=" + this.mobileCookie + ", appUserId=" + this.appUserId + ", anonid=" + this.anonid + ", pageScopedUserid=" + this.pageScopedUserid + ", partnerName=" + this.partnerName + ", partnerId=" + this.partnerId + ", clientHintDeviceModel=" + this.clientHintDeviceModel + ", clientHintPlatformVersion=" + this.clientHintPlatformVersion + ", clientHintBrowserFullVersion=" + this.clientHintBrowserFullVersion + ")";
    }

    public int hashCode() {
        int result = this.email == null ? 0 : this.email.hashCode();
        result = result * 31 + (this.phone == null ? 0 : this.phone.hashCode());
        result = result * 31 + (this.gender == null ? 0 : this.gender.hashCode());
        result = result * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
        result = result * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
        result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
        result = result * 31 + (this.state == null ? 0 : this.state.hashCode());
        result = result * 31 + (this.zip == null ? 0 : this.zip.hashCode());
        result = result * 31 + (this.country == null ? 0 : this.country.hashCode());
        result = result * 31 + (this.externalId == null ? 0 : this.externalId.hashCode());
        result = result * 31 + (this.subscriptionId == null ? 0 : this.subscriptionId.hashCode());
        result = result * 31 + (this.leadId == null ? 0 : this.leadId.hashCode());
        result = result * 31 + (this.fbLoginId == null ? 0 : this.fbLoginId.hashCode());
        result = result * 31 + (this.dateOfBirth == null ? 0 : this.dateOfBirth.hashCode());
        result = result * 31 + (this.madid == null ? 0 : this.madid.hashCode());
        result = result * 31 + (this.mobileCookie == null ? 0 : this.mobileCookie.hashCode());
        result = result * 31 + (this.appUserId == null ? 0 : this.appUserId.hashCode());
        result = result * 31 + (this.anonid == null ? 0 : this.anonid.hashCode());
        result = result * 31 + (this.pageScopedUserid == null ? 0 : this.pageScopedUserid.hashCode());
        result = result * 31 + (this.partnerName == null ? 0 : this.partnerName.hashCode());
        result = result * 31 + (this.partnerId == null ? 0 : this.partnerId.hashCode());
        result = result * 31 + (this.clientHintDeviceModel == null ? 0 : this.clientHintDeviceModel.hashCode());
        result = result * 31 + (this.clientHintPlatformVersion == null ? 0 : this.clientHintPlatformVersion.hashCode());
        result = result * 31 + (this.clientHintBrowserFullVersion == null ? 0 : this.clientHintBrowserFullVersion.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AdvancedMatchingData)) {
            return false;
        }
        AdvancedMatchingData advancedMatchingData = (AdvancedMatchingData)other;
        if (!Intrinsics.areEqual((Object)this.email, (Object)advancedMatchingData.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)advancedMatchingData.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.gender, (Object)advancedMatchingData.gender)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)advancedMatchingData.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)advancedMatchingData.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)advancedMatchingData.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.state, (Object)advancedMatchingData.state)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zip, (Object)advancedMatchingData.zip)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)advancedMatchingData.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.externalId, (Object)advancedMatchingData.externalId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.subscriptionId, (Object)advancedMatchingData.subscriptionId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.leadId, (Object)advancedMatchingData.leadId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.fbLoginId, (Object)advancedMatchingData.fbLoginId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.dateOfBirth, (Object)advancedMatchingData.dateOfBirth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.madid, (Object)advancedMatchingData.madid)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.mobileCookie, (Object)advancedMatchingData.mobileCookie)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.appUserId, (Object)advancedMatchingData.appUserId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anonid, (Object)advancedMatchingData.anonid)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.pageScopedUserid, (Object)advancedMatchingData.pageScopedUserid)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerName, (Object)advancedMatchingData.partnerName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.partnerId, (Object)advancedMatchingData.partnerId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientHintDeviceModel, (Object)advancedMatchingData.clientHintDeviceModel)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientHintPlatformVersion, (Object)advancedMatchingData.clientHintPlatformVersion)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.clientHintBrowserFullVersion, (Object)advancedMatchingData.clientHintBrowserFullVersion);
    }

    public AdvancedMatchingData() {
        this(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, 0xFFFFFF, null);
    }

    static {
        Pair[] pairArray = new Pair[]{TuplesKt.to((Object)"email", (Object)"em"), TuplesKt.to((Object)"phone", (Object)"ph"), TuplesKt.to((Object)"gender", (Object)"ge"), TuplesKt.to((Object)"dob", (Object)"db"), TuplesKt.to((Object)"dateofbirth", (Object)"db"), TuplesKt.to((Object)"city", (Object)"ct"), TuplesKt.to((Object)"state", (Object)"st"), TuplesKt.to((Object)"lastname", (Object)"ln"), TuplesKt.to((Object)"firstname", (Object)"fn"), TuplesKt.to((Object)"zip", (Object)"zp"), TuplesKt.to((Object)"postal", (Object)"zp"), TuplesKt.to((Object)"extern_id", (Object)"external_id"), TuplesKt.to((Object)"externalid", (Object)"external_id"), TuplesKt.to((Object)"fbloginid", (Object)"fb_login_id"), TuplesKt.to((Object)"pagescopeduserid", (Object)"page_scoped_user_id"), TuplesKt.to((Object)"leadid", (Object)"lead_id"), TuplesKt.to((Object)"anonid", (Object)"anon_id"), TuplesKt.to((Object)"partnername", (Object)"partner_name"), TuplesKt.to((Object)"partnerid", (Object)"partner_id"), TuplesKt.to((Object)"clientHintDeviceModel", (Object)"chmd"), TuplesKt.to((Object)"clientHintPlatformVersion", (Object)"chpv"), TuplesKt.to((Object)"clientHintBrowserFullVersion", (Object)"chfv")};
        NORMALIZE_KEY_MAP = MapsKt.mapOf((Pair[])pairArray);
        ObjectMapper objectMapper = DatabindCodec.mapper().configure(JsonReadFeature.ALLOW_UNESCAPED_CONTROL_CHARS.mappedFeature(), true);
        Intrinsics.checkNotNullExpressionValue((Object)objectMapper, (String)"configure(...)");
        AdvancedMatchingData.objectMapper = objectMapper;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u001c\u0010\t\u001a\u0004\u0018\u00010\n2\u0012\u0010\u000b\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004J\u0018\u0010\f\u001a\u00020\n2\b\u0010\r\u001a\u0004\u0018\u00010\n2\u0006\u0010\u000e\u001a\u00020\u000fR\u001a\u0010\u0003\u001a\u000e\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u00050\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0005X\u0086T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0010"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/advancedmatching/AdvancedMatchingData$Companion;", "", "()V", "NORMALIZE_KEY_MAP", "", "", "SEPARATOR", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "fromUserData", "Lcom/facebook/business/cloudbridge/dataplane/databag/accessors/advancedmatching/AdvancedMatchingData;", "userData", "mergeAdvancedMatchingData", "to", "fromJson", "Lio/vertx/core/json/JsonObject;", "signals.cloudbridge.v2.libs.databag.accessor.advanced-matching-data.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nAdvancedMatchingData.kt\nKotlin\n*S Kotlin\n*F\n+ 1 AdvancedMatchingData.kt\ncom/facebook/business/cloudbridge/dataplane/databag/accessors/advancedmatching/AdvancedMatchingData$Companion\n+ 2 _Maps.kt\nkotlin/collections/MapsKt___MapsKt\n+ 3 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,102:1\n216#2,2:103\n1863#3,2:105\n*S KotlinDebug\n*F\n+ 1 AdvancedMatchingData.kt\ncom/facebook/business/cloudbridge/dataplane/databag/accessors/advancedmatching/AdvancedMatchingData$Companion\n*L\n71#1:103,2\n93#1:105,2\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        @Nullable
        public final AdvancedMatchingData fromUserData(@NotNull Map<String, String> userData) {
            Intrinsics.checkNotNullParameter(userData, (String)"userData");
            Map resolvedData = new LinkedHashMap();
            Map<String, String> $this$forEach$iv = userData;
            boolean $i$f$forEach = false;
            Iterator<Map.Entry<String, String>> iterator = $this$forEach$iv.entrySet().iterator();
            while (iterator.hasNext()) {
                Map.Entry<String, String> element$iv;
                Map.Entry<String, String> entry = element$iv = iterator.next();
                boolean bl = false;
                String key = entry.getKey();
                String value = entry.getValue();
                Map map = NORMALIZE_KEY_MAP;
                String string = key.toLowerCase(Locale.ROOT);
                Intrinsics.checkNotNullExpressionValue((Object)string, (String)"toLowerCase(...)");
                String string2 = (String)map.get(string);
                if (string2 == null) {
                    String string3 = key.toLowerCase(Locale.ROOT);
                    string2 = string3;
                    Intrinsics.checkNotNullExpressionValue((Object)string3, (String)"toLowerCase(...)");
                }
                String resolvedKey = string2;
                if (((CharSequence)value).length() == 0) continue;
                resolvedData.put(resolvedKey, value);
            }
            return (AdvancedMatchingData)DataBagObjectMapper.Companion.mapper().convertValue((Object)resolvedData, AdvancedMatchingData.class);
        }

        @NotNull
        public final AdvancedMatchingData mergeAdvancedMatchingData(@Nullable AdvancedMatchingData to, @NotNull JsonObject fromJson) {
            Intrinsics.checkNotNullParameter((Object)fromJson, (String)"fromJson");
            AdvancedMatchingData advancedMatchingData = to;
            JsonObject toJson = advancedMatchingData != null ? JsonObject.mapFrom((Object)advancedMatchingData) : new JsonObject();
            Set set = fromJson.fieldNames();
            Intrinsics.checkNotNullExpressionValue((Object)set, (String)"fieldNames(...)");
            Iterable $this$forEach$iv = set;
            boolean $i$f$forEach = false;
            for (Object element$iv : $this$forEach$iv) {
                String key = (String)element$iv;
                boolean bl = false;
                if (fromJson.getValue(key) == null) continue;
                toJson.put(key, fromJson.getValue(key));
            }
            Object object = objectMapper.convertValue((Object)toJson, AdvancedMatchingData.class);
            Intrinsics.checkNotNullExpressionValue((Object)object, (String)"convertValue(...)");
            return (AdvancedMatchingData)object;
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

