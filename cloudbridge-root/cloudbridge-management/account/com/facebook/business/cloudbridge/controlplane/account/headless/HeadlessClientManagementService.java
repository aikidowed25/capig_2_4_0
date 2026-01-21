/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.HeadlessClientConfig
 *  kotlin.Metadata
 *  kotlin.Unit
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.controlplane.account.headless;

import com.facebook.business.cloudbridge.controlplane.account.headless.ClientTokenResponse;
import com.facebook.business.cloudbridge.storage.config.dataobjects.HeadlessClientConfig;
import java.util.List;
import java.util.Set;
import kotlin.Metadata;
import kotlin.Unit;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000>\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\t\n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0010\"\n\u0002\b\u0002\n\u0002\u0010\u000b\n\u0002\b\u0003\bf\u0018\u0000 \u001f2\u00020\u0001:\u0001\u001fJ$\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u00a6@\u00a2\u0006\u0002\u0010\bJ,\u0010\t\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u000bJ\u0016\u0010\f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000e\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u000f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ\u001e\u0010\u0010\u001a\u00020\u00112\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0013J\u0014\u0010\u0014\u001a\b\u0012\u0004\u0012\u00020\u00150\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u0016J\u0016\u0010\u0017\u001a\u00020\u00152\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ\u0016\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u0004\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ\u001c\u0010\u0019\u001a\b\u0012\u0004\u0012\u00020\u00050\u001a2\u0006\u0010\u001b\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\rJ$\u0010\u001c\u001a\u00020\u001d2\u0006\u0010\u001b\u001a\u00020\u00052\f\u0010\u001e\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u00a6@\u00a2\u0006\u0002\u0010\b\u00a8\u0006 "}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService;", "", "createClient", "", "clientId", "", "roles", "", "(Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "createClientWithSecret", "secretInPlaintext", "(Ljava/lang/String;Ljava/lang/String;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "deleteClient", "(Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "disableClient", "enableClient", "generateClientCredentialsAccessToken", "Lcom/facebook/business/cloudbridge/controlplane/account/headless/ClientTokenResponse;", "clientSecret", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getAllClients", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/HeadlessClientConfig;", "(Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getClient", "getNewClientSecret", "getRolesFromToken", "", "accessToken", "isAccessTokenValid", "", "requiredRoles", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
public interface HeadlessClientManagementService {
    @NotNull
    public static final Companion Companion = com.facebook.business.cloudbridge.controlplane.account.headless.HeadlessClientManagementService$Companion.$$INSTANCE;
    @NotNull
    public static final String HEADLESS_ROLE = "cloudbridge-headless";

    @Nullable
    public Object createClient(@NotNull String var1, @NotNull List<String> var2, @NotNull Continuation<? super Unit> var3);

    @Nullable
    public Object createClientWithSecret(@NotNull String var1, @NotNull String var2, @NotNull List<String> var3, @NotNull Continuation<? super Unit> var4);

    @Nullable
    public Object getNewClientSecret(@NotNull String var1, @NotNull Continuation<? super String> var2);

    @Nullable
    public Object disableClient(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object enableClient(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object getClient(@NotNull String var1, @NotNull Continuation<? super HeadlessClientConfig> var2);

    @Nullable
    public Object getAllClients(@NotNull Continuation<? super List<HeadlessClientConfig>> var1);

    @Nullable
    public Object deleteClient(@NotNull String var1, @NotNull Continuation<? super Unit> var2);

    @Nullable
    public Object generateClientCredentialsAccessToken(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super ClientTokenResponse> var3);

    @Nullable
    public Object isAccessTokenValid(@NotNull String var1, @NotNull List<String> var2, @NotNull Continuation<? super Boolean> var3);

    @Nullable
    public Object getRolesFromToken(@NotNull String var1, @NotNull Continuation<? super Set<String>> var2);

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0012\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0010\u000e\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002R\u000e\u0010\u0003\u001a\u00020\u0004X\u0086T\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u0005"}, d2={"Lcom/facebook/business/cloudbridge/controlplane/account/headless/HeadlessClientManagementService$Companion;", "", "()V", "HEADLESS_ROLE", "", "signals.cloudbridge.cloudbridge-root.cloudbridge-management.account.jar-java17"})
    public static final class Companion {
        static final /* synthetic */ Companion $$INSTANCE;
        @NotNull
        public static final String HEADLESS_ROLE = "cloudbridge-headless";

        private Companion() {
        }

        static {
            $$INSTANCE = new Companion();
        }
    }
}

