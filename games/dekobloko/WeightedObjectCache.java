/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class WeightedObjectCache {
    private NodeHashTable nodeHashTableState0002;
    private int integerState0417;
    static int integerState0418;
    static boolean booleanState0097;
    private IterableNodeCollection iterableNodeCollectionState0002;
    static int[] integerArrayState0141;
    private int integerState0419;
    static String stringState0322;

    private final void removeByKey(int integerArgument1, long longArgument2) {
        ObjectCacheEntry cachedMixedSupport140Local1 = null;
        ObjectCacheEntry mixedSupport140Local2 = null;
        ObjectCacheEntry mixedSupport140Local3 = null;
        ObjectCacheEntry mixedSupport140Local4;
        ObjectCacheEntry mixedSupport140Local5;
        if (integerArgument1 == 0) {
          cachedMixedSupport140Local1 = (ObjectCacheEntry) (this.nodeHashTableState0002.get(longArgument2, (byte) -37));
          mixedSupport140Local2 = cachedMixedSupport140Local1;
          mixedSupport140Local3 = cachedMixedSupport140Local1;
          this.removeEntry(-124, mixedSupport140Local2);
          return;
        }
        ResourceArchive resourceArchiveLocal6 = (ResourceArchive) null;
        WeightedObjectCache.initializeSocialListPanels((ResourceArchive) null, 118);
        ObjectCacheEntry cachedMixedSupport140Local7 = (ObjectCacheEntry) (this.nodeHashTableState0002.get(longArgument2, (byte) -37));
        mixedSupport140Local4 = cachedMixedSupport140Local7;
        mixedSupport140Local5 = cachedMixedSupport140Local7;
        this.removeEntry(-124, mixedSupport140Local4);
    }

    final Object get(long longArgument1, byte byteArgument2) {
        StrongObjectCacheEntry mixedSupport125Local1 = null;
        ObjectCacheEntry mixedSupport140Local2 = (ObjectCacheEntry) (this.nodeHashTableState0002.get(longArgument1, (byte) -37));
        if (mixedSupport140Local2 == null) {
          return null;
        }
        Object objectLocal3 = mixedSupport140Local2.getValue(-1);
        if (byteArgument2 >= -9) {
          this.get(69L, (byte) -13);
        }
        if (objectLocal3 != null) {
          if (!mixedSupport140Local2.isSoftReference((byte) -83)) {
            this.iterableNodeCollectionState0002.addLast((byte) 4, mixedSupport140Local2);
            mixedSupport140Local2.longState0003 = 0L;
          } else {
            mixedSupport125Local1 = new StrongObjectCacheEntry(objectLocal3, mixedSupport140Local2.integerState0858);
            this.nodeHashTableState0002.put(mixedSupport140Local2.key, false, mixedSupport125Local1);
            this.iterableNodeCollectionState0002.addLast((byte) 4, mixedSupport125Local1);
            ((ObjectCacheEntry) ((Object) mixedSupport125Local1)).longState0003 = 0L;
            mixedSupport140Local2.unlink((byte) 106);
            mixedSupport140Local2.unlinkSecondary((byte) 125);
          }
          return objectLocal3;
        }
        mixedSupport140Local2.unlink((byte) 119);
        mixedSupport140Local2.unlinkSecondary((byte) 92);
        this.integerState0417 = this.integerState0417 + mixedSupport140Local2.integerState0858;
        return null;
    }

    final void put(Object objectArgument1, long longArgument2, int integerArgument3) {
        try {
          this.putWeighted(longArgument2, (byte) 77, 1, objectArgument1);
          if (integerArgument3 < 3) {
            this.removeByKey(94, -31L);
          }
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "la.D(" + (objectArgument1 != null ? "{...}" : "null") + ',' + longArgument2 + ',' + integerArgument3 + ')');
        }
    }

    private final void putWeighted(long longArgument1, byte byteArgument2, int integerArgument3, Object objectArgument4) {
        ObjectCacheEntry mixedSupport140Local1 = null;
        StrongObjectCacheEntry mixedSupport125Local2 = null;
        int integerLocal3 = DekoBlokoClient.obfuscationControl ? 1 : 0;
        try {
          if (integerArgument3 > this.integerState0419) {
            throw new IllegalStateException();
          }
          this.removeByKey(byteArgument2 - 77, longArgument1);
          this.integerState0417 = this.integerState0417 - integerArgument3;
          while (this.integerState0417 < 0) {
            mixedSupport140Local1 = (ObjectCacheEntry) (this.iterableNodeCollectionState0002.removeFirst((byte) 67));
            this.removeEntry(-122, mixedSupport140Local1);
          }
          mixedSupport125Local2 = new StrongObjectCacheEntry(objectArgument4, integerArgument3);
          this.nodeHashTableState0002.put(longArgument1, false, mixedSupport125Local2);
          this.iterableNodeCollectionState0002.addLast((byte) 4, mixedSupport125Local2);
          if (byteArgument2 != 77) {
            WeightedObjectCache.clearSocialPanelSharedReferences((byte) -109);
          }
          ((ObjectCacheEntry) ((Object) mixedSupport125Local2)).longState0003 = 0L;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "la.E(" + longArgument1 + ',' + byteArgument2 + ',' + integerArgument3 + ',' + (objectArgument4 != null ? "{...}" : "null") + ')');
        }
    }

    WeightedObjectCache(int integerArgument1) {
        this(integerArgument1, integerArgument1);
    }

    final static void initializeSocialListPanels(ResourceArchive resourceArchiveArgument1, int integerArgument2) {
        SceneWidget sceneWidgetLocal1 = null;
        SceneWidget sceneWidgetLocal2 = null;
        SceneWidget sceneWidgetLocal3 = null;
        try {
          DefaultTextWidgetRenderer.rgbSpriteState0001 = DropTargetWidgetContainer.loadNamedRgbSprite(resourceArchiveArgument1, "display_name_changed", "basic", integerArgument2 ^ 24181);
          LocalIdentityAndFriendsPanel.sceneWidgetPart010State0003 = new LobbyListPane(0L, DropTargetWidgetContainer.sceneWidgetPart010State0002, PopupAndWidgetState.stringState0370, UiTextAndColourSupport.stringState0184);
          SoundAndChatReportSupport.sceneWidgetPart010State0001 = new LobbyListPane(0L, DropTargetWidgetContainer.sceneWidgetPart010State0002, BirthDateChatEnableForm.stringState0349, UsernameLoginCredentials.stringState0630);
          ValidationStatus.sceneWidgetState0112 = new SceneWidget(0L, (SceneWidget) null);
          EmailValidationError.sceneWidgetState0060 = new SceneWidget(0L, StrongObjectCacheEntry.sceneWidgetState0125);
          EmailValidationError.sceneWidgetState0060.integerState0916 = 1;
          TabbedPane.sceneWidgetState0114 = new SceneWidget(0L, MenuEffectsAndRankingRequests.sceneWidgetState0029, StartupArchiveLoadQueue.stringState0069);
          TextLayout.sceneWidgetState0010 = new SceneWidget(0L, ArchiveNetworkClient.sceneWidgetState0018, MarkerSliderPainter.stringState0453);
          EmailValidationError.sceneWidgetState0059 = new SceneWidget(0L, NameSuggestionsPanel.sceneWidgetState0019);
          ValidationStatus.sceneWidgetState0112.addChild(EmailValidationError.sceneWidgetState0060, -16834);
          ValidationStatus.sceneWidgetState0112.addChild(TabbedPane.sceneWidgetState0114, -16834);
          ValidationStatus.sceneWidgetState0112.addChild(TextLayout.sceneWidgetState0010, -16834);
          ValidationStatus.sceneWidgetState0112.addChild(LocalIdentityAndFriendsPanel.sceneWidgetPart010State0003, integerArgument2 ^ -16309);
          ValidationStatus.sceneWidgetState0112.addChild(EmailValidationError.sceneWidgetState0059, -16834);
          LocalIdentityAndFriendsPanel.sceneWidgetPart010State0003.sceneWidgetPart008State0005.sceneWidgetState0089.inheritDefinedStyleProperties(integerArgument2 ^ -32262, StrongObjectCacheEntry.sceneWidgetState0125);
          LocalIdentityAndFriendsPanel.sceneWidgetPart010State0003.sceneWidgetPart008State0005.sceneWidgetState0089.integerState0885 = 1;
          if (integerArgument2 != 32373) {
            WeightedObjectCache.clearSocialPanelSharedReferences((byte) 92);
          }
          sceneWidgetLocal1 = LocalIdentityAndFriendsPanel.sceneWidgetPart010State0003.sceneWidgetPart008State0005.sceneWidgetState0089;
          sceneWidgetLocal2 = sceneWidgetLocal1;
          sceneWidgetLocal2.integerState0916 = 1;
          SoundAndChatReportSupport.sceneWidgetPart010State0001.sceneWidgetPart008State0005.sceneWidgetState0089.inheritDefinedStyleProperties(integerArgument2 - 32488, StrongObjectCacheEntry.sceneWidgetState0125);
          SoundAndChatReportSupport.sceneWidgetPart010State0001.sceneWidgetPart008State0005.sceneWidgetState0089.integerState0885 = 1;
          sceneWidgetLocal3 = SoundAndChatReportSupport.sceneWidgetPart010State0001.sceneWidgetPart008State0005.sceneWidgetState0089;
          sceneWidgetLocal3.integerState0916 = 1;
        } catch (RuntimeException runtimeException) {
          throw ClientException.wrapClientException((Throwable) ((Object) runtimeException), "la.G(" + (resourceArchiveArgument1 != null ? "{...}" : "null") + ',' + integerArgument2 + ')');
        }
    }

    public static void clearSocialPanelSharedReferences(byte byteArgument1) {
        stringState0322 = null;
        integerArrayState0141 = null;
        if (byteArgument1 < 36) {
          ResourceArchive resourceArchiveLocal1 = (ResourceArchive) null;
          WeightedObjectCache.initializeSocialListPanels((ResourceArchive) null, 120);
        }
    }

    private final void removeEntry(int integerArgument1, ObjectCacheEntry mixedSupport140Argument2) {
        RuntimeException runtimeExceptionLocal1 = null;
        RuntimeException stackRuntimeExceptionLocal2 = null;
        StringBuilder stackStringBuilderLocal3 = null;
        String stackStringLocal4 = null;
        RuntimeException caughtExceptionLocal5 = null;
        try {
          if (integerArgument1 > -111) {
            return;
          }
          if (mixedSupport140Argument2 == null) {
            return;
          }
          mixedSupport140Argument2.unlink((byte) 105);
          mixedSupport140Argument2.unlinkSecondary((byte) 76);
          this.integerState0417 = this.integerState0417 + mixedSupport140Argument2.integerState0858;
          return;
        } catch (java.lang.RuntimeException caughtParameterLocal6) {
          caughtExceptionLocal5 = caughtParameterLocal6;
          runtimeExceptionLocal1 = caughtExceptionLocal5;
          stackRuntimeExceptionLocal2 = runtimeExceptionLocal1;
          stackStringBuilderLocal3 = new StringBuilder().append("la.F(").append(integerArgument1).append(',');
          if (mixedSupport140Argument2 == null) {
            stackStringLocal4 = "null";
          } else {
            stackStringLocal4 = "{...}";
          }
          throw ClientException.wrapClientException((Throwable) ((Object) stackRuntimeExceptionLocal2), ((StringBuilder) (Object) stackStringBuilderLocal3).append(stackStringLocal4).append(')').toString());
        }
    }

    private WeightedObjectCache(int integerArgument1, int integerArgument2) {
        int integerLocal1;
        this.iterableNodeCollectionState0002 = new IterableNodeCollection();
        this.integerState0419 = integerArgument1;
        this.integerState0417 = integerArgument1;
        integerLocal1 = 1;
        while (true) {
          if (integerArgument1 <= integerLocal1 + integerLocal1) {
            this.nodeHashTableState0002 = new NodeHashTable(integerLocal1);
            return;
          }
          if (integerArgument2 > integerLocal1) {
            integerLocal1 = integerLocal1 + integerLocal1;
            continue;
          }
          break;
        }
        this.nodeHashTableState0002 = new NodeHashTable(integerLocal1);
        return;
    }

    static {
        integerState0418 = 0;
        stringState0322 = "End Game";
        integerArrayState0141 = new int[128];
    }
}
