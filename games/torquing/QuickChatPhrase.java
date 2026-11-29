/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class QuickChatPhrase extends DualLinkNode {
    int[] field_v;
    private String[] field_r;
    private int[] field_q;
    private int[][] field_s;
    static AccountConnectionPhase field_t;
    static Sprite field_w;
    static NineSliceSprite field_x;
    static int field_u;

    public static void clearStaticReferences(int param0) {
        field_x = null;
        if (param0 != 29841) {
          field_w = (Sprite) null;
        }
        field_w = null;
        field_t = null;
    }

    private final void decodePhraseField(int param0, int param1, PacketBuffer param2) {
        int[] array$0 = null;
        int var8 = 0;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var4_int = 0;
        RuntimeException var4 = null;
        int var5 = 0;
        int var6 = 0;
        QuickChatParameterKind var7 = null;
        int var9 = 0;
        var9 = Torquing.field_u;
        try {
          if (param0 == param1) {
            this.field_r = ToneCurveTextureOperation.splitStringOnCharacter('<', param2.readString((byte) 122), 0);
          } else {
            if (param0 == 2) {
              var4_int = param2.readUnsignedByte((byte) -101);
              this.field_v = new int[var4_int];
              for (var5 = 0; var4_int > var5; var5++) {
                this.field_v[var5] = param2.readUnsignedShort(7088);
              }
            } else if (param0 == 3) {
              var4_int = param2.readUnsignedByte((byte) -101);
              this.field_s = new int[var4_int][];
              this.field_q = new int[var4_int];
              for (var5 = 0; var5 < var4_int; var5++) {
                var6 = param2.readUnsignedShort(7088);
                var7 = ChecksummedPayloadRequest.findQuickChatParameterType(89, var6);
                if (var7 != null) {
                  this.field_q[var5] = var6;
                  array$0 = new int[var7.field_a];
                  this.field_s[var5] = array$0;
                  for (var8 = 0; var7.field_a > var8; var8++) {
                    this.field_s[var5][var8] = param2.readUnsignedShort(7088);
                  }
                }
              }
            } else {
              if (param0 != 4) {
                return;
              }
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_21_0 = var4;
          stackIn_21_1 = new StringBuilder().append("p.A(").append(param0).append(',').append(param1).append(',');
          if (param2 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    final void decodePhrase(PacketBuffer param0, byte param1) {
        int var3_int = 0;
        int var4 = 0;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        var4 = Torquing.field_u;
        try {
          if (param1 <= 35) {
            return;
          }
          while (true) {
            var3_int = param0.readUnsignedByte((byte) -101);
            if (var3_int == 0) {
              return;
            }
            this.decodePhraseField(var3_int, 1, param0);
          }
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_8_0 = var3;
          stackIn_8_1 = new StringBuilder().append("p.D(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',').append(param1).append(')').toString());
        }
    }

    final static Sprite[] unpackDecodedSprites(int param0) {
        int var2 = 0;
        int var3 = 0;
        byte[] var4 = null;
        int[] var5 = null;
        int var6 = 0;
        int var7 = Torquing.field_u;
        Sprite[] var1 = new Sprite[TriangleShadowMask.field_g];
        for (var2 = 0; TriangleShadowMask.field_g > var2; var2++) {
          var3 = PasswordValidator.field_o[var2] * MenuScreenState.field_b[var2];
          var4 = SpriteAlphaBuffers.field_b[var2];
          var5 = new int[var3];
          for (var6 = 0; var6 < var3; var6++) {
            var5[var6] = SelectiveColorScaleTextureOperation.field_y[FixedPointTrigSupport.bitwiseAnd(255, (int) var4[var6])];
          }
          var1[var2] = new Sprite(GuestPlayConfirmationForm.field_E, NineSliceSpriteSupport.field_d, PacketBuffer.field_o[var2], LabeledWidgetContainer.field_G[var2], MenuScreenState.field_b[var2], PasswordValidator.field_o[var2], var5);
        }
        TileTextureOperation.clearDecodedSpriteData(param0 - 3499);
        if (param0 != 3499) {
          field_x = (NineSliceSprite) null;
        }
        return var1;
    }

    final void markResponseIdsAsGlobal(byte param0) {
        int var2 = 0;
        int var3 = Torquing.field_u;
        if (this.field_v != null) {
          for (var2 = 0; var2 < this.field_v.length; var2++) {
            this.field_v[var2] = UiWidget.intOr(this.field_v[var2], 32768);
          }
        }
        if (param0 >= -28) {
          QuickChatPhrase.unpackDecodedSprites(-61);
        }
    }

    final String getPreviewText(byte param0) {
        int var3 = 0;
        StringBuilder discarded$1 = null;
        StringBuilder discarded$2 = null;
        int var4 = Torquing.field_u;
        StringBuilder var5 = new StringBuilder(80);
        StringBuilder var2 = var5;
        if (null == this.field_r) {
          return "";
        }
        if (param0 >= -126) {
          QuickChatPhrase.unpackDecodedSprites(18);
        }
        StringBuilder discarded$0 = var5.append(this.field_r[0]);
        for (var3 = 1; var3 < this.field_r.length; var3++) {
          discarded$1 = var2.append("...");
          discarded$2 = var5.append(this.field_r[var3]);
        }
        return var2.toString();
    }

    QuickChatPhrase() {
    }

    static {
        field_t = new AccountConnectionPhase();
        field_u = 50;
    }
}
