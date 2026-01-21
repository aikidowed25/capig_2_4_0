/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp.model;

import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u0019\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0005J\t\u0010\t\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\n\u001a\u00020\u0003H\u00c6\u0003J\u001d\u0010\u000b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\f\u001a\u00020\r2\b\u0010\u000e\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u000f\u001a\u00020\u0010H\u00d6\u0001J\t\u0010\u0011\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0006\u0010\u0007R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\u0007\u00a8\u0006\u0012"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValueMetadata;", "", "displayPhoneNumber", "", "phoneNumberId", "(Ljava/lang/String;Ljava/lang/String;)V", "getDisplayPhoneNumber", "()Ljava/lang/String;", "getPhoneNumberId", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookValueMetadata {
    @NotNull
    private final String displayPhoneNumber;
    @NotNull
    private final String phoneNumberId;

    public WhatsAppWebhookValueMetadata(@JsonProperty(value="display_phone_number") @NotNull String displayPhoneNumber, @JsonProperty(value="phone_number_id") @NotNull String phoneNumberId) {
        Intrinsics.checkNotNullParameter((Object)displayPhoneNumber, (String)"displayPhoneNumber");
        Intrinsics.checkNotNullParameter((Object)phoneNumberId, (String)"phoneNumberId");
        this.displayPhoneNumber = displayPhoneNumber;
        this.phoneNumberId = phoneNumberId;
    }

    @NotNull
    public final String getDisplayPhoneNumber() {
        return this.displayPhoneNumber;
    }

    @NotNull
    public final String getPhoneNumberId() {
        return this.phoneNumberId;
    }

    @NotNull
    public final String component1() {
        return this.displayPhoneNumber;
    }

    @NotNull
    public final String component2() {
        return this.phoneNumberId;
    }

    @NotNull
    public final WhatsAppWebhookValueMetadata copy(@JsonProperty(value="display_phone_number") @NotNull String displayPhoneNumber, @JsonProperty(value="phone_number_id") @NotNull String phoneNumberId) {
        Intrinsics.checkNotNullParameter((Object)displayPhoneNumber, (String)"displayPhoneNumber");
        Intrinsics.checkNotNullParameter((Object)phoneNumberId, (String)"phoneNumberId");
        return new WhatsAppWebhookValueMetadata(displayPhoneNumber, phoneNumberId);
    }

    public static /* synthetic */ WhatsAppWebhookValueMetadata copy$default(WhatsAppWebhookValueMetadata whatsAppWebhookValueMetadata, String string, String string2, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppWebhookValueMetadata.displayPhoneNumber;
        }
        if ((n & 2) != 0) {
            string2 = whatsAppWebhookValueMetadata.phoneNumberId;
        }
        return whatsAppWebhookValueMetadata.copy(string, string2);
    }

    @NotNull
    public String toString() {
        return "WhatsAppWebhookValueMetadata(displayPhoneNumber=" + this.displayPhoneNumber + ", phoneNumberId=" + this.phoneNumberId + ")";
    }

    public int hashCode() {
        int result = this.displayPhoneNumber.hashCode();
        result = result * 31 + this.phoneNumberId.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppWebhookValueMetadata)) {
            return false;
        }
        WhatsAppWebhookValueMetadata whatsAppWebhookValueMetadata = (WhatsAppWebhookValueMetadata)other;
        if (!Intrinsics.areEqual((Object)this.displayPhoneNumber, (Object)whatsAppWebhookValueMetadata.displayPhoneNumber)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.phoneNumberId, (Object)whatsAppWebhookValueMetadata.phoneNumberId);
    }
}

