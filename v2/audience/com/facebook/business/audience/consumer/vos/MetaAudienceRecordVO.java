/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.audience.consumer.vos;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u000b\n\u0002\u0010\b\n\u0002\b(\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B\u009b\u0001\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\n\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\f\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\r\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u0012\b\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0013J\u000b\u0010&\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010'\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010(\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u0010\u0010)\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u0010\u0010*\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u0010\u0010+\u001a\u0004\u0018\u00010\u000fH\u00c6\u0003\u00a2\u0006\u0002\u0010\u0015J\u000b\u0010,\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010-\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010.\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010/\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00100\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00101\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00102\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00103\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u00104\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u00c2\u0001\u00105\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0007\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\n\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000b\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\f\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\r\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u000e\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0010\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u000f2\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001\u00a2\u0006\u0002\u00106J\u0013\u00107\u001a\u0002082\b\u00109\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010:\u001a\u00020\u000fH\u00d6\u0001J\t\u0010;\u001a\u00020\u0003H\u00d6\u0001R\u0015\u0010\u0011\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0014\u0010\u0015R\u0015\u0010\u0010\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0017\u0010\u0015R\u0015\u0010\u000e\u001a\u0004\u0018\u00010\u000f\u00a2\u0006\n\n\u0002\u0010\u0016\u001a\u0004\b\u0018\u0010\u0015R\u0013\u0010\n\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0013\u0010\f\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u001aR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001c\u0010\u001aR\u0013\u0010\u0012\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001d\u0010\u001aR\u0013\u0010\b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001e\u0010\u001aR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001f\u0010\u001aR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b \u0010\u001aR\u0013\u0010\u0007\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b!\u0010\u001aR\u0013\u0010\r\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\"\u0010\u001aR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b#\u0010\u001aR\u0013\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b$\u0010\u001aR\u0013\u0010\u000b\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b%\u0010\u001a\u00a8\u0006<"}, d2={"Lcom/facebook/business/audience/consumer/vos/MetaAudienceRecordVO;", "", "email", "", "phone", "gender", "firstname", "lastname", "firstInitial", "state", "city", "zipCode", "country", "madid", "birthYear", "", "birthMonth", "birthDay", "externalId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)V", "getBirthDay", "()Ljava/lang/Integer;", "Ljava/lang/Integer;", "getBirthMonth", "getBirthYear", "getCity", "()Ljava/lang/String;", "getCountry", "getEmail", "getExternalId", "getFirstInitial", "getFirstname", "getGender", "getLastname", "getMadid", "getPhone", "getState", "getZipCode", "component1", "component10", "component11", "component12", "component13", "component14", "component15", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "component9", "copy", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/Integer;Ljava/lang/String;)Lcom/facebook/business/audience/consumer/vos/MetaAudienceRecordVO;", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class MetaAudienceRecordVO {
    @Nullable
    private final String email;
    @Nullable
    private final String phone;
    @Nullable
    private final String gender;
    @Nullable
    private final String firstname;
    @Nullable
    private final String lastname;
    @Nullable
    private final String firstInitial;
    @Nullable
    private final String state;
    @Nullable
    private final String city;
    @Nullable
    private final String zipCode;
    @Nullable
    private final String country;
    @Nullable
    private final String madid;
    @Nullable
    private final Integer birthYear;
    @Nullable
    private final Integer birthMonth;
    @Nullable
    private final Integer birthDay;
    @Nullable
    private final String externalId;

    public MetaAudienceRecordVO(@Nullable String email, @Nullable String phone, @Nullable String gender, @Nullable String firstname, @Nullable String lastname, @Nullable String firstInitial, @Nullable String state, @Nullable String city, @Nullable String zipCode, @Nullable String country, @Nullable String madid, @Nullable Integer birthYear, @Nullable Integer birthMonth, @Nullable Integer birthDay, @Nullable String externalId) {
        this.email = email;
        this.phone = phone;
        this.gender = gender;
        this.firstname = firstname;
        this.lastname = lastname;
        this.firstInitial = firstInitial;
        this.state = state;
        this.city = city;
        this.zipCode = zipCode;
        this.country = country;
        this.madid = madid;
        this.birthYear = birthYear;
        this.birthMonth = birthMonth;
        this.birthDay = birthDay;
        this.externalId = externalId;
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
    public final String getState() {
        return this.state;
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
    public final String getExternalId() {
        return this.externalId;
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
        return this.firstname;
    }

    @Nullable
    public final String component5() {
        return this.lastname;
    }

    @Nullable
    public final String component6() {
        return this.firstInitial;
    }

    @Nullable
    public final String component7() {
        return this.state;
    }

    @Nullable
    public final String component8() {
        return this.city;
    }

    @Nullable
    public final String component9() {
        return this.zipCode;
    }

    @Nullable
    public final String component10() {
        return this.country;
    }

    @Nullable
    public final String component11() {
        return this.madid;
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
        return this.externalId;
    }

    @NotNull
    public final MetaAudienceRecordVO copy(@Nullable String email, @Nullable String phone, @Nullable String gender, @Nullable String firstname, @Nullable String lastname, @Nullable String firstInitial, @Nullable String state, @Nullable String city, @Nullable String zipCode, @Nullable String country, @Nullable String madid, @Nullable Integer birthYear, @Nullable Integer birthMonth, @Nullable Integer birthDay, @Nullable String externalId) {
        return new MetaAudienceRecordVO(email, phone, gender, firstname, lastname, firstInitial, state, city, zipCode, country, madid, birthYear, birthMonth, birthDay, externalId);
    }

    public static /* synthetic */ MetaAudienceRecordVO copy$default(MetaAudienceRecordVO metaAudienceRecordVO, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, Integer n, Integer n2, Integer n3, String string12, int n4, Object object) {
        if ((n4 & 1) != 0) {
            string = metaAudienceRecordVO.email;
        }
        if ((n4 & 2) != 0) {
            string2 = metaAudienceRecordVO.phone;
        }
        if ((n4 & 4) != 0) {
            string3 = metaAudienceRecordVO.gender;
        }
        if ((n4 & 8) != 0) {
            string4 = metaAudienceRecordVO.firstname;
        }
        if ((n4 & 0x10) != 0) {
            string5 = metaAudienceRecordVO.lastname;
        }
        if ((n4 & 0x20) != 0) {
            string6 = metaAudienceRecordVO.firstInitial;
        }
        if ((n4 & 0x40) != 0) {
            string7 = metaAudienceRecordVO.state;
        }
        if ((n4 & 0x80) != 0) {
            string8 = metaAudienceRecordVO.city;
        }
        if ((n4 & 0x100) != 0) {
            string9 = metaAudienceRecordVO.zipCode;
        }
        if ((n4 & 0x200) != 0) {
            string10 = metaAudienceRecordVO.country;
        }
        if ((n4 & 0x400) != 0) {
            string11 = metaAudienceRecordVO.madid;
        }
        if ((n4 & 0x800) != 0) {
            n = metaAudienceRecordVO.birthYear;
        }
        if ((n4 & 0x1000) != 0) {
            n2 = metaAudienceRecordVO.birthMonth;
        }
        if ((n4 & 0x2000) != 0) {
            n3 = metaAudienceRecordVO.birthDay;
        }
        if ((n4 & 0x4000) != 0) {
            string12 = metaAudienceRecordVO.externalId;
        }
        return metaAudienceRecordVO.copy(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, n, n2, n3, string12);
    }

    @NotNull
    public String toString() {
        return "MetaAudienceRecordVO(email=" + this.email + ", phone=" + this.phone + ", gender=" + this.gender + ", firstname=" + this.firstname + ", lastname=" + this.lastname + ", firstInitial=" + this.firstInitial + ", state=" + this.state + ", city=" + this.city + ", zipCode=" + this.zipCode + ", country=" + this.country + ", madid=" + this.madid + ", birthYear=" + this.birthYear + ", birthMonth=" + this.birthMonth + ", birthDay=" + this.birthDay + ", externalId=" + this.externalId + ")";
    }

    public int hashCode() {
        int result = this.email == null ? 0 : this.email.hashCode();
        result = result * 31 + (this.phone == null ? 0 : this.phone.hashCode());
        result = result * 31 + (this.gender == null ? 0 : this.gender.hashCode());
        result = result * 31 + (this.firstname == null ? 0 : this.firstname.hashCode());
        result = result * 31 + (this.lastname == null ? 0 : this.lastname.hashCode());
        result = result * 31 + (this.firstInitial == null ? 0 : this.firstInitial.hashCode());
        result = result * 31 + (this.state == null ? 0 : this.state.hashCode());
        result = result * 31 + (this.city == null ? 0 : this.city.hashCode());
        result = result * 31 + (this.zipCode == null ? 0 : this.zipCode.hashCode());
        result = result * 31 + (this.country == null ? 0 : this.country.hashCode());
        result = result * 31 + (this.madid == null ? 0 : this.madid.hashCode());
        result = result * 31 + (this.birthYear == null ? 0 : ((Object)this.birthYear).hashCode());
        result = result * 31 + (this.birthMonth == null ? 0 : ((Object)this.birthMonth).hashCode());
        result = result * 31 + (this.birthDay == null ? 0 : ((Object)this.birthDay).hashCode());
        result = result * 31 + (this.externalId == null ? 0 : this.externalId.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof MetaAudienceRecordVO)) {
            return false;
        }
        MetaAudienceRecordVO metaAudienceRecordVO = (MetaAudienceRecordVO)other;
        if (!Intrinsics.areEqual((Object)this.email, (Object)metaAudienceRecordVO.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)metaAudienceRecordVO.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.gender, (Object)metaAudienceRecordVO.gender)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstname, (Object)metaAudienceRecordVO.firstname)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastname, (Object)metaAudienceRecordVO.lastname)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.firstInitial, (Object)metaAudienceRecordVO.firstInitial)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.state, (Object)metaAudienceRecordVO.state)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.city, (Object)metaAudienceRecordVO.city)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.zipCode, (Object)metaAudienceRecordVO.zipCode)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.country, (Object)metaAudienceRecordVO.country)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.madid, (Object)metaAudienceRecordVO.madid)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthYear, (Object)metaAudienceRecordVO.birthYear)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthMonth, (Object)metaAudienceRecordVO.birthMonth)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.birthDay, (Object)metaAudienceRecordVO.birthDay)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.externalId, (Object)metaAudienceRecordVO.externalId);
    }
}

