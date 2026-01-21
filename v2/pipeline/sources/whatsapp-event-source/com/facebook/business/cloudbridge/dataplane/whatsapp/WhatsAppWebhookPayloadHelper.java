/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.KeywordItem
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource
 *  com.facebook.business.cloudbridge.service.eventbridge.data.MessagingChannel
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$CustomData
 *  com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent$UserData
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  kotlin.Metadata
 *  kotlin.collections.CollectionsKt
 *  kotlin.jvm.internal.DefaultConstructorMarker
 *  kotlin.jvm.internal.Intrinsics
 *  kotlin.jvm.internal.SourceDebugExtension
 *  kotlin.text.StringsKt
 *  org.jetbrains.annotations.NotNull
 */
package com.facebook.business.cloudbridge.dataplane.whatsapp;

import com.facebook.business.cloudbridge.dataplane.whatsapp.MessageKeywordMatch;
import com.facebook.business.cloudbridge.dataplane.whatsapp.WebhookObjectType;
import com.facebook.business.cloudbridge.dataplane.whatsapp.WhatsAppEventInput;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.InteractiveMessageType;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppMessageType;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookChange;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookEntry;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookInteractiveButtonReply;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookInteractiveListReply;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookInteractiveMessage;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookPayload;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookTextMessage;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookValue;
import com.facebook.business.cloudbridge.dataplane.whatsapp.model.WhatsAppWebhookValueMessages;
import com.facebook.business.cloudbridge.pipeline.source.gatewayWhatsapp.vos.KeywordItem;
import com.facebook.business.cloudbridge.service.eventbridge.data.ActionSource;
import com.facebook.business.cloudbridge.service.eventbridge.data.MessagingChannel;
import com.facebook.business.cloudbridge.service.eventbridge.data.ServerSideEvent;
import com.fasterxml.jackson.databind.ObjectMapper;
import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import kotlin.Metadata;
import kotlin.collections.CollectionsKt;
import kotlin.jvm.internal.DefaultConstructorMarker;
import kotlin.jvm.internal.Intrinsics;
import kotlin.jvm.internal.SourceDebugExtension;
import kotlin.text.StringsKt;
import org.jetbrains.annotations.NotNull;

@Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000\f\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0003\u0018\u0000 \u00032\u00020\u0001:\u0001\u0003B\u0005\u00a2\u0006\u0002\u0010\u0002\u00a8\u0006\u0004"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppWebhookPayloadHelper;", "", "()V", "Companion", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
public final class WhatsAppWebhookPayloadHelper {
    @NotNull
    public static final Companion Companion = new Companion(null);
    @NotNull
    private static ObjectMapper objectMapper = new ObjectMapper();

    @Metadata(mv={1, 9, 0}, k=1, xi=48, d1={"\u0000R\n\u0002\u0018\u0002\n\u0002\u0010\u0000\n\u0002\b\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010 \n\u0002\u0018\u0002\n\u0002\b\u0003\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0002\b\u0004\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u000b\n\u0002\b\u0003\b\u0086\u0003\u0018\u00002\u00020\u0001B\u0007\b\u0002\u00a2\u0006\u0002\u0010\u0002J\u0016\u0010\u0005\u001a\u00020\u00062\u0006\u0010\u0007\u001a\u00020\b2\u0006\u0010\t\u001a\u00020\nJ&\u0010\u000b\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u000e\u001a\u00020\n2\u0006\u0010\u000f\u001a\u00020\n2\u0006\u0010\u0010\u001a\u00020\u0011H\u0002J\u0014\u0010\u0012\u001a\b\u0012\u0004\u0012\u00020\u00130\f2\u0006\u0010\u0014\u001a\u00020\u0015J\u0014\u0010\u0016\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0014\u001a\u00020\u0015J\"\u0010\u0017\u001a\b\u0012\u0004\u0012\u00020\b0\f2\f\u0010\u0018\u001a\b\u0012\u0004\u0012\u00020\r0\f2\u0006\u0010\u0019\u001a\u00020\u001aJ\u0010\u0010\u001b\u001a\u00020\u001c2\u0006\u0010\u001d\u001a\u00020\u0011H\u0002J\u000e\u0010\u001e\u001a\u00020\u001c2\u0006\u0010\u0014\u001a\u00020\u0015R\u000e\u0010\u0003\u001a\u00020\u0004X\u0082\u000e\u00a2\u0006\u0002\n\u0000\u00a8\u0006\u001f"}, d2={"Lcom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppWebhookPayloadHelper$Companion;", "", "()V", "objectMapper", "Lcom/fasterxml/jackson/databind/ObjectMapper;", "creatServerSideEventFromMessageKeywordMatch", "Lcom/facebook/business/cloudbridge/service/eventbridge/data/ServerSideEvent;", "messageKeywordMatch", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/MessageKeywordMatch;", "clusterInstaceId", "", "extractEventInputFromMessage", "", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppEventInput;", "whatsappBusinessAccountId", "businessPhoneNumberId", "whatsAppWebhookValueMessages", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValueMessages;", "extractValuesParameterFromWhatsappWebhookPayload", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookValue;", "payload", "Lcom/facebook/business/cloudbridge/dataplane/whatsapp/model/WhatsAppWebhookPayload;", "extractWhatsappEventInputs", "generateKeywordMatchForEventInputs", "whatsappEventInputs", "keywordItem", "Lcom/facebook/business/cloudbridge/pipeline/source/gatewayWhatsapp/vos/KeywordItem;", "isProcessableWebhookMessageType", "", "input", "isWhatsAppBusinessAccountPayload", "signals.cloudbridge.v2.pipeline.sources.whatsapp-event-source.jar-java17"})
    @SourceDebugExtension(value={"SMAP\nWhatsAppWebhookPayloadHelper.kt\nKotlin\n*S Kotlin\n*F\n+ 1 WhatsAppWebhookPayloadHelper.kt\ncom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppWebhookPayloadHelper$Companion\n+ 2 _Collections.kt\nkotlin/collections/CollectionsKt___CollectionsKt\n*L\n1#1,140:1\n1368#2:141\n1454#2,2:142\n774#2:144\n865#2,2:145\n1557#2:147\n1628#2,3:148\n1368#2:151\n1454#2,2:152\n774#2:154\n865#2,2:155\n1368#2:157\n1454#2,5:158\n1456#2,3:163\n1456#2,3:166\n1368#2:169\n1454#2,2:170\n774#2:172\n865#2,2:173\n1557#2:175\n1628#2,3:176\n1456#2,3:179\n774#2:182\n865#2,2:183\n1557#2:185\n1628#2,3:186\n*S KotlinDebug\n*F\n+ 1 WhatsAppWebhookPayloadHelper.kt\ncom/facebook/business/cloudbridge/dataplane/whatsapp/WhatsAppWebhookPayloadHelper$Companion\n*L\n23#1:141\n23#1:142,2\n25#1:144\n25#1:145,2\n26#1:147\n26#1:148,3\n27#1:151\n27#1:152,2\n29#1:154\n29#1:155,2\n30#1:157\n30#1:158,5\n27#1:163,3\n23#1:166,3\n40#1:169\n40#1:170,2\n41#1:172\n41#1:173,2\n41#1:175\n41#1:176,3\n40#1:179,3\n79#1:182\n79#1:183,2\n80#1:185\n80#1:186,3\n*E\n"})
    public static final class Companion {
        private Companion() {
        }

        public final boolean isWhatsAppBusinessAccountPayload(@NotNull WhatsAppWebhookPayload payload) {
            Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
            return Intrinsics.areEqual((Object)WebhookObjectType.WHATSAPP.getValue(), (Object)payload.getObjectData());
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final List<WhatsAppEventInput> extractWhatsappEventInputs(@NotNull WhatsAppWebhookPayload payload) {
            void $this$flatMapTo$iv$iv;
            Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
            Iterable $this$flatMap$iv = payload.getEntry();
            boolean $i$f$flatMap = false;
            Iterable iterable = $this$flatMap$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$flatMapTo = false;
            for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                void $this$flatMapTo$iv$iv2;
                void $this$flatMap$iv2;
                void $this$mapTo$iv$iv;
                Iterable $this$map$iv;
                WhatsAppWebhookChange it;
                void $this$filterTo$iv$iv;
                Iterable $this$filter$iv;
                WhatsAppWebhookEntry entry = (WhatsAppWebhookEntry)element$iv$iv;
                boolean bl = false;
                Iterable iterable2 = entry.getChanges();
                boolean $i$f$filter = false;
                void var13_13 = $this$filter$iv;
                Collection destination$iv$iv2 = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                    it = (WhatsAppWebhookChange)element$iv$iv2;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual((Object)"messages", (Object)it.getField())) continue;
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv = (List)destination$iv$iv2;
                boolean $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    it = (WhatsAppWebhookChange)item$iv$iv;
                    Collection collection = destination$iv$iv2;
                    boolean bl3 = false;
                    collection.add(it.getValue());
                }
                $this$map$iv = (List)destination$iv$iv2;
                boolean $i$f$flatMap2 = false;
                $this$mapTo$iv$iv = $this$flatMap$iv2;
                destination$iv$iv2 = new ArrayList();
                boolean $i$f$flatMapTo2 = false;
                for (Object element$iv$iv2 : $this$flatMapTo$iv$iv2) {
                    void $this$flatMapTo$iv$iv3;
                    void $this$flatMap$iv3;
                    WhatsAppWebhookValueMessages it2;
                    void $this$filterTo$iv$iv2;
                    Iterable $this$filter$iv2;
                    WhatsAppWebhookValue webhookChange = (WhatsAppWebhookValue)element$iv$iv2;
                    boolean bl4 = false;
                    Iterable iterable3 = webhookChange.getMessages();
                    boolean $i$f$filter2 = false;
                    void var23_23 = $this$filter$iv2;
                    Collection destination$iv$iv3 = new ArrayList();
                    boolean $i$f$filterTo2 = false;
                    for (Object element$iv$iv3 : $this$filterTo$iv$iv2) {
                        it2 = (WhatsAppWebhookValueMessages)element$iv$iv3;
                        boolean bl5 = false;
                        if (!Companion.isProcessableWebhookMessageType(it2)) continue;
                        destination$iv$iv3.add(element$iv$iv3);
                    }
                    $this$filter$iv2 = (List)destination$iv$iv3;
                    boolean $i$f$flatMap3 = false;
                    $this$filterTo$iv$iv2 = $this$flatMap$iv3;
                    destination$iv$iv3 = new ArrayList();
                    boolean $i$f$flatMapTo3 = false;
                    for (Object element$iv$iv3 : $this$flatMapTo$iv$iv3) {
                        it2 = (WhatsAppWebhookValueMessages)element$iv$iv3;
                        boolean bl6 = false;
                        Iterable list$iv$iv = Companion.extractEventInputFromMessage(entry.getId(), webhookChange.getMetadata().getPhoneNumberId(), it2);
                        CollectionsKt.addAll((Collection)destination$iv$iv3, (Iterable)list$iv$iv);
                    }
                    Iterable list$iv$iv = (List)destination$iv$iv3;
                    CollectionsKt.addAll((Collection)destination$iv$iv2, (Iterable)list$iv$iv);
                }
                Iterable list$iv$iv = (List)destination$iv$iv2;
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
            }
            return (List)destination$iv$iv;
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final List<WhatsAppWebhookValue> extractValuesParameterFromWhatsappWebhookPayload(@NotNull WhatsAppWebhookPayload payload) {
            void $this$flatMapTo$iv$iv;
            Intrinsics.checkNotNullParameter((Object)payload, (String)"payload");
            Iterable $this$flatMap$iv = payload.getEntry();
            boolean $i$f$flatMap = false;
            Iterable iterable = $this$flatMap$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$flatMapTo = false;
            for (Object element$iv$iv : $this$flatMapTo$iv$iv) {
                void $this$mapTo$iv$iv;
                void $this$map$iv;
                WhatsAppWebhookChange it;
                void $this$filterTo$iv$iv;
                WhatsAppWebhookEntry entry = (WhatsAppWebhookEntry)element$iv$iv;
                boolean bl = false;
                Iterable $this$filter$iv = entry.getChanges();
                boolean $i$f$filter = false;
                Iterable iterable2 = $this$filter$iv;
                Collection destination$iv$iv2 = new ArrayList();
                boolean $i$f$filterTo = false;
                for (Object element$iv$iv2 : $this$filterTo$iv$iv) {
                    it = (WhatsAppWebhookChange)element$iv$iv2;
                    boolean bl2 = false;
                    if (!Intrinsics.areEqual((Object)"messages", (Object)it.getField())) continue;
                    destination$iv$iv2.add(element$iv$iv2);
                }
                $this$filter$iv = (List)destination$iv$iv2;
                boolean $i$f$map = false;
                $this$filterTo$iv$iv = $this$map$iv;
                destination$iv$iv2 = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
                boolean $i$f$mapTo = false;
                for (Object item$iv$iv : $this$mapTo$iv$iv) {
                    it = (WhatsAppWebhookChange)item$iv$iv;
                    Collection collection = destination$iv$iv2;
                    boolean bl3 = false;
                    collection.add(it.getValue());
                }
                Iterable list$iv$iv = (List)destination$iv$iv2;
                CollectionsKt.addAll((Collection)destination$iv$iv, (Iterable)list$iv$iv);
            }
            return (List)destination$iv$iv;
        }

        @NotNull
        public final ServerSideEvent creatServerSideEventFromMessageKeywordMatch(@NotNull MessageKeywordMatch messageKeywordMatch, @NotNull String clusterInstaceId) {
            Intrinsics.checkNotNullParameter((Object)messageKeywordMatch, (String)"messageKeywordMatch");
            Intrinsics.checkNotNullParameter((Object)clusterInstaceId, (String)"clusterInstaceId");
            CharSequence charSequence = messageKeywordMatch.getKeywordItem().getEventName();
            String string = messageKeywordMatch.getWhatsappEventInput().getMessageId();
            ActionSource actionSource = ActionSource.BUSINESS_MESSAGING;
            MessagingChannel messagingChannel = MessagingChannel.WHATSAPP;
            ServerSideEvent.UserData userData = new ServerSideEvent.UserData(null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, null, messageKeywordMatch.getWhatsappEventInput().getWhatsAppBusinessAccountId(), messageKeywordMatch.getWhatsappEventInput().getCtwaClid(), 0x3FFFFFF, null);
            ServerSideEvent serverSideEvent = new ServerSideEvent((String)charSequence, userData, null, null, null, null, string, actionSource, null, null, null, null, null, null, null, null, clusterInstaceId, null, null, null, messagingChannel, null, false, null, 15662908, null);
            charSequence = messageKeywordMatch.getKeywordItem().getCustomData();
            if (!(charSequence == null || charSequence.length() == 0)) {
                serverSideEvent.setCustomData((ServerSideEvent.CustomData)objectMapper.readValue(messageKeywordMatch.getKeywordItem().getCustomData(), ServerSideEvent.CustomData.class));
            }
            return serverSideEvent;
        }

        /*
         * WARNING - void declaration
         */
        @NotNull
        public final List<MessageKeywordMatch> generateKeywordMatchForEventInputs(@NotNull List<WhatsAppEventInput> whatsappEventInputs, @NotNull KeywordItem keywordItem) {
            void $this$mapTo$iv$iv;
            WhatsAppEventInput it;
            Iterable $this$filterTo$iv$iv;
            Intrinsics.checkNotNullParameter(whatsappEventInputs, (String)"whatsappEventInputs");
            Intrinsics.checkNotNullParameter((Object)keywordItem, (String)"keywordItem");
            Iterable $this$filter$iv = whatsappEventInputs;
            boolean $i$f$filter = false;
            Iterable iterable = $this$filter$iv;
            Collection destination$iv$iv = new ArrayList();
            boolean $i$f$filterTo = false;
            for (Object element$iv$iv : $this$filterTo$iv$iv) {
                it = (WhatsAppEventInput)element$iv$iv;
                boolean bl = false;
                if (!(keywordItem.getKeyword() != null && StringsKt.contains$default((CharSequence)it.getPlainText(), (CharSequence)String.valueOf(keywordItem.getKeyword()), (boolean)false, (int)2, null))) continue;
                destination$iv$iv.add(element$iv$iv);
            }
            Iterable $this$map$iv = (List)destination$iv$iv;
            boolean $i$f$map = false;
            $this$filterTo$iv$iv = $this$map$iv;
            destination$iv$iv = new ArrayList(CollectionsKt.collectionSizeOrDefault((Iterable)$this$map$iv, (int)10));
            boolean $i$f$mapTo = false;
            for (Object item$iv$iv : $this$mapTo$iv$iv) {
                it = (WhatsAppEventInput)item$iv$iv;
                Collection collection = destination$iv$iv;
                boolean bl = false;
                collection.add(new MessageKeywordMatch(keywordItem, it));
            }
            return (List)destination$iv$iv;
        }

        private final boolean isProcessableWebhookMessageType(WhatsAppWebhookValueMessages input) {
            return Intrinsics.areEqual((Object)input.getType(), (Object)WhatsAppMessageType.TEXT.getType()) || Intrinsics.areEqual((Object)input.getType(), (Object)WhatsAppMessageType.INTERACTIVE.getType());
        }

        private final List<WhatsAppEventInput> extractEventInputFromMessage(String whatsappBusinessAccountId, String businessPhoneNumberId, WhatsAppWebhookValueMessages whatsAppWebhookValueMessages) {
            if (!this.isProcessableWebhookMessageType(whatsAppWebhookValueMessages)) {
                return CollectionsKt.emptyList();
            }
            if (Intrinsics.areEqual((Object)whatsAppWebhookValueMessages.getType(), (Object)WhatsAppMessageType.INTERACTIVE.getType())) {
                Object inputText = "";
                WhatsAppWebhookInteractiveMessage whatsAppWebhookInteractiveMessage = whatsAppWebhookValueMessages.getInteractive();
                Intrinsics.checkNotNull((Object)whatsAppWebhookInteractiveMessage);
                if (Intrinsics.areEqual((Object)whatsAppWebhookInteractiveMessage.getType(), (Object)InteractiveMessageType.LIST_REPLY.getType())) {
                    WhatsAppWebhookInteractiveListReply whatsAppWebhookInteractiveListReply = whatsAppWebhookValueMessages.getInteractive().getListReply();
                    Intrinsics.checkNotNull((Object)whatsAppWebhookInteractiveListReply);
                    inputText = whatsAppWebhookInteractiveListReply.getId() + " " + whatsAppWebhookValueMessages.getInteractive().getListReply().getTitle() + " " + whatsAppWebhookValueMessages.getInteractive().getListReply().getDescription();
                } else if (Intrinsics.areEqual((Object)whatsAppWebhookValueMessages.getInteractive().getType(), (Object)InteractiveMessageType.BUTTON_REPLY.getType())) {
                    WhatsAppWebhookInteractiveButtonReply whatsAppWebhookInteractiveButtonReply = whatsAppWebhookValueMessages.getInteractive().getButtonReply();
                    Intrinsics.checkNotNull((Object)whatsAppWebhookInteractiveButtonReply);
                    inputText = whatsAppWebhookInteractiveButtonReply.getId() + " " + whatsAppWebhookValueMessages.getInteractive().getButtonReply().getTitle();
                }
                return CollectionsKt.listOf((Object)new WhatsAppEventInput(whatsappBusinessAccountId, businessPhoneNumberId, whatsAppWebhookValueMessages.getFrom(), whatsAppWebhookValueMessages.getId(), whatsAppWebhookValueMessages.getTimestamp(), (String)inputText, null));
            }
            String string = whatsAppWebhookValueMessages.getFrom();
            String string2 = whatsAppWebhookValueMessages.getId();
            String string3 = whatsAppWebhookValueMessages.getTimestamp();
            WhatsAppWebhookTextMessage whatsAppWebhookTextMessage = whatsAppWebhookValueMessages.getText();
            Intrinsics.checkNotNull((Object)whatsAppWebhookTextMessage);
            return CollectionsKt.listOf((Object)new WhatsAppEventInput(whatsappBusinessAccountId, businessPhoneNumberId, string, string2, string3, whatsAppWebhookTextMessage.getBody(), null));
        }

        public /* synthetic */ Companion(DefaultConstructorMarker $constructor_marker) {
            this();
        }
    }
}

