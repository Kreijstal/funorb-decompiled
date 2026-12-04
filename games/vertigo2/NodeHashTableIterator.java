/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class NodeHashTableIterator implements Iterator {
    static boolean field_g;
    private IntrusiveNode field_i;
    private IterableNodeHashTable field_a;
    static LobbyRosterAndAchievementLabels field_f;
    private IntrusiveNode field_c;
    private int field_b;
    static ConnectionPhase field_h;
    static volatile int field_e;
    static int field_d;

    public final void remove() {
        if (this.field_c == null) {
          throw new IllegalStateException();
        }
        this.field_c.unlink(2);
        this.field_c = null;
    }

    final static boolean pollKeyEvent(boolean param0) {
        Object var1 = null;
        Throwable var2 = null;
        boolean stackIn_8_0 = false;
        Throwable decompiledCaughtException = null;
        if (param0) {
          NodeHashTableIterator.getDaysInMonth(16, 44, -77);
        }
        var1 = CheckboxSpriteStyle.field_a;
        synchronized (var1) {
          if (LocalizedGameText.field_l == MusicPatchPcmStream.field_B) {
            return false;
          }
          DebouncedFieldValidator.field_f = KeyboardAndQuickChatResources.field_j[MusicPatchPcmStream.field_B];
          TextureOperator.field_r = DateInputWidget.field_F[MusicPatchPcmStream.field_B];
          MusicPatchPcmStream.field_B = 127 & MusicPatchPcmStream.field_B + 1;
          stackIn_8_0 = true;
        }
        return stackIn_8_0;
    }

    public final boolean hasNext() {
        int fieldTemp$0 = 0;
        int var2;
        var2 = Vertigo2.field_L ? 1 : 0;
        if (this.field_a.buckets[this.field_b - 1] != this.field_i) {
          return true;
        }
        while (this.field_b < this.field_a.field_c) {
          fieldTemp$0 = this.field_b;
          this.field_b = this.field_b + 1;
          if (this.field_a.buckets[fieldTemp$0].previous != this.field_a.buckets[-1 + this.field_b]) {
            this.field_i = this.field_a.buckets[this.field_b - 1].previous;
            return true;
          }
          this.field_i = this.field_a.buckets[-1 + this.field_b];
        }
        return false;
    }

    private final void reset(int param0) {
        if (param0 < -99) {
          this.field_i = this.field_a.buckets[0].previous;
          this.field_b = 1;
          this.field_c = null;
          return;
        }
        this.reset(-22);
        this.field_i = this.field_a.buckets[0].previous;
        this.field_b = 1;
        this.field_c = null;
    }

    final static boolean hasFullscreenDialogInput(byte param0) {
        if (param0 > -41) {
          NodeHashTableIterator.pollKeyEvent(false);
          if (JaggrabClient.field_d == null) {
            return false;
          }
          if (null != JaggrabClient.field_d.getTopOpenDialog(0)) {
            return true;
          }
          return false;
        }
        if (JaggrabClient.field_d == null) {
          return false;
        }
        if (null != JaggrabClient.field_d.getTopOpenDialog(0)) {
          return true;
        }
        return false;
    }

    final static int getDaysInMonth(int param0, int param1, int param2) {
        if (param2 != -28631) {
          return -21;
        }
        if (param0 != 1) {
          return QuickChatAndAccountResources.field_b[param0];
        }
        if (MeshProjectionAndLobbyResources.isCalendarLeapYear(param1, false)) {
          return 29;
        }
        return QuickChatAndAccountResources.field_b[param0];
    }

    public final Object next() {
        int fieldTemp$0 = 0;
        IntrusiveNode var1;
        int var2;
        var2 = Vertigo2.field_L ? 1 : 0;
        if (this.field_i != this.field_a.buckets[-1 + this.field_b]) {
          var1 = this.field_i;
          this.field_i = var1.previous;
          this.field_c = var1;
          return var1;
        }
        do {
          if (this.field_a.field_c <= this.field_b) {
            return null;
          }
          fieldTemp$0 = this.field_b;
          this.field_b = this.field_b + 1;
          var1 = this.field_a.buckets[fieldTemp$0].previous;
        } while (var1 == this.field_a.buckets[-1 + this.field_b]);
        this.field_c = var1;
        this.field_i = var1.previous;
        return var1;
    }

    final static boolean handleChatComposerTextKey(int param0, int param1, int param2) {
        StringBuilder discarded$0 = null;
        int var3;
        int var4;
        String var4_ref_String;
        int var5;
        String var7;
        String var8;
        int var9;
        int var10;
        int var11;
        String var12;
        String var13;
        String var14;
        String var15;
        String var16;
        String var17;
        String var18;
        String var19;
        String var28;
        String var29;
        String var30;
        String var31;
        String var32;
        String var33;
        String var34;
        String var35;
        String var36;
        String var37;
        String var38;
        Object var39;
        CharSequence var40;
        int var5Lifetime1;
        String var33Lifetime1;
        var39 = null;
        var11 = Vertigo2.field_L ? 1 : 0;
        if (param2 <= 28) {
          NodeHashTableIterator.hasFullscreenDialogInput((byte) -67);
        }
        var3 = 1;
        if (!CrossPatternTextureFilter.field_z &&
          null == SpriteArchiveAndClientClock.field_c) {
          var3 = 0;
        }
        if (TextureMaterialProperties.field_g == 0 &&
          null != MultiplayerRejectionOverlayState.field_d) {
          var3 = 0;
        }
        if (TextureMaterialProperties.field_g == 2 &&
          !ByteStorage.canMessagePrivateChatRecipient((byte) 127)) {
          var3 = 0;
        }
        if (DebouncedFieldValidator.field_f == 84) {
          if (var3 != 0) {
            if (0 >= SpriteState.field_D.length()) {
              SpriteState.resetChatTextInput(0);
            } else {
              var4_ref_String = SpriteState.field_D.toString();
              if (!RasterTextOverlay.containsCurrentPasswordIgnoringCase(var4_ref_String, 0)) {
                var5 = TextureMaterialProperties.field_g;
                if (var5 == 0 &&
                  BezierTexturePrimitive.field_j != null) {
                  var5 = 1;
                }
                if (ArchiveProvider.getChatChannelVisibility(0, var5) == 2) {
                  SecondaryNodeDequeIterator.setChatChannelFilter(var5, 1, param0, (byte) 118);
                }
                ChatPacketAndOverlaySupport.writeChatMessagePacket(TextureMaterialProperties.field_g, GameOverlayResources.field_b, -117, var4_ref_String, param1, -1);
                SpriteState.resetChatTextInput(0);
              } else {
                var13 = (String) null;
                var12 = (String) null;
                ByteStorage.postLocalChatMessage((byte) -123, MusicTransitionSupport.field_b, 2, (String) null, 0, (String) null);
                var15 = (String) null;
                var14 = (String) null;
                ByteStorage.postLocalChatMessage((byte) -7, AccountServiceResult.field_f, 2, (String) null, 0, (String) null);
                SpriteState.resetChatTextInput(0);
              }
            }
          } else {
            if (TextureMaterialProperties.field_g != 0) {
              SpriteState.resetChatTextInput(0);
            }
          }
          return true;
        }
        if (DebouncedFieldValidator.field_f == 85) {
          if (var3 == 0) {
            return true;
          }
          if (0 >= SpriteState.field_D.length()) {
            return true;
          }
          VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', SpriteState.field_D.length() - 1, SpriteState.field_D);
          return true;
        }
        var4 = TextureOperator.field_r;
        if (!ChatInputAndLoginNotice.isAcceptedTextInputCharacter(376, (char) var4)) {
          return false;
        }
        if (var3 == 0) {
          return true;
        }
        if (SpriteState.field_D.length() >= 80) {
          return true;
        }
        discarded$0 = SpriteState.field_D.append((char) var4);
        var5Lifetime1 = 485;
        var17 = ValidationStatusWidget.field_V;
        var16 = ChatRankAndRasterSupport.prefixChatRankIcon(15709, var17);
        var19 = var16;
        if (TextureMaterialProperties.field_g != 2) {
          var7 = "";
          if (TextureMaterialProperties.field_g != 0) {
            var28 = var7 + var19 + ": ";
            var5Lifetime1 = var5Lifetime1 - GameKeyHandler.field_f.stringWidth(var28);
            if (GameKeyHandler.field_f.stringWidth(SpriteState.field_D.toString()) > var5Lifetime1) {
              VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + SpriteState.field_D.length(), SpriteState.field_D);
            }
            return true;
          }
          if (BezierTexturePrimitive.field_j == null) {
            if (!IndexedSpriteState.field_i) {
              if (BezierTexturePrimitive.field_j == null) {
                var33 = var7 + var19 + ": ";
                var5Lifetime1 = var5Lifetime1 - GameKeyHandler.field_f.stringWidth(var33);
                if (GameKeyHandler.field_f.stringWidth(SpriteState.field_D.toString()) > var5Lifetime1) {
                  VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + SpriteState.field_D.length(), SpriteState.field_D);
                }
                return true;
              }
              if (!ViewportSizingController.field_t) {
                var31 = "[" + Vertigo2.substituteIndexedPlaceholders(new String[]{BezierTexturePrimitive.field_j.field_Nb}, VerticalScrollbar.field_Rb, -112) + "] ";
                var32 = var31 + var19 + ": ";
                var5Lifetime1 = var5Lifetime1 - GameKeyHandler.field_f.stringWidth(var32);
                if (GameKeyHandler.field_f.stringWidth(SpriteState.field_D.toString()) > var5Lifetime1) {
                  VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + SpriteState.field_D.length(), SpriteState.field_D);
                }
                return true;
              }
              if (null == LoginCredentialRequest.field_a) {
                var29 = "[" + Vertigo2.substituteIndexedPlaceholders(new String[]{BezierTexturePrimitive.field_j.field_Nb}, VerticalScrollbar.field_Rb, -112) + "] ";
                var30 = var29 + var19 + ": ";
                var5Lifetime1 = var5Lifetime1 - GameKeyHandler.field_f.stringWidth(var30);
                if (GameKeyHandler.field_f.stringWidth(SpriteState.field_D.toString()) > var5Lifetime1) {
                  VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + SpriteState.field_D.length(), SpriteState.field_D);
                }
                return true;
              }
              var7 = "[" + LoginCredentialRequest.field_a + "] ";
              var33Lifetime1 = var7 + var19 + ": ";
              var5Lifetime1 = var5Lifetime1 - GameKeyHandler.field_f.stringWidth(var33Lifetime1);
              if (GameKeyHandler.field_f.stringWidth(SpriteState.field_D.toString()) > var5Lifetime1) {
                VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + SpriteState.field_D.length(), SpriteState.field_D);
              }
              return true;
            }
            var7 = "[" + SpriteState.field_A + "] ";
          }
          if (BezierTexturePrimitive.field_j != null) {
            if (!ViewportSizingController.field_t) {
              var36 = "[" + Vertigo2.substituteIndexedPlaceholders(new String[]{BezierTexturePrimitive.field_j.field_Nb}, VerticalScrollbar.field_Rb, -112) + "] ";
              var37 = var36 + var19 + ": ";
              var5Lifetime1 = var5Lifetime1 - GameKeyHandler.field_f.stringWidth(var37);
              if (GameKeyHandler.field_f.stringWidth(SpriteState.field_D.toString()) > var5Lifetime1) {
                VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + SpriteState.field_D.length(), SpriteState.field_D);
              }
              return true;
            }
            if (null == LoginCredentialRequest.field_a) {
              var34 = "[" + Vertigo2.substituteIndexedPlaceholders(new String[]{BezierTexturePrimitive.field_j.field_Nb}, VerticalScrollbar.field_Rb, -112) + "] ";
              var35 = var34 + var19 + ": ";
              var5Lifetime1 = var5Lifetime1 - GameKeyHandler.field_f.stringWidth(var35);
              if (GameKeyHandler.field_f.stringWidth(SpriteState.field_D.toString()) > var5Lifetime1) {
                VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + SpriteState.field_D.length(), SpriteState.field_D);
              }
              return true;
            }
            var7 = "[" + LoginCredentialRequest.field_a + "] ";
          }
          var38 = var7 + var19 + ": ";
          var5Lifetime1 = var5Lifetime1 - GameKeyHandler.field_f.stringWidth(var38);
        } else {
          var40 = (CharSequence) ((Object) GameOverlayResources.field_b);
          var18 = Vertigo2.substituteIndexedPlaceholders(new String[]{DisplayNameSuggestionSupport.canonicalizeDisplayName(var40, (byte) 8)}, BoxBlurTextureFilter.field_B, -117);
          var8 = Vertigo2.substituteIndexedPlaceholders(new String[]{var16}, DateInputWidget.field_L, 15);
          var9 = GameKeyHandler.field_f.stringWidth(var18);
          var10 = GameKeyHandler.field_f.stringWidth(var8);
          if (var10 >= var9) {
            var5Lifetime1 = var5Lifetime1 - var10;
          } else {
            var5Lifetime1 = var5Lifetime1 - var9;
          }
        }
        if (GameKeyHandler.field_f.stringWidth(SpriteState.field_D.toString()) <= var5Lifetime1) {
          return true;
        }
        VerticalGradientTextureFilter.resizeBuilderWithPadding(true, ' ', -1 + SpriteState.field_D.length(), SpriteState.field_D);
        return true;
    }

    public static void resetStaticState(int param0) {
        field_h = null;
        if (param0 >= -11) {
          field_e = -67;
          field_f = null;
          return;
        }
        field_f = null;
    }

    NodeHashTableIterator(IterableNodeHashTable param0) {
        this.field_c = null;
        try {
          this.field_a = param0;
          this.reset(-120);
        } catch (RuntimeException runtimeException) {
          throw RasterTextOverlay.wrapClientException((Throwable) ((Object) runtimeException), "gf.<init>(" + (param0 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_g = false;
        field_f = new LobbyRosterAndAchievementLabels();
        field_e = 0;
        field_h = new ConnectionPhase();
        field_d = -1;
    }
}
