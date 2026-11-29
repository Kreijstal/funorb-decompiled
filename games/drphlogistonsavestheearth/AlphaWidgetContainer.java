/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AlphaWidgetContainer extends SingleChildWidgetContainer {
    int field_K;
    static ClientConnectionPhase field_L;
    static IntrusiveDeque field_M;
    static String field_I;
    static LoginCredentials field_H;
    static String field_J;

    AlphaWidgetContainer(UiWidget param0) {
        super(param0.field_o, param0.field_m, param0.field_w, param0.field_k, (WidgetRenderer) null, (WidgetEventListener) null);
        try {
          param0.setBounds(0, this.field_k, 0, 16535, this.field_w);
          this.field_z = param0;
          this.field_K = 256;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "dl.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    final static RgbSprite[] createBeveledNineSliceFrame(byte param0, int param1, int param2, int param3, int param4) {
        int var5 = -126 % ((-80 - param0) / 37);
        return DiskCacheWorker.buildBeveledNineSliceFrame(123, 3, param4, param3, param1, 1, param2, 1, 1);
    }

    final static void showLoginResult(String param0, int param1, int param2) {
        int var3_int = 0;
        try {
          MouseWheelInput.field_c = false;
          DequeWidgetContainer.field_F = false;
          if (param2 < 57) {
            AlphaWidgetContainer.readIncomingChatRecord(false, -65);
          }
          if (WeightedReferenceCache.field_a != null) {
            if (!WeightedReferenceCache.field_a.field_Q) {
              return;
            }
            var3_int = 1;
            if (param1 != 8) {
            } else {
              if (AppletSessionSupport.field_a) {
                param0 = ProgressDialog.field_ib;
              } else {
                param0 = FrameTimer.field_c;
              }
              param1 = 2;
              DraggableWidgetContainer.field_O.setAccountAndClearPassword((byte) 37, IntHashTable.field_c);
            }
            if (param1 == 10) {
              ByteStorage.showEmailLoginForm((byte) -31);
              var3_int = 0;
            }
            if (var3_int != 0) {
              if (DequeWidgetContainer.field_F) {
                param0 = AccountCredentialValue.substituteIndexedPlaceholders(5044, field_J, new String[]{param0});
              }
              if (CursorBackedSecondaryDeque.field_b) {
                param0 = ClientSocketSupport.field_b;
              }
              WeightedReferenceCache.field_a.showResult(param1, param0, -5485);
            }
            if (param1 != 256) {
              if (param1 == 10) {
                return;
              }
              if (AppletSessionSupport.field_a) {
                return;
              }
              DraggableWidgetContainer.field_O.clearCredentials(134);
            }
          }
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "dl.G(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final static ChatMessage readIncomingChatRecord(boolean param0, int param1) {
        boolean stackIn_3_0 = false;
        int stackIn_9_0 = 0;
        int[] stackIn_22_0 = null;
        Throwable decompiledCaughtException = null;
        BitPacketBuffer var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        Exception var7 = null;
        int var8 = 0;
        BitPacketBuffer var9 = null;
        QuickChatPhrase var10 = null;
        var8 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        var9 = LabeledWidgetContainer.field_N;
        var2 = var9;
        var3 = var9.readUnsignedByte(31760);
        stackIn_3_0 = ((128 & var3) != 0);
        LevelImpactEffect.field_f = stackIn_3_0;
        EditableTextField.field_J = 127 & var3;
        PowerUpPickup.field_o = var9.readUnsignedByte(31760);
        var4 = -87 % ((param1 + 47) / 45);
        TickMarkSliderPainter.field_j = var9.readLong((byte) -53);
        if (EditableTextField.field_J == 2) {
          DialogMessagePane.field_K = var9.readUnsignedShort(-788751192);
          ClientPreferencesSupport.field_a = var9.readUnsignedMedium(-1);
        } else {
          ClientPreferencesSupport.field_a = 0;
          DialogMessagePane.field_K = 0;
        }
        stackIn_9_0 = (var9.readUnsignedByte(31760) != 1) ? 0 : 1;
        var5 = stackIn_9_0;
        DequeCursor.field_j = var9.readString((byte) -93);
        if (var5 != 0) {
          ProgressDialog.field_kb = var9.readString((byte) -64);
        } else {
          ProgressDialog.field_kb = DequeCursor.field_j;
        }
        if (1 == EditableTextField.field_J) {
          var9.readUnsignedShort(-788751192);
          var9.readString((byte) -57);
        } else {
          if (EditableTextField.field_J == 4) {
            var9.readUnsignedShort(-788751192);
            var9.readString((byte) -57);
          }
        }
        if (!param0) {
          MusicPatchPcmStream.field_m = ValidationStatusIcon.readHuffmanCompressedText((byte) -96, var9, 80);
          SpriteGeometry.field_x = null;
          return new ChatMessage(param0);
        }
        var6 = var9.readUnsignedShort(-788751192);
        try {
          var10 = CheckboxWidget.field_O.getQuickChatPhrase(var6, (byte) -74);
          MusicPatchPcmStream.field_m = var10.getPhrasePreviewText(121);
          if (ProgressDialog.field_kb.equals(SecondaryNodeDequeIterator.field_d)) {
            stackIn_22_0 = null;
          } else {
            stackIn_22_0 = var10.field_D;
          }
          SpriteGeometry.field_x = stackIn_22_0;
        } catch (java.lang.Exception decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var7 = (Exception) (Object) decompiledCaughtException;
          ArchiveNetworkClient.reportClientError((Throwable) ((Object) var7), "CC1", 10);
          SpriteGeometry.field_x = null;
          MusicPatchPcmStream.field_m = null;
          return new ChatMessage(param0);
        }
        return new ChatMessage(param0);
    }

    public AlphaWidgetContainer() {
        super(0, 0, 0, 0, (WidgetRenderer) null, (WidgetEventListener) null);
        this.field_K = 256;
    }

    final void drawWidget(int param0, int param1, byte param2, int param3) {
        RgbSprite var5 = null;
        if (param1 != 0) {
          return;
        }
        if (null == this.field_z) {
          return;
        }
        if (this.field_K == 0) {
          return;
        }
        if (this.field_K != 256) {
          var5 = new RgbSprite(this.field_z.field_w, this.field_z.field_k);
          MouseInput.pushSpriteRasterTarget(var5, (byte) 47);
          this.field_z.drawWidget(0, param1, param2, 0);
          SocketArchiveNetworkClient.popRasterState((byte) -81);
          var5.drawWithOpacity(this.field_o + param0, this.field_m + param3, this.field_K);
          return;
        }
        this.field_z.drawWidget(this.field_o + param0, param1, (byte) -21, this.field_m + param3);
    }

    final static double vectorMagnitude(boolean param0, double param1, double param2) {
        if (param0) {
          return Math.sqrt(param2 * param2 + param1 * param1);
        }
        AlphaWidgetContainer.vectorMagnitude(true, 0.6275412853469347, 1.160076860557818);
        return Math.sqrt(param2 * param2 + param1 * param1);
    }

    final static void defineMenuPageLayout(int[] param0, int param1, int param2, int param3, int param4, int param5, byte param6) {
        GameMenuLayout.field_j[param3] = param0;
        if (param6 <= 118) {
          return;
        }
        try {
          GameMenuLayout.field_b[param3] = param2;
          GameMenuLayout.field_i[param3] = param4;
          GameMenuLayout.field_e[param3] = param1;
          GameMenuLayout.field_f[param3] = param5;
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "dl.C(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ',' + param3 + ',' + param4 + ',' + param5 + ',' + param6 + ')');
        }
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_M = null;
        if (param0 != 0) {
          return;
        }
        field_I = null;
        field_H = null;
        field_J = null;
        field_L = null;
    }

    static {
        field_L = new ClientConnectionPhase();
        field_M = new IntrusiveDeque();
        field_H = null;
        field_I = "If you do nothing the game will revert to normal view in <%0> seconds.";
        field_J = "Connection lost. <%0>";
    }
}
