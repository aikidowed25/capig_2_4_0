/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.expediagroup.graphql.generator.annotations.GraphQLName
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.KeywordItem
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  org.jetbrains.annotations.NotNull
 *  org.jetbrains.annotations.Nullable
 */
package com.facebook.business.cloudbridge.capig.controlplane.graphql.data;

import com.expediagroup.graphql.generator.annotations.GraphQLName;
import com.facebook.business.cloudbridge.capig.controlplane.graphql.data.WhatsAppDataSourceConfigKeywordItemDTO;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.GatewayWhatsAppConfigVO;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.KeywordItem;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@GraphQLName(value="GatewayWhatsappDataSourceConfig")
@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u001e\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0000\n\u0002\u0010\u000e\n\u0002\b\u0004\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\n\b\u0007\u0018\u0000 \u00122\u00020\u0001:\u0001\u0012B=\u0012\b\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u0012\b\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u0012\u000e\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u00a2\u0006\u0002\u0010\nR\u0013\u0010\u0006\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000b\u0010\fR\u0013\u0010\u0005\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\r\u0010\fR\u0013\u0010\u0002\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000e\u0010\fR\u0019\u0010\u0007\u001a\n\u0012\u0004\u0012\u00020\t\u0018\u00010\b\u00a2\u0006\b\n\u0000\u001a\u0004\b\u000f\u0010\u0010R\u0013\u0010\u0004\u001a\u0004\u0018\u00010\u0003\u00a2\u0006\b\n\u0000\u001a\u0004\b\u0011\u0010\f\u00a8\u0006\u0013"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WhatsAppDataSourceConfigDTO;", "", "dataSourceId", "", "verifyToken", "appSecret", "appId", "keywordList", "", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WhatsAppDataSourceConfigKeywordItemDTO;", "(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/util/List;)V", "getAppId", "()Ljava/lang/String;", "getAppSecret", "getDataSourceId", "getKeywordList", "()Ljava/util/List;", "getVerifyToken", "Companion", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
public final class WhatsAppDataSourceConfigDTO {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @Nullable
    private final String dataSourceId;
    @Nullable
    private final String verifyToken;
    @Nullable
    private final String appSecret;
    @Nullable
    private final String appId;
    @Nullable
    private final List<WhatsAppDataSourceConfigKeywordItemDTO> keywordList;

    public WhatsAppDataSourceConfigDTO(@Nullable String dataSourceId, @Nullable String verifyToken, @Nullable String appSecret, @Nullable String appId, @Nullable List<WhatsAppDataSourceConfigKeywordItemDTO> keywordList) {
        this.dataSourceId = dataSourceId;
        this.verifyToken = verifyToken;
        this.appSecret = appSecret;
        this.appId = appId;
        this.keywordList = keywordList;
    }

    @Nullable
    public final String getDataSourceId() {
        return this.dataSourceId;
    }

    @Nullable
    public final String getVerifyToken() {
        return this.verifyToken;
    }

    @Nullable
    public final String getAppSecret() {
        return this.appSecret;
    }

    @Nullable
    public final String getAppId() {
        return this.appId;
    }

    @Nullable
    public final List<WhatsAppDataSourceConfigKeywordItemDTO> getKeywordList() {
        return this.keywordList;
    }

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\u0018\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u000e\u0010\u0003\u001a\u00020\u00042\u0006\u0010\u0005\u001a\u00020\u0006\u00a8\u0006\u0007"}, d2={"Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WhatsAppDataSourceConfigDTO$Companion;", "", "()V", "fromVO", "Lcom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WhatsAppDataSourceConfigDTO;", "whatsAppConfigObject", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/vos/GatewayWhatsAppConfigVO;", "signals.cloudbridge.cloudbridge-root.cloudbridge-capig.capig-controlplane.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nWhatsappDataSourceConfigDTO.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhatsappDataSourceConfigDTO.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WhatsAppDataSourceConfigDTO$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,28:1\n1557#2:29\n1628#2,3:30\n*S KotlinDebug\n*F\n+ 1 WhatsappDataSourceConfigDTO.kt\ncom/facebook/business/cloudbridge/capig/controlplane/graphql/data/WhatsAppDataSourceConfigDTO$Companion\n*L\n21#1:29\n21#1:30,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final WhatsAppDataSourceConfigDTO fromVO(@NotNull GatewayWhatsAppConfigVO whatsAppConfigObject) {
            Collection<WhatsAppDataSourceConfigKeywordItemDTO> collection;
            Intrinsics.checkNotNullParameter((Object)whatsAppConfigObject, (String)"whatsAppConfigObject");
            String string = whatsAppConfigObject.getDataSourceId();
            String string2 = whatsAppConfigObject.getVerifyToken();
            String string3 = whatsAppConfigObject.getAppSecret();
            String string4 = whatsAppConfigObject.getAppId();
            List list = whatsAppConfigObject.getKeywordList();
            if (list != null) {
                Collection<WhatsAppDataSourceConfigKeywordItemDTO> collection2;
                void $this$mapTo$iv$iv;
                void $this$map$iv;
                Iterable iterable = list;
                String string5 = string4;
                String string6 = string3;
                String string7 = string2;
                String string8 = string;
                boolean $i$f$map = false;
                void var4_8 = $this$map$iv;
                Collection destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    void item;
                    KeywordItem keywordItem = (KeywordItem)item$iv$iv;
                    collection2 = destination$iv$iv;
                    boolean bl = false;
                    collection2.add(new WhatsAppDataSourceConfigKeywordItemDTO(item.getKeyword(), item.getEventName(), item.getCustomData()));
                }
                collection2 = (List)destination$iv$iv;
                string = string8;
                string2 = string7;
                string3 = string6;
                string4 = string5;
                collection = collection2;
            } else {
                collection = null;
            }
            Collection<WhatsAppDataSourceConfigKeywordItemDTO> collection3 = collection;
            String string9 = string4;
            String string10 = string3;
            String string11 = string2;
            String string12 = string;
            return new WhatsAppDataSourceConfigDTO(string12, string11, string10, string9, (List<WhatsAppDataSourceConfigKeywordItemDTO>)collection3);
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

