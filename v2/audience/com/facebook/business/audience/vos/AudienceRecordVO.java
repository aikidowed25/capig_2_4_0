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

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b3\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u00b7\u0001\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0015\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0016J\t\u0010.\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u00101\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u00102\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u0010\u00103\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0018J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00105\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00106\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00107\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00108\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00109\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010:\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010;\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010<\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010=\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010>\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010?\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00e4\u0001\u0010@\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0014\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u0010AJ\u0013\u0010B\u001a\u00020C2\b\u0010D\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010E\u001a\u00020\u000fH\u00d6\u0001J\t\u0010F\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u0017\u0010\u0018R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001a\u0010\u0018R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\n\n\u0002\u0010\u0019\u001a\u0004\b\u001b\u0010\u0018R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001dR\u0013\u0010\u0014\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001dR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001dR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001dR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001dR\u001c\u0010\u0015\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\"\u0010\u001d\"\u0004\b#\u0010$R\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001dR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b&\u0010\u001dR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b'\u0010\u001dR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b(\u0010\u001dR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b)\u0010\u001dR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b*\u0010\u001dR\u0013\u0010\u0013\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b+\u0010\u001dR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b,\u0010\u001dR\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b-\u0010\u001d\u00a8\u0006G"}, d2={"Lcom/facebook/business/audience/vos/AudienceRecordVO;", "", "dataKey", "", "email", "phone", "madid", "firstName", "lastName", "firstInitial", "zipCode", "city", "state", "country", "birthYear", "", "birthMonth", "birthDay", "gender", "sgwEntityId", "clientSessionId", "externalId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBirthDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBirthMonth", "getBirthYear", "getCity", "()Ljava/lang/String;", "getClientSessionId", "getCountry", "getDataKey", "getEmail", "getExternalId", "setExternalId", "(Ljava/lang/String;)V", "getFirstInitial", "getFirstName", "getGender", "getLastName", "getMadid", "getPhone", "getSgwEntityId", "getState", "getZipCode", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component16", "component17", "component18", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Lcom/facebook/business/audience/vos/AudienceRecordVO;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceRecordVO {
    @NotNull
    private final String dataKey;
    @Nullable
    private final String email;
    @Nullable
    private final String phone;
    @Nullable
    private final String madid;
    @Nullable
    private final String firstName;
    @Nullable
    private final String lastName;
    @Nullable
    private final String firstInitial;
    @Nullable
    private final String zipCode;
    @Nullable
    private final String city;
    @Nullable
    private final String state;
    @Nullable
    private final String country;
    @Nullable
    private final Integer birthYear;
    @Nullable
    private final Integer birthMonth;
    @Nullable
    private final Integer birthDay;
    @Nullable
    private final String gender;
    @Nullable
    private final String sgwEntityId;
    @Nullable
    private final String clientSessionId;
    @Nullable
    private String externalId;

    public AudienceRecordVO(@NotNull String dataKey, @Nullable String email, @Nullable String phone, @Nullable String madid, @Nullable String firstName, @Nullable String lastName, @Nullable String firstInitial, @Nullable String zipCode, @Nullable String city, @Nullable String state, @Nullable String country, @Nullable Integer birthYear, @Nullable Integer birthMonth, @Nullable Integer birthDay, @Nullable String gender, @Nullable String sgwEntityId, @Nullable String clientSessionId, @Nullable String externalId) {
        Intrinsics.checkNotNullParameter((Object)dataKey, (String)"dataKey");
        this.dataKey = dataKey;
        this.email = email;
        this.phone = phone;
        this.madid = madid;
        this.firstName = firstName;
        this.lastName = lastName;
        this.firstInitial = firstInitial;
        this.zipCode = zipCode;
        this.city = city;
        this.state = state;
        this.country = country;
        this.birthYear = birthYear;
        this.birthMonth = birthMonth;
        this.birthDay = birthDay;
        this.gender = gender;
        this.sgwEntityId = sgwEntityId;
        this.clientSessionId = clientSessionId;
        this.externalId = externalId;
    }

    @NotNull
    public final String getDataKey() {
        return this.dataKey;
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
    public final String getMadid() {
        return this.madid;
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
    public final String getZipCode() {
        return this.zipCode;
    }

    @Nullable
    public final String getCity() {
        return this.city;
    }

    @Nullable
    public final String getState() {
        return this.state;
    }

    @Nullable
    public final String getCountry() {
        return this.country;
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
    public final String getGender() {
        return this.gender;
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
    public final String getExternalId() {
        return this.externalId;
    }

    public final void setExternalId(@Nullable String string) {
        this.externalId = string;
    }

    @NotNull
    public final String component1() {
        return this.dataKey;
    }

    @Nullable
    public final String component2() {
        return this.email;
    }

    @Nullable
    public final String component3() {
        return this.phone;
    }

    @Nullable
    public final String component4() {
        return this.madid;
    }

    @Nullable
    public final String component5() {
        return this.firstName;
    }

    @Nullable
    public final String component6() {
        return this.lastName;
    }

    @Nullable
    public final String component7() {
        return this.firstInitial;
    }

    @Nullable
    public final String component8() {
        return this.zipCode;
    }

    @Nullable
    public final String component9() {
        return this.city;
    }

    @Nullable
    public final String component10() {
        return this.state;
    }

    @Nullable
    public final String component11() {
        return this.country;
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
        return this.gender;
    }

    @Nullable
    public final String component16() {
        return this.sgwEntityId;
    }

    @Nullable
    public final String component17() {
        return this.clientSessionId;
    }

    @Nullable
    public final String component18() {
        return this.externalId;
    }

    @NotNull
    public final AudienceRecordVO copy(@NotNull String dataKey, @Nullable String email, @Nullable String phone, @Nullable String madid, @Nullable String firstName, @Nullable String lastName, @Nullable String firstInitial, @Nullable String zipCode, @Nullable String city, @Nullable String state, @Nullable String country, @Nullable Integer birthYear, @Nullable Integer birthMonth, @Nullable Integer birthDay, @Nullable String gender, @Nullable String sgwEntityId, @Nullable String clientSessionId, @Nullable String externalId) {
        Intrinsics.checkNotNullParameter((Object)dataKey, (String)"dataKey");
        return new AudienceRecordVO(dataKey, email, phone, madid, firstName, lastName, firstInitial, zipCode, city, state, country, birthYear, birthMonth, birthDay, gender, sgwEntityId, clientSessionId, externalId);
    }

    public static /* synthetic */ AudienceRecordVO copy$default(AudienceRecordVO audienceRecordVO, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, Integer n, Integer n2, Integer n3, String string12, String string13, String string14, String string15, int n4, Object object) {
        if ((n4 & 1) != 0) {
            string = audienceRecordVO.dataKey;
        }
        if ((n4 & 2) != 0) {
            string2 = audienceRecordVO.email;
        }
        if ((n4 & 4) != 0) {
            string3 = audienceRecordVO.phone;
        }
        if ((n4 & 8) != 0) {
            string4 = audienceRecordVO.madid;
        }
        if ((n4 & 0x10) != 0) {
            string5 = audienceRecordVO.firstName;
        }
        if ((n4 & 0x20) != 0) {
            string6 = audienceRecordVO.lastName;
        }
        if ((n4 & 0x40) != 0) {
            string7 = audienceRecordVO.firstInitial;
        }
        if ((n4 & 0x80) != 0) {
            string8 = audienceRecordVO.zipCode;
        }
        if ((n4 & 0x100) != 0) {
            string9 = audienceRecordVO.city;
        }
        if ((n4 & 0x200) != 0) {
            string10 = audienceRecordVO.state;
        }
        if ((n4 & 0x400) != 0) {
            string11 = audienceRecordVO.country;
        }
        if ((n4 & 0x800) != 0) {
            n = audienceRecordVO.birthYear;
        }
        if ((n4 & 0x1000) != 0) {
            n2 = audienceRecordVO.birthMonth;
        }
        if ((n4 & 0x2000) != 0) {
            n3 = audienceRecordVO.birthDay;
        }
        if ((n4 & 0x4000) != 0) {
            string12 = audienceRecordVO.gender;
        }
        if ((n4 & 0x8000) != 0) {
            string13 = audienceRecordVO.sgwEntityId;
        }
        if ((n4 & 0x10000) != 0) {
            string14 = audienceRecordVO.clientSessionId;
        }
        if ((n4 & 0x20000) != 0) {
            string15 = audienceRecordVO.externalId;
        }
        return audienceRecordVO.copy(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, n, n2, n3, string12, string13, string14, string15);
    }

    @NotNull
    public String toString() {
        return "AudienceRecordVO(dataKey=" + this.dataKey + ", email=" + this.email + ", phone=" + this.phone + ", madid=" + this.madid + ", firstName=" + this.firstName + ", lastName=" + this.lastName + ", firstInitial=" + this.firstInitial + ", zipCode=" + this.zipCode + ", city=" + this.city + ", state=" + this.state + ", country=" + this.country + ", birthYear=" + this.birthYear + ", birthMonth=" + this.birthMonth + ", birthDay=" + this.birthDay + ", gender=" + this.gender + ", sgwEntityId=" + this.sgwEntityId + ", clientSessionId=" + this.clientSessionId + ", externalId=" + this.externalId + ")";
    }

    public int hashCode() {
        int result = this.dataKey.hashCode();
        result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
        result = result * 31 + (this.phone == null ? 0 : this.phone.hashCode());
        result = result * 31 + (this.madid == null ? 0 : this.madid.hashCode());
        result = result * 31 + (this.firstName == null ? 0 : this.firstName.hashCode());
        result = result * 31 + (this.lastName == null ? 0 : this.lastName.hashCode());
        result = result * 31 + (this.firstInitial == null ? 0 : this.firstInitial.hashCode());
        result = result * 31 + (this.zipCode == null ? 0 : this.zipCode.hashCode());
        result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
        result = result * 31 + (this.state == null ? 0 : this.state.hashCode());
        result = result * 31 + (this.country == null ? 0 : this.country.hashCode());
        result = result * 31 + (this.birthYear == null ? 0 : ((Object)this.birthYear).hashCode());
        result = result * 31 + (this.birthMonth == null ? 0 : ((Object)this.birthMonth).hashCode());
        result = result * 31 + (this.birthDay == null ? 0 : ((Object)this.birthDay).hashCode());
        result = result * 31 + (this.gender == null ? 0 : this.gender.hashCode());
        result = result * 31 + (this.sgwEntityId == null ? 0 : this.sgwEntityId.hashCode());
        result = result * 31 + (this.clientSessionId == null ? 0 : this.clientSessionId.hashCode());
        result = result * 31 + (this.externalId == null ? 0 : this.externalId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceRecordVO)) {
            return false;
        }
        AudienceRecordVO audienceRecordVO = (AudienceRecordVO)other;
        if (!Intrinsics.areEqual((Object)this.dataKey, (Object)audienceRecordVO.dataKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)audienceRecordVO.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)audienceRecordVO.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.madid, (Object)audienceRecordVO.madid)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstName, (Object)audienceRecordVO.firstName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastName, (Object)audienceRecordVO.lastName)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstInitial, (Object)audienceRecordVO.firstInitial)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zipCode, (Object)audienceRecordVO.zipCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)audienceRecordVO.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.state, (Object)audienceRecordVO.state)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)audienceRecordVO.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthYear, (Object)audienceRecordVO.birthYear)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthMonth, (Object)audienceRecordVO.birthMonth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthDay, (Object)audienceRecordVO.birthDay)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.gender, (Object)audienceRecordVO.gender)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.sgwEntityId, (Object)audienceRecordVO.sgwEntityId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.clientSessionId, (Object)audienceRecordVO.clientSessionId)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.externalId, (Object)audienceRecordVO.externalId);
    }
}

