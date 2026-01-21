/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject
 *  com.fasterxml.jackson.annotation.JsonIgnore
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.storage.config.dataobjects;

import com.facebook.business.cloudbridge.storage.config.dataobjects.BaseConfigObject;
import com.fasterxml.jackson.annotation.JsonIgnore;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000(\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B#\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0006J\t\u0010\u000b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J'\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0012H\u00d6\u0003J\b\u0010\u0013\u001a\u00020\u0003H\u0017J\t\u0010\u0014\u001a\u00020\u0015H\u00d6\u0001J\t\u0010\u0016\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0007\u0010\bR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\bR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\b\u00a8\u0006\u0017"}, d2={"Lcom/facebook/business/cloudbridge/storage/config/dataobjects/WhatsAppCtwaClidConfig;", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/BaseConfigObject;", "businessPhoneNumberId", "", "consumerPhoneNumber", "ctwaClid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBusinessPhoneNumberId", "()Ljava/lang/String;", "getConsumerPhoneNumber", "getCtwaClid", "component1", "component2", "component3", "copy", "equals", "", "other", "", "getKey", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.config.infra-migration-config.jar-java17"})
public final class WhatsAppCtwaClidConfig
extends BaseConfigObject {
    @NotNull
    private final String businessPhoneNumberId;
    @NotNull
    private final String consumerPhoneNumber;
    @NotNull
    private final String ctwaClid;

    public WhatsAppCtwaClidConfig(@JsonProperty(value="BUSINESS_ID") @NotNull String businessPhoneNumberId, @JsonProperty(value="CONSUMER_ID") @NotNull String consumerPhoneNumber, @JsonProperty(value="CTWA_CLID") @NotNull String ctwaClid) {
        Intrinsics.checkNotNullParameter((Object)businessPhoneNumberId, (String)"businessPhoneNumberId");
        Intrinsics.checkNotNullParameter((Object)consumerPhoneNumber, (String)"consumerPhoneNumber");
        Intrinsics.checkNotNullParameter((Object)ctwaClid, (String)"ctwaClid");
        this.businessPhoneNumberId = businessPhoneNumberId;
        this.consumerPhoneNumber = consumerPhoneNumber;
        this.ctwaClid = ctwaClid;
    }

    @NotNull
    public final String getBusinessPhoneNumberId() {
        return this.businessPhoneNumberId;
    }

    @NotNull
    public final String getConsumerPhoneNumber() {
        return this.consumerPhoneNumber;
    }

    @NotNull
    public final String getCtwaClid() {
        return this.ctwaClid;
    }

    @JsonIgnore
    @NotNull
    public String getKey() {
        return "CTWA_CLID_CONFIG";
    }

    @NotNull
    public final String component1() {
        return this.businessPhoneNumberId;
    }

    @NotNull
    public final String component2() {
        return this.consumerPhoneNumber;
    }

    @NotNull
    public final String component3() {
        return this.ctwaClid;
    }

    @NotNull
    public final WhatsAppCtwaClidConfig copy(@JsonProperty(value="BUSINESS_ID") @NotNull String businessPhoneNumberId, @JsonProperty(value="CONSUMER_ID") @NotNull String consumerPhoneNumber, @JsonProperty(value="CTWA_CLID") @NotNull String ctwaClid) {
        Intrinsics.checkNotNullParameter((Object)businessPhoneNumberId, (String)"businessPhoneNumberId");
        Intrinsics.checkNotNullParameter((Object)consumerPhoneNumber, (String)"consumerPhoneNumber");
        Intrinsics.checkNotNullParameter((Object)ctwaClid, (String)"ctwaClid");
        return new WhatsAppCtwaClidConfig(businessPhoneNumberId, consumerPhoneNumber, ctwaClid);
    }

    public static /* synthetic */ WhatsAppCtwaClidConfig copy$default(WhatsAppCtwaClidConfig whatsAppCtwaClidConfig, String string, String string2, String string3, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppCtwaClidConfig.businessPhoneNumberId;
        }
        if ((n & 2) != 0) {
            string2 = whatsAppCtwaClidConfig.consumerPhoneNumber;
        }
        if ((n & 4) != 0) {
            string3 = whatsAppCtwaClidConfig.ctwaClid;
        }
        return whatsAppCtwaClidConfig.copy(string, string2, string3);
    }

    @NotNull
    public String toString() {
        return "WhatsAppCtwaClidConfig(businessPhoneNumberId=" + this.businessPhoneNumberId + ", consumerPhoneNumber=" + this.consumerPhoneNumber + ", ctwaClid=" + this.ctwaClid + ")";
    }

    public int hashCode() {
        int result = this.businessPhoneNumberId.hashCode();
        result = result * 31 + this.consumerPhoneNumber.hashCode();
        result = result * 31 + this.ctwaClid.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppCtwaClidConfig)) {
            return false;
        }
        WhatsAppCtwaClidConfig whatsAppCtwaClidConfig = (WhatsAppCtwaClidConfig)((Object)other);
        if (!Intrinsics.areEqual((Object)this.businessPhoneNumberId, (Object)whatsAppCtwaClidConfig.businessPhoneNumberId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.consumerPhoneNumber, (Object)whatsAppCtwaClidConfig.consumerPhoneNumber)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.ctwaClid, (Object)whatsAppCtwaClidConfig.ctwaClid);
    }
}

