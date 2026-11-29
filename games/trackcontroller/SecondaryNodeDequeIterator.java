/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.util.*;

final class SecondaryNodeDequeIterator implements Iterator {
    static String field_b;
    private DualLinkNode field_d;
    private DualLinkNode field_c;
    private SecondaryNodeDeque field_a;

    public final boolean hasNext() {
        return this.field_a.sentinel != this.field_d;
    }

    public final void remove() {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (this.field_c == null) {
            throw new IllegalStateException();
          }
          this.field_c.unlinkSecondary(0);
          this.field_c = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "hh.remove()");
        }
    }

    public static void clearStaticReferences(byte param0) {
        try {
          field_b = null;
          if (param0 <= 41) {
            field_b = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "hh.D(" + param0 + ')');
        }
    }

    final static void handleContactListPacket(int param0) {
        int fieldTemp$1 = 0;
        int fieldTemp$0 = 0;
        int stackIn_15_0 = 0;
        RuntimeException decompiledCaughtException = null;
        BitPacketBuffer var1 = null;
        RuntimeException var1_ref = null;
        int var2 = 0;
        Object var3 = null;
        int var3_int = 0;
        int var4 = 0;
        String var4_ref_String = null;
        String var5 = null;
        SocialContactEntry var5_ref = null;
        SocialContactEntry var6 = null;
        String var6_ref = null;
        SocialContactEntry var7 = null;
        String var7_ref = null;
        int var8 = 0;
        Object var3Lifetime1;
        String var4_ref_StringLifetime1;
        var8 = TrackController.field_F ? 1 : 0;
        try {
          if (param0 != 128) {
            field_b = (String) null;
          }
          var1 = HyperlinkRenderer.field_a;
          var2 = var1.readUnsignedByte(param0 ^ 16255);
          if (0 == var2) {
            if (InheritableWidgetStyle.field_cb == null) {
              InheritableWidgetStyle.field_cb = new SecondaryNodeHashTableWithCursor(128);
              SoundCache.field_c = 0;
            }
            stackIn_15_0 = (var1.readUnsignedByte(16383) != 1) ? 0 : 1;
            var3_int = stackIn_15_0;
            var4_ref_String = var1.readString(0);
            if (var3_int != 0) {
              var1.readString(0);
            }
            var5_ref = AccountServiceResult.findIgnoredPlayerByName((byte) 125, var4_ref_String);
            var6_ref = var1.readString(0);
            var7_ref = CanvasInputAndProgressSupport.normalizeAccountName((CharSequence) ((Object) var4_ref_String), -11133);
            if (var7_ref == null) {
              var7_ref = var4_ref_String;
            }
            if (var5_ref == null) {
              var5_ref = AccountServiceResult.findIgnoredPlayerByName((byte) 124, var6_ref);
              if (var5_ref != null) {
                InheritableWidgetStyle.field_cb.put(var5_ref, (long)var7_ref.hashCode(), param0 ^ -182);
              }
            }
            if (var5_ref == null) {
              var5_ref = new SocialContactEntry();
              InheritableWidgetStyle.field_cb.put(var5_ref, (long)var7_ref.hashCode(), param0 ^ 240);
              fieldTemp$1 = SoundCache.field_c;
              SoundCache.field_c = SoundCache.field_c + 1;
              var5_ref.field_R = fieldTemp$1;
              KeyCodeAndFontSupport.field_d.addLast((byte) -111, var5_ref);
            }
            var5_ref.field_jb = var4_ref_String;
            return;
          }
          if (var2 != 1) {
            if (var2 == 2) {
              if (ChatMessageRecord.field_a == 1) {
                ChatMessageRecord.field_a = 2;
              }
              return;
            }
            if (3 == var2) {
              if (ChatMessageRecord.field_a == 2) {
                ChatMessageRecord.field_a = 1;
              }
              return;
            }
            if (var2 != 4) {
              WeightedObjectCache.reportClientError((Throwable) null, 0, "F1: " + SoundCache.formatInboundPacketDebug(77));
              GameKeyHandler.closeGameSocket((byte) 118);
              return;
            }
            ChatMessageRecord.field_a = 1;
            var3 = var1.readString(param0 ^ 128);
            BitPacketBuffer.field_q = ((String) (var3)).intern();
            var4 = var1.readUnsignedByte(16383);
            PcmOutputWorker.decodePackedChatFilters((byte) 100, var4);
            return;
          }
          if (LeaderboardPlayerName.field_d == null) {
            LeaderboardPlayerName.field_d = new SecondaryNodeHashTableWithCursor(128);
            PendingByteArrayWrite.field_o = 0;
          }
          var3Lifetime1 = var1.readString(0);
          if (((String) (var3Lifetime1)).equals("")) {
            var3Lifetime1 = null;
          }
          var4_ref_StringLifetime1 = var1.readString(0);
          var5 = var1.readString(0);
          var6 = QuickChatPhraseDefinition.findPrimaryContactByName(param0 - 218, var4_ref_StringLifetime1);
          if (var6 == null) {
            var6 = QuickChatPhraseDefinition.findPrimaryContactByName(param0 - 78, var5);
            if (var6 != null) {
              LeaderboardPlayerName.field_d.put(var6, (long)CanvasInputAndProgressSupport.normalizeAccountName((CharSequence) ((Object) var4_ref_StringLifetime1), -11133).hashCode(), param0 - 189);
            }
          }
          if (var6 == null) {
            var6 = new SocialContactEntry();
            LeaderboardPlayerName.field_d.put(var6, (long)CanvasInputAndProgressSupport.normalizeAccountName((CharSequence) ((Object) var4_ref_StringLifetime1), -11133).hashCode(), -105);
            fieldTemp$0 = PendingByteArrayWrite.field_o;
            PendingByteArrayWrite.field_o = PendingByteArrayWrite.field_o + 1;
            var6.field_R = fieldTemp$0;
            FullscreenAndProjectionSupport.field_d.addLast((byte) -97, var6);
          }
          if (var3Lifetime1 != null) {
            var3Lifetime1 = ((String) (var3Lifetime1)).intern();
          }
          var6.field_ib = (String) (var3Lifetime1);
          var6.field_jb = var4_ref_StringLifetime1;
          var6.unlink(-104);
          var7 = (SocialContactEntry) (FullscreenAndProjectionSupport.field_d.first(2));
          while (var7 != null) {
            if (PendingHighscoreSubmission.sortsAfterContact(true, var7, var6)) {
              var7 = (SocialContactEntry) (FullscreenAndProjectionSupport.field_d.next(10));
              if (var8 == 0) {
                continue;
              }
            }
            break;
          }
          if (var7 == null) {
            FullscreenAndProjectionSupport.field_d.addLast((byte) -106, var6);
            if (var8 == 0) {
              return;
            }
          }
          GameKeyHandler.insertNodeBefore(var7, var6, -126);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1_ref), "hh.B(" + param0 + ')');
        }
    }

    public final Object next() {
        Object var1 = null;
        Object stackIn_6_0 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var1 = this.field_d;
          if (var1 != this.field_a.sentinel) {
            this.field_d = ((DualLinkNode) (var1)).field_k;
            if (TrackController.field_F) {
              var1 = null;
              this.field_d = null;
            }
          } else {
            var1 = null;
            this.field_d = null;
          }
          this.field_c = (DualLinkNode) (var1);
          stackIn_6_0 = var1;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) (var1), "hh.next()");
        }
    }

    final static void showAccountRegistrationForm(byte param0) {
        RuntimeException runtimeException = null;
        String var1 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (!SavedRasterState.field_o) {
            throw new IllegalStateException();
          }
          if (null != GamePacketAndLoginState.field_a) {
            GamePacketAndLoginState.field_a.closeDialog(20252);
          }
          if (param0 <= 45) {
            return;
          }
          var1 = GameConnectionSetup.getCurrentAccountIdentifier(-119);
          LevelView.field_y = new LoginPanel(var1, (String) null, true, false, false);
          AlphaWidgetContainer.field_E.showDialog((byte) -120, GameApplet.field_g);
          GameApplet.field_g.replaceContent(LevelView.field_y, -82);
          GameApplet.field_g.finishResize(0);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) runtimeException), "hh.C(" + param0 + ')');
        }
    }

    SecondaryNodeDequeIterator(SecondaryNodeDeque param0) {
        RuntimeException runtimeException = null;
        RuntimeException stackIn_6_0 = null;
        StringBuilder stackIn_6_1 = null;
        String stackIn_7_2 = null;
        RuntimeException decompiledCaughtException = null;
        this.field_c = null;
        try {
          this.field_a = param0;
          this.field_d = this.field_a.sentinel.field_k;
          this.field_c = null;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          runtimeException = decompiledCaughtException;
          stackIn_6_0 = runtimeException;
          stackIn_6_1 = new StringBuilder().append("hh.<init>(");
          if (param0 == null) {
            stackIn_7_2 = "null";
          } else {
            stackIn_7_2 = "{...}";
          }
          throw LevelGrid.toClientException((Throwable) ((Object) stackIn_6_0), ((StringBuilder) (Object) stackIn_6_1).append(stackIn_7_2).append(')').toString());
        }
    }

    final static void beginReconnectFlow(int param0) {
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        try {
          if (LoginPanel.field_N == 10 ||
            !CrossMarkCheckboxRenderer.alwaysTrue(1)) {
            AccountServiceResult.restartLoginForRegistration(-27958);
            LoginPanel.field_N = 11;
          }
          GrowableIntArray.field_i = true;
          if (param0 != -28717) {
            SecondaryNodeDequeIterator.handleContactListPacket(-61);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw LevelGrid.toClientException((Throwable) ((Object) var1), "hh.A(" + param0 + ')');
        }
    }

    static {
        field_b = "Create a free account to start using this feature";
    }
}
