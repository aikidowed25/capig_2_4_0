/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.vertx.core.json.JsonObject
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.email;

import io.vertx.core.json.JsonObject;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\b\u0086\b\u0018\u00002\u00020\u0001B\u000f\b\u0016\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004B-\u0012\b\b\u0002\u0010\u0005\u001a\u00020\u0006\u0012\b\b\u0002\u0010\u0007\u001a\u00020\b\u0012\b\b\u0002\u0010\t\u001a\u00020\n\u0012\b\b\u0002\u0010\u000b\u001a\u00020\n\u00a2\u0006\u0002\u0010\fJ\t\u0010\u0014\u001a\u00020\u0006H\u00c6\u0003J\t\u0010\u0015\u001a\u00020\bH\u00c6\u0003J\t\u0010\u0016\u001a\u00020\nH\u00c6\u0003J\t\u0010\u0017\u001a\u00020\nH\u00c6\u0003J1\u0010\u0018\u001a\u00020\u00002\b\b\u0002\u0010\u0005\u001a\u00020\u00062\b\b\u0002\u0010\u0007\u001a\u00020\b2\b\b\u0002\u0010\t\u001a\u00020\n2\b\b\u0002\u0010\u000b\u001a\u00020\nH\u00c6\u0001J\u0013\u0010\u0019\u001a\u00020\u00062\b\u0010\u001a\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u001b\u001a\u00020\bH\u00d6\u0001J\u0006\u0010\u001c\u001a\u00020\u0003J\t\u0010\u001d\u001a\u00020\nH\u00d6\u0001R\u0011\u0010\u000b\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\u000eR\u0011\u0010\u0007\u001a\u00020\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0011\u0010\t\u001a\u00020\n\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\u000eR\u0011\u0010\u0005\u001a\u00020\u0006\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0012\u0010\u0013\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/email/SendEmailResponse;", "", "json", "Lio/vertx/core/json/JsonObject;", "(Lio/vertx/core/json/JsonObject;)V", "success", "", "statusCode", "", "statusMessage", "", "invitationLink", "(ZILjava/lang/String;Ljava/lang/String;)V", "getInvitationLink", "()Ljava/lang/String;", "getStatusCode", "()I", "getStatusMessage", "getSuccess", "()Z", "component1", "component2", "component3", "component4", "copy", "equals", "other", "hashCode", "toJson", "toString", "signals.cloudbridge.v2.services.cb-email-api.jar-java17"})
public final class SendEmailResponse {
    private final boolean success;
    private final int statusCode;
    @NotNull
    private final String statusMessage;
    @NotNull
    private final String invitationLink;

    public SendEmailResponse(boolean success, int statusCode, @NotNull String statusMessage, @NotNull String invitationLink) {
        Intrinsics.checkNotNullParameter((Object)statusMessage, (String)"statusMessage");
        Intrinsics.checkNotNullParameter((Object)invitationLink, (String)"invitationLink");
        this.success = success;
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
        this.invitationLink = invitationLink;
    }

    public /* synthetic */ SendEmailResponse(boolean bl, int n, String string, String string2, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 1) != 0) {
            bl = true;
        }
        if ((n2 & 2) != 0) {
            n = 200;
        }
        if ((n2 & 4) != 0) {
            string = "";
        }
        if ((n2 & 8) != 0) {
            string2 = "";
        }
        this(bl, n, string, string2);
    }

    public final boolean getSuccess() {
        return this.success;
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @NotNull
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    @NotNull
    public final String getInvitationLink() {
        return this.invitationLink;
    }

    public SendEmailResponse(@NotNull JsonObject json) {
        Intrinsics.checkNotNullParameter((Object)json, (String)"json");
        Boolean bl = json.getBoolean("success");
        Intrinsics.checkNotNullExpressionValue((Object)bl, (String)"getBoolean(...)");
        boolean bl2 = bl;
        Integer n = json.getInteger("statusCode");
        Intrinsics.checkNotNullExpressionValue((Object)n, (String)"getInteger(...)");
        int n2 = ((Number)n).intValue();
        String string = json.getString("statusMessage");
        Intrinsics.checkNotNullExpressionValue((Object)string, (String)"getString(...)");
        String string2 = json.getString("invitationLink");
        Intrinsics.checkNotNullExpressionValue((Object)string2, (String)"getString(...)");
        this(bl2, n2, string, string2);
    }

    @NotNull
    public final JsonObject toJson() {
        JsonObject json = new JsonObject();
        json.put("success", (Object)this.success);
        json.put("statusCode", (Object)this.statusCode);
        json.put("statusMessage", (Object)this.statusMessage);
        json.put("invitationLink", (Object)this.invitationLink);
        return json;
    }

    public final boolean component1() {
        return this.success;
    }

    public final int component2() {
        return this.statusCode;
    }

    @NotNull
    public final String component3() {
        return this.statusMessage;
    }

    @NotNull
    public final String component4() {
        return this.invitationLink;
    }

    @NotNull
    public final SendEmailResponse copy(boolean success, int statusCode, @NotNull String statusMessage, @NotNull String invitationLink) {
        Intrinsics.checkNotNullParameter((Object)statusMessage, (String)"statusMessage");
        Intrinsics.checkNotNullParameter((Object)invitationLink, (String)"invitationLink");
        return new SendEmailResponse(success, statusCode, statusMessage, invitationLink);
    }

    public static /* synthetic */ SendEmailResponse copy$default(SendEmailResponse sendEmailResponse, boolean bl, int n, String string, String string2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            bl = sendEmailResponse.success;
        }
        if ((n2 & 2) != 0) {
            n = sendEmailResponse.statusCode;
        }
        if ((n2 & 4) != 0) {
            string = sendEmailResponse.statusMessage;
        }
        if ((n2 & 8) != 0) {
            string2 = sendEmailResponse.invitationLink;
        }
        return sendEmailResponse.copy(bl, n, string, string2);
    }

    @NotNull
    public String toString() {
        return "SendEmailResponse(success=" + this.success + ", statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", invitationLink=" + this.invitationLink + ")";
    }

    public int hashCode() {
        int result = Boolean.hashCode(this.success);
        result = result * 31 + Integer.hashCode(this.statusCode);
        result = result * 31 + this.statusMessage.hashCode();
        result = result * 31 + this.invitationLink.hashCode();
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof SendEmailResponse)) {
            return false;
        }
        SendEmailResponse sendEmailResponse = (SendEmailResponse)other;
        if (this.success != sendEmailResponse.success) {
            return false;
        }
        if (this.statusCode != sendEmailResponse.statusCode) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.statusMessage, (Object)sendEmailResponse.statusMessage)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.invitationLink, (Object)sendEmailResponse.invitationLink);
    }

    public SendEmailResponse() {
        this(false, 0, null, null, 15, null);
    }
}

