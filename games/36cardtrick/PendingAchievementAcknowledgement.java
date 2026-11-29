/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class PendingAchievementAcknowledgement extends IntrusiveNode {
    int field_i;
    static int field_k;
    static String field_g;
    static boolean field_j;
    static ArchiveLoadProgress field_l;
    static int[] field_h;

    final static void handleContactListUpdate(int param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_14_0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3 = null;
        int var3_int = 0;
        String var4_ref_String = null;
        int var4 = 0;
        String var5 = null;
        ContactListEntry var5_ref = null;
        ContactListEntry var6 = null;
        String var6_ref = null;
        ContactListEntry var7 = null;
        String var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = Main.field_T;
        try {
          if (param0 != 0) {
            return;
          }
          var1 = EmailFormatValidator.field_j;
          var2 = var1.readUnsignedByte(-102);
          if (var2 == 0) {
            if (IgnoreListState.field_b == null) {
              IgnoreListState.field_b = new SecondaryNodeHashTable(128);
              QuickChatDynamicCommand.field_b = 0;
            }
            stackIn_14_0 = (var1.readUnsignedByte(15) != 1) ? 0 : 1;
            var3_int = stackIn_14_0;
            var4_ref_String = var1.readString(false);
            if (var3_int != 0) {
              var1.readString(false);
            }
            var5_ref = MenuTransitionAndSpriteState.findContactInPrimaryListByName((byte) -118, var4_ref_String);
            var6_ref = var1.readString(false);
            var7_ref = LoginCredentials.normalizeAccountName((byte) 116, (CharSequence) ((Object) var4_ref_String));
            if (null == var7_ref) {
              var7_ref = var4_ref_String;
            }
            if (var5_ref == null) {
              var5_ref = MenuTransitionAndSpriteState.findContactInPrimaryListByName((byte) -41, var6_ref);
              if (null != var5_ref) {
                IgnoreListState.field_b.put(var5_ref, (long)var7_ref.hashCode(), 6144);
              }
            }
            if (var5_ref == null) {
              var5_ref = new ContactListEntry();
              IgnoreListState.field_b.put(var5_ref, (long)var7_ref.hashCode(), 6144);
              fieldTemp$1 = QuickChatDynamicCommand.field_b;
              QuickChatDynamicCommand.field_b = QuickChatDynamicCommand.field_b + 1;
              var5_ref.field_eb = fieldTemp$1;
              SecondaryLinkDeque.field_b.addLast(var5_ref, 27362);
            }
            var5_ref.field_gb = var4_ref_String;
            return;
          }
          if (1 != var2) {
            if (var2 == 2) {
              if (ClientFocusAndValidationState.field_c == 1) {
                ClientFocusAndValidationState.field_c = 2;
              }
              return;
            }
            if (var2 == 3) {
              if (2 == ClientFocusAndValidationState.field_c) {
                ClientFocusAndValidationState.field_c = 1;
              }
              return;
            }
            if (var2 != 4) {
              DebouncedFieldValidator.reportClientError((Throwable) null, (byte) -108, "F1: " + TooltipStyle.formatIncomingPacketDiagnostics((byte) 92));
              GameConnectionCleanup.closeGameConnection((byte) -125);
              return;
            }
            ClientFocusAndValidationState.field_c = 1;
            var3 = var1.readString(false);
            ScoreRowDecoder.field_b = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(121);
            IgnoreListState.applyPackedClientPreferences((byte) 99, var4);
            return;
          }
          if (AsyncUrlDownload.field_d == null) {
            AsyncUrlDownload.field_d = new SecondaryNodeHashTable(128);
            AccountAgeAndContactCount.field_b = 0;
          }
          var3Lifetime1 = var1.readString(false);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(false);
          var5 = var1.readString(false);
          var6 = ImageProducerRasterBuffer.findContactInSecondaryListByName(0, var4_ref_StringLifetime1);
          if (var6 == null) {
            var6 = ImageProducerRasterBuffer.findContactInSecondaryListByName(param0 + 0, var5);
            if (null != var6) {
              AsyncUrlDownload.field_d.put(var6, (long)LoginCredentials.normalizeAccountName((byte) 116, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), 6144);
            }
          }
          if (var6 == null) {
            var6 = new ContactListEntry();
            AsyncUrlDownload.field_d.put(var6, (long)LoginCredentials.normalizeAccountName((byte) 116, (CharSequence) ((Object) var4_ref_StringLifetime1)).hashCode(), 6144);
            fieldTemp$0 = AccountAgeAndContactCount.field_b;
            AccountAgeAndContactCount.field_b = AccountAgeAndContactCount.field_b + 1;
            var6.field_eb = fieldTemp$0;
            AwtRasterBuffer.field_c.addLast(var6, param0 ^ 27362);
          }
          if (var3Lifetime1 != null) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6.field_gb = var4_ref_StringLifetime1;
          var6.field_cb = (String) (var3Lifetime1);
          var6.unlink(82);
          var7 = (ContactListEntry) (AwtRasterBuffer.field_c.beginForward((byte) 74));
          while (null != var7) {
            if (UiFontTextWidgetRenderer.isContactSortedBefore((byte) 127, var7, var6)) {
              var7 = (ContactListEntry) (AwtRasterBuffer.field_c.nextForward((byte) -109));
              if (var8 == 0) {
                continue;
              }
            }
            break;
          }
          if (null == var7) {
            AwtRasterBuffer.field_c.addLast(var6, param0 ^ 27362);
            if (var8 == 0) {
              return;
            }
          }
          DelegatingCanvas.insertBefore(var7, param0 ^ 0, var6);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1_ref), "rh.A(" + param0 + ')');
        }
    }

    final static void clearDecodedSpriteData(int param0) {
        try {
          FullscreenNoticeType.field_b = null;
          MenuTransitionAndSpriteState.field_a = null;
          NetworkArchiveRequest.field_q = null;
          EmailFormatValidator.field_k = (byte[][]) null;
          ImageProducerRasterBuffer.field_i = null;
          int var1_int = 5 / ((-88 - param0) / 33);
          DialogLayoutAndSpriteOffsets.field_c = null;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "rh.D(" + param0 + ')');
        }
    }

    private PendingAchievementAcknowledgement() throws Throwable {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          throw new Error();
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) var1), "rh.<init>()");
        }
    }

    final static String[] splitOnCharacter(char param0, String param1, int param2) {
        int incrementValue$1 = 0;
        int var3_int = 0;
        RuntimeException var3 = null;
        String[] var4 = null;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        String[] stackIn_17_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        var9 = Main.field_T;
        try {
          var3_int = IntrusiveDequeIterator.countCharacterOccurrences((byte) -118, param0, (CharSequence) ((Object) param1));
          var4 = new String[var3_int + 1];
          var5 = 0;
          if (param2 >= -24) {
            field_k = -6;
          }
          var6 = 0;
          var7 = 0;
          scanLoop1: while (true) {
            if (var3_int > var7) {
              if (var9 != 0) {
                break scanLoop1;
              }
              var8 = var6;
              while (param0 != param1.charAt(var8)) {
                var8++;
              }
              incrementValue$1 = var5;
              var5++;
              var4[incrementValue$1] = param1.substring(var6, var8);
              var6 = 1 + var8;
              var7++;
              continue scanLoop1;
            }
            var4[var3_int] = param1.substring(var6);
            break;
          }
          stackIn_17_0 = var4;
          return stackIn_17_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_21_0 = var3;
          stackIn_21_1 = new StringBuilder().append("rh.C(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(',').append(param2).append(')').toString());
        }
    }

    public static void clearDeclaredStaticReferences(byte param0) {
        if (param0 >= -91) {
          return;
        }
        try {
          field_g = null;
          field_l = null;
          field_h = null;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) runtimeException), "rh.E(" + param0 + ')');
        }
    }

    final static RgbSprite loadFirstRgbSprite(int param0, ResourceArchive param1, int param2, int param3) {
        RuntimeException var4 = null;
        RgbSprite stackIn_2_0 = null;
        Object stackIn_7_0 = null;
        RgbSprite stackIn_9_0 = null;
        RuntimeException stackIn_13_0 = null;
        StringBuilder stackIn_13_1 = null;
        String stackIn_14_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param3 != -30851) {
            stackIn_2_0 = (RgbSprite) null;
            return stackIn_2_0;
          }
          if (!OverlayFrameResources.decodeSpriteSheetFromArchive(param2, param0, 25479, param1)) {
            stackIn_7_0 = null;
            return (RgbSprite) (stackIn_7_0);
          }
          stackIn_9_0 = KeyboardAndLeaderboardState.createFirstRgbSprite((byte) 35);
          return stackIn_9_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_13_0 = var4;
          stackIn_13_1 = new StringBuilder().append("rh.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_14_2 = "null";
          } else {
            stackIn_14_2 = "{...}";
          }
          throw ClientExceptionFactory.wrapException((Throwable) ((Object) stackIn_13_0), ((StringBuilder) (Object) stackIn_13_1).append(stackIn_14_2).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    static {
        field_j = false;
        field_k = 0;
        field_g = "Data server full or too many connections from your address. Please try again in a few minutes.";
        field_h = new int[12];
    }
}
