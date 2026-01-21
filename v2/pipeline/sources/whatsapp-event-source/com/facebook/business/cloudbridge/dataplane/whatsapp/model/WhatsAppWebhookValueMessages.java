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

import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookInteractiveMessage;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookReferral;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookTextMessage;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00006\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0015\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001BQ\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0005\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0006\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0007\u001a\u0004\u0018\u00010\b\u0012\n\b\u0001\u0010\t\u001a\u0004\u0018\u00010\n\u0012\n\b\u0001\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\u0002\u0010\rJ\t\u0010\u0019\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001a\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001b\u001a\u00020\u0003H\u00c6\u0003J\t\u0010\u001c\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u001d\u001a\u0004\u0018\u00010\bH\u00c6\u0003J\u000b\u0010\u001e\u001a\u0004\u0018\u00010\nH\u00c6\u0003J\u000b\u0010\u001f\u001a\u0004\u0018\u00010\fH\u00c6\u0003JU\u0010 \u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\b\b\u0003\u0010\u0004\u001a\u00020\u00032\b\b\u0003\u0010\u0005\u001a\u00020\u00032\b\b\u0003\u0010\u0006\u001a\u00020\u00032\n\b\u0003\u0010\u0007\u001a\u0004\u0018\u00010\b2\n\b\u0003\u0010\t\u001a\u0004\u0018\u00010\n2\n\b\u0003\u0010\u000b\u001a\u0004\u0018\u00010\fH\u00c6\u0001J\u0013\u0010!\u001a\u00020\"2\b\u0010#\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010$\u001a\u00020%H\u00d6\u0001J\t\u0010&\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\u000fR\u0011\u0010\u0004\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0010\u0010\u000fR\u0013\u0010\t\u001a\u0004\u0018\u00010\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u0012R\u0013\u0010\u000b\u001a\u0004\u0018\u00010\f\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0013\u0010\u0014R\u0013\u0010\u0007\u001a\u0004\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0015\u0010\u0016R\u0011\u0010\u0005\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0017\u0010\u000fR\u0011\u0010\u0006\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0018\u0010\u000f\u00a8\u0006'"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValueMessages;", "", "from", "", "id", "timestamp", "type", "text", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookTextMessage;", "interactive", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveMessage;", "referral", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookReferral;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookTextMessage;Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveMessage;Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookReferral;)V", "getFrom", "()Ljava/lang/String;", "getId", "getInteractive", "()Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveMessage;", "getReferral", "()Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookReferral;", "getText", "()Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookTextMessage;", "getTimestamp", "getType", "component1", "component2", "component3", "component4", "component5", "component6", "component7", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookValueMessages {
    @NotNull
    private final String from;
    @NotNull
    private final String id;
    @NotNull
    private final String timestamp;
    @NotNull
    private final String type;
    @Nullable
    private final WhatsAppWebhookTextMessage text;
    @Nullable
    private final WhatsAppWebhookInteractiveMessage interactive;
    @Nullable
    private final WhatsAppWebhookReferral referral;

    public WhatsAppWebhookValueMessages(@JsonProperty(value="from") @NotNull String from, @JsonProperty(value="id") @NotNull String id, @JsonProperty(value="timestamp") @NotNull String timestamp, @JsonProperty(value="type") @NotNull String type, @JsonProperty(value="text") @Nullable WhatsAppWebhookTextMessage text, @JsonProperty(value="interactive") @Nullable WhatsAppWebhookInteractiveMessage interactive, @JsonProperty(value="referral") @Nullable WhatsAppWebhookReferral referral) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        this.from = from;
        this.id = id;
        this.timestamp = timestamp;
        this.type = type;
        this.text = text;
        this.interactive = interactive;
        this.referral = referral;
    }

    @NotNull
    public final String getFrom() {
        return this.from;
    }

    @NotNull
    public final String getId() {
        return this.id;
    }

    @NotNull
    public final String getTimestamp() {
        return this.timestamp;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final WhatsAppWebhookTextMessage getText() {
        return this.text;
    }

    @Nullable
    public final WhatsAppWebhookInteractiveMessage getInteractive() {
        return this.interactive;
    }

    @Nullable
    public final WhatsAppWebhookReferral getReferral() {
        return this.referral;
    }

    @NotNull
    public final String component1() {
        return this.from;
    }

    @NotNull
    public final String component2() {
        return this.id;
    }

    @NotNull
    public final String component3() {
        return this.timestamp;
    }

    @NotNull
    public final String component4() {
        return this.type;
    }

    @Nullable
    public final WhatsAppWebhookTextMessage component5() {
        return this.text;
    }

    @Nullable
    public final WhatsAppWebhookInteractiveMessage component6() {
        return this.interactive;
    }

    @Nullable
    public final WhatsAppWebhookReferral component7() {
        return this.referral;
    }

    @NotNull
    public final WhatsAppWebhookValueMessages copy(@JsonProperty(value="from") @NotNull String from, @JsonProperty(value="id") @NotNull String id, @JsonProperty(value="timestamp") @NotNull String timestamp, @JsonProperty(value="type") @NotNull String type, @JsonProperty(value="text") @Nullable WhatsAppWebhookTextMessage text, @JsonProperty(value="interactive") @Nullable WhatsAppWebhookInteractiveMessage interactive, @JsonProperty(value="referral") @Nullable WhatsAppWebhookReferral referral) {
        Intrinsics.checkNotNullParameter((Object)from, (String)"from");
        Intrinsics.checkNotNullParameter((Object)id, (String)"id");
        Intrinsics.checkNotNullParameter((Object)timestamp, (String)"timestamp");
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        return new WhatsAppWebhookValueMessages(from, id, timestamp, type, text, interactive, referral);
    }

    public static /* synthetic */ WhatsAppWebhookValueMessages copy$default(WhatsAppWebhookValueMessages whatsAppWebhookValueMessages, String string, String string2, String string3, String string4, WhatsAppWebhookTextMessage whatsAppWebhookTextMessage, WhatsAppWebhookInteractiveMessage whatsAppWebhookInteractiveMessage, WhatsAppWebhookReferral whatsAppWebhookReferral, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppWebhookValueMessages.from;
        }
        if ((n & 2) != 0) {
            string2 = whatsAppWebhookValueMessages.id;
        }
        if ((n & 4) != 0) {
            string3 = whatsAppWebhookValueMessages.timestamp;
        }
        if ((n & 8) != 0) {
            string4 = whatsAppWebhookValueMessages.type;
        }
        if ((n & 0x10) != 0) {
            whatsAppWebhookTextMessage = whatsAppWebhookValueMessages.text;
        }
        if ((n & 0x20) != 0) {
            whatsAppWebhookInteractiveMessage = whatsAppWebhookValueMessages.interactive;
        }
        if ((n & 0x40) != 0) {
            whatsAppWebhookReferral = whatsAppWebhookValueMessages.referral;
        }
        return whatsAppWebhookValueMessages.copy(string, string2, string3, string4, whatsAppWebhookTextMessage, whatsAppWebhookInteractiveMessage, whatsAppWebhookReferral);
    }

    @NotNull
    public String toString() {
        return "WhatsAppWebhookValueMessages(from=" + this.from + ", id=" + this.id + ", timestamp=" + this.timestamp + ", type=" + this.type + ", text=" + this.text + ", interactive=" + this.interactive + ", referral=" + this.referral + ")";
    }

    public int hashCode() {
        int result = this.from.hashCode();
        result = result * 31 + this.id.hashCode();
        result = result * 31 + this.timestamp.hashCode();
        result = result * 31 + this.type.hashCode();
        result = result * 31 + (this.text == null ? 0 : this.text.hashCode());
        result = result * 31 + (this.interactive == null ? 0 : this.interactive.hashCode());
        result = result * 31 + (this.referral == null ? 0 : this.referral.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppWebhookValueMessages)) {
            return false;
        }
        WhatsAppWebhookValueMessages whatsAppWebhookValueMessages = (WhatsAppWebhookValueMessages)other;
        if (!Intrinsics.areEqual((Object)this.from, (Object)whatsAppWebhookValueMessages.from)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.id, (Object)whatsAppWebhookValueMessages.id)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.timestamp, (Object)whatsAppWebhookValueMessages.timestamp)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.type, (Object)whatsAppWebhookValueMessages.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.text, (Object)whatsAppWebhookValueMessages.text)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.interactive, (Object)whatsAppWebhookValueMessages.interactive)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.referral, (Object)whatsAppWebhookValueMessages.referral);
    }
}

