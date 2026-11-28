/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class MarkerSliderRenderer implements WidgetRenderer {
    private int field_b;
    private BitmapFont field_d;
    static String field_f;
    static String[] field_a;
    private int field_i;
    static int field_j;
    static String field_l;
    private int field_c;
    private int field_k;
    private int field_e;
    static String field_g;
    private int field_h;

    final static ChatMessage readChatMessage(boolean param0, int param1) {
        boolean stackIn_5_0 = false;
        int stackIn_11_0 = 0;
        int[] stackIn_25_0 = null;
        Throwable decompiledCaughtException = null;
        CipherPacketBuffer var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        Exception var6 = null;
        int var7 = 0;
        CipherPacketBuffer var8 = null;
        QuickChatPhraseDefinition var9 = null;
        var7 = Bounce.field_N;
        if (param1 != 3904) {
          MarkerSliderRenderer.writeReadyReflectionCheckResponses((byte) 2);
        }
        var8 = TaggedServerDataRequest.field_g;
        var2 = var8;
        var3 = var8.readUnsignedByte((byte) -90);
        stackIn_5_0 = ((128 & var3) != 0);
        EditableTextField.field_I = stackIn_5_0;
        WeightedCacheEntry.field_o = 127 & var3;
        DirectByteStorage.field_c = var8.readUnsignedByte((byte) -65);
        AlternateUsernameLoginCredentials.field_f = var8.readLong((byte) -121);
        if (2 != WeightedCacheEntry.field_o) {
          ImageProducerRasterBuffer.field_n = 0;
          MusicPatchPcmStream.field_n = 0;
        } else {
          ImageProducerRasterBuffer.field_n = var8.readUnsignedShort(-1640531527);
          MusicPatchPcmStream.field_n = var8.readUnsignedMedium((byte) -83);
        }
        stackIn_11_0 = (1 != var8.readUnsignedByte((byte) -76)) ? 0 : 1;
        var4 = stackIn_11_0;
        ContentTransitionPhase.field_b = var8.readString(true);
        if (var4 != 0) {
          ArchiveIndex.field_i = var8.readString(true);
        } else {
          ArchiveIndex.field_i = ContentTransitionPhase.field_b;
        }
        if (WeightedCacheEntry.field_o == 1) {
          var8.readUnsignedShort(-1640531527);
          var8.readString(true);
        } else {
          if (WeightedCacheEntry.field_o == 4) {
            var8.readUnsignedShort(-1640531527);
            var8.readString(true);
          }
        }
        if (!param0) {
          AlphaWidgetContainer.field_D = AccountRequestState.readHuffmanCompressedString(80, -2808, var8);
          LoginHandshakeStage.field_c = null;
          return new ChatMessage(param0);
        }
        var5 = var8.readUnsignedShort(-1640531527);
        try {
          var9 = AppletNavigation.field_a.getPhrase(var5, (byte) -127);
          AlphaWidgetContainer.field_D = var9.formatPhrasePreview(99);
          if (!ArchiveIndex.field_i.equals(SocialListPriority.field_b)) {
            stackIn_25_0 = var9.field_s;
          } else {
            stackIn_25_0 = null;
          }
          LoginHandshakeStage.field_c = stackIn_25_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = (Exception) (Object) decompiledCaughtException;
          ValidatedTextField.reportClientError((Throwable) ((Object) var6), (byte) 100, "CC1");
          AlphaWidgetContainer.field_D = null;
          LoginHandshakeStage.field_c = null;
          return new ChatMessage(param0);
        }
        return new ChatMessage(param0);
    }

    final static void writeReadyReflectionCheckResponses(byte param0) {
        int fieldTemp$0 = 0;
        RuntimeException decompiledCaughtException = null;
        CipherPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        int var3 = 0;
        var3 = Bounce.field_N;
        try {
          var1 = ReflectionCheck.field_p;
          if (param0 != -17) {
            MarkerSliderRenderer.writeReadyReflectionCheckResponses((byte) -35);
          }
          while (SocialListEntry.hasReadyReflectionCheck((byte) 102)) {
            var1.writeCipheredByte(true, 8);
            fieldTemp$0 = var1.position + 1;
            var1.position = var1.position + 1;
            var2 = fieldTemp$0;
            LeaderboardQuery.writeReflectionCheckResult((byte) -97, var1);
            ReflectionCheck.field_p.backpatchByteLength(-var2 + var1.position, true);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) var1_ref), "vg.C(" + param0 + ')');
        }
    }

    public final void paintWidget(int param0, UiWidget param1, byte param2, boolean param3, int param4) {
        int var11 = 0;
        RuntimeException var6 = null;
        int var7 = 0;
        int var8 = 0;
        int var9 = 0;
        int var10 = 0;
        int var12 = 0;
        MarkerSliderWidget var13 = null;
        UiWidget stackIn_4_0 = null;
        RuntimeException stackIn_14_0 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        var12 = Bounce.field_N;
        try {
          if (!(param1 instanceof MarkerSliderWidget)) {
            stackIn_4_0 = null;
          } else {
            stackIn_4_0 = (UiWidget) (param1);
          }
          var13 = (MarkerSliderWidget) (stackIn_4_0);
          SoftwareRasterizer.fillRectangle(param1.field_r + param4, param1.field_i + param0, param1.field_k, param1.field_m, this.field_b);
          if (var13 == null) {
          }
          var7 = -(var13.field_C * 2) + param1.field_k;
          var8 = var13.field_C + (param4 + param1.field_r);
          var9 = param0 + param1.field_i + var13.field_G;
          SoftwareRasterizer.drawLine(var8, var9, var7 + var8, var9, this.field_i);
          var10 = 8 / ((-60 - param2) / 56);
          for (var11 = -1 + var13.getMarkerCount((byte) -116); var11 >= 0; var11--) {
            SoftwareRasterizer.fillCircle(var8 + var13.getMarker(87, var11) * var7 / var13.getRange(false), var9, this.field_h, this.field_c);
          }
          if (this.field_d == null) {
            return;
          }
          this.field_d.drawCentred(var13.field_h, var8 + var7 / 2, this.field_d.field_p + (var9 + var13.field_G), this.field_k, this.field_e);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var6 = decompiledCaughtException;
          stackIn_14_0 = var6;
          stackIn_14_1 = new StringBuilder().append("vg.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) stackIn_14_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param2).append(',').append(param3).append(',').append(param4).append(')').toString());
        }
    }

    public static void clearStaticText(int param0) {
        field_g = null;
        if (param0 == 8) {
          field_l = null;
          field_f = null;
          field_a = null;
          return;
        }
        MarkerSliderRenderer.writeReadyReflectionCheckResponses((byte) -58);
        field_l = null;
        field_f = null;
        field_a = null;
    }

    MarkerSliderRenderer(BitmapFont param0, int param1, int param2, int param3, int param4, int param5, int param6) {
        try {
          this.field_e = param2;
          this.field_b = param4;
          this.field_k = param1;
          this.field_c = param6;
          this.field_d = param0;
          this.field_i = param3;
          this.field_h = param5;
        } catch (RuntimeException runtimeException) {
          throw CipherPacketBuffer.wrapClientException((Throwable) ((Object) runtimeException), "vg.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    static {
        field_f = "Unfortunately your configuration doesn't support fullscreen mode.";
        field_a = new String[]{null, "to discard it and<nbsp>continue.", "to discard it and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue.", "to discard them and<nbsp>continue."};
        field_g = "Fullscreen play is an option available to subscribing members only. For more details see the website.";
        field_l = "Create";
    }
}
