/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp;

import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001a\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0086\b\u0018\u00002\u00020\u0001B?\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0003\u0012\u0006\u0010\u0005\u001a\u00020\u0003\u0012\u0006\u0010\u0006\u001a\u00020\u0003\u0012\u0006\u0010\u0007\u001a\u00020\u0003\u0012\u0006\u0010\b\u001a\u00020\u0003\u0012\b\u0010\t\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\nJ\t\u0010\u0015\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0016\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0017\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0018\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001b\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003JQ\u0010\u001c\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\b\b\u0002\u0010\u0004\u001a\u00020\u00032\b\b\u0002\u0010\u0005\u001a\u00020\u00032\b\b\u0002\u0010\u0006\u001a\u00020\u00032\b\b\u0002\u0010\u0007\u001a\u00020\u00032\b\b\u0002\u0010\b\u001a\u00020\u00032\n\b\u0002\u0010\t\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u001d\u001a\u00020\u001e2\b\u0010\u001f\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010 \u001a\u00020!H\u00d6\u0001J\t\u0010\"\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u001c\u0010\t\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\f\"\u0004\b\u000f\u0010\u0010R\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\fR\u0011\u0010\b\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\fR\u0011\u0010\u0007\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0014\u0010\f\u00a8\u0006#"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppEventInput;", "", "whatsAppBusinessAccountId", "", "businessPhoneNumberId", "consumerPhoneNumber", "messageId", "timestamp", "plainText", "ctwaClid", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getBusinessPhoneNumberId", "()Ljava/lang/String;", "getConsumerPhoneNumber", "getCtwaClid", "setCtwaClid", "(Ljava/lang/String;)V", "getMessageId", "getPlainText", "getTimestamp", "getWhatsAppBusinessAccountId", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppEventInput {
    @NotNull
    private final String whatsAppBusinessAccountId;
    @NotNull
    private final String businessPhoneNumberId;
    @NotNull
    private final String consumerPhoneNumber;
    @NotNull
    private final String messageId;
    @NotNull
    private final String timestamp;
    @NotNull
    private final String plainText;
    @Nullable
    private String ctwaClid;

    public WhatsAppEventInput(@NotNull String whatsAppBusinessAccountId, @NotNull String businessPhoneNumberId, @NotNull String consumerPhoneNumber, @NotNull String messageId, @NotNull String timestamp, @NotNull String plainText, @Nullable String ctwaClid) {
        Intrinsics.checkNotNullParameter((Object)whatsAppBusinessAccountId, (String)"whatsAppBusinessAccountId");
        Intrinsics.checkNotNullParameter((Object)businessPhoneNumberId, (String)"businessPhoneNumberId");
        Intrinsics.checkNotNullParameter((Object)consumerPhoneNumber, (String)"consumerPhoneNumber");
        Intrinsics.checkNotNullParameter((Object)messageId, (String)"messageId");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)plainText, (String)"plainText");
        this.whatsAppBusinessAccountId = whatsAppBusinessAccountId;
        this.businessPhoneNumberId = businessPhoneNumberId;
        this.consumerPhoneNumber = consumerPhoneNumber;
        this.messageId = messageId;
        this.timestamp = timestamp;
        this.plainText = plainText;
        this.ctwaClid = ctwaClid;
    }

    @NotNull
    public final String getWhatsAppBusinessAccountId() {
        return this.whatsAppBusinessAccountId;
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
    public final String getMessageId() {
        return this.messageId;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getPlainText() {
        return this.plainText;
    }

    @Nullable
    public final String getCtwaClid() {
        return this.ctwaClid;
    }

    public final void setCtwaClid(@Nullable String string) {
        this.ctwaClid = string;
    }

    @NotNull
    public final String component1() {
        return this.whatsAppBusinessAccountId;
    }

    @NotNull
    public final String component2() {
        return this.businessPhoneNumberId;
    }

    @NotNull
    public final String component3() {
        return this.consumerPhoneNumber;
    }

    @NotNull
    public final String component4() {
        return this.messageId;
    }

    @NotNull
    public final String component5() {
        return this.timestamp;
    }

    @NotNull
    public final String component6() {
        return this.plainText;
    }

    @Nullable
    public final String component7() {
        return this.ctwaClid;
    }

    @NotNull
    public final WhatsAppEventInput copy(@NotNull String whatsAppBusinessAccountId, @NotNull String businessPhoneNumberId, @NotNull String consumerPhoneNumber, @NotNull String messageId, @NotNull String timestamp, @NotNull String plainText, @Nullable String ctwaClid) {
        Intrinsics.checkNotNullParameter((Object)whatsAppBusinessAccountId, (String)"whatsAppBusinessAccountId");
        Intrinsics.checkNotNullParameter((Object)businessPhoneNumberId, (String)"businessPhoneNumberId");
        Intrinsics.checkNotNullParameter((Object)consumerPhoneNumber, (String)"consumerPhoneNumber");
        Intrinsics.checkNotNullParameter((Object)messageId, (String)"messageId");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)plainText, (String)"plainText");
        return new WhatsAppEventInput(whatsAppBusinessAccountId, businessPhoneNumberId, consumerPhoneNumber, messageId, timestamp, plainText, ctwaClid);
    }

    public static /* synthetic */ WhatsAppEventInput copy$default(WhatsAppEventInput whatsAppEventInput, String string, String string2, String string3, String string4, String string5, String string6, String string7, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppEventInput.whatsAppBusinessAccountId;
        }
        if ((n & 2) != 0) {
            string2 = whatsAppEventInput.businessPhoneNumberId;
        }
        if ((n & 4) != 0) {
            string3 = whatsAppEventInput.consumerPhoneNumber;
        }
        if ((n & 8) != 0) {
            string4 = whatsAppEventInput.messageId;
        }
        if ((n & 0x10) != 0) {
            string5 = whatsAppEventInput.timestamp;
        }
        if ((n & 0x20) != 0) {
            string6 = whatsAppEventInput.plainText;
        }
        if ((n & 0x40) != 0) {
            string7 = whatsAppEventInput.ctwaClid;
        }
        return whatsAppEventInput.copy(string, string2, string3, string4, string5, string6, string7);
    }

    @NotNull
    public String toString() {
        return "WhatsAppEventInput(whatsAppBusinessAccountId=" + this.whatsAppBusinessAccountId + ", businessPhoneNumberId=" + this.businessPhoneNumberId + ", consumerPhoneNumber=" + this.consumerPhoneNumber + ", messageId=" + this.messageId + ", timestamp=" + this.timestamp + ", plainText=" + this.plainText + ", ctwaClid=" + this.ctwaClid + ")";
    }

    public int hashCode() {
        int result = this.whatsAppBusinessAccountId.hashCode();
        result = result * 31 + this.businessPhoneNumberId.hashCode();
        result = result * 31 + this.consumerPhoneNumber.hashCode();
        result = result * 31 + this.messageId.hashCode();
        result = result * 31 + this.timestamp.hashCode();
        result = result * 31 + this.plainText.hashCode();
        result = result * 31 + (this.ctwaClid == null ? 0 : this.ctwaClid.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppEventInput)) {
            return false;
        }
        WhatsAppEventInput whatsAppEventInput = (WhatsAppEventInput)other;
        if (!Intrinsics.areEqual((Object)this.whatsAppBusinessAccountId, (Object)whatsAppEventInput.whatsAppBusinessAccountId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.businessPhoneNumberId, (Object)whatsAppEventInput.businessPhoneNumberId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.consumerPhoneNumber, (Object)whatsAppEventInput.consumerPhoneNumber)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.messageId, (Object)whatsAppEventInput.messageId)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.timestamp, (Object)whatsAppEventInput.timestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.plainText, (Object)whatsAppEventInput.plainText)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.ctwaClid, (Object)whatsAppEventInput.ctwaClid);
    }
}

