/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt
 *  com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType
 *  com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse
 *  com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes
 *  com.facebook.business.cloudbridge.storage.config.ConfigDao
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig
 *  com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  graphql.schema.DataFetcher
 *  graphql.schema.DataFetchingEnvironment
 *  javax.inject.Inject
 *  javax.inject.Named
 *  kotlin.Metadata
 *  kotlin.ResultKt
 *  kotlin.Unit
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  kotlin.coroutines.intrinsics.IntrinsicsKt
 *  kotlin.jvm.functions.Function2
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.Reflection
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage;

import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.CloudflareClient;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.ConversionKt;
import com.facebook.business.cloudbridge.cloudflare.cloudflareclient.RequestType;
import com.facebook.business.cloudbridge.cloudflare.models.CloudflareResponse;
import com.facebook.business.cloudbridge.commons.coroutine.CloudBridgeScopes;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.Domain;
import com.facebook.business.cloudbridge.hub.graphql.fetchers.domainmanage.cloudflare.model.SuggestedDomainsResponse;
import com.facebook.business.cloudbridge.storage.config.ConfigDao;
import com.facebook.business.cloudbridge.storage.config.dataobjects.CloudflareConfig;
import com.facebook.business.cloudbridge.vertx.CreateCoroutineDataFetcherKt;
import com.fasterxml.jackson.databind.ObjectMapper;
import graphql.schema.DataFetcher;
import graphql.schema.DataFetchingEnvironment;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.concurrent.CompletionStage;
import javax.inject.Inject;
import javax.inject.Named;
import kotlin.Metadata;
import kotlin.ResultKt;
import kotlin.Unit;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import kotlin.coroutines.intrinsics.IntrinsicsKt;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.Reflection;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000F\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0002\u0010 \n\u0002\u0010\u000e\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\b\n\u0002\b\u0002\b\u0016\u0018\u00002\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001B)\b\u0007\u0012\u0006\u0010\u0005\u001a\u00020\u0006\u0012\u0006\u0010\u0007\u001a\u00020\b\u0012\b\b\u0001\u0010\t\u001a\u00020\n\u0012\u0006\u0010\u000b\u001a\u00020\f\u00a2\u0006\u0002\u0010\rJ\u001f\u0010\u000f\u001a\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00022\b\u0010\u0010\u001a\u0004\u0018\u00010\u0011H\u0096\u0002J\u0016\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00040\u00032\u0006\u0010\u0013\u001a\u00020\u0004H\u0002J\"\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0013\u001a\u00020\u00042\u0006\u0010\u0016\u001a\u00020\u00172\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u0004R\u000e\u0010\u000b\u001a\u00020\fX\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\u0007\u001a\u00020\bX\u0082\u0004\u00a2\u0006\u0002\n\u0000R \u0010\u000e\u001a\u0014\u0012\u0010\u0012\u000e\u0012\n\u0012\b\u0012\u0004\u0012\u00020\u00040\u00030\u00020\u0001X\u0082\u0004\u00a2\u0006\u0002\n\u0000R\u000e\u0010\t\u001a\u00020\nX\u0082\u0004\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0019"}, d2={"Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SuggestedDomainsQuery;", "Lgraphql/schema/DataFetcher;", "Ljava/util/concurrent/CompletionStage;", "", "", "scopes", "Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;", "configDao", "Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "cloudflareClient", "Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;", "(Lcom/facebook/business/cloudbridge/commons/coroutine/CloudBridgeScopes;Lcom/facebook/business/cloudbridge/storage/config/ConfigDao;Lcom/fasterxml/jackson/databind/ObjectMapper;Lcom/facebook/business/cloudbridge/cloudflare/cloudflareclient/CloudflareClient;)V", "fetcher", "get", "environment", "Lgraphql/schema/DataFetchingEnvironment;", "getDomainNames", "token", "getSuggestedDomainsResponse", "Lcom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/cloudflare/model/SuggestedDomainsResponse;", "page", "", "domain", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
@SourceDebugExtension(value={"SMAP\nSuggestedDomainsQuery.kt\nKotlin\n*S Kotlin\n*F\n+ 1 SuggestedDomainsQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SuggestedDomainsQuery\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,79:1\n1557#2:80\n1628#2,3:81\n*S KotlinDebug\n*F\n+ 1 SuggestedDomainsQuery.kt\ncom/facebook/business/cloudbridge/hub/graphql/fetchers/domainmanage/SuggestedDomainsQuery\n*L\n49#1:80\n49#1:81,3\n*E\n"})
public class SuggestedDomainsQuery
implements DataFetcher<CompletionStage<List<? extends String>>> {
    @NotNull
    private final ConfigDao configDao;
    @NotNull
    private final ObjectMapper objectMapper;
    @NotNull
    private final CloudflareClient cloudflareClient;
    @NotNull
    private final DataFetcher<CompletionStage<List<String>>> fetcher;

    @Inject
    public SuggestedDomainsQuery(@NotNull CloudBridgeScopes scopes, @NotNull ConfigDao configDao, @Named(value="ConfiguredObjectMapper") @NotNull ObjectMapper objectMapper, @NotNull CloudflareClient cloudflareClient) {
        Intrinsics.checkNotNullParameter((Object)scopes, (String)"scopes");
        Intrinsics.checkNotNullParameter((Object)configDao, (String)"configDao");
        Intrinsics.checkNotNullParameter((Object)objectMapper, (String)"objectMapper");
        Intrinsics.checkNotNullParameter((Object)cloudflareClient, (String)"cloudflareClient");
        this.configDao = configDao;
        this.objectMapper = objectMapper;
        this.cloudflareClient = cloudflareClient;
        this.fetcher = CreateCoroutineDataFetcherKt.createCoroutineDataFetcher((CloudBridgeScopes)scopes, (Function2)((Function2)new Function2<DataFetchingEnvironment, Continuation<? super List<? extends String>>, Object>(this, null){
            int label;
            final /* synthetic */ SuggestedDomainsQuery this$0;
            {
                this.this$0 = $receiver;
                super(2, $completion);
            }

            /*
             * Unable to fully structure code
             */
            public final Object invokeSuspend(Object var1_1) {
                var4_2 = IntrinsicsKt.getCOROUTINE_SUSPENDED();
                switch (this.label) {
                    case 0: {
                        ResultKt.throwOnFailure((Object)var1_1);
                        this.label = 1;
                        v0 = SuggestedDomainsQuery.access$getConfigDao$p(this.this$0).readConfig(Reflection.getOrCreateKotlinClass(CloudflareConfig.class), (Continuation)this);
                        if (v0 == var4_2) {
                            return var4_2;
                        }
                        ** GOTO lbl13
                    }
                    case 1: {
                        ResultKt.throwOnFailure((Object)$result);
                        v0 = $result;
lbl13:
                        // 2 sources

                        cloudflareConfig = (CloudflareConfig)v0;
                        token = cloudflareConfig.getToken();
                        return SuggestedDomainsQuery.access$getDomainNames(this.this$0, token);
                    }
                }
                throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
            }

            public final Continuation<Unit> create(Object value, Continuation<?> $completion) {
                return (Continuation)new /* invalid duplicate definition of identical inner class */;
            }

            public final Object invoke(DataFetchingEnvironment p1, Continuation<? super List<String>> p2) {
                return (this.create(p1, p2)).invokeSuspend(Unit.INSTANCE);
            }
        }));
    }

    /*
     * WARNING - void declaration
     */
    private final List<String> getDomainNames(String token) {
        int page = 1;
        int totalPages = 0;
        List domains = new ArrayList();
        do {
            void $this$mapTo$iv$iv;
            void $this$map$iv;
            SuggestedDomainsResponse suggestedDomainsResponse = SuggestedDomainsQuery.getSuggestedDomainsResponse$default(this, token, page, null, 4, null);
            page = suggestedDomainsResponse.getResultInfo().getPage();
            totalPages = suggestedDomainsResponse.getResultInfo().getTotalPages();
            Iterable iterable = suggestedDomainsResponse.getResult();
            List list = domains;
            boolean $i$f$map = false;
            void var8_8 = $this$map$iv;
            Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                void it;
                Domain domain = (Domain)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(it.getName());
            }
            list.addAll((List)destination$iv$iv);
        } while (++page <= totalPages);
        return domains;
    }

    @NotNull
    public final SuggestedDomainsResponse getSuggestedDomainsResponse(@NotNull String token, int page, @Nullable String domain) {
        Intrinsics.checkNotNullParameter((Object)token, (String)"token");
        String relativeApiUrl = "?page=" + page + "&status=active";
        CharSequence charSequence = domain;
        if (!(charSequence == null || StringsKt.isBlank((CharSequence)charSequence))) {
            relativeApiUrl = relativeApiUrl + "&name=" + domain;
        }
        return (SuggestedDomainsResponse)ConversionKt.toClass((CloudflareResponse)CloudflareClient.executeRequest$default((CloudflareClient)this.cloudflareClient, (String)relativeApiUrl, (String)token, (RequestType)RequestType.GET, null, (int)8, null), (ObjectMapper)this.objectMapper, SuggestedDomainsResponse.class);
    }

    public static /* synthetic */ SuggestedDomainsResponse getSuggestedDomainsResponse$default(SuggestedDomainsQuery suggestedDomainsQuery, String string, int n, String string2, int n2, Object object) {
        if (object != null) {
            throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getSuggestedDomainsResponse");
        }
        if ((n2 & 4) != 0) {
            string2 = null;
        }
        return suggestedDomainsQuery.getSuggestedDomainsResponse(string, n, string2);
    }

    @NotNull
    public CompletionStage<List<String>> get(@Nullable DataFetchingEnvironment environment) {
        Object object = this.fetcher.get(environment);
        Intrinsics.checkNotNullExpressionValue((Object)object, (String)"get(...)");
        return (CompletionStage)object;
    }

    public static final /* synthetic */ ConfigDao access$getConfigDao$p(SuggestedDomainsQuery $this) {
        return $this.configDao;
    }

    public static final /* synthetic */ List access$getDomainNames(SuggestedDomainsQuery $this, String token) {
        return $this.getDomainNames(token);
    }
}

