/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.vos;

import java.time.Instant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010$\n\u0002\b\t\n\u0002\u0010\b\n\u0002\bQ\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u00a1\u0002\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0012\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010 \u001a\u0004\u0018\u00010\u0003\u0012\b\u0010!\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\"J\t\u0010D\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010G\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0002\u0010'J\u0010\u0010H\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0002\u0010'J\u0010\u0010I\u001a\u0004\u0018\u00010\u0011H\u00c6\u0003\u00a2\u0006\u0002\u0010'J\u000b\u0010J\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010K\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010O\u001a\u00020\u0005H\u00c6\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010Q\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010R\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010S\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010W\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010X\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0015\u0010Y\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007H\u00c6\u0003J\t\u0010Z\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010[\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\\\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010]\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010^\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010_\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00e2\u0002\u0010`\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00052\u0014\b\u0002\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00072\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0017\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001d\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010 \u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010!\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010aJ\u0013\u0010b\u001a\u00020c2\b\u0010d\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010e\u001a\u00020\u0011H\u00d6\u0001J\t\u0010f\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010$R\u0013\u0010 \u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010$R\u0015\u0010\u0013\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b&\u0010'R\u0015\u0010\u0012\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b)\u0010'R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u0011\u00a2\u0006\n\n\u0002\u0010(\u001a\u0004\b*\u0010'R\u0013\u0010\u001f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010$R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010$R\u0013\u0010\u001e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010$R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b.\u0010$R\u0013\u0010!\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u0010$R\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b0\u0010$R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010$R\u001d\u0010\u0006\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u00103R\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010$R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010$R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010$R\u0011\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u00108R\u0013\u0010\u001d\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010$R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010$R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010$R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010$R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010$R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010$R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010$R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b@\u0010$R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bA\u0010$R\u0013\u0010\u0017\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bB\u0010$R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bC\u0010$\u00a8\u0006g"}, d2={"Lcom/facebook/business/audience/vos/AudienceEventVO;", "", "eventName", "", "eventTime", "Ljava/time/Instant;", "customData", "", "actionSource", "eventSourceUrl", "referrerUrl", "clientIPAddress", "clientUserAgent", "email", "phone", "gender", "birthYear", "", "birthMonth", "birthDay", "firstname", "lastname", "firstInitial", "usState", "city", "zipCode", "country", "madid", "sgwEntityId", "externalId", "clickId", "campaignId", "anonId", "clientSessionId", "(Ljava/lang/String;Ljava/time/Instant;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getActionSource", "()Ljava/lang/String;", "getAnonId", "getBirthDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBirthMonth", "getBirthYear", "getCampaignId", "getCity", "getClickId", "getClientIPAddress", "getClientSessionId", "getClientUserAgent", "getCountry", "getCustomData", "()Ljava/util/Map;", "getEmail", "getEventName", "getEventSourceUrl", "getEventTime", "()Ljava/time/Instant;", "getExternalId", "getFirstInitial", "getFirstname", "getGender", "getLastname", "getMadid", "getPhone", "getReferrerUrl", "getSgwEntityId", "getUsState", "getZipCode", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component27", "component28", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/time/Instant;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/business/audience/vos/AudienceEventVO;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceEventVO {
    @NotNull
    private final String eventName;
    @NotNull
    private final Instant eventTime;
    @NotNull
    private final Map<String, Object> customData;
    @NotNull
    private final String actionSource;
    @Nullable
    private final String eventSourceUrl;
    @Nullable
    private final String referrerUrl;
    @Nullable
    private final String clientIPAddress;
    @Nullable
    private final String clientUserAgent;
    @Nullable
    private final String email;
    @Nullable
    private final String phone;
    @Nullable
    private final String gender;
    @Nullable
    private final Integer birthYear;
    @Nullable
    private final Integer birthMonth;
    @Nullable
    private final Integer birthDay;
    @Nullable
    private final String firstname;
    @Nullable
    private final String lastname;
    @Nullable
    private final String firstInitial;
    @Nullable
    private final String usState;
    @Nullable
    private final String city;
    @Nullable
    private final String zipCode;
    @Nullable
    private final String country;
    @Nullable
    private final String madid;
    @Nullable
    private final String sgwEntityId;
    @Nullable
    private final String externalId;
    @Nullable
    private final String clickId;
    @Nullable
    private final String campaignId;
    @Nullable
    private final String anonId;
    @Nullable
    private final String clientSessionId;

    public AudienceEventVO(@NotNull String eventName, @NotNull Instant eventTime, @NotNull Map<String, ? extends Object> customData, @NotNull String actionSource, @Nullable String eventSourceUrl, @Nullable String referrerUrl, @Nullable String clientIPAddress, @Nullable String clientUserAgent, @Nullable String email, @Nullable String phone, @Nullable String gender, @Nullable Integer birthYear, @Nullable Integer birthMonth, @Nullable Integer birthDay, @Nullable String firstname, @Nullable String lastname, @Nullable String firstInitial, @Nullable String usState, @Nullable String city, @Nullable String zipCode, @Nullable String country, @Nullable String madid, @Nullable String sgwEntityId, @Nullable String externalId, @Nullable String clickId, @Nullable String campaignId, @Nullable String anonId, @Nullable String clientSessionId) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)eventTime, (String)"eventTime");
        Intrinsics.checkNotNullParameter(customData, (String)"customData");
        Intrinsics.checkNotNullParameter((Object)actionSource, (String)"actionSource");
        this.eventName = eventName;
        this.eventTime = eventTime;
        this.customData = customData;
        this.actionSource = actionSource;
        this.eventSourceUrl = eventSourceUrl;
        this.referrerUrl = referrerUrl;
        this.clientIPAddress = clientIPAddress;
        this.clientUserAgent = clientUserAgent;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.birthYear = birthYear;
        this.birthMonth = birthMonth;
        this.birthDay = birthDay;
        this.firstname = firstname;
        this.lastname = lastname;
        this.firstInitial = firstInitial;
        this.usState = usState;
        this.city = city;
        this.zipCode = zipCode;
        this.country = country;
        this.madid = madid;
        this.sgwEntityId = sgwEntityId;
        this.externalId = externalId;
        this.clickId = clickId;
        this.campaignId = campaignId;
        this.anonId = anonId;
        this.clientSessionId = clientSessionId;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final Instant getEventTime() {
        return this.eventTime;
    }

    @NotNull
    public final Map<String, Object> getCustomData() {
        return this.customData;
    }

    @NotNull
    public final String getActionSource() {
        return this.actionSource;
    }

    @Nullable
    public final String getEventSourceUrl() {
        return this.eventSourceUrl;
    }

    @Nullable
    public final String getReferrerUrl() {
        return this.referrerUrl;
    }

    @Nullable
    public final String getClientIPAddress() {
        return this.clientIPAddress;
    }

    @Nullable
    public final String getClientUserAgent() {
        return this.clientUserAgent;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @Nullable
    public final String getGender() {
        return this.gender;
    }

    @Nullable
    public final Integer getBirthYear() {
        return this.birthYear;
    }

    @Nullable
    public final Integer getBirthMonth() {
        return this.birthMonth;
    }

    @Nullable
    public final Integer getBirthDay() {
        return this.birthDay;
    }

    @Nullable
    public final String getFirstname() {
        return this.firstname;
    }

    @Nullable
    public final String getLastname() {
        return this.lastname;
    }

    @Nullable
    public final String getFirstInitial() {
        return this.firstInitial;
    }

    @Nullable
    public final String getUsState() {
        return this.usState;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getZipCode() {
        return this.zipCode;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
    }

    @Nullable
    public final String getMadid() {
        return this.madid;
    }

    @Nullable
    public final String getSgwEntityId() {
        return this.sgwEntityId;
    }

    @Nullable
    public final String getExternalId() {
        return this.externalId;
    }

    @Nullable
    public final String getClickId() {
        return this.clickId;
    }

    @Nullable
    public final String getCampaignId() {
        return this.campaignId;
    }

    @Nullable
    public final String getAnonId() {
        return this.anonId;
    }

    @Nullable
    public final String getClientSessionId() {
        return this.clientSessionId;
    }

    @NotNull
    public final String component1() {
        return this.eventName;
    }

    @NotNull
    public final Instant component2() {
        return this.eventTime;
    }

    @NotNull
    public final Map<String, Object> component3() {
        return this.customData;
    }

    @NotNull
    public final String component4() {
        return this.actionSource;
    }

    @Nullable
    public final String component5() {
        return this.eventSourceUrl;
    }

    @Nullable
    public final String component6() {
        return this.referrerUrl;
    }

    @Nullable
    public final String component7() {
        return this.clientIPAddress;
    }

    @Nullable
    public final String component8() {
        return this.clientUserAgent;
    }

    @Nullable
    public final String component9() {
        return this.email;
    }

    @Nullable
    public final String component10() {
        return this.phone;
    }

    @Nullable
    public final String component11() {
        return this.gender;
    }

    @Nullable
    public final Integer component12() {
        return this.birthYear;
    }

    @Nullable
    public final Integer component13() {
        return this.birthMonth;
    }

    @Nullable
    public final Integer component14() {
        return this.birthDay;
    }

    @Nullable
    public final String component15() {
        return this.firstname;
    }

    @Nullable
    public final String component16() {
        return this.lastname;
    }

    @Nullable
    public final String component17() {
        return this.firstInitial;
    }

    @Nullable
    public final String component18() {
        return this.usState;
    }

    @Nullable
    public final String component19() {
        return this.city;
    }

    @Nullable
    public final String component20() {
        return this.zipCode;
    }

    @Nullable
    public final String component21() {
        return this.country;
    }

    @Nullable
    public final String component22() {
        return this.madid;
    }

    @Nullable
    public final String component23() {
        return this.sgwEntityId;
    }

    @Nullable
    public final String component24() {
        return this.externalId;
    }

    @Nullable
    public final String component25() {
        return this.clickId;
    }

    @Nullable
    public final String component26() {
        return this.campaignId;
    }

    @Nullable
    public final String component27() {
        return this.anonId;
    }

    @Nullable
    public final String component28() {
        return this.clientSessionId;
    }

    @NotNull
    public final AudienceEventVO copy(@NotNull String eventName, @NotNull Instant eventTime, @NotNull Map<String, ? extends Object> customData, @NotNull String actionSource, @Nullable String eventSourceUrl, @Nullable String referrerUrl, @Nullable String clientIPAddress, @Nullable String clientUserAgent, @Nullable String email, @Nullable String phone, @Nullable String gender, @Nullable Integer birthYear, @Nullable Integer birthMonth, @Nullable Integer birthDay, @Nullable String firstname, @Nullable String lastname, @Nullable String firstInitial, @Nullable String usState, @Nullable String city, @Nullable String zipCode, @Nullable String country, @Nullable String madid, @Nullable String sgwEntityId, @Nullable String externalId, @Nullable String clickId, @Nullable String campaignId, @Nullable String anonId, @Nullable String clientSessionId) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter((Object)eventTime, (String)"eventTime");
        Intrinsics.checkNotNullParameter(customData, (String)"customData");
        Intrinsics.checkNotNullParameter((Object)actionSource, (String)"actionSource");
        return new AudienceEventVO(eventName, eventTime, customData, actionSource, eventSourceUrl, referrerUrl, clientIPAddress, clientUserAgent, email, phone, gender, birthYear, birthMonth, birthDay, firstname, lastname, firstInitial, usState, city, zipCode, country, madid, sgwEntityId, externalId, clickId, campaignId, anonId, clientSessionId);
    }

    public static /* synthetic */ AudienceEventVO copy$default(AudienceEventVO audienceEventVO, String string, Instant instant, Map map, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Integer n, Integer n2, Integer n3, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, String string19, String string20, String string21, String string22, String string23, int n4, Object object) {
        if ((n4 & 1) != 0) {
            string = audienceEventVO.eventName;
        }
        if ((n4 & 2) != 0) {
            instant = audienceEventVO.eventTime;
        }
        if ((n4 & 4) != 0) {
            map = audienceEventVO.customData;
        }
        if ((n4 & 8) != 0) {
            string2 = audienceEventVO.actionSource;
        }
        if ((n4 & 0x10) != 0) {
            string3 = audienceEventVO.eventSourceUrl;
        }
        if ((n4 & 0x20) != 0) {
            string4 = audienceEventVO.referrerUrl;
        }
        if ((n4 & 0x40) != 0) {
            string5 = audienceEventVO.clientIPAddress;
        }
        if ((n4 & 0x80) != 0) {
            string6 = audienceEventVO.clientUserAgent;
        }
        if ((n4 & 0x100) != 0) {
            string7 = audienceEventVO.email;
        }
        if ((n4 & 0x200) != 0) {
            string8 = audienceEventVO.phone;
        }
        if ((n4 & 0x400) != 0) {
            string9 = audienceEventVO.gender;
        }
        if ((n4 & 0x800) != 0) {
            n = audienceEventVO.birthYear;
        }
        if ((n4 & 0x1000) != 0) {
            n2 = audienceEventVO.birthMonth;
        }
        if ((n4 & 0x2000) != 0) {
            n3 = audienceEventVO.birthDay;
        }
        if ((n4 & 0x4000) != 0) {
            string10 = audienceEventVO.firstname;
        }
        if ((n4 & 0x8000) != 0) {
            string11 = audienceEventVO.lastname;
        }
        if ((n4 & 0x10000) != 0) {
            string12 = audienceEventVO.firstInitial;
        }
        if ((n4 & 0x20000) != 0) {
            string13 = audienceEventVO.usState;
        }
        if ((n4 & 0x40000) != 0) {
            string14 = audienceEventVO.city;
        }
        if ((n4 & 0x80000) != 0) {
            string15 = audienceEventVO.zipCode;
        }
        if ((n4 & 0x100000) != 0) {
            string16 = audienceEventVO.country;
        }
        if ((n4 & 0x200000) != 0) {
            string17 = audienceEventVO.madid;
        }
        if ((n4 & 0x400000) != 0) {
            string18 = audienceEventVO.sgwEntityId;
        }
        if ((n4 & 0x800000) != 0) {
            string19 = audienceEventVO.externalId;
        }
        if ((n4 & 0x1000000) != 0) {
            string20 = audienceEventVO.clickId;
        }
        if ((n4 & 0x2000000) != 0) {
            string21 = audienceEventVO.campaignId;
        }
        if ((n4 & 0x4000000) != 0) {
            string22 = audienceEventVO.anonId;
        }
        if ((n4 & 0x8000000) != 0) {
            string23 = audienceEventVO.clientSessionId;
        }
        return audienceEventVO.copy(string, instant, map, string2, string3, string4, string5, string6, string7, string8, string9, n, n2, n3, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, string20, string21, string22, string23);
    }

    @NotNull
    public String toString() {
        return "AudienceEventVO(eventName=" + this.eventName + ", eventTime=" + this.eventTime + ", customData=" + this.customData + ", actionSource=" + this.actionSource + ", eventSourceUrl=" + this.eventSourceUrl + ", referrerUrl=" + this.referrerUrl + ", clientIPAddress=" + this.clientIPAddress + ", clientUserAgent=" + this.clientUserAgent + ", email=" + this.email + ", phone=" + this.phone + ", gender=" + this.gender + ", birthYear=" + this.birthYear + ", birthMonth=" + this.birthMonth + ", birthDay=" + this.birthDay + ", firstname=" + this.firstname + ", lastname=" + this.lastname + ", firstInitial=" + this.firstInitial + ", usState=" + this.usState + ", city=" + this.city + ", zipCode=" + this.zipCode + ", country=" + this.country + ", madid=" + this.madid + ", sgwEntityId=" + this.sgwEntityId + ", externalId=" + this.externalId + ", clickId=" + this.clickId + ", campaignId=" + this.campaignId + ", anonId=" + this.anonId + ", clientSessionId=" + this.clientSessionId + ")";
    }

    public int hashCode() {
        int result = this.eventName.hashCode();
        result = result * 31 + this.eventTime.hashCode();
        result = result * 31 + ((Object)this.customData).hashCode();
        result = result * 31 + this.actionSource.hashCode();
        result = result * 31 + (this.eventSourceUrl == null ? 0 : this.eventSourceUrl.hashCode());
        result = result * 31 + (this.referrerUrl == null ? 0 : this.referrerUrl.hashCode());
        result = result * 31 + (this.clientIPAddress == null ? 0 : this.clientIPAddress.hashCode());
        result = result * 31 + (this.clientUserAgent == null ? 0 : this.clientUserAgent.hashCode());
        result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
        result = result * 31 + (this.phone == null ? 0 : this.phone.hashCode());
        result = result * 31 + (this.gender == null ? 0 : this.gender.hashCode());
        result = result * 31 + (this.birthYear == null ? 0 : ((Object)this.birthYear).hashCode());
        result = result * 31 + (this.birthMonth == null ? 0 : ((Object)this.birthMonth).hashCode());
        result = result * 31 + (this.birthDay == null ? 0 : ((Object)this.birthDay).hashCode());
        result = result * 31 + (this.firstname == null ? 0 : this.firstname.hashCode());
        result = result * 31 + (this.lastname == null ? 0 : this.lastname.hashCode());
        result = result * 31 + (this.firstInitial == null ? 0 : this.firstInitial.hashCode());
        result = result * 31 + (this.usState == null ? 0 : this.usState.hashCode());
        result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
        result = result * 31 + (this.zipCode == null ? 0 : this.zipCode.hashCode());
        result = result * 31 + (this.country == null ? 0 : this.country.hashCode());
        result = result * 31 + (this.madid == null ? 0 : this.madid.hashCode());
        result = result * 31 + (this.sgwEntityId == null ? 0 : this.sgwEntityId.hashCode());
        result = result * 31 + (this.externalId == null ? 0 : this.externalId.hashCode());
        result = result * 31 + (this.clickId == null ? 0 : this.clickId.hashCode());
        result = result * 31 + (this.campaignId == null ? 0 : this.campaignId.hashCode());
        result = result * 31 + (this.anonId == null ? 0 : this.anonId.hashCode());
        result = result * 31 + (this.clientSessionId == null ? 0 : this.clientSessionId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceEventVO)) {
            return false;
        }
        AudienceEventVO audienceEventVO = (AudienceEventVO)other;
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)audienceEventVO.eventName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventTime, (Object)audienceEventVO.eventTime)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.customData, audienceEventVO.customData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.actionSource, (Object)audienceEventVO.actionSource)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventSourceUrl, (Object)audienceEventVO.eventSourceUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.referrerUrl, (Object)audienceEventVO.referrerUrl)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientIPAddress, (Object)audienceEventVO.clientIPAddress)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientUserAgent, (Object)audienceEventVO.clientUserAgent)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)audienceEventVO.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)audienceEventVO.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.gender, (Object)audienceEventVO.gender)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthYear, (Object)audienceEventVO.birthYear)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthMonth, (Object)audienceEventVO.birthMonth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthDay, (Object)audienceEventVO.birthDay)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstname, (Object)audienceEventVO.firstname)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastname, (Object)audienceEventVO.lastname)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstInitial, (Object)audienceEventVO.firstInitial)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.usState, (Object)audienceEventVO.usState)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)audienceEventVO.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zipCode, (Object)audienceEventVO.zipCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)audienceEventVO.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.madid, (Object)audienceEventVO.madid)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sgwEntityId, (Object)audienceEventVO.sgwEntityId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.externalId, (Object)audienceEventVO.externalId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clickId, (Object)audienceEventVO.clickId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.campaignId, (Object)audienceEventVO.campaignId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anonId, (Object)audienceEventVO.anonId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.clientSessionId, (Object)audienceEventVO.clientSessionId);
    }
}

