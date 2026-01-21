/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType
 *  com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType;
import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareEncryptionProcessor;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareValidationResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareValidationStatus;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.ZoneResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.ZoneResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import com.fasterxml.jackson.databind.ObjectMapper;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\u0018\u0000 \u000e2\u00020\u0001:\u0001\u000eB\u0019\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u00a2\u0006\u0002\u0010\u0006J\u0016\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nJ\u0016\u0010\f\u001a\u00020\r2\u0006\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\nR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000f"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareEncryptionProcessor;", "", "cloudflareClient", "Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "(Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;Lcom/fasterxml/jackson/databind/ObjectMapper;)V", "getEncryptionStatusStep", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "token", "", "zoneId", "setEncryptionModeToFull", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareValidationResult;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class CloudflareEncryptionProcessor {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudflareClient cloudflareClient;
    @NotNull
    private final ObjectMapper objectMapper;
    @NotNull
    private static final String MODE_FULL = "full";
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudflareEncryptionProcessor(@NotNull CloudflareClient cloudflareClient, @Named(value="ConfiguredObjectMapper") @NotNull ObjectMapper objectMapper) {
        Intrinsics.checkNotNullParameter((Object)cloudflareClient, (String)"cloudflareClient");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        this.cloudflareClient = cloudflareClient;
        this.objectMapper = objectMapper;
    }

    @NotNull
    public final CloudflareValidationResult setEncryptionModeToFull(@NotNull String token, @NotNull String zoneId) {
        CloudflareValidationResult cloudflareValidationResult;
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        String requestBody = "{\"value\":\"full\"}";
        CloudflareResponse response = this.cloudflareClient.executeRequest("/" + zoneId + "/settings/ssl", token, RequestType.PATCH, requestBody);
        String responseBody = response.getBody();
        ZoneResponse zoneResponse = (ZoneResponse)ConversionKt.toClass((CloudflareResponse)response, (ObjectMapper)this.objectMapper, ZoneResponse.class);
        ZoneResult zoneResult = zoneResponse.getResult();
        if (!Intrinsics.areEqual((Object)(zoneResult != null ? zoneResult.getValue() : null), (Object)MODE_FULL)) {
            String errMessage = "Could not set encryption mode to full. Please try again later. Response Body: " + responseBody;
            logger.warn((Function0)new Function0<Object>(errMessage){
                final /* synthetic */ String $errMessage;
                {
                    this.$errMessage = $errMessage;
                    super(0);
                }

                public final Object invoke() {
                    return this.$errMessage;
                }
            });
            cloudflareValidationResult = new CloudflareValidationResult(CloudflareValidationStatus.ENCRYPTION_MODE_NOT_FULL, errMessage);
        } else {
            logger.info((Function0)new Function0<Object>(responseBody){
                final /* synthetic */ String $responseBody;
                {
                    this.$responseBody = $responseBody;
                    super(0);
                }

                public final Object invoke() {
                    return "Encryption mode set to full. Response Body: " + this.$responseBody;
                }
            });
            cloudflareValidationResult = new CloudflareValidationResult(CloudflareValidationStatus.SUCCESS, "");
        }
        return cloudflareValidationResult;
    }

    @NotNull
    public final SetupDomainStepStatus getEncryptionStatusStep(@NotNull String token, @NotNull String zoneId) {
        ZoneResponse zoneResponse;
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        SetupDomainStepStatus setEncryptionModeStep = new SetupDomainStepStatus(SetupDomainStep.SET_ENCRYPTION_MODE, null, null, 6, null);
        try {
            zoneResponse = (ZoneResponse)ConversionKt.toClass((CloudflareResponse)CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)("/" + zoneId + "/settings/ssl"), (String)token, (RequestType)RequestType.GET, null, (int)8, null), (ObjectMapper)this.objectMapper, ZoneResponse.class);
        }
        catch (Exception e) {
            setEncryptionModeStep.setStatus(SetupDomainStatusTypes.STATUS_NOT_AVAILABLE);
            setEncryptionModeStep.setMessage("Could not get the status of fallback domain creation. Cloudflare might be down. Please try after some time.");
            return setEncryptionModeStep;
        }
        ZoneResponse zoneResponse2 = zoneResponse;
        if (zoneResponse2.getResult() == null) {
            setEncryptionModeStep.setStatus(SetupDomainStatusTypes.FAILED);
            setEncryptionModeStep.setMessage("Could not get the status of encryption mode. Please make sure you have provided 'Zone -> Zone Settings -> Edit' permission to your token");
            return setEncryptionModeStep;
        }
        if (Intrinsics.areEqual((Object)zoneResponse2.getResult().getValue(), (Object)MODE_FULL)) {
            setEncryptionModeStep.setStatus(SetupDomainStatusTypes.SUCCESS);
        }
        return setEncryptionModeStep;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0006X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareEncryptionProcessor$Companion;", "", "()V", "MODE_FULL", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

