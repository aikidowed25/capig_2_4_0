/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountry
 *  com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsState
 *  com.fasterxml.jackson.annotation.JsonAlias
 *  com.fasterxml.jackson.annotation.JsonIgnoreProperties
 *  com.fasterxml.jackson.annotation.JsonProperty
 *  com.fasterxml.jackson.databind.annotation.JsonDeserialize
 *  kotlin.Metadata
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.service.eventbridge.data;

import com.facebook.business.cloudbridge.service.eventbridge.data.DPODeserializer;
import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsCountry;
import com.facebook.business.cloudbridge.service.eventbridge.data.DataProcessingOptionsState;
import com.fasterxml.jackson.annotation.JsonAlias;
import com.fasterxml.jackson.annotation.JsonIgnoreProperties;
import com.fasterxml.jackson.annotation.JsonProperty;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import java.util.List;
import java.util.Map;
import kotlin.Metadata;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0006\u0018\u0000 \u00072\u00020\u0001:\u0002\u0007\bB\r\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0005\u0010\u0006\u00a8\u0006\t"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent;", "", "payload", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent$PixelParameters;", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent$PixelParameters;)V", "getPayload", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent$PixelParameters;", "Companion", "PixelParameters", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
public final class BridgedClientEvent {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final PixelParameters payload;

    public BridgedClientEvent(@NotNull PixelParameters payload) {
        Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
        this.payload = payload;
    }

    @NotNull
    public final PixelParameters getPayload() {
        return this.payload;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0003"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent$Companion;", "", "()V", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }

    @JsonIgnoreProperties(ignoreUnknown=true)
    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u00002\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u001b\n\u0002\u0010%\n\u0002\b\u0005\n\u0002\u0010 \n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\bT\b\u0007\u0018\u00002\u00020\u0001B\u000f\u0012\b\b\u0001\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\u0002\u0010\u0004R \u0010\u0005\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0006\u0010\u0007\"\u0004\b\b\u0010\u0004R \u0010\t\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\n\u0010\u0007\"\u0004\b\u000b\u0010\u0004R \u0010\f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\r\u0010\u0007\"\u0004\b\u000e\u0010\u0004R \u0010\u000f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0010\u0010\u0007\"\u0004\b\u0011\u0010\u0004R \u0010\u0012\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0013\u0010\u0007\"\u0004\b\u0014\u0010\u0004R \u0010\u0015\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0016\u0010\u0007\"\u0004\b\u0017\u0010\u0004R \u0010\u0018\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u0019\u0010\u0007\"\u0004\b\u001a\u0010\u0004R \u0010\u001b\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\u001c\u0010\u0007\"\u0004\b\u001d\u0010\u0004R,\u0010\u001e\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b \u0010!\"\u0004\b\"\u0010#R&\u0010$\u001a\n\u0012\u0004\u0012\u00020\u0003\u0018\u00010%8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b&\u0010'\"\u0004\b(\u0010)R \u0010*\u001a\u0004\u0018\u00010+8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b,\u0010-\"\u0004\b.\u0010/R \u00100\u001a\u0004\u0018\u0001018\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b2\u00103\"\u0004\b4\u00105R \u00106\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b7\u0010\u0007\"\u0004\b8\u0010\u0004R \u00109\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b:\u0010\u0007\"\u0004\b;\u0010\u0004R \u0010<\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b=\u0010\u0007\"\u0004\b>\u0010\u0004R \u0010?\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b@\u0010\u0007\"\u0004\bA\u0010\u0004R \u0010B\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bC\u0010\u0007\"\u0004\bD\u0010\u0004R \u0010E\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bF\u0010\u0007\"\u0004\bG\u0010\u0004R \u0010H\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bI\u0010\u0007\"\u0004\bJ\u0010\u0004R \u0010K\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bL\u0010\u0007\"\u0004\bM\u0010\u0004R,\u0010N\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bO\u0010!\"\u0004\bP\u0010#R \u0010Q\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bR\u0010\u0007\"\u0004\bS\u0010\u0004R \u0010T\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bU\u0010\u0007\"\u0004\bV\u0010\u0004R \u0010W\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bX\u0010\u0007\"\u0004\bY\u0010\u0004R\u0011\u0010\u0002\u001a\u00020\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\bZ\u0010\u0007R \u0010[\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b\\\u0010\u0007\"\u0004\b]\u0010\u0004R \u0010^\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b_\u0010\u0007\"\u0004\b`\u0010\u0004R \u0010a\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bb\u0010\u0007\"\u0004\bc\u0010\u0004R \u0010d\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\be\u0010\u0007\"\u0004\bf\u0010\u0004R \u0010g\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bh\u0010\u0007\"\u0004\bi\u0010\u0004R \u0010j\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bk\u0010\u0007\"\u0004\bl\u0010\u0004R \u0010m\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bn\u0010\u0007\"\u0004\bo\u0010\u0004R \u0010p\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bq\u0010\u0007\"\u0004\br\u0010\u0004R \u0010s\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bt\u0010\u0007\"\u0004\bu\u0010\u0004R \u0010v\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bw\u0010\u0007\"\u0004\bx\u0010\u0004R,\u0010y\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\bz\u0010!\"\u0004\b{\u0010#R,\u0010|\u001a\u0010\u0012\u0004\u0012\u00020\u0003\u0012\u0004\u0012\u00020\u0003\u0018\u00010\u001f8\u0006@\u0006X\u0087\u000e\u00a2\u0006\u000e\n\u0000\u001a\u0004\b}\u0010!\"\u0004\b~\u0010#R\"\u0010\u007f\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0010\n\u0000\u001a\u0005\b\u0080\u0001\u0010\u0007\"\u0005\b\u0081\u0001\u0010\u0004R#\u0010\u0082\u0001\u001a\u0004\u0018\u00010\u00038\u0006@\u0006X\u0087\u000e\u00a2\u0006\u0010\n\u0000\u001a\u0005\b\u0083\u0001\u0010\u0007\"\u0005\b\u0084\u0001\u0010\u0004\u00a8\u0006\u0085\u0001"}, d2={"Lcom/facebook/business/cloudbridge/service/eventbridge/data/BridgedClientEvent$PixelParameters;", "", "pixelId", "", "(Ljava/lang/String;)V", "accessToken", "getAccessToken", "()Ljava/lang/String;", "setAccessToken", "agent", "getAgent", "setAgent", "clickIdCookie", "getClickIdCookie", "setClickIdCookie", "clientHintsBrowserFullVersion", "getClientHintsBrowserFullVersion", "setClientHintsBrowserFullVersion", "clientHintsDeviceModel", "getClientHintsDeviceModel", "setClientHintsDeviceModel", "clientHintsPlatformVersion", "getClientHintsPlatformVersion", "setClientHintsPlatformVersion", "clientRequestMethod", "getClientRequestMethod", "setClientRequestMethod", "codelessOptOut", "getCodelessOptOut", "setCodelessOptOut", "customData", "", "getCustomData", "()Ljava/util/Map;", "setCustomData", "(Ljava/util/Map;)V", "dataProcessingOptions", "", "getDataProcessingOptions", "()Ljava/util/List;", "setDataProcessingOptions", "(Ljava/util/List;)V", "dataProcessingOptionsCountry", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;", "getDataProcessingOptionsCountry", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;", "setDataProcessingOptionsCountry", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsCountry;)V", "dataProcessingOptionsState", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;", "getDataProcessingOptionsState", "()Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;", "setDataProcessingOptionsState", "(Lcom/facebook/business/cloudbridge/service/eventbridge/data/DataProcessingOptionsState;)V", "debugToken", "getDebugToken", "setDebugToken", "documentLink", "getDocumentLink", "setDocumentLink", "domainScopedBrowserIdCookie", "getDomainScopedBrowserIdCookie", "setDomainScopedBrowserIdCookie", "event", "getEvent", "setEvent", "eventId", "getEventId", "setEventId", "experiment", "getExperiment", "setExperiment", "inIframe", "getInIframe", "setInIframe", "initializationTime", "getInitializationTime", "setInitializationTime", "iwlParameters", "getIwlParameters", "setIwlParameters", "noScript", "getNoScript", "setNoScript", "optionsBits", "getOptionsBits", "setOptionsBits", "pageVisibility", "getPageVisibility", "setPageVisibility", "getPixelId", "referLink", "getReferLink", "setReferLink", "releaseSegment", "getReleaseSegment", "setReleaseSegment", "signature", "getSignature", "setSignature", "systemEventCategory", "getSystemEventCategory", "setSystemEventCategory", "tenantId", "getTenantId", "setTenantId", "timeToExecEnd", "getTimeToExecEnd", "setTimeToExecEnd", "timeToExecStart", "getTimeToExecStart", "setTimeToExecStart", "timeToFire", "getTimeToFire", "setTimeToFire", "timestamp", "getTimestamp", "setTimestamp", "trackMethod", "getTrackMethod", "setTrackMethod", "userData", "getUserData", "setUserData", "userDataFormFields", "getUserDataFormFields", "setUserDataFormFields", "valueToSum", "getValueToSum", "setValueToSum", "version", "getVersion", "setVersion", "signals.cloudbridge.v2.libs.databag.eventbridge-model.jar-java17"})
    public static final class PixelParameters {
        @NotNull
        private final String pixelId;
        @JsonProperty(value="tenantId")
        @Nullable
        private String tenantId;
        @JsonProperty(value="at")
        @Nullable
        private String accessToken;
        @JsonProperty(value="a")
        @Nullable
        private String agent;
        @JsonProperty(value="fbc")
        @Nullable
        private String clickIdCookie;
        @JsonProperty(value="rqm")
        @Nullable
        private String clientRequestMethod;
        @JsonProperty(value="coo")
        @Nullable
        private String codelessOptOut;
        @JsonProperty(value="cd")
        @Nullable
        private Map<String, String> customData;
        @JsonProperty(value="dt")
        @Nullable
        private String debugToken;
        @JsonProperty(value="dl")
        @Nullable
        private String documentLink;
        @JsonProperty(value="fbp")
        @Nullable
        private String domainScopedBrowserIdCookie;
        @JsonProperty(value="ev")
        @Nullable
        private String event;
        @JsonProperty(value="eid")
        @JsonAlias(value={"eventId"})
        @Nullable
        private String eventId;
        @JsonProperty(value="exp")
        @Nullable
        private String experiment;
        @JsonProperty(value="if")
        @Nullable
        private String inIframe;
        @JsonProperty(value="par")
        @Nullable
        private Map<String, String> iwlParameters;
        @JsonProperty(value="noscript")
        @Nullable
        private String noScript;
        @JsonProperty(value="o")
        @Nullable
        private String optionsBits;
        @JsonProperty(value="pv")
        @Nullable
        private String pageVisibility;
        @JsonProperty(value="it")
        @Nullable
        private String initializationTime;
        @JsonProperty(value="rl")
        @Nullable
        private String referLink;
        @JsonProperty(value="r")
        @Nullable
        private String releaseSegment;
        @JsonProperty(value="sig")
        @Nullable
        private String signature;
        @JsonProperty(value="es")
        @Nullable
        private String systemEventCategory;
        @JsonProperty(value="ttse")
        @Nullable
        private String timeToExecEnd;
        @JsonProperty(value="tts")
        @Nullable
        private String timeToExecStart;
        @JsonProperty(value="ttf")
        @Nullable
        private String timeToFire;
        @JsonProperty(value="ts")
        @Nullable
        private String timestamp;
        @JsonProperty(value="tm")
        @Nullable
        private String trackMethod;
        @JsonProperty(value="ud")
        @Nullable
        private Map<String, String> userData;
        @JsonProperty(value="udff")
        @Nullable
        private Map<String, String> userDataFormFields;
        @JsonProperty(value="vts")
        @Nullable
        private String valueToSum;
        @JsonProperty(value="v")
        @Nullable
        private String version;
        @JsonProperty(value="dpo")
        @JsonDeserialize(using=DPODeserializer.class)
        @Nullable
        private List<String> dataProcessingOptions;
        @JsonProperty(value="dpoco")
        @Nullable
        private DataProcessingOptionsCountry dataProcessingOptionsCountry;
        @JsonProperty(value="dpost")
        @Nullable
        private DataProcessingOptionsState dataProcessingOptionsState;
        @JsonProperty(value="chmd")
        @Nullable
        private String clientHintsDeviceModel;
        @JsonProperty(value="chpv")
        @Nullable
        private String clientHintsPlatformVersion;
        @JsonProperty(value="chfv")
        @Nullable
        private String clientHintsBrowserFullVersion;

        public PixelParameters(@JsonProperty(value="id") @NotNull String pixelId) {
            Intrinsics.checkNotNullParameter((Object)pixelId, (String)"pixelId");
            this.pixelId = pixelId;
        }

        @NotNull
        public final String getPixelId() {
            return this.pixelId;
        }

        @Nullable
        public final String getTenantId() {
            return this.tenantId;
        }

        public final void setTenantId(@Nullable String string) {
            this.tenantId = string;
        }

        @Nullable
        public final String getAccessToken() {
            return this.accessToken;
        }

        public final void setAccessToken(@Nullable String string) {
            this.accessToken = string;
        }

        @Nullable
        public final String getAgent() {
            return this.agent;
        }

        public final void setAgent(@Nullable String string) {
            this.agent = string;
        }

        @Nullable
        public final String getClickIdCookie() {
            return this.clickIdCookie;
        }

        public final void setClickIdCookie(@Nullable String string) {
            this.clickIdCookie = string;
        }

        @Nullable
        public final String getClientRequestMethod() {
            return this.clientRequestMethod;
        }

        public final void setClientRequestMethod(@Nullable String string) {
            this.clientRequestMethod = string;
        }

        @Nullable
        public final String getCodelessOptOut() {
            return this.codelessOptOut;
        }

        public final void setCodelessOptOut(@Nullable String string) {
            this.codelessOptOut = string;
        }

        @Nullable
        public final Map<String, String> getCustomData() {
            return this.customData;
        }

        public final void setCustomData(@Nullable Map<String, String> map) {
            this.customData = map;
        }

        @Nullable
        public final String getDebugToken() {
            return this.debugToken;
        }

        public final void setDebugToken(@Nullable String string) {
            this.debugToken = string;
        }

        @Nullable
        public final String getDocumentLink() {
            return this.documentLink;
        }

        public final void setDocumentLink(@Nullable String string) {
            this.documentLink = string;
        }

        @Nullable
        public final String getDomainScopedBrowserIdCookie() {
            return this.domainScopedBrowserIdCookie;
        }

        public final void setDomainScopedBrowserIdCookie(@Nullable String string) {
            this.domainScopedBrowserIdCookie = string;
        }

        @Nullable
        public final String getEvent() {
            return this.event;
        }

        public final void setEvent(@Nullable String string) {
            this.event = string;
        }

        @Nullable
        public final String getEventId() {
            return this.eventId;
        }

        public final void setEventId(@Nullable String string) {
            this.eventId = string;
        }

        @Nullable
        public final String getExperiment() {
            return this.experiment;
        }

        public final void setExperiment(@Nullable String string) {
            this.experiment = string;
        }

        @Nullable
        public final String getInIframe() {
            return this.inIframe;
        }

        public final void setInIframe(@Nullable String string) {
            this.inIframe = string;
        }

        @Nullable
        public final Map<String, String> getIwlParameters() {
            return this.iwlParameters;
        }

        public final void setIwlParameters(@Nullable Map<String, String> map) {
            this.iwlParameters = map;
        }

        @Nullable
        public final String getNoScript() {
            return this.noScript;
        }

        public final void setNoScript(@Nullable String string) {
            this.noScript = string;
        }

        @Nullable
        public final String getOptionsBits() {
            return this.optionsBits;
        }

        public final void setOptionsBits(@Nullable String string) {
            this.optionsBits = string;
        }

        @Nullable
        public final String getPageVisibility() {
            return this.pageVisibility;
        }

        public final void setPageVisibility(@Nullable String string) {
            this.pageVisibility = string;
        }

        @Nullable
        public final String getInitializationTime() {
            return this.initializationTime;
        }

        public final void setInitializationTime(@Nullable String string) {
            this.initializationTime = string;
        }

        @Nullable
        public final String getReferLink() {
            return this.referLink;
        }

        public final void setReferLink(@Nullable String string) {
            this.referLink = string;
        }

        @Nullable
        public final String getReleaseSegment() {
            return this.releaseSegment;
        }

        public final void setReleaseSegment(@Nullable String string) {
            this.releaseSegment = string;
        }

        @Nullable
        public final String getSignature() {
            return this.signature;
        }

        public final void setSignature(@Nullable String string) {
            this.signature = string;
        }

        @Nullable
        public final String getSystemEventCategory() {
            return this.systemEventCategory;
        }

        public final void setSystemEventCategory(@Nullable String string) {
            this.systemEventCategory = string;
        }

        @Nullable
        public final String getTimeToExecEnd() {
            return this.timeToExecEnd;
        }

        public final void setTimeToExecEnd(@Nullable String string) {
            this.timeToExecEnd = string;
        }

        @Nullable
        public final String getTimeToExecStart() {
            return this.timeToExecStart;
        }

        public final void setTimeToExecStart(@Nullable String string) {
            this.timeToExecStart = string;
        }

        @Nullable
        public final String getTimeToFire() {
            return this.timeToFire;
        }

        public final void setTimeToFire(@Nullable String string) {
            this.timeToFire = string;
        }

        @Nullable
        public final String getTimestamp() {
            return this.timestamp;
        }

        public final void setTimestamp(@Nullable String string) {
            this.timestamp = string;
        }

        @Nullable
        public final String getTrackMethod() {
            return this.trackMethod;
        }

        public final void setTrackMethod(@Nullable String string) {
            this.trackMethod = string;
        }

        @Nullable
        public final Map<String, String> getUserData() {
            return this.userData;
        }

        public final void setUserData(@Nullable Map<String, String> map) {
            this.userData = map;
        }

        @Nullable
        public final Map<String, String> getUserDataFormFields() {
            return this.userDataFormFields;
        }

        public final void setUserDataFormFields(@Nullable Map<String, String> map) {
            this.userDataFormFields = map;
        }

        @Nullable
        public final String getValueToSum() {
            return this.valueToSum;
        }

        public final void setValueToSum(@Nullable String string) {
            this.valueToSum = string;
        }

        @Nullable
        public final String getVersion() {
            return this.version;
        }

        public final void setVersion(@Nullable String string) {
            this.version = string;
        }

        @Nullable
        public final List<String> getDataProcessingOptions() {
            return this.dataProcessingOptions;
        }

        public final void setDataProcessingOptions(@Nullable List<String> list) {
            this.dataProcessingOptions = list;
        }

        @Nullable
        public final DataProcessingOptionsCountry getDataProcessingOptionsCountry() {
            return this.dataProcessingOptionsCountry;
        }

        public final void setDataProcessingOptionsCountry(@Nullable DataProcessingOptionsCountry dataProcessingOptionsCountry) {
            this.dataProcessingOptionsCountry = dataProcessingOptionsCountry;
        }

        @Nullable
        public final DataProcessingOptionsState getDataProcessingOptionsState() {
            return this.dataProcessingOptionsState;
        }

        public final void setDataProcessingOptionsState(@Nullable DataProcessingOptionsState dataProcessingOptionsState) {
            this.dataProcessingOptionsState = dataProcessingOptionsState;
        }

        @Nullable
        public final String getClientHintsDeviceModel() {
            return this.clientHintsDeviceModel;
        }

        public final void setClientHintsDeviceModel(@Nullable String string) {
            this.clientHintsDeviceModel = string;
        }

        @Nullable
        public final String getClientHintsPlatformVersion() {
            return this.clientHintsPlatformVersion;
        }

        public final void setClientHintsPlatformVersion(@Nullable String string) {
            this.clientHintsPlatformVersion = string;
        }

        @Nullable
        public final String getClientHintsBrowserFullVersion() {
            return this.clientHintsBrowserFullVersion;
        }

        public final void setClientHintsBrowserFullVersion(@Nullable String string) {
            this.clientHintsBrowserFullVersion = string;
        }
    }
}

