/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.coroutines.Continuation
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.openbridge;

import com.facebook.business.cloudbridge.openbridge.OpenBridgeConfig;
import com.facebook.business.cloudbridge.storage.config.dataobjects.MetaCAPIConfig;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.coroutines.Continuation;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000.\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000b\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\b\u000e\n\u0002\u0018\u0002\n\u0002\b\u0005\n\u0002\u0018\u0002\n\u0002\b\u0012\bf\u0018\u00002\u00020\u0001J\u00a4\u0001\u0010\u0002\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\f\u0010\u0006\u001a\b\u0012\u0004\u0012\u00020\u00050\u00072\b\u0010\b\u001a\u0004\u0018\u00010\u00052\b\u0010\t\u001a\u0004\u0018\u00010\u00052\b\u0010\n\u001a\u0004\u0018\u00010\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\b\u0002\u0010\u000f\u001a\u00020\u00032\u000e\u0010\u0010\u001a\n\u0012\u0004\u0012\u00020\u0005\u0018\u00010\u00072\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0012\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0013\u001a\u0004\u0018\u00010\u0003H\u00a6@\u00a2\u0006\u0002\u0010\u0014J(\u0010\u0015\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0019J<\u0010\u001a\u001a\u0004\u0018\u00010\u00162\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\n\b\u0002\u0010\u001b\u001a\u0004\u0018\u00010\u001c2\u000e\b\u0002\u0010\u001d\u001a\b\u0012\u0004\u0012\u00020\u00050\u0007H\u00a6@\u00a2\u0006\u0002\u0010\u001eJ\u001e\u0010\u001f\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010!J.\u0010\"\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010#J&\u0010$\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u0005H\u00a6@\u00a2\u0006\u0002\u0010\u0019J`\u0010%\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u0018\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00052\n\b\u0002\u0010\u0011\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010'JL\u0010(\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010)Jv\u0010*\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010\u000b\u001a\u00020\u00052\u0006\u0010\f\u001a\u00020\u00052\b\u0010\r\u001a\u0004\u0018\u00010\u00052\b\u0010\u000e\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u00052\u0006\u0010\b\u001a\u00020\u00052\u0006\u0010\n\u001a\u00020\u00052\u0006\u0010\u0011\u001a\u00020\u00052\u0006\u0010\u0012\u001a\u00020\u00052\b\b\u0002\u0010\u0013\u001a\u00020\u0003H\u00a6@\u00a2\u0006\u0002\u0010+JD\u0010,\u001a\u00020\u00032\u0006\u0010\u0004\u001a\u00020\u00052\u0006\u0010\u0017\u001a\u00020\u00052\u0006\u0010 \u001a\u00020\u00052\b\u0010\f\u001a\u0004\u0018\u00010\u00052\b\u0010\u000b\u001a\u0004\u0018\u00010\u00052\b\u0010&\u001a\u0004\u0018\u00010\u0005H\u00a6@\u00a2\u0006\u0002\u0010-\u00a8\u0006."}, d2={"Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeClient;", "", "bulkOnboardOrUpdateOpenBridge", "", "tenantId", "", "pixelIds", "", "businessId", "apiVersion", "accessToken", "endpoint", "owningInstanceId", "instanceVersion", "instanceType", "isSgw", "destinationIds", "sgwPixelId", "cdnDomain", "fromMeta", "(Ljava/lang/String;Ljava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLjava/util/List;Ljava/lang/String;Ljava/lang/String;Ljava/lang/Boolean;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOpenBridgeForDestination", "Lcom/facebook/business/cloudbridge/openbridge/OpenBridgeConfig;", "pixelId", "destinationId", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "getOpenBridgeForPixel", "metaCAPIConfig", "Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;", "additionalFields", "(Ljava/lang/String;Ljava/lang/String;Lcom/facebook/business/cloudbridge/storage/config/dataobjects/MetaCAPIConfig;Ljava/util/List;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offboardAllOpenBridgeForTenant", "matchingInstanceId", "(Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offboardOpenBridgeForDestination", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "offboardOpenBridgeForPixel", "onboardOpenBridgeForDestination", "fallbackDomain", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboardOpenBridgeForPixel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "onboardOpenBridgeForSGWPixel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ZLkotlin/coroutines/Continuation;)Ljava/lang/Object;", "updateOpenBridgeForPixel", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Lkotlin/coroutines/Continuation;)Ljava/lang/Object;", "signals.cloudbridge.v2.libs.common.openbridge-client.jar-java17"})
public interface OpenBridgeClient {
    @Nullable
    public Object onboardOpenBridgeForPixel(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @Nullable String var5, @Nullable String var6, @Nullable String var7, @NotNull Continuation<? super Boolean> var8);

    @Nullable
    public Object onboardOpenBridgeForSGWPixel(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @Nullable String var5, @Nullable String var6, @Nullable String var7, @NotNull String var8, @NotNull String var9, @NotNull String var10, @NotNull String var11, boolean var12, @NotNull Continuation<? super Boolean> var13);

    @Nullable
    public Object onboardOpenBridgeForDestination(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @NotNull String var5, @Nullable String var6, @Nullable String var7, @Nullable String var8, @Nullable String var9, @NotNull Continuation<? super Boolean> var10);

    @Nullable
    public Object bulkOnboardOrUpdateOpenBridge(@NotNull String var1, @NotNull List<String> var2, @Nullable String var3, @Nullable String var4, @Nullable String var5, @NotNull String var6, @NotNull String var7, @Nullable String var8, @Nullable String var9, boolean var10, @Nullable List<String> var11, @Nullable String var12, @Nullable String var13, @Nullable Boolean var14, @NotNull Continuation<? super Boolean> var15);

    @Nullable
    public Object getOpenBridgeForPixel(@NotNull String var1, @NotNull String var2, @Nullable MetaCAPIConfig var3, @NotNull List<String> var4, @NotNull Continuation<? super OpenBridgeConfig> var5);

    @Nullable
    public Object getOpenBridgeForDestination(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super OpenBridgeConfig> var4);

    @Nullable
    public Object updateOpenBridgeForPixel(@NotNull String var1, @NotNull String var2, @NotNull String var3, @Nullable String var4, @Nullable String var5, @Nullable String var6, @NotNull Continuation<? super Boolean> var7);

    @Nullable
    public Object offboardOpenBridgeForPixel(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull Continuation<? super Boolean> var4);

    @Nullable
    public Object offboardOpenBridgeForDestination(@NotNull String var1, @NotNull String var2, @NotNull String var3, @NotNull String var4, @NotNull Continuation<? super Boolean> var5);

    @Nullable
    public Object offboardAllOpenBridgeForTenant(@NotNull String var1, @NotNull String var2, @NotNull Continuation<? super Boolean> var3);

    @Metadata(mv={1, 9, 0}, k=3, xi=48)
    public static final class DefaultImpls {
        public static /* synthetic */ Object onboardOpenBridgeForSGWPixel$default(OpenBridgeClient openBridgeClient, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, String string10, String string11, boolean bl, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onboardOpenBridgeForSGWPixel");
            }
            if ((n & 0x800) != 0) {
                bl = true;
            }
            return openBridgeClient.onboardOpenBridgeForSGWPixel(string, string2, string3, string4, string5, string6, string7, string8, string9, string10, string11, bl, (Continuation<? super Boolean>)continuation);
        }

        public static /* synthetic */ Object onboardOpenBridgeForDestination$default(OpenBridgeClient openBridgeClient, String string, String string2, String string3, String string4, String string5, String string6, String string7, String string8, String string9, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: onboardOpenBridgeForDestination");
            }
            if ((n & 0x100) != 0) {
                string9 = null;
            }
            return openBridgeClient.onboardOpenBridgeForDestination(string, string2, string3, string4, string5, string6, string7, string8, string9, (Continuation<? super Boolean>)continuation);
        }

        public static /* synthetic */ Object bulkOnboardOrUpdateOpenBridge$default(OpenBridgeClient openBridgeClient, String string, List list, String string2, String string3, String string4, String string5, String string6, String string7, String string8, boolean bl, List list2, String string9, String string10, Boolean bl2, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: bulkOnboardOrUpdateOpenBridge");
            }
            if ((n & 0x200) != 0) {
                bl = false;
            }
            if ((n & 0x800) != 0) {
                string9 = null;
            }
            if ((n & 0x1000) != 0) {
                string10 = null;
            }
            if ((n & 0x2000) != 0) {
                bl2 = null;
            }
            return openBridgeClient.bulkOnboardOrUpdateOpenBridge(string, list, string2, string3, string4, string5, string6, string7, string8, bl, list2, string9, string10, bl2, (Continuation<? super Boolean>)continuation);
        }

        public static /* synthetic */ Object getOpenBridgeForPixel$default(OpenBridgeClient openBridgeClient, String string, String string2, MetaCAPIConfig metaCAPIConfig, List list, Continuation continuation, int n, Object object) {
            if (object != null) {
                throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: getOpenBridgeForPixel");
            }
            if ((n & 4) != 0) {
                metaCAPIConfig = null;
            }
            if ((n & 8) != 0) {
                list = CollectionsKt.emptyList();
            }
            return openBridgeClient.getOpenBridgeForPixel(string, string2, metaCAPIConfig, list, (Continuation<? super OpenBridgeConfig>)continuation);
        }
    }
}

