/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData
 *  io.vertx.core.buffer.Buffer
 *  io.vertx.ext.web.client.HttpResponse
 *  kotlin.Metadata
 *  kotlin.coroutines.Continuation
 *  kotlin.reflect.KClass
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.hub.web.inframigration.common;

import com.facebook.business.cloudbridge.hub.web.inframigration.common.RemoteClientSessionAuthToken;
import com.facebook.business.cloudbridge.hub.web.inframigration.data.HealthCheckDataDTO;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InfraMigrationConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.InstanceMetadata;
import com.facebook.business.cloudbridge.storage.config.dataobjects.PartnerData;
import io.vertx.core.buffer.Buffer;
import io.vertx.ext.web.client.HttpResponse;
import java.util.Map;
import kotlin.Metadata;
import kotlin.coroutines.Continuation;
import kotlin.reflect.KClass;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000V\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0010$\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0006\bf\u0018\u00002\u00020\u0001J\u0016\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J$\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010\f\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJN\u0010\u0007\u001a\b\u0012\u0004\u0012\u00020\t0\b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\u0014\u0010\u000e\u001a\u0010\u0012\u0004\u0012\u00020\u0005\u0012\u0004\u0012\u00020\u0001\u0018\u00010\u000f2\b\u0010\u0010\u001a\u0004\u0018\u00010\u00112\b\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0013J\u0016\u0010\u0014\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0006J.\u0010\u0016\u001a\u00020\u00172\u0006\u0010\u0004\u001a\u00020\u00052\n\b\u0002\u0010\u0018\u001a\u0004\u0018\u00010\u00112\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0019J \u0010\u001a\u001a\u0004\u0018\u00010\u001b2\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u001cJ(\u0010\u001d\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u001e\u001a\u00020\u00052\u0006\u0010\u001f\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010 J@\u0010!\u001a\u0004\u0018\u0001H\"\"\b\b\u0000\u0010\"*\u00020\u00012\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u000b2\u0006\u0010#\u001a\u00020\u00052\f\u0010$\u001a\b\u0012\u0004\u0012\u0002H\"0%H\u00a6@\u00a2\u0006\u0002\u0010&J&\u0010'\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010(\u001a\u00020\u00052\u0006\u0010)\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010 J\u001e\u0010*\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u001c\u00a8\u0006+"}, d2={"Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteInstanceClient;", "", "checkHubStatus", "", "url", "", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "executeGraphQLCall", "Lio/vertx/ext/web/client/HttpResponse;", "Lio/vertx/core/buffer/Buffer;", "infraMigrationConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;", "query", "(Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "variables", "", "remoteClientSessionAuthToken", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;", "accessToken", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/Map;Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getHealthCheckData", "Lcom/facebook/business/cloudbridge/hub/web/inframigration/data/HealthCheckDataDTO;", "getInstanceMetadata", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InstanceMetadata;", "sessionCookie", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/hub/web/inframigration/common/RemoteClientSessionAuthToken;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getPartnerData", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/PartnerData;", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getSystemAccessToken", "clientId", "clientSecret", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getTenantDataFromRemoteHost", "T", "tenantId", "type", "Lkotlin/reflect/KClass;", "(Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/InfraMigrationConfig;Ljava/lang/String;Lkotlin/reflect/KClass;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getWebSessionCookie", "username", "password", "getXSRFTokenAndRefreshedWebSessionCookie", "signals.cloudbridge.cloudbridge-root.cloudbridge-hub.hub-core.jar-java17"})
public interface RemoteInstanceClient {
    @Nullable
    public Object executeGraphQLCall(@NotNull String var1, @NotNull String var2, @Nullable Map<String, ? extends Object> var3, @Nullable RemoteClientSessionAuthToken var4, @Nullable String var5, @NotNull Continuation<? super HttpResponse<Buffer>> var6);

    @Nullable
    public Object executeGraphQLCall(@NotNull InfraMigrationConfig var1, @NotNull String var2, @NotNull Continuation<? super HttpResponse<Buffer>> var3);

    @Nullable
    public Object getSystemAccessToken(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super String> var4);

    @Nullable
    public Object checkHubStatus(@NotNull String var1, @NotNull Continuation<? super Boolean> var2);

    @Nullable
    public Object getHealthCheckData(@NotNull String var1, @NotNull Continuation<? super HealthCheckDataDTO> var2);

    @Nullable
    public Object getWebSessionCookie(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super String> var4);

    @Nullable
    public Object getXSRFTokenAndRefreshedWebSessionCookie(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super RemoteClientSessionAuthToken> var3);

    @Nullable
    public Object getInstanceMetadata(@NotNull String var1, @Nullable RemoteClientSessionAuthToken var2, @Nullable String var3, @NotNull Continuation<? super InstanceMetadata> var4);

    @Nullable
    public Object getPartnerData(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super PartnerData> var3);

    @Nullable
    public <T> Object getTenantDataFromRemoteHost(@NotNull String var1, @NotNull InfraMigrationConfig var2, @NotNull String var3, @NotNull KClass<T> var4, @NotNull Continuation<? super T> var5);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object getInstanceMetadata$default(RemoteInstanceClient remoteInstanceClient, String string, RemoteClientSessionAuthToken remoteClientSessionAuthToken, String string2, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getInstanceMetadata");
            }
            if ((n & 2) != 0) {
                remoteClientSessionAuthToken = null;
            }
            if ((n & 4) != 0) {
                string2 = null;
            }
            return remoteInstanceClient.getInstanceMetadata(string, remoteClientSessionAuthToken, string2, (Continuation<? super InstanceMetadata>)continuation);
        }
    }
}

