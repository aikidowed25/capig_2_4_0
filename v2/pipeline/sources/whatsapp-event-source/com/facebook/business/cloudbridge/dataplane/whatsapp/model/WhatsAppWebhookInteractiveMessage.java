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

import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookInteractiveButtonReply;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookInteractiveListReply;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B'\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\n\b\u0001\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0001\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\u0002\u0010\bJ\t\u0010\u000f\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u0010\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u0011\u001a\u0004\u0018\u00010\u0007H\u00c6\u0003J+\u0010\u0012\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\n\b\u0003\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0003\u0010\u0006\u001a\u0004\u0018\u00010\u0007H\u00c6\u0001J\u0013\u0010\u0013\u001a\u00020\u00142\b\u0010\u0015\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0016\u001a\u00020\u0017H\u00d6\u0001J\t\u0010\u0018\u001a\u00020\u0003H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0007\u00a2\u0006\b\n\u0000\u001a\u0004\b\t\u0010\nR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000e\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveMessage;", "", "type", "", "listReply", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveListReply;", "buttonReply", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveButtonReply;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveListReply;Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveButtonReply;)V", "getButtonReply", "()Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveButtonReply;", "getListReply", "()Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookInteractiveListReply;", "getType", "()Ljava/lang/String;", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookInteractiveMessage {
    @NotNull
    private final String type;
    @Nullable
    private final WhatsAppWebhookInteractiveListReply listReply;
    @Nullable
    private final WhatsAppWebhookInteractiveButtonReply buttonReply;

    public WhatsAppWebhookInteractiveMessage(@JsonProperty(value="type") @NotNull String type, @JsonProperty(value="list_reply") @Nullable WhatsAppWebhookInteractiveListReply listReply, @JsonProperty(value="button_reply") @Nullable WhatsAppWebhookInteractiveButtonReply buttonReply) {
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        this.type = type;
        this.listReply = listReply;
        this.buttonReply = buttonReply;
    }

    @NotNull
    public final String getType() {
        return this.type;
    }

    @Nullable
    public final WhatsAppWebhookInteractiveListReply getListReply() {
        return this.listReply;
    }

    @Nullable
    public final WhatsAppWebhookInteractiveButtonReply getButtonReply() {
        return this.buttonReply;
    }

    @NotNull
    public final String component1() {
        return this.type;
    }

    @Nullable
    public final WhatsAppWebhookInteractiveListReply component2() {
        return this.listReply;
    }

    @Nullable
    public final WhatsAppWebhookInteractiveButtonReply component3() {
        return this.buttonReply;
    }

    @NotNull
    public final WhatsAppWebhookInteractiveMessage copy(@JsonProperty(value="type") @NotNull String type, @JsonProperty(value="list_reply") @Nullable WhatsAppWebhookInteractiveListReply listReply, @JsonProperty(value="button_reply") @Nullable WhatsAppWebhookInteractiveButtonReply buttonReply) {
        Intrinsics.checkNotNullParameter((Object)type, (String)"type");
        return new WhatsAppWebhookInteractiveMessage(type, listReply, buttonReply);
    }

    public static /* synthetic */ WhatsAppWebhookInteractiveMessage copy$default(WhatsAppWebhookInteractiveMessage whatsAppWebhookInteractiveMessage, String string, WhatsAppWebhookInteractiveListReply whatsAppWebhookInteractiveListReply, WhatsAppWebhookInteractiveButtonReply whatsAppWebhookInteractiveButtonReply, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppWebhookInteractiveMessage.type;
        }
        if ((n & 2) != 0) {
            whatsAppWebhookInteractiveListReply = whatsAppWebhookInteractiveMessage.listReply;
        }
        if ((n & 4) != 0) {
            whatsAppWebhookInteractiveButtonReply = whatsAppWebhookInteractiveMessage.buttonReply;
        }
        return whatsAppWebhookInteractiveMessage.copy(string, whatsAppWebhookInteractiveListReply, whatsAppWebhookInteractiveButtonReply);
    }

    @NotNull
    public String toString() {
        return "WhatsAppWebhookInteractiveMessage(type=" + this.type + ", listReply=" + this.listReply + ", buttonReply=" + this.buttonReply + ")";
    }

    public int hashCode() {
        int result = this.type.hashCode();
        result = result * 31 + (this.listReply == null ? 0 : this.listReply.hashCode());
        result = result * 31 + (this.buttonReply == null ? 0 : this.buttonReply.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppWebhookInteractiveMessage)) {
            return false;
        }
        WhatsAppWebhookInteractiveMessage whatsAppWebhookInteractiveMessage = (WhatsAppWebhookInteractiveMessage)other;
        if (!Intrinsics.areEqual((Object)this.type, (Object)whatsAppWebhookInteractiveMessage.type)) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.listReply, (Object)whatsAppWebhookInteractiveMessage.listReply)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.buttonReply, (Object)whatsAppWebhookInteractiveMessage.buttonReply);
    }
}

