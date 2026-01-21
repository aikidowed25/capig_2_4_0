/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareConstants
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType
 *  com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Ref$ObjectRef
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareConstants;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType;
import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareStepResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.CloudflareStepResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.DomainProperties;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.DomainRecordsResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStep;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStepStatus;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.Collection;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Ref;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000J\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0005\n\u0002\u0010\u000b\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u001c2\u00020\u0001:\u0001\u001cB!\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\b\b\u0001\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u00a2\u0006\u0002\u0010\bJ6\u0010\t\u001a\u00020\n2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u000e\u001a\u00020\f2\u0006\u0010\u000f\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0011\u001a\u00020\u0012J&\u0010\u0013\u001a\u00020\u00142\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fJ\u000e\u0010\u0016\u001a\u00020\u0017H\u0086@\u00a2\u0006\u0002\u0010\u0018J&\u0010\u0019\u001a\u00020\u001a2\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fJ&\u0010\u001b\u001a\u00020\u00122\u0006\u0010\u000b\u001a\u00020\f2\u0006\u0010\r\u001a\u00020\f2\u0006\u0010\u0010\u001a\u00020\f2\u0006\u0010\u0015\u001a\u00020\fR\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001d"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;", "", "cloudflareClient", "Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "(Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;)V", "createRecord", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/CloudflareStepResult;", "token", "", "zoneId", "domain", "dnsRecordValue", "recordType", "proxied", "", "deleteRecord", "Lcom/facebook/business/cloudbridge/cloudflare/models/CloudflareResponse;", "recordName", "getCreateDNSRecordsStep", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SetupDomainStepStatus;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getDomainRecordsResponse", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/DomainRecordsResponse;", "recordExists", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nCloudflareDnsRecordsCreator.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CloudflareDnsRecordsCreator.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,183:1\n1755#2,3:184\n*S KotlinDebug\n*F\n+ 1 CloudflareDnsRecordsCreator.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator\n*L\n69#1:184,3\n*E\n"})
public final class CloudflareDnsRecordsCreator {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final CloudflareClient cloudflareClient;
    @NotNull
    private final ObjectMapper objectMapper;
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);

    @Inject
    public CloudflareDnsRecordsCreator(@NotNull CloudflareClient cloudflareClient, @Named(value="ConfiguredObjectMapper") @NotNull ObjectMapper objectMapper, @NotNull ConfigDao configDao) {
        Intrinsics.checkNotNullParameter((Object)cloudflareClient, (String)"cloudflareClient");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        this.cloudflareClient = cloudflareClient;
        this.objectMapper = objectMapper;
        this.configDao = configDao;
    }

    /*
     * Enabled aggressive block sorting
     */
    @NotNull
    public final CloudflareStepResult createRecord(@NotNull String token, @NotNull String zoneId, @NotNull String domain, @NotNull String dnsRecordValue, @NotNull String recordType, boolean proxied) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        Intrinsics.checkNotNullParameter((Object)dnsRecordValue, (String)"dnsRecordValue");
        Intrinsics.checkNotNullParameter((Object)recordType, (String)"recordType");
        String requestBody = StringsKt.trimIndent((String)("\n        {\n            \"type\": \"" + recordType + "\",\n            \"name\": \"" + domain + "\",\n            \"content\": \"" + dnsRecordValue + "\",\n            \"proxied\": " + proxied + "\n        }\n        "));
        CloudflareResponse response = this.cloudflareClient.executeRequest(zoneId + "/dns_records", token, RequestType.POST, requestBody);
        String responseBody = response.getBody();
        CloudflareStepResponse cloudflareDnsRecordResponse = (CloudflareStepResponse)ConversionKt.toClass((CloudflareResponse)response, (ObjectMapper)this.objectMapper, CloudflareStepResponse.class);
        String status2 = null;
        Ref.ObjectRef message = new Ref.ObjectRef();
        message.element = "";
        if (cloudflareDnsRecordResponse.getSuccess()) {
            status2 = "SUCCESS";
            return new CloudflareStepResult(status2, (String)message.element);
        }
        if (responseBody != null) {
            boolean bl;
            block6: {
                Iterable $this$any$iv = CloudflareConstants.INSTANCE.getRECORD_EXISTS_MSG();
                boolean $i$f$any = false;
                if ($this$any$iv instanceof Collection && ((Collection)$this$any$iv).isEmpty()) {
                    bl = false;
                } else {
                    for (Object element$iv : $this$any$iv) {
                        String it = (String)element$iv;
                        boolean bl2 = false;
                        if (!StringsKt.contains$default((CharSequence)responseBody, (CharSequence)it, (boolean)false, (int)2, null)) continue;
                        bl = true;
                        break block6;
                    }
                    bl = false;
                }
            }
            if (bl) {
                status2 = "SUCCESS";
                return new CloudflareStepResult(status2, (String)message.element);
            }
        }
        status2 = "RECORDS_NOT_CREATED";
        message.element = "Could not create DNS records. Response body: " + responseBody;
        logger.error((Function0)new Function0<Object>((Ref.ObjectRef<String>)message){
            final /* synthetic */ Ref.ObjectRef<String> $message;
            {
                this.$message = $message;
                super(0);
            }

            public final Object invoke() {
                return this.$message.element;
            }
        });
        return new CloudflareStepResult(status2, (String)message.element);
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object getCreateDNSRecordsStep(@NotNull Continuation<? super SetupDomainStepStatus> $completion) {
        if (!($completion instanceof getCreateDNSRecordsStep.1)) ** GOTO lbl-1000
        var11_2 = $completion;
        if ((var11_2.label & -2147483648) != 0) {
            var11_2.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                /* synthetic */ Object result;
                final /* synthetic */ CloudflareDnsRecordsCreator this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.getCreateDNSRecordsStep((Continuation<? super SetupDomainStepStatus>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var12_4 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                createDNSRecordsStep = new SetupDomainStepStatus(SetupDomainStep.CREATE_DNS_RECORDS, null, null, 6, null);
                $continuation.L$0 = this;
                $continuation.L$1 = createDNSRecordsStep;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var12_4) {
                    return var12_4;
                }
                ** GOTO lbl25
            }
            case 1: {
                createDNSRecordsStep = (SetupDomainStepStatus)$continuation.L$1;
                this = (CloudflareDnsRecordsCreator)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl25:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                token = cloudflareConfig.getToken();
                zoneId = cloudflareConfig.getZoneId();
                domain = cloudflareConfig.getDomain();
                domainForCertificate = "cf-" + domain;
                try {
                    recordForCertDomainExists = this.recordExists(token, zoneId, "A", domainForCertificate);
                    recordForDomainExists = this.recordExists(token, zoneId, "CNAME", domain);
                    if (recordForCertDomainExists && recordForDomainExists) {
                        createDNSRecordsStep.setStatus(SetupDomainStatusTypes.SUCCESS);
                    }
                }
                catch (Exception var8_12) {
                    createDNSRecordsStep.setStatus(SetupDomainStatusTypes.STATUS_NOT_AVAILABLE);
                    createDNSRecordsStep.setMessage("Could not get the status of fallback domain creation. Cloudflare might be down. Please try after some time.");
                }
                return createDNSRecordsStep;
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    public final boolean recordExists(@NotNull String token, @NotNull String zoneId, @NotNull String recordType, @NotNull String recordName) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)recordType, (String)"recordType");
        Intrinsics.checkNotNullParameter((Object)recordName, (String)"recordName");
        DomainRecordsResponse domainRecordsResponse = this.getDomainRecordsResponse(token, zoneId, recordType, recordName);
        Collection collection = domainRecordsResponse.getResult();
        return !(collection == null || collection.isEmpty());
    }

    @NotNull
    public final CloudflareResponse deleteRecord(@NotNull String token, @NotNull String zoneId, @NotNull String recordType, @NotNull String recordName) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)recordType, (String)"recordType");
        Intrinsics.checkNotNullParameter((Object)recordName, (String)"recordName");
        DomainRecordsResponse domainRecordsResponse = this.getDomainRecordsResponse(token, zoneId, recordType, recordName);
        Collection collection = domainRecordsResponse.getResult();
        if (collection == null || collection.isEmpty()) {
            return new CloudflareResponse(404, "Not found");
        }
        DomainProperties domainProperties = domainRecordsResponse.getResult().get(0);
        String dnsRecordIdentifier = domainProperties.getId();
        return CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)("/" + zoneId + "/dns_records/" + dnsRecordIdentifier), (String)token, (RequestType)RequestType.DELETE, null, (int)8, null);
    }

    @NotNull
    public final DomainRecordsResponse getDomainRecordsResponse(@NotNull String token, @NotNull String zoneId, @NotNull String recordType, @NotNull String recordName) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)zoneId, (String)"zoneId");
        Intrinsics.checkNotNullParameter((Object)recordType, (String)"recordType");
        Intrinsics.checkNotNullParameter((Object)recordName, (String)"recordName");
        return (DomainRecordsResponse)ConversionKt.toClass((CloudflareResponse)CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)("/" + zoneId + "/dns_records?type=" + recordType + "&name=" + recordName), (String)token, (RequestType)RequestType.GET, null, (int)8, null), (ObjectMapper)this.objectMapper, DomainRecordsResponse.class);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator$Companion;", "", "()V", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

