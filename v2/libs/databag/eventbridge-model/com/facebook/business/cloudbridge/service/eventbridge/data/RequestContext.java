/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.annotation.JsonSubTypes
 *  com.fasterxml.jackson.annotation.JsonSubTypes$Type
 *  com.fasterxml.jackson.annotation.JsonTypeInfo
 *  com.fasterxml.jackson.annotation.JsonTypeInfo$Id
 *  com.fasterxml.jackson.annotation.JsonTypeName
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data;

import com.fasterxml.jackson.annotation.JsonSubTypes;
import com.fasterxml.jackson.annotation.JsonTypeInfo;
import com.fasterxml.jackson.annotation.JsonTypeName;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/*
 * Uses 'sealed' constructs - enablewith --sealed true
 */
@JsonTypeInfo(use=JsonTypeInfo.Id.NAME, property="discriminator")
@JsonSubTypes(value={@JsonSubTypes.Type(value=HttpRequestContext.class, name="HttpRequestContext")})
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b7\u0018\u00002\u00020\u0001:\u0001\u0003B\u0007\b\u0004\u00a2\u0006\u0002\u0010\u0002\u0082\u0001\u0001\u0004\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/RequestContext;", "", "()V", "HttpRequestContext", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/RequestContext$HttpRequestContext;", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
public abstract class RequestContext {
    private RequestContext() {
    }

    public /* synthetic */ RequestContext(DefaultConstructorMarker $constructor_marker) {
        this();
    }

    @JsonTypeName(value="HttpRequestContext")
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000&\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0014\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0087\b\u0018\u00002\u00020\u0001B5\u0012\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\u0002\u0010\u0007J\u000b\u0010\u0012\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0014\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J\u000b\u0010\u0015\u001a\u0004\u0018\u00010\u0003H\u00c6\u0003J9\u0010\u0016\u001a\u00020\u00002\n\b\u0002\u0010\u0002\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0004\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0005\u001a\u0004\u0018\u00010\u00032\n\b\u0002\u0010\u0006\u001a\u0004\u0018\u00010\u0003H\u00c6\u0001J\u0013\u0010\u0017\u001a\u00020\u00182\b\u0010\u0019\u001a\u0004\u0018\u00010\u001aH\u00d6\u0003J\t\u0010\u001b\u001a\u00020\u001cH\u00d6\u0001J\t\u0010\u001d\u001a\u00020\u0003H\u00d6\u0001R\u001c\u0010\u0002\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\b\u0010\t\"\u0004\b\n\u0010\u000bR\u001c\u0010\u0004\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\f\u0010\t\"\u0004\b\r\u0010\u000bR\u001c\u0010\u0005\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u000e\u0010\t\"\u0004\b\u000f\u0010\u000bR\u001c\u0010\u0006\u001a\u0004\u0018\u00010\u0003X\u0086\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\t\"\u0004\b\u0011\u0010\u000b\u00a8\u0006\u001e"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/RequestContext$HttpRequestContext;", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/RequestContext;", "clientIPAddress", "", "clientUserAgent", "openBridgeFbcCookieId", "openBridgeFbpCookieId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V", "getClientIPAddress", "()Ljava/lang/String;", "setClientIPAddress", "(Ljava/lang/String;)V", "getClientUserAgent", "setClientUserAgent", "getOpenBridgeFbcCookieId", "setOpenBridgeFbcCookieId", "getOpenBridgeFbpCookieId", "setOpenBridgeFbpCookieId", "component1", "component2", "component3", "component4", "copy", "equals", "", "other", "", "hashCode", "", "toString", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class HttpRequestContext
    extends RequestContext {
        @Nullable
        private String clientIPAddress;
        @Nullable
        private String clientUserAgent;
        @Nullable
        private String openBridgeFbcCookieId;
        @Nullable
        private String openBridgeFbpCookieId;

        public HttpRequestContext(@Nullable String clientIPAddress, @Nullable String clientUserAgent, @Nullable String openBridgeFbcCookieId, @Nullable String openBridgeFbpCookieId) {
            super(null);
            this.clientIPAddress = clientIPAddress;
            this.clientUserAgent = clientUserAgent;
            this.openBridgeFbcCookieId = openBridgeFbcCookieId;
            this.openBridgeFbpCookieId = openBridgeFbpCookieId;
        }

        public /* synthetic */ HttpRequestContext(String string, String string2, String string3, String string4, int n, DefaultConstructorMarker defaultConstructorMarker) {
            if ((n & 1) != 0) {
                string = null;
            }
            if ((n & 2) != 0) {
                string2 = null;
            }
            if ((n & 4) != 0) {
                string3 = null;
            }
            if ((n & 8) != 0) {
                string4 = null;
            }
            this(string, string2, string3, string4);
        }

        @Nullable
        public final String getClientIPAddress() {
            return this.clientIPAddress;
        }

        public final void setClientIPAddress(@Nullable String string) {
            this.clientIPAddress = string;
        }

        @Nullable
        public final String getClientUserAgent() {
            return this.clientUserAgent;
        }

        public final void setClientUserAgent(@Nullable String string) {
            this.clientUserAgent = string;
        }

        @Nullable
        public final String getOpenBridgeFbcCookieId() {
            return this.openBridgeFbcCookieId;
        }

        public final void setOpenBridgeFbcCookieId(@Nullable String string) {
            this.openBridgeFbcCookieId = string;
        }

        @Nullable
        public final String getOpenBridgeFbpCookieId() {
            return this.openBridgeFbpCookieId;
        }

        public final void setOpenBridgeFbpCookieId(@Nullable String string) {
            this.openBridgeFbpCookieId = string;
        }

        @Nullable
        public final String component1() {
            return this.clientIPAddress;
        }

        @Nullable
        public final String component2() {
            return this.clientUserAgent;
        }

        @Nullable
        public final String component3() {
            return this.openBridgeFbcCookieId;
        }

        @Nullable
        public final String component4() {
            return this.openBridgeFbpCookieId;
        }

        @NotNull
        public final HttpRequestContext copy(@Nullable String clientIPAddress, @Nullable String clientUserAgent, @Nullable String openBridgeFbcCookieId, @Nullable String openBridgeFbpCookieId) {
            return new HttpRequestContext(clientIPAddress, clientUserAgent, openBridgeFbcCookieId, openBridgeFbpCookieId);
        }

        public static /* synthetic */ HttpRequestContext copy$default(HttpRequestContext httpRequestContext, String string, String string2, String string3, String string4, int n, Object object) {
            if ((n & 1) != 0) {
                string = httpRequestContext.clientIPAddress;
            }
            if ((n & 2) != 0) {
                string2 = httpRequestContext.clientUserAgent;
            }
            if ((n & 4) != 0) {
                string3 = httpRequestContext.openBridgeFbcCookieId;
            }
            if ((n & 8) != 0) {
                string4 = httpRequestContext.openBridgeFbpCookieId;
            }
            return httpRequestContext.copy(string, string2, string3, string4);
        }

        @NotNull
        public String toString() {
            return "HttpRequestContext(clientIPAddress=" + this.clientIPAddress + ", clientUserAgent=" + this.clientUserAgent + ", openBridgeFbcCookieId=" + this.openBridgeFbcCookieId + ", openBridgeFbpCookieId=" + this.openBridgeFbpCookieId + ")";
        }

        public int hashCode() {
            int result = this.clientIPAddress == null ? 0 : this.clientIPAddress.hashCode();
            result = result * 31 + (this.clientUserAgent == null ? 0 : this.clientUserAgent.hashCode());
            result = result * 31 + (this.openBridgeFbcCookieId == null ? 0 : this.openBridgeFbcCookieId.hashCode());
            result = result * 31 + (this.openBridgeFbpCookieId == null ? 0 : this.openBridgeFbpCookieId.hashCode());
            return result;
        }

        public boolean equals(@Nullable Object other) {
            if (this == other) {
                return true;
            }
            if (!(other instanceof HttpRequestContext)) {
                return false;
            }
            HttpRequestContext httpRequestContext = (HttpRequestContext)other;
            if (!Intrinsics.areEqual((Object)this.clientIPAddress, (Object)httpRequestContext.clientIPAddress)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.clientUserAgent, (Object)httpRequestContext.clientUserAgent)) {
                return false;
            }
            if (!Intrinsics.areEqual((Object)this.openBridgeFbcCookieId, (Object)httpRequestContext.openBridgeFbcCookieId)) {
                return false;
            }
            return Intrinsics.areEqual((Object)this.openBridgeFbpCookieId, (Object)httpRequestContext.openBridgeFbpCookieId);
        }

        public HttpRequestContext() {
            this(null, null, null, null, 15, null);
        }
    }
}

