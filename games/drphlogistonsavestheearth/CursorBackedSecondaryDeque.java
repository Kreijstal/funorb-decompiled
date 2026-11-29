/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CursorBackedSecondaryDeque {
    static boolean field_d;
    private DualLinkNode field_g;
    private DualLinkNode field_a;
    static IntrusiveDeque field_c;
    static int field_f;
    static String field_e;
    static boolean field_b;

    final DualLinkNode removeFirst(int param0) {
        if (param0 != 5518) {
          return (DualLinkNode) null;
        }
        DualLinkNode var2 = this.field_g.secondaryNext;
        if (var2 == this.field_g) {
          return null;
        }
        var2.unlinkSecondary(64);
        return var2;
    }

    final static void drawOverlayMenuRows(int param0) {
        int var3 = 0;
        int stackIn_10_0 = 0;
        boolean stackIn_11_1 = false;
        NineSliceFrame stackIn_15_0 = null;
        RuntimeException decompiledCaughtException = null;
        int var1_int = 0;
        RuntimeException var1 = null;
        int var2 = 0;
        int var4 = 0;
        int var5 = 0;
        String var6 = null;
        int var7 = 0;
        int var8 = 0;
        NineSliceFrame var9 = null;
        int var10 = 0;
        var10 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        try {
          var1_int = HyperlinkPainter.field_e - SocialContact.field_rb;
          SocialContact.field_rb = ProgressMessageDialog.field_wb - (var1_int >> 1);
          DirectByteStorage.field_i = -(ActorParticleTrail.field_a >> 1) + StrongCacheEntry.field_B;
          HyperlinkPainter.field_e = var1_int + SocialContact.field_rb;
          var2 = DirectByteStorage.field_i;
          for (var3 = param0; var3 < EmailAddressValidator.field_e.length; var3++) {
            var4 = TextValidationStatus.field_c[var3];
            if (0 > var4) {
              var5 = HighscoreSubmissionRequest.field_r;
            } else {
              if (ProgressMessageDialog.field_tb.field_f != var4) {
                var5 = LabeledWidgetContainer.field_M;
              } else {
                var5 = ClientConnectionPhase.field_g;
              }
            }
            var6 = EmailAddressValidator.field_e[var3];
            stackIn_10_0 = 12286;
            stackIn_11_1 = !(var4 < 0);
            var7 = SocketConnector.measureMenuTextWidth(stackIn_10_0, stackIn_11_1, var6);
            var8 = -(var7 >> 1) + ProgressMessageDialog.field_wb;
            if (var4 >= 0) {
              if (var4 == ProgressMessageDialog.field_tb.field_f) {
                stackIn_15_0 = EmailAddressValidator.field_c;
              } else {
                stackIn_15_0 = SocketConnector.field_i;
              }
              var9 = stackIn_15_0;
              var2 = var2 + SpriteGeometry.field_F;
              if (var9 != null) {
                var9.drawFrame((EmailDomainValidator.field_b << 1) + DisplayNameSupport.field_a, var8 - MembershipBenefitsState.field_c, var7 + (MembershipBenefitsState.field_c << 1), var2, param0 + 7453);
              }
              var2 = var2 + EmailDomainValidator.field_b;
            }
            if (0 <= var4) {
              GameClientShell.field_o.drawString(var6, var8, FullscreenStatusDialog.field_kb + var2, var5, -1);
              var2 = var2 + (DisplayNameSupport.field_a + (SpriteGeometry.field_F + EmailDomainValidator.field_b));
            } else {
              ModalDialogHost.field_H.drawString(var6, var8, var2 + DialogTransitionPhase.field_b, var5, -1);
              var2 = var2 + LoginPanel.field_R;
            }
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) var1), "hl.A(" + param0 + ')');
        }
    }

    final static void writeScoreSubmissionPacket(AchievementSubmission param0, int param1, int param2) {
        BitPacketBuffer var6 = null;
        int var4 = 0;
        try {
          var6 = WhirlpoolHasher.field_p;
          var6.writeCipheredByte(param2, -18392);
          var6.position = var6.position + 1;
          var4 = var6.position;
          var6.writeByte(1, (byte) -108);
          var6.writeByte(param0.field_m, (byte) -98);
          var6.writeByte(param0.field_l, (byte) -95);
          var6.writeInt(param0.field_o, (byte) -42);
          int var5 = 27 % ((40 - param1) / 62);
          var6.writeInt(param0.field_p, (byte) 126);
          var6.writeInt(param0.field_n, (byte) 123);
          var6.writeInt(param0.field_h, (byte) -115);
          var6.appendCrc32(var4, (byte) 48);
          var6.backpatchByteLength(var6.position - var4, (byte) 87);
        } catch (RuntimeException runtimeException) {
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) runtimeException), "hl.I(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final int size(int param0) {
        int var4 = DrPhlogistonSavesTheEarth.field_D ? 1 : 0;
        int var2 = 0;
        DualLinkNode var3 = this.field_g.secondaryNext;
        while (var3 != this.field_g) {
          var2++;
          var3 = var3.secondaryNext;
        }
        if (param0 != 1423132065) {
          this.size(-11);
        }
        return var2;
    }

    final DualLinkNode nextForward(int param0) {
        DualLinkNode var2 = this.field_a;
        if (var2 == this.field_g) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.secondaryNext;
        int var3 = -60 / ((-21 - param0) / 62);
        return var2;
    }

    final void addLast(DualLinkNode param0, int param1) {
        RuntimeException stackIn_7_0 = null;
        StringBuilder stackIn_7_1 = null;
        String stackIn_8_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var3 = null;
        try {
          if (param0.secondaryPrevious != null) {
            param0.unlinkSecondary(64);
          }
          param0.secondaryPrevious = this.field_g.secondaryPrevious;
          param0.secondaryNext = this.field_g;
          param0.secondaryPrevious.secondaryNext = param0;
          param0.secondaryNext.secondaryPrevious = param0;
          if (param1 != 0) {
            field_b = true;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3 = decompiledCaughtException;
          stackIn_7_0 = var3;
          stackIn_7_1 = new StringBuilder().append("hl.B(");
          if (param0 == null) {
            stackIn_8_2 = "null";
          } else {
            stackIn_8_2 = "{...}";
          }
          throw TextButtonPainter.wrapClientException((Throwable) ((Object) stackIn_7_0), ((StringBuilder) (Object) stackIn_7_1).append(stackIn_8_2).append(',').append(param1).append(')').toString());
        }
    }

    public CursorBackedSecondaryDeque() {
        this.field_g = new DualLinkNode();
        this.field_g.secondaryNext = this.field_g;
        this.field_g.secondaryPrevious = this.field_g;
    }

    public static void clearDequeSharedReferences(int param0) {
        field_c = null;
        if (param0 < 90) {
          CursorBackedSecondaryDeque.drawOverlayMenuRows(-21);
        }
        field_e = null;
    }

    final DualLinkNode beginForward(boolean param0) {
        DualLinkNode var2 = this.field_g.secondaryNext;
        if (!param0) {
          field_c = (IntrusiveDeque) null;
        }
        if (this.field_g == var2) {
          this.field_a = null;
          return null;
        }
        this.field_a = var2.secondaryNext;
        return var2;
    }

    final static int pollAccountDialogAction(int param0, boolean param1, int param2, int param3) {
        if (param2 != -1980693983) {
          return 114;
        }
        return AccountAndArchiveServices.pollAccountDialogAction(-1);
    }

    static {
        field_d = false;
        field_c = new IntrusiveDeque();
        field_e = "Loading levels";
        field_b = false;
    }
}
