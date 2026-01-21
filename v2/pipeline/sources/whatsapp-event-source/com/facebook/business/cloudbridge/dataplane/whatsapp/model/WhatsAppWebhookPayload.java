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

import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookEntry;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import java.util.List;
import kotlin.Metadata;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@JsonIgnoreProperties(ignoreUnknown=true)
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000,\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u001f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u0012\u000e\b\u0001\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\f\u001a\u00020\u0003H\u00c6\u0003J\u000f\u0010\r\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0003J#\u0010\u000e\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u00032\u000e\b\u0003\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005H\u00c6\u0001J\u0013\u0010\u000f\u001a\u00020\u00102\b\u0010\u0011\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0012\u001a\u00020\u0013H\u00d6\u0001J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001R\u0017\u0010\u0004\u001a\b\u0012\u0004\u0012\u00020\u00060\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000b\u00a8\u0006\u0015"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookPayload;", "", "objectData", "", "entry", "", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookEntry;", "(Ljava/lang/String;Ljava/util/List;)V", "getEntry", "()Ljava/util/List;", "getObjectData", "()Ljava/lang/String;", "component1", "component2", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookPayload {
    @NotNull
    private final String objectData;
    @NotNull
    private final List<WhatsAppWebhookEntry> entry;

    public WhatsAppWebhookPayload(@JsonProperty(value="object") @NotNull String objectData, @JsonProperty(value="entry") @NotNull List<WhatsAppWebhookEntry> entry) {
        Intrinsics.checkNotNullParameter((Object)objectData, (String)"objectData");
        Intrinsics.checkNotNullParameter(entry, (String)"entry");
        this.objectData = objectData;
        this.entry = entry;
    }

    @NotNull
    public final String getObjectData() {
        return this.objectData;
    }

    @NotNull
    public final List<WhatsAppWebhookEntry> getEntry() {
        return this.entry;
    }

    @NotNull
    public final String component1() {
        return this.objectData;
    }

    @NotNull
    public final List<WhatsAppWebhookEntry> component2() {
        return this.entry;
    }

    @NotNull
    public final WhatsAppWebhookPayload copy(@JsonProperty(value="object") @NotNull String objectData, @JsonProperty(value="entry") @NotNull List<WhatsAppWebhookEntry> entry) {
        Intrinsics.checkNotNullParameter((Object)objectData, (String)"objectData");
        Intrinsics.checkNotNullParameter(entry, (String)"entry");
        return new WhatsAppWebhookPayload(objectData, entry);
    }

    public static /* synthetic */ WhatsAppWebhookPayload copy$default(WhatsAppWebhookPayload whatsAppWebhookPayload, String string, List list, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppWebhookPayload.objectData;
        }
        if ((n & 2) != 0) {
            list = whatsAppWebhookPayload.entry;
        }
        return whatsAppWebhookPayload.copy(string, list);
    }

    @NotNull
    public String toString() {
        return "WhatsAppWebhookPayload(objectData=" + this.objectData + ", entry=" + this.entry + ")";
    }

    public int hashCode() {
        int result = this.objectData.hashCode();
        result = result * 31 + ((Object)this.entry).hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppWebhookPayload)) {
            return false;
        }
        WhatsAppWebhookPayload whatsAppWebhookPayload = (WhatsAppWebhookPayload)other;
        if (!Intrinsics.areEqual((Object)this.objectData, (Object)whatsAppWebhookPayload.objectData)) {
            return false;
        }
        return Intrinsics.areEqual(this.entry, whatsAppWebhookPayload.entry);
    }
}

