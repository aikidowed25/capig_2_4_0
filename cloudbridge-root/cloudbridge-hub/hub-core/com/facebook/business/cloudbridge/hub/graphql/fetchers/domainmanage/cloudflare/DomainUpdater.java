/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  javax.inject.Inject
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.coroutines.jvm.internal.ContinuationImpl
 *  kotlin.jvm.functions.Function0
 *  kotlin.jvm.functions.Function1
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.text.StringsKt
 *  mu.KLogger
 *  mu.KotlinLogging
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare;

import com.facebook.business.cloudbridge.hub.graphql.data.domainmanage.CloudflareSnippetCreationResultDTO;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.SuggestedDomainsQuery;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareDnsRecordsCreator;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.CloudflareEncryptionProcessor;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.DomainUpdater;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.Domain;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.SuggestedDomainsResponse;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SaveDomainResult;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.model.SetupDomainStatusTypes;
import com.facebook.business.cloudbridge.hub.k8s.certificates.DomainHandler;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import java.util.Collection;
import java.util.List;
import javax.inject.Inject;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.text.StringsKt;
import mu.KLogger;
import mu.KotlinLogging;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000@\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\b\u0003\u0018\u0000 \u00152\u00020\u0001:\u0001\u0015B/\b\u0007\u0012\u0006\u0010\u0002\u001a\u00020\u0003\u0012\u0006\u0010\u0004\u001a\u00020\u0005\u0012\u0006\u0010\u0006\u001a\u00020\u0007\u0012\u0006\u0010\b\u001a\u00020\t\u0012\u0006\u0010\n\u001a\u00020\u000b\u00a2\u0006\u0002\u0010\fJ\u0016\u0010\r\u001a\u00020\u000e2\u0006\u0010\u000f\u001a\u00020\u00102\u0006\u0010\u0011\u001a\u00020\u0010J\u0016\u0010\u0012\u001a\u00020\u00132\u0006\u0010\u0011\u001a\u00020\u0010H\u0086@\u00a2\u0006\u0002\u0010\u0014R\u000e\u0010\u0006\u001a\u00020\u0007X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0002\u001a\u00020\u0003X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\n\u001a\u00020\u000bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\b\u001a\u00020\tX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0004\u001a\u00020\u0005X\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0016"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainUpdater;", "", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "suggestedDomainsQuery", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SuggestedDomainsQuery;", "cloudflareDnsRecordsCreator", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;", "encryptionProcessor", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareEncryptionProcessor;", "domainHandler", "Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;", "(Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SuggestedDomainsQuery;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareDnsRecordsCreator;Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/CloudflareEncryptionProcessor;Lcom/facebook/business/cloudbridge/hub/k8s/certificates/DomainHandler;)V", "getDomainEntity", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/Domain;", "token", "", "domain", "updateDomainAndZoneId", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/model/SaveDomainResult;", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public final class DomainUpdater {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final SuggestedDomainsQuery suggestedDomainsQuery;
    @NotNull
    private final CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator;
    @NotNull
    private final CloudflareEncryptionProcessor encryptionProcessor;
    @NotNull
    private final DomainHandler domainHandler;
    @NotNull
    private static final KLogger logger = KotlinLogging.INSTANCE.logger((Function0)Companion.logger.1.INSTANCE);
    @NotNull
    private static final List<String> expectedPermissions;
    @NotNull
    private static final String DUMMY_RECORD_PREFIX = "dummy-record-";
    @NotNull
    private static final String CREATE_RECORD_PERMISSIONS_MSG = "Please provide the permissions to create DNS records to the Cloudflare token. The related permission is Zone -> DNS -> Edit";
    @NotNull
    private static final String CAA_FAILURE_MSG = "The domain or its parent domain has a CAA record that disallows certificate issuance.";

    @Inject
    public DomainUpdater(@NotNull ConfigDao configDao, @NotNull SuggestedDomainsQuery suggestedDomainsQuery, @NotNull CloudflareDnsRecordsCreator cloudflareDnsRecordsCreator, @NotNull CloudflareEncryptionProcessor encryptionProcessor, @NotNull DomainHandler domainHandler) {
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)suggestedDomainsQuery, (String)"suggestedDomainsQuery");
        Intrinsics.checkNotNullParameter((Object)cloudflareDnsRecordsCreator, (String)"cloudflareDnsRecordsCreator");
        Intrinsics.checkNotNullParameter((Object)encryptionProcessor, (String)"encryptionProcessor");
        Intrinsics.checkNotNullParameter((Object)domainHandler, (String)"domainHandler");
        this.configDao = configDao;
        this.suggestedDomainsQuery = suggestedDomainsQuery;
        this.cloudflareDnsRecordsCreator = cloudflareDnsRecordsCreator;
        this.encryptionProcessor = encryptionProcessor;
        this.domainHandler = domainHandler;
    }

    /*
     * Unable to fully structure code
     */
    @Nullable
    public final Object updateDomainAndZoneId(@NotNull String var1_1, @NotNull Continuation<? super SaveDomainResult> $completion) {
        if (!($completion instanceof updateDomainAndZoneId.1)) ** GOTO lbl-1000
        var15_3 = $completion;
        if ((var15_3.label & -2147483648) != 0) {
            var15_3.label -= -2147483648;
        } else lbl-1000:
        // 2 sources

        {
            $continuation = new ContinuationImpl(this, $completion){
                Object L$0;
                Object L$1;
                Object L$2;
                Object L$3;
                /* synthetic */ Object result;
                final /* synthetic */ DomainUpdater this$0;
                int label;
                {
                    this.this$0 = this$0;
                    super($completion);
                }

                @Nullable
                public final Object invokeSuspend(@NotNull Object $result) {
                    this.result = $result;
                    this.label |= Integer.MIN_VALUE;
                    return this.this$0.updateDomainAndZoneId(null, (Continuation<? super SaveDomainResult>)((Continuation)this));
                }
            };
        }
        $result = $continuation.result;
        var16_5 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
        switch ($continuation.label) {
            case 0: {
                ResultKt.throwOnFailure((Object)$result);
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.label = 1;
                v0 = this.configDao.readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)$continuation);
                if (v0 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl24
            }
            case 1: {
                domain = (String)$continuation.L$1;
                this = (DomainUpdater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v0 = $result;
lbl24:
                // 2 sources

                cloudflareConfig = (CloudflareConfig)v0;
                token = cloudflareConfig.getToken();
                domainEntity = this.getDomainEntity(token, domain);
                currentPermissions = domainEntity.getPermissions();
                zoneId = domainEntity.getId();
                requiredPermissionsGranted = currentPermissions.containsAll((Collection)DomainUpdater.expectedPermissions);
                if (!requiredPermissionsGranted) {
                    missingPermissions = CollectionsKt.subtract((Iterable)DomainUpdater.expectedPermissions, (Iterable)CollectionsKt.toSet((Iterable)currentPermissions));
                    return new SaveDomainResult(false, "The token is not given all the required permissions. Missing permissions are: " + missingPermissions);
                }
                createDnsRecordsResult = this.cloudflareDnsRecordsCreator.createRecord(token, zoneId, "dummy-record-" + domain, "value-dummy-record-" + domain, "CNAME", false);
                if (!Intrinsics.areEqual((Object)createDnsRecordsResult.getStatus(), (Object)"SUCCESS")) {
                    return new SaveDomainResult(false, "Please provide the permissions to create DNS records to the Cloudflare token. The related permission is Zone -> DNS -> Edit");
                }
                this.cloudflareDnsRecordsCreator.deleteRecord(token, zoneId, "CNAME", "dummy-record-" + domain);
                dnsARecordsExist = this.cloudflareDnsRecordsCreator.recordExists(token, zoneId, "A", domain);
                dnsCNAMERecordsExist = this.cloudflareDnsRecordsCreator.recordExists(token, zoneId, "CNAME", domain);
                if (dnsARecordsExist || dnsCNAMERecordsExist) {
                    return new SaveDomainResult(false, "The DNS A or CNAME record(s) already exist for the domain " + domain + ". We won't proceed with the setup because we would otherwise overwrite these records");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = token;
                $continuation.L$3 = zoneId;
                $continuation.label = 2;
                v1 = this.domainHandler.isAuthorizedToIssueCertificate(domain, (Continuation<? super Boolean>)$continuation);
                if (v1 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl58
            }
            case 2: {
                zoneId = (String)$continuation.L$3;
                token = (String)$continuation.L$2;
                domain = (String)$continuation.L$1;
                this = (DomainUpdater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v1 = $result;
lbl58:
                // 2 sources

                if (!((Boolean)v1).booleanValue()) {
                    return new SaveDomainResult(false, "The domain or its parent domain has a CAA record that disallows certificate issuance.");
                }
                $continuation.L$0 = this;
                $continuation.L$1 = domain;
                $continuation.L$2 = token;
                $continuation.L$3 = zoneId;
                $continuation.label = 3;
                v2 = this.domainHandler.isCloudflareSnippetAvailable(token, zoneId, domain, (Continuation<? super CloudflareSnippetCreationResultDTO>)$continuation);
                if (v2 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl76
            }
            case 3: {
                zoneId = (String)$continuation.L$3;
                token = (String)$continuation.L$2;
                domain = (String)$continuation.L$1;
                this = (DomainUpdater)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v2 = $result;
lbl76:
                // 2 sources

                if (!(cloudflareSnippetAvailable = (CloudflareSnippetCreationResultDTO)v2).isCreationSuccessful()) {
                    return new SaveDomainResult(false, "Cloudflare failed to create a Snippet. The error message: " + cloudflareSnippetAvailable.getDetail());
                }
                setupDomainStepStatus = this.encryptionProcessor.getEncryptionStatusStep(token, zoneId);
                if (setupDomainStepStatus.getStatus() == SetupDomainStatusTypes.FAILED && Intrinsics.areEqual((Object)setupDomainStepStatus.getMessage(), (Object)"Could not get the status of encryption mode. Please make sure you have provided 'Zone -> Zone Settings -> Edit' permission to your token")) {
                    return new SaveDomainResult(false, "Could not get the status of encryption mode. Please make sure you have provided 'Zone -> Zone Settings -> Edit' permission to your token");
                }
                $continuation.L$0 = domain;
                $continuation.L$1 = zoneId;
                $continuation.L$2 = null;
                $continuation.L$3 = null;
                $continuation.label = 4;
                v3 = this.configDao.mutateConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Function1)new Function1<CloudflareConfig, CloudflareConfig>(zoneId, domain){
                    final /* synthetic */ String $zoneId;
                    final /* synthetic */ String $domain;
                    {
                        this.$zoneId = $zoneId;
                        this.$domain = $domain;
                        super(1);
                    }

                    public final CloudflareConfig invoke(CloudflareConfig it) {
                        Intrinsics.checkNotNullParameter((Object)it, (String)"it");
                        return CloudflareConfig.copy$default((CloudflareConfig)it, null, (String)this.$zoneId, (boolean)false, (boolean)false, (String)this.$domain, null, (boolean)false, (boolean)false, (int)237, null);
                    }
                }, (Continuation)$continuation);
                if (v3 == var16_5) {
                    return var16_5;
                }
                ** GOTO lbl95
            }
            case 4: {
                zoneId = (String)$continuation.L$1;
                domain = (String)$continuation.L$0;
                ResultKt.throwOnFailure((Object)$result);
                v3 = $result;
lbl95:
                // 2 sources

                DomainUpdater.logger.info((Function0)new Function0<Object>(zoneId, domain){
                    final /* synthetic */ String $zoneId;
                    final /* synthetic */ String $domain;
                    {
                        this.$zoneId = $zoneId;
                        this.$domain = $domain;
                        super(0);
                    }

                    public final Object invoke() {
                        return "Updated the Zone ID to " + this.$zoneId + " and domain to " + this.$domain;
                    }
                });
                return new SaveDomainResult(true, null, 2, null);
            }
        }
        throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
    }

    @NotNull
    public final Domain getDomainEntity(@NotNull String token, @NotNull String domain) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        Intrinsics.checkNotNullParameter((Object)domain, (String)"domain");
        String[] stringArray = new String[]{"."};
        String mainDomain = (String)StringsKt.split$default((CharSequence)domain, (String[])stringArray, (boolean)false, (int)2, (int)2, null).get(1);
        SuggestedDomainsResponse suggestedDomainsResponse = this.suggestedDomainsQuery.getSuggestedDomainsResponse(token, 1, mainDomain);
        List<Domain> domainList = suggestedDomainsResponse.getResult();
        if (domainList.isEmpty()) {
            String msg = "Could not find the Domain name with the provided token. Please try again later.";
            logger.error((Function0)new Function0<Object>(msg){
                final /* synthetic */ String $msg;
                {
                    this.$msg = $msg;
                    super(0);
                }

                public final Object invoke() {
                    return this.$msg;
                }
            });
            throw new RuntimeException(msg);
        }
        if (domainList.size() > 1) {
            String msg = "Found multiple records for the same domain name " + domain + " associated with the provided token. Please try again later.";
            logger.error((Function0)new Function0<Object>(msg){
                final /* synthetic */ String $msg;
                {
                    this.$msg = $msg;
                    super(0);
                }

                public final Object invoke() {
                    return this.$msg;
                }
            });
            throw new RuntimeException(msg);
        }
        return domainList.get(0);
    }

    static {
        Object[] objectArray = new String[]{"#zone_settings:read", "#zone_settings:edit", "#dns_records:read", "#dns_records:edit", "#ssl:read", "#ssl:edit", "#zone:edit", "#zone:read"};
        expectedPermissions = CollectionsKt.listOf((Object[])objectArray);
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000 \n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0002\b\u0003\n\u0002\u0010 \n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0005\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0006\u001a\u00020\u0004X\u0082T\u00a2\u0006\u0002\n\u0000R\u0014\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\u00040\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u000b"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/DomainUpdater$Companion;", "", "()V", "CAA_FAILURE_MSG", "", "CREATE_RECORD_PERMISSIONS_MSG", "DUMMY_RECORD_PREFIX", "expectedPermissions", "", "logger", "Lmu/KLogger;", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
    public static final class Companion {
        private Companion() {
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

