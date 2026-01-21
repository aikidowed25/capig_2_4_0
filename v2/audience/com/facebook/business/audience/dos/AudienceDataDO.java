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

import com.facebook.business.audience.dos.AudienceEventDataDO;
import java.time.Instant;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00004\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0017\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001BO\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\f\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u0012\u0006\u0010\n\u001a\u00020\u000b\u0012\u0006\u0010\f\u001a\u00020\u000b\u0012\u0006\u0010\r\u001a\u00020\u000e\u00a2\u0006\u0002\u0010\u000fJ\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001d\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000f\u0010 \u001a\b\u0012\u0004\u0012\u00020\t0\bH\u00c6\u0003J\t\u0010!\u001a\u00020\u000bH\u00c6\u0003J\t\u0010\"\u001a\u00020\u000bH\u00c6\u0003J\t\u0010#\u001a\u00020\u000eH\u00c6\u0003Jc\u0010$\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u00032\u000e\b\u0002\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\b\b\u0002\u0010\n\u001a\u00020\u000b2\b\b\u0002\u0010\f\u001a\u00020\u000b2\b\b\u0002\u0010\r\u001a\u00020\u000eH\u00c6\u0001J\u0013\u0010%\u001a\u00020&2\b\u0010'\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010(\u001a\u00020\u000eH\u00d6\u0001J\t\u0010)\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\f\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u0011R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013R\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\u0013R\u0017\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\n\u001a\u00020\u000b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u0011R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u0013R\u0011\u0010\r\u001a\u00020\u000e\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0019\u0010\u001aR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u001b\u0010\u0013\u00a8\u0006*"}, d2={"Lcom/facebook/business/audience/dos/AudienceDataDO;", "", "dataKey", "", "storeId", "email", "phone", "events", "", "Lcom/facebook/business/audience/dos/AudienceEventDataDO;", "lastModifiedOn", "Ljava/time/Instant;", "createdOn", "statusCode", "", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Ljava/time/Instant;Ljava/time/Instant;I)V", "getCreatedOn", "()Ljava/time/Instant;", "getDataKey", "()Ljava/lang/String;", "getEmail", "getEvents", "()Ljava/util/List;", "getLastModifiedOn", "getPhone", "getStatusCode", "()I", "getStoreId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "component8", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.v2.audience.jar-java17"})
public final class AudienceDataDO {
    @NotNull
    private final String dataKey;
    @NotNull
    private final String storeId;
    @Nullable
    private final String email;
    @Nullable
    private final String phone;
    @NotNull
    private final List<AudienceEventDataDO> events;
    @NotNull
    private final Instant lastModifiedOn;
    @NotNull
    private final Instant createdOn;
    private final int statusCode;

    public AudienceDataDO(@NotNull String dataKey, @NotNull String storeId, @Nullable String email, @Nullable String phone, @NotNull List<AudienceEventDataDO> events, @NotNull Instant lastModifiedOn, @NotNull Instant createdOn, int statusCode) {
        Intrinsics.checkNotNullParameter((Object)dataKey, (String)"dataKey");
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter(events, (String)"events");
        Intrinsics.checkNotNullParameter((Object)lastModifiedOn, (String)"lastModifiedOn");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        this.dataKey = dataKey;
        this.storeId = storeId;
        this.email = email;
        this.phone = phone;
        this.events = events;
        this.lastModifiedOn = lastModifiedOn;
        this.createdOn = createdOn;
        this.statusCode = statusCode;
    }

    @NotNull
    public final String getDataKey() {
        return this.dataKey;
    }

    @NotNull
    public final String getStoreId() {
        return this.storeId;
    }

    @Nullable
    public final String getEmail() {
        return this.email;
    }

    @Nullable
    public final String getPhone() {
        return this.phone;
    }

    @NotNull
    public final List<AudienceEventDataDO> getEvents() {
        return this.events;
    }

    @NotNull
    public final Instant getLastModifiedOn() {
        return this.lastModifiedOn;
    }

    @NotNull
    public final Instant getCreatedOn() {
        return this.createdOn;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    public final String component1() {
        return this.dataKey;
    }

    @NotNull
    public final String component2() {
        return this.storeId;
    }

    @Nullable
    public final String component3() {
        return this.email;
    }

    @Nullable
    public final String component4() {
        return this.phone;
    }

    @NotNull
    public final List<AudienceEventDataDO> component5() {
        return this.events;
    }

    @NotNull
    public final Instant component6() {
        return this.lastModifiedOn;
    }

    @NotNull
    public final Instant component7() {
        return this.createdOn;
    }

    public final int component8() {
        return this.statusCode;
    }

    @NotNull
    public final AudienceDataDO copy(@NotNull String dataKey, @NotNull String storeId, @Nullable String email, @Nullable String phone, @NotNull List<AudienceEventDataDO> events, @NotNull Instant lastModifiedOn, @NotNull Instant createdOn, int statusCode) {
        Intrinsics.checkNotNullParameter((Object)dataKey, (String)"dataKey");
        Intrinsics.checkNotNullParameter((Object)storeId, (String)"storeId");
        Intrinsics.checkNotNullParameter(events, (String)"events");
        Intrinsics.checkNotNullParameter((Object)lastModifiedOn, (String)"lastModifiedOn");
        Intrinsics.checkNotNullParameter((Object)createdOn, (String)"createdOn");
        return new AudienceDataDO(dataKey, storeId, email, phone, events, lastModifiedOn, createdOn, statusCode);
    }

    public static /* synthetic */ AudienceDataDO copy$default(AudienceDataDO audienceDataDO, String string, String string2, String string3, String string4, List list, Instant instant, Instant instant2, int n, int n2, Object object) {
        if ((n2 & 1) != 0) {
            string = audienceDataDO.dataKey;
        }
        if ((n2 & 2) != 0) {
            string2 = audienceDataDO.storeId;
        }
        if ((n2 & 4) != 0) {
            string3 = audienceDataDO.email;
        }
        if ((n2 & 8) != 0) {
            string4 = audienceDataDO.phone;
        }
        if ((n2 & 0x10) != 0) {
            list = audienceDataDO.events;
        }
        if ((n2 & 0x20) != 0) {
            instant = audienceDataDO.lastModifiedOn;
        }
        if ((n2 & 0x40) != 0) {
            instant2 = audienceDataDO.createdOn;
        }
        if ((n2 & 0x80) != 0) {
            n = audienceDataDO.statusCode;
        }
        return audienceDataDO.copy(string, string2, string3, string4, list, instant, instant2, n);
    }

    @NotNull
    public String toString() {
        return "AudienceDataDO(dataKey=" + this.dataKey + ", storeId=" + this.storeId + ", email=" + this.email + ", phone=" + this.phone + ", events=" + this.events + ", lastModifiedOn=" + this.lastModifiedOn + ", createdOn=" + this.createdOn + ", statusCode=" + this.statusCode + ")";
    }

    public int hashCode() {
        int result = this.dataKey.hashCode();
        result = result * 31 + this.storeId.hashCode();
        result = result * 31 + (this.email == null ? 0 : this.email.hashCode());
        result = result * 31 + (this.phone == null ? 0 : this.phone.hashCode());
        result = result * 31 + ((Object)this.events).hashCode();
        result = result * 31 + this.lastModifiedOn.hashCode();
        result = result * 31 + this.createdOn.hashCode();
        result = result * 31 + Integer.hashCode(this.statusCode);
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceDataDO)) {
            return false;
        }
        AudienceDataDO audienceDataDO = (AudienceDataDO)other;
        if (!Intrinsics.areEqual((Object)this.dataKey, (Object)audienceDataDO.dataKey)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.storeId, (Object)audienceDataDO.storeId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.email, (Object)audienceDataDO.email)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.phone, (Object)audienceDataDO.phone)) {
            return false;
        }
        if (!Intrinsics.areEqual(this.events, audienceDataDO.events)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.lastModifiedOn, (Object)audienceDataDO.lastModifiedOn)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.createdOn, (Object)audienceDataDO.createdOn)) {
            return false;
        }
        return this.statusCode == audienceDataDO.statusCode;
    }
}

