/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.mapping;

import com.facebook.business.audience.dos.AudienceEventDataDO;
import com.facebook.business.audience.dos.AudienceRecordDO;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0002\u0018\u00002\u00020\u0001B\u0017\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0006J\u0006\u0010\u001b\u001a\u00020\u0005J\b\u0010\u001c\u001a\u00020\u001dH\u0002J\u000e\u0010\u001e\u001a\u00020\u001d2\u0006\u0010\u001f\u001a\u00020 R\u0010\u0010\u0004\u001a\u0004\u0018\u00010\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0012\u0010\u0007\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\tR\u0012\u0010\n\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\tR\u0012\u0010\u000b\u001a\u0004\u0018\u00010\bX\u0082\u000e\u00a2\u0006\u0004\n\u0002\u0010\tR\u0010\u0010\f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\r\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000e\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u000f\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0010\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0011\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0012\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0013\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0014\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0016\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0017\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0018\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u0019\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000R\u0010\u0010\u001a\u001a\u0004\u0018\u00010\u0003X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006!"}, d2={"Lcom/facebook/business/audience/mapping/AudienceRecordBuilder;", "", "dataKey", "", "base", "Lcom/facebook/business/audience/dos/AudienceRecordDO;", "(Ljava/lang/String;Lcom/facebook/business/audience/dos/AudienceRecordDO;)V", "birthDay", "", "Ljava/lang/Integer;", "birthMonth", "birthYear", "city", "clientSessionId", "country", "email", "eventName", "externalId", "firstInitial", "firstName", "gender", "lastName", "madid", "phone", "sgwEntityId", "state", "zipCode", "build", "isComplete", "", "updateWithEvent", "event", "Lcom/facebook/business/audience/dos/AudienceEventDataDO;", "signals.cloudbridge.v2.audience.jar-java17"})
final class AudienceRecordBuilder {
    @NotNull
    private final String dataKey;
    @Nullable
    private final AudienceRecordDO base;
    @Nullable
    private String email;
    @Nullable
    private String phone;
    @Nullable
    private String madid;
    @Nullable
    private String firstName;
    @Nullable
    private String lastName;
    @Nullable
    private String firstInitial;
    @Nullable
    private String zipCode;
    @Nullable
    private String city;
    @Nullable
    private String state;
    @Nullable
    private String country;
    @Nullable
    private Integer birthYear;
    @Nullable
    private Integer birthMonth;
    @Nullable
    private Integer birthDay;
    @Nullable
    private String gender;
    @Nullable
    private String sgwEntityId;
    @Nullable
    private String clientSessionId;
    @Nullable
    private String externalId;
    @Nullable
    private String eventName;

    public AudienceRecordBuilder(@NotNull String dataKey, @Nullable AudienceRecordDO base) {
        Intrinsics.checkNotNullParameter((Object)dataKey, (String)"dataKey");
        this.dataKey = dataKey;
        this.base = base;
    }

    public final boolean updateWithEvent(@NotNull AudienceEventDataDO event) {
        String string;
        String string2;
        String string3;
        String string4;
        Integer n;
        Integer n2;
        Integer n3;
        String string5;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        Intrinsics.checkNotNullParameter((Object)event, (String)"event");
        if (this.isComplete()) {
            return true;
        }
        String string15 = this.email;
        if (string15 == null) {
            string15 = this.email = event.getEmail();
        }
        if ((string14 = this.phone) == null) {
            string14 = this.phone = event.getPhone();
        }
        if ((string13 = this.madid) == null) {
            string13 = this.madid = event.getMadid();
        }
        if ((string12 = this.firstName) == null) {
            string12 = this.firstName = event.getFirstName();
        }
        if ((string11 = this.lastName) == null) {
            string11 = this.lastName = event.getLastName();
        }
        if ((string10 = this.firstInitial) == null) {
            string10 = this.firstInitial = event.getFirstInitial();
        }
        if ((string9 = this.zipCode) == null) {
            string9 = this.zipCode = event.getZipCode();
        }
        if ((string8 = this.city) == null) {
            string8 = this.city = event.getCity();
        }
        if ((string7 = this.state) == null) {
            string7 = this.state = event.getUsState();
        }
        if ((string6 = this.country) == null) {
            string6 = this.country = event.getCountry();
        }
        if ((string5 = this.clientSessionId) == null) {
            string5 = this.clientSessionId = event.getClientSessionId();
        }
        if ((n3 = this.birthYear) == null) {
            n3 = this.birthYear = event.getBirthYear();
        }
        if ((n2 = this.birthMonth) == null) {
            n2 = this.birthMonth = event.getBirthMonth();
        }
        if ((n = this.birthDay) == null) {
            n = this.birthDay = event.getBirthDay();
        }
        if ((string4 = this.gender) == null) {
            string4 = this.gender = event.getGender();
        }
        if ((string3 = this.sgwEntityId) == null) {
            string3 = this.sgwEntityId = event.getSgwEntityId();
        }
        if ((string2 = this.externalId) == null) {
            string2 = this.externalId = event.getExternalId();
        }
        if ((string = this.eventName) == null) {
            string = event.getEventName();
        }
        this.eventName = string;
        return this.isComplete();
    }

    private final boolean isComplete() {
        return this.email != null && this.phone != null && this.madid != null && this.firstName != null && this.lastName != null && this.firstInitial != null && this.zipCode != null && this.city != null && this.state != null && this.country != null && this.birthYear != null && this.birthMonth != null && this.birthDay != null && this.gender != null && this.sgwEntityId != null && this.clientSessionId != null && this.externalId != null && this.eventName != null;
    }

    @NotNull
    public final AudienceRecordDO build() {
        String string;
        String string2;
        String string3;
        String string4;
        String string5;
        Integer n;
        Integer n2;
        Integer n3;
        String string6;
        String string7;
        String string8;
        String string9;
        String string10;
        String string11;
        String string12;
        String string13;
        String string14;
        String string15 = this.email;
        if (string15 == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string15 = audienceRecordDO != null ? audienceRecordDO.getEmail() : null;
        }
        if ((string14 = this.phone) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string14 = audienceRecordDO != null ? audienceRecordDO.getPhone() : null;
        }
        if ((string13 = this.madid) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string13 = audienceRecordDO != null ? audienceRecordDO.getMadid() : null;
        }
        if ((string12 = this.firstName) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string12 = audienceRecordDO != null ? audienceRecordDO.getFirstName() : null;
        }
        if ((string11 = this.lastName) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string11 = audienceRecordDO != null ? audienceRecordDO.getLastName() : null;
        }
        if ((string10 = this.firstInitial) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string10 = audienceRecordDO != null ? audienceRecordDO.getFirstInitial() : null;
        }
        if ((string9 = this.zipCode) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string9 = audienceRecordDO != null ? audienceRecordDO.getZipCode() : null;
        }
        if ((string8 = this.city) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string8 = audienceRecordDO != null ? audienceRecordDO.getCity() : null;
        }
        if ((string7 = this.state) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string7 = audienceRecordDO != null ? audienceRecordDO.getState() : null;
        }
        if ((string6 = this.country) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string6 = audienceRecordDO != null ? audienceRecordDO.getCountry() : null;
        }
        if ((n3 = this.birthYear) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            n3 = audienceRecordDO != null ? audienceRecordDO.getBirthYear() : null;
        }
        if ((n2 = this.birthMonth) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            n2 = audienceRecordDO != null ? audienceRecordDO.getBirthMonth() : null;
        }
        if ((n = this.birthDay) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            n = audienceRecordDO != null ? audienceRecordDO.getBirthDay() : null;
        }
        if ((string5 = this.gender) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string5 = audienceRecordDO != null ? audienceRecordDO.getGender() : null;
        }
        if ((string4 = this.sgwEntityId) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string4 = audienceRecordDO != null ? audienceRecordDO.getSgwEntityId() : null;
        }
        if ((string3 = this.clientSessionId) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string3 = audienceRecordDO != null ? audienceRecordDO.getClientSessionId() : null;
        }
        if ((string2 = this.externalId) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string2 = audienceRecordDO != null ? audienceRecordDO.getExternalId() : null;
        }
        if ((string = this.eventName) == null) {
            AudienceRecordDO audienceRecordDO = this.base;
            string = audienceRecordDO != null ? audienceRecordDO.getEventName() : null;
        }
        return new AudienceRecordDO(this.dataKey, string15, string14, string13, string12, string11, string10, string9, string8, string7, string6, n3, n2, n, string5, string4, string3, string2, string);
    }
}

