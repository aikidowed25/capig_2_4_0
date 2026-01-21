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
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\"\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0006\n\u0002\u0010\u000b\n\u0002\b\u0002\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004J\t\u0010\u0007\u001a\u00020\u0003H\u00c6\u0003J\u0013\u0010\b\u001a\u00020\u00002\b\b\u0003\u0010\u0002\u001a\u00020\u0003H\u00c6\u0001J\u0013\u0010\t\u001a\u00020\n2\b\u0010\u000b\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\f\u001a\u00020\rH\u00d6\u0001J\t\u0010\u000e\u001a\u00020\u0003H\u00d6\u0001R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookReferral;", "", "ctwaClid", "", "(Ljava/lang/String;)V", "getCtwaClid", "()Ljava/lang/String;", "component1", "copy", "equals", "", "other", "hashCode", "", "toString", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookReferral {
    @NotNull
    private final String ctwaClid;

    public WhatsAppWebhookReferral(@JsonProperty(value="ctwa_clid") @NotNull String ctwaClid) {
        Intrinsics.checkNotNullParameter((Object)ctwaClid, (String)"ctwaClid");
        this.ctwaClid = ctwaClid;
    }

    @NotNull
    public final String getCtwaClid() {
        return this.ctwaClid;
    }

    @NotNull
    public final String component1() {
        return this.ctwaClid;
    }

    @NotNull
    public final WhatsAppWebhookReferral copy(@JsonProperty(value="ctwa_clid") @NotNull String ctwaClid) {
        Intrinsics.checkNotNullParameter((Object)ctwaClid, (String)"ctwaClid");
        return new WhatsAppWebhookReferral(ctwaClid);
    }

    public static /* synthetic */ WhatsAppWebhookReferral copy$default(WhatsAppWebhookReferral whatsAppWebhookReferral, String string, int n, Object object) {
        if ((n & 1) != 0) {
            string = whatsAppWebhookReferral.ctwaClid;
        }
        return whatsAppWebhookReferral.copy(string);
    }

    @NotNull
    public String toString() {
        return "WhatsAppWebhookReferral(ctwaClid=" + this.ctwaClid + ")";
    }

    public int hashCode() {
        return this.ctwaClid.hashCode();
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof WhatsAppWebhookReferral)) {
            return false;
        }
        WhatsAppWebhookReferral whatsAppWebhookReferral = (WhatsAppWebhookReferral)other;
        return Intrinsics.areEqual((Object)this.ctwaClid, (Object)whatsAppWebhookReferral.ctwaClid);
    }
}

