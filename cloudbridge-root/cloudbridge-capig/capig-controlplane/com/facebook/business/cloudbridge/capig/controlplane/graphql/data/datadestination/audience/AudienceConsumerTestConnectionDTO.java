/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data.datadestination.audience;

import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\f\n\u0002\u0010\u000b\n\u0002\b\u0004\b\u0086\b\u0018\u00002\u00020\u0001B#\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\u0002\u0010\u0007J\t\u0010\r\u001a\u00020\u0003H\u00c6\u0003J\u000b\u0010\u000e\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J\u000b\u0010\u000f\u001a\u0004\u0018\u00010\u0005H\u00c6\u0003J+\u0010\u0010\u001a\u00020\u00002\b\b\u0002\u0010\u0002\u001a\u00020\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0005H\u00c6\u0001J\u0013\u0010\u0011\u001a\u00020\u00122\b\u0010\u0013\u001a\u0004\u0018\u00010\u0001H\u00d6\u0003J\t\u0010\u0014\u001a\u00020\u0003H\u00d6\u0001J\t\u0010\u0015\u001a\u00020\u0005H\u00d6\u0001R\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\b\u0010\tR\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\n\u0010\u000bR\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0005\u00a2\u0006\b\n\u0000\u001a\u0004\b\f\u0010\t\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/datadestination/audience/AudienceConsumerTestConnectionDTO;", "", "statusCode", "", "statusMessage", "", "body", "(ILjava/lang/String;Ljava/lang/String;)V", "getBody", "()Ljava/lang/String;", "getStatusCode", "()I", "getStatusMessage", "component1", "component2", "component3", "copy", "equals", "", "other", "hashCode", "toString", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class AudienceConsumerTestConnectionDTO {
    private final int statusCode;
    @Nullable
    private final String statusMessage;
    @Nullable
    private final String body;

    public AudienceConsumerTestConnectionDTO(int statusCode, @Nullable String statusMessage, @Nullable String body) {
        this.statusCode = statusCode;
        this.statusMessage = statusMessage;
        this.body = body;
    }

    public /* synthetic */ AudienceConsumerTestConnectionDTO(int n, String string, String string2, int n2, DefaultConstructorMarker defaultConstructorMarker) {
        if ((n2 & 4) != 0) {
            string2 = null;
        }
        this(n, string, string2);
    }

    public final int getStatusCode() {
        return this.statusCode;
    }

    @Nullable
    public final String getStatusMessage() {
        return this.statusMessage;
    }

    @Nullable
    public final String getBody() {
        return this.body;
    }

    public final int component1() {
        return this.statusCode;
    }

    @Nullable
    public final String component2() {
        return this.statusMessage;
    }

    @Nullable
    public final String component3() {
        return this.body;
    }

    @NotNull
    public final AudienceConsumerTestConnectionDTO copy(int statusCode, @Nullable String statusMessage, @Nullable String body) {
        return new AudienceConsumerTestConnectionDTO(statusCode, statusMessage, body);
    }

    public static /* synthetic */ AudienceConsumerTestConnectionDTO copy$default(AudienceConsumerTestConnectionDTO audienceConsumerTestConnectionDTO, int n, String string, String string2, int n2, Object object) {
        if ((n2 & 1) != 0) {
            n = audienceConsumerTestConnectionDTO.statusCode;
        }
        if ((n2 & 2) != 0) {
            string = audienceConsumerTestConnectionDTO.statusMessage;
        }
        if ((n2 & 4) != 0) {
            string2 = audienceConsumerTestConnectionDTO.body;
        }
        return audienceConsumerTestConnectionDTO.copy(n, string, string2);
    }

    @NotNull
    public String toString() {
        return "AudienceConsumerTestConnectionDTO(statusCode=" + this.statusCode + ", statusMessage=" + this.statusMessage + ", body=" + this.body + ")";
    }

    public int hashCode() {
        int result = Integer.hashCode(this.statusCode);
        result = result * 31 + (this.statusMessage == null ? 0 : this.statusMessage.hashCode());
        result = result * 31 + (this.body == null ? 0 : this.body.hashCode());
        return result;
    }

    public boolean equals(@Nullable Object other) {
        if (this == other) {
            return true;
        }
        if (!(other instanceof AudienceConsumerTestConnectionDTO)) {
            return false;
        }
        AudienceConsumerTestConnectionDTO audienceConsumerTestConnectionDTO = (AudienceConsumerTestConnectionDTO)other;
        if (this.statusCode != audienceConsumerTestConnectionDTO.statusCode) {
            return false;
        }
        if (!Intrinsics.areEqual((Object)this.statusMessage, (Object)audienceConsumerTestConnectionDTO.statusMessage)) {
            return false;
        }
        return Intrinsics.areEqual((Object)this.body, (Object)audienceConsumerTestConnectionDTO.body);
    }
}

