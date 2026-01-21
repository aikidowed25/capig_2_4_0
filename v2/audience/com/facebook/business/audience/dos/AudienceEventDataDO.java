/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.dos;

import java.time.Instant;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0010$\n\u0002\b\u0004\n\u0002\u0010\b\n\u0002\b\u0012\n\u0002\u0018\u0002\n\u0002\b>\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u008b\u0002\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0012\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u000b\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u0017\u001a\u00020\u0003\u0012\b\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u0012\u0006\u0010\u001d\u001a\u00020\u001e\u0012\u0006\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\u0002\u0010 J\u000b\u0010@\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010A\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010B\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010C\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010D\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010E\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010F\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010G\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010H\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010I\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010J\u001a\u00020\u0003H\u00c6\u0003J\t\u0010K\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010L\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010M\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010N\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010O\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010P\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\t\u0010Q\u001a\u00020\u001eH\u00c6\u0003J\t\u0010R\u001a\u00020\u001eH\u00c6\u0003J\u0015\u0010S\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006H\u00c6\u0003J\u000b\u0010T\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010U\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010V\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010W\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010$J\u0010\u0010X\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010$J\u0010\u0010Y\u001a\u0004\u0018\u00010\u000bH\u00c6\u0003\u00a2\u0006\u0002\u0010$J\u00c8\u0002\u0010Z\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\u0014\b\u0002\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u00062\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u000b2\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0016\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u0017\u001a\u00020\u00032\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0019\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001a\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u001c\u001a\u0004\u0018\u00010\u00032\b\b\u0002\u0010\u001d\u001a\u00020\u001e2\b\b\u0002\u0010\u001f\u001a\u00020\u001eH\u00c6\u0001\u00a2\u0006\u0002\u0010[J\u0013\u0010\\\u001a\u00020]2\b\u0010^\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010_\u001a\u00020\u000bH\u00d6\u0001J\t\u0010`\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u001c\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\"R\u0015\u0010\r\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010%\u001a\u0004\b#\u0010$R\u0015\u0010\f\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010%\u001a\u0004\b&\u0010$R\u0015\u0010\n\u001a\u0004\u0018\u00010\u000b\u00a2\u0006\n\n\u0002\u0010%\u001a\u0004\b'\u0010$R\u0013\u0010\u0019\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\"R\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\"R\u0013\u0010\u0018\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\"R\u0013\u0010\u001b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\"R\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\"R\u0011\u0010\u001f\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010.R\u001d\u0010\u0005\u001a\u000e\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u00010\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b/\u00100R\u0011\u0010\u0017\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b1\u0010\"R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b2\u0010\"R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b3\u0010\"R\u0011\u0010\u001d\u001a\u00020\u001e\u00a2\u0006\b\n\u0000\u001a\u0004\b4\u0010.R\u0013\u0010\u0016\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b5\u0010\"R\u0013\u0010\u0010\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b6\u0010\"R\u0013\u0010\u000e\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b7\u0010\"R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b8\u0010\"R\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b9\u0010\"R\u0013\u0010\u000f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b:\u0010\"R\u0013\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b;\u0010\"R\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b<\u0010\"R\u0013\u0010\u001a\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b=\u0010\"R\u0013\u0010\u0011\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b>\u0010\"R\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b?\u0010\"\u00a8\u0006a"}, d2={"Lcom/facebook/business/audience/dos/AudienceEventDataDO;", "", "id", "", "eventName", "customData", "", "email", "phone", "gender", "birthYear", "", "birthMonth", "birthDay", "firstName", "lastName", "firstInitial", "usState", "city", "zipCode", "country", "madid", "externalId", "deviceType", "clickId", "campaignId", "sgwEntityId", "clientSessionId", "anonId", "eventTimestamp", "Ljava/time/Instant;", "createdOn", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;Ljava/time/Instant;)V", "getAnonId", "()Ljava/lang/String;", "getBirthDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBirthMonth", "getBirthYear", "getCampaignId", "getCity", "getClickId", "getClientSessionId", "getCountry", "getCreatedOn", "()Ljava/time/Instant;", "getCustomData", "()Ljava/util/Map;", "getDeviceType", "getEmail", "getEventName", "getEventTimestamp", "getExternalId", "getFirstInitial", "getFirstName", "getGender", "getId", "getLastName", "getMadid", "getPhone", "getSgwEntityId", "getUsState", "getZipCode", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component19", "component2", "component20", "component21", "component22", "component23", "component24", "component25", "component26", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/time/Instant;Ljava/time/Instant;)Lcom/facebook/business/audience/dos/AudienceEventDataDO;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceEventDataDO {
    @Nullable
    private final String id;
    @NotNull
    private final String eventName;
    @NotNull
    private final Map<String, Object> customData;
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
    private final String firstName;
    @Nullable
    private final String lastName;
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
    private final String externalId;
    @NotNull
    private final String deviceType;
    @Nullable
    private final String clickId;
    @Nullable
    private final String campaignId;
    @Nullable
    private final String sgwEntityId;
    @Nullable
    private final String clientSessionId;
    @Nullable
    private final String anonId;
    @NotNull
    private final Instant eventTimestamp;
    @NotNull
    private final Instant createdOn;

    public AudienceEventDataDO(@Nullable String id, @NotNull String eventName, @NotNull Map<String, ? extends Object> customData, @Nullable String email, @Nullable String phone, @Nullable String gender, @Nullable Integer birthYear, @Nullable Integer birthMonth, @Nullable Integer birthDay, @Nullable String firstName, @Nullable String lastName, @Nullable String firstInitial, @Nullable String usState, @Nullable String city, @Nullable String zipCode, @Nullable String country, @Nullable String madid, @Nullable String externalId, @NotNull String deviceType, @Nullable String clickId, @Nullable String campaignId, @Nullable String sgwEntityId, @Nullable String clientSessionId, @Nullable String anonId, @NotNull Instant eventTimestamp, @NotNull Instant createdOn) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter(customData, (String)"customData");
        Intrinsics.checkNotNullParameter((Object)deviceType, (String)"deviceType");
        Intrinsics.checkNotNullParameter((Object)eventTimestamp, (String)"eventTimestamp");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        this.id = id;
        this.eventName = eventName;
        this.customData = customData;
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.birthYear = birthYear;
        this.birthMonth = birthMonth;
        this.birthDay = birthDay;
        this.firstName = firstName;
        this.lastName = lastName;
        this.firstInitial = firstInitial;
        this.usState = usState;
        this.city = city;
        this.zipCode = zipCode;
        this.country = country;
        this.madid = madid;
        this.externalId = externalId;
        this.deviceType = deviceType;
        this.clickId = clickId;
        this.campaignId = campaignId;
        this.sgwEntityId = sgwEntityId;
        this.clientSessionId = clientSessionId;
        this.anonId = anonId;
        this.eventTimestamp = eventTimestamp;
        this.createdOn = createdOn;
    }

    @Nullable
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @NotNull
    public final Map<String, Object> getCustomData() {
        return this.customData;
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
    public final String getFirstName() {
        return this.firstName;
    }

    @Nullable
    public final String getLastName() {
        return this.lastName;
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
    public final String getExternalId() {
        return this.externalId;
    }

    @NotNull
    public final String getDeviceType() {
        return this.deviceType;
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
    public final String getSgwEntityId() {
        return this.sgwEntityId;
    }

    @Nullable
    public final String getClientSessionId() {
        return this.clientSessionId;
    }

    @Nullable
    public final String getAnonId() {
        return this.anonId;
    }

    @NotNull
    public final Instant getEventTimestamp() {
        return this.eventTimestamp;
    }

    @NotNull
    public final Instant getCreatedOn() {
        return this.createdOn;
    }

    @Nullable
    public final String component1() {
        return this.id;
    }

    @NotNull
    public final String component2() {
        return this.eventName;
    }

    @NotNull
    public final Map<String, Object> component3() {
        return this.customData;
    }

    @Nullable
    public final String component4() {
        return this.email;
    }

    @Nullable
    public final String component5() {
        return this.phone;
    }

    @Nullable
    public final String component6() {
        return this.gender;
    }

    @Nullable
    public final Integer component7() {
        return this.birthYear;
    }

    @Nullable
    public final Integer component8() {
        return this.birthMonth;
    }

    @Nullable
    public final Integer component9() {
        return this.birthDay;
    }

    @Nullable
    public final String component10() {
        return this.firstName;
    }

    @Nullable
    public final String component11() {
        return this.lastName;
    }

    @Nullable
    public final String component12() {
        return this.firstInitial;
    }

    @Nullable
    public final String component13() {
        return this.usState;
    }

    @Nullable
    public final String component14() {
        return this.city;
    }

    @Nullable
    public final String component15() {
        return this.zipCode;
    }

    @Nullable
    public final String component16() {
        return this.country;
    }

    @Nullable
    public final String component17() {
        return this.madid;
    }

    @Nullable
    public final String component18() {
        return this.externalId;
    }

    @NotNull
    public final String component19() {
        return this.deviceType;
    }

    @Nullable
    public final String component20() {
        return this.clickId;
    }

    @Nullable
    public final String component21() {
        return this.campaignId;
    }

    @Nullable
    public final String component22() {
        return this.sgwEntityId;
    }

    @Nullable
    public final String component23() {
        return this.clientSessionId;
    }

    @Nullable
    public final String component24() {
        return this.anonId;
    }

    @NotNull
    public final Instant component25() {
        return this.eventTimestamp;
    }

    @NotNull
    public final Instant component26() {
        return this.createdOn;
    }

    @NotNull
    public final AudienceEventDataDO copy(@Nullable String id, @NotNull String eventName, @NotNull Map<String, ? extends Object> customData, @Nullable String email, @Nullable String phone, @Nullable String gender, @Nullable Integer birthYear, @Nullable Integer birthMonth, @Nullable Integer birthDay, @Nullable String firstName, @Nullable String lastName, @Nullable String firstInitial, @Nullable String usState, @Nullable String city, @Nullable String zipCode, @Nullable String country, @Nullable String madid, @Nullable String externalId, @NotNull String deviceType, @Nullable String clickId, @Nullable String campaignId, @Nullable String sgwEntityId, @Nullable String clientSessionId, @Nullable String anonId, @NotNull Instant eventTimestamp, @NotNull Instant createdOn) {
        Intrinsics.checkNotNullParameter((Object)eventName, (String)"eventName");
        Intrinsics.checkNotNullParameter(customData, (String)"customData");
        Intrinsics.checkNotNullParameter((Object)deviceType, (String)"deviceType");
        Intrinsics.checkNotNullParameter((Object)eventTimestamp, (String)"eventTimestamp");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        return new AudienceEventDataDO(id, eventName, customData, email, phone, gender, birthYear, birthMonth, birthDay, firstName, lastName, firstInitial, usState, city, zipCode, country, madid, externalId, deviceType, clickId, campaignId, sgwEntityId, clientSessionId, anonId, eventTimestamp, createdOn);
    }

    public static /* synthetic */ AudienceEventDataDO copy$default(AudienceEventDataDO audienceEventDataDO, String string, String string2, Map map, String string3, String string4, String string5, Integer n, Integer n2, Integer n3, String string6, String string7, String string8, String string9, String string10, String string11, String string12, String string13, String string14, String string15, String string16, String string17, String string18, String string19, String string20, Instant instant, Instant instant2, int n4, Object object) {
        if ((n4 & 1) != 0) {
            string = audienceEventDataDO.id;
        }
        if ((n4 & 2) != 0) {
            string2 = audienceEventDataDO.eventName;
        }
        if ((n4 & 4) != 0) {
            map = audienceEventDataDO.customData;
        }
        if ((n4 & 8) != 0) {
            string3 = audienceEventDataDO.email;
        }
        if ((n4 & 0x10) != 0) {
            string4 = audienceEventDataDO.phone;
        }
        if ((n4 & 0x20) != 0) {
            string5 = audienceEventDataDO.gender;
        }
        if ((n4 & 0x40) != 0) {
            n = audienceEventDataDO.birthYear;
        }
        if ((n4 & 0x80) != 0) {
            n2 = audienceEventDataDO.birthMonth;
        }
        if ((n4 & 0x100) != 0) {
            n3 = audienceEventDataDO.birthDay;
        }
        if ((n4 & 0x200) != 0) {
            string6 = audienceEventDataDO.firstName;
        }
        if ((n4 & 0x400) != 0) {
            string7 = audienceEventDataDO.lastName;
        }
        if ((n4 & 0x800) != 0) {
            string8 = audienceEventDataDO.firstInitial;
        }
        if ((n4 & 0x1000) != 0) {
            string9 = audienceEventDataDO.usState;
        }
        if ((n4 & 0x2000) != 0) {
            string10 = audienceEventDataDO.city;
        }
        if ((n4 & 0x4000) != 0) {
            string11 = audienceEventDataDO.zipCode;
        }
        if ((n4 & 0x8000) != 0) {
            string12 = audienceEventDataDO.country;
        }
        if ((n4 & 0x10000) != 0) {
            string13 = audienceEventDataDO.madid;
        }
        if ((n4 & 0x20000) != 0) {
            string14 = audienceEventDataDO.externalId;
        }
        if ((n4 & 0x40000) != 0) {
            string15 = audienceEventDataDO.deviceType;
        }
        if ((n4 & 0x80000) != 0) {
            string16 = audienceEventDataDO.clickId;
        }
        if ((n4 & 0x100000) != 0) {
            string17 = audienceEventDataDO.campaignId;
        }
        if ((n4 & 0x200000) != 0) {
            string18 = audienceEventDataDO.sgwEntityId;
        }
        if ((n4 & 0x400000) != 0) {
            string19 = audienceEventDataDO.clientSessionId;
        }
        if ((n4 & 0x800000) != 0) {
            string20 = audienceEventDataDO.anonId;
        }
        if ((n4 & 0x1000000) != 0) {
            instant = audienceEventDataDO.eventTimestamp;
        }
        if ((n4 & 0x2000000) != 0) {
            instant2 = audienceEventDataDO.createdOn;
        }
        return audienceEventDataDO.copy(string, string2, map, string3, string4, string5, n, n2, n3, string6, string7, string8, string9, string10, string11, string12, string13, string14, string15, string16, string17, string18, string19, string20, instant, instant2);
    }

    @NotNull
    public String toString() {
        return "AudienceEventDataDO(id=" + this.id + ", eventName=" + this.eventName + ", customData=" + this.customData + ", email=" + this.email + ", phone=" + this.phone + ", gender=" + this.gender + ", birthYear=" + this.birthYear + ", birthMonth=" + this.birthMonth + ", birthDay=" + this.birthDay + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", firstInitial=" + this.firstInitial + ", usState=" + this.usState + ", city=" + this.city + ", zipCode=" + this.zipCode + ", country=" + this.country + ", madid=" + this.madid + ", externalId=" + this.externalId + ", deviceType=" + this.deviceType + ", clickId=" + this.clickId + ", campaignId=" + this.campaignId + ", sgwEntityId=" + this.sgwEntityId + ", clientSessionId=" + this.clientSessionId + ", anonId=" + this.anonId + ", eventTimestamp=" + this.eventTimestamp + ", createdOn=" + this.createdOn + ")";
    }

    public int hashCode() {
        int result = this.id == null ? 0 : this.id.hashCode();
        result = result * 31 + this.eventName.hashCode();
        result = result * 31 + ((Object)this.customData).hashCode();
        result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
        result = result * 31 + (this.phone == null ? 0 : this.phone.hashCode());
        result = result * 31 + (this.gender == null ? 0 : this.gender.hashCode());
        result = result * 31 + (this.birthYear == null ? 0 : ((Object)this.birthYear).hashCode());
        result = result * 31 + (this.birthMonth == null ? 0 : ((Object)this.birthMonth).hashCode());
        result = result * 31 + (this.birthDay == null ? 0 : ((Object)this.birthDay).hashCode());
        result = result * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
        result = result * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
        result = result * 31 + (this.firstInitial == null ? 0 : this.firstInitial.hashCode());
        result = result * 31 + (this.usState == null ? 0 : this.usState.hashCode());
        result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
        result = result * 31 + (this.zipCode == null ? 0 : this.zipCode.hashCode());
        result = result * 31 + (this.country == null ? 0 : this.country.hashCode());
        result = result * 31 + (this.madid == null ? 0 : this.madid.hashCode());
        result = result * 31 + (this.externalId == null ? 0 : this.externalId.hashCode());
        result = result * 31 + this.deviceType.hashCode();
        result = result * 31 + (this.clickId == null ? 0 : this.clickId.hashCode());
        result = result * 31 + (this.campaignId == null ? 0 : this.campaignId.hashCode());
        result = result * 31 + (this.sgwEntityId == null ? 0 : this.sgwEntityId.hashCode());
        result = result * 31 + (this.clientSessionId == null ? 0 : this.clientSessionId.hashCode());
        result = result * 31 + (this.anonId == null ? 0 : this.anonId.hashCode());
        result = result * 31 + this.eventTimestamp.hashCode();
        result = result * 31 + this.createdOn.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceEventDataDO)) {
            return false;
        }
        AudienceEventDataDO audienceEventDataDO = (AudienceEventDataDO)other;
        if (!Intrinsics.areEqual((Object)this.id, (Object)audienceEventDataDO.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventName, (Object)audienceEventDataDO.eventName)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.customData, audienceEventDataDO.customData)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)audienceEventDataDO.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)audienceEventDataDO.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.gender, (Object)audienceEventDataDO.gender)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthYear, (Object)audienceEventDataDO.birthYear)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthMonth, (Object)audienceEventDataDO.birthMonth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthDay, (Object)audienceEventDataDO.birthDay)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)audienceEventDataDO.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)audienceEventDataDO.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstInitial, (Object)audienceEventDataDO.firstInitial)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.usState, (Object)audienceEventDataDO.usState)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)audienceEventDataDO.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zipCode, (Object)audienceEventDataDO.zipCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)audienceEventDataDO.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.madid, (Object)audienceEventDataDO.madid)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.externalId, (Object)audienceEventDataDO.externalId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.deviceType, (Object)audienceEventDataDO.deviceType)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clickId, (Object)audienceEventDataDO.clickId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.campaignId, (Object)audienceEventDataDO.campaignId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sgwEntityId, (Object)audienceEventDataDO.sgwEntityId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientSessionId, (Object)audienceEventDataDO.clientSessionId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.anonId, (Object)audienceEventDataDO.anonId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.eventTimestamp, (Object)audienceEventDataDO.eventTimestamp)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.createdOn, (Object)audienceEventDataDO.createdOn);
    }
}

