/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

abstract class NetworkGameClient extends GameApplet {
    static String field_q;
    private int field_C;
    static int[] field_A;
    private int field_y;
    private boolean field_n;
    static int[][] field_s;
    private int field_r;
    private int field_v;
    static String field_p;
    private boolean field_o;
    String field_x;
    private boolean field_B;
    static boolean field_t;
    private long field_w;
    private int field_m;
    static boolean field_u;
    private int field_z;

    private final void enablePacketHandler(int param0) {
        AccountRequestState.field_c[param0] = true;
    }

    private final void enablePacketOne(int param0) {
        AccountRequestState.field_c[1] = true;
        if (param0 != -13072) {
          this.field_x = (String) null;
        }
    }

    final void updateLoginFlow(boolean param0) {
        int discarded$6 = 0;
        int discarded$7 = 0;
        int var3;
        boolean stackIn_4_1 = false;
        var3 = SolKnight.field_L ? 1 : 0;
        if (!LoginPanel.h(42)) {
          if (RichTextWidget.field_R >= 10) {
            if (!PasswordValidator.h(250)) {
              Asteroid.c(-27347);
            } else {
              if (0 == fj.field_i) {
                discarded$6 = this.processAccountUiActions(false, false, 121);
              } else {
                ta.a((byte) 119, AgeValidator.field_n);
              }
            }
          }
        } else {
          stackIn_4_1 = (dj.field_k != null);
          discarded$7 = this.processAccountUiActions(stackIn_4_1, false, 106);
        }
        if (!param0) {
          this.enableDefaultPacketHandlers(false, false);
        }
    }

    private final void readAppletParameters(int param0, int param1, int param2, int param3, String param4) {
        boolean stackIn_8_1 = false;
        RuntimeException stackIn_27_0 = null;
        StringBuilder stackIn_27_1 = null;
        String stackIn_28_2 = null;
        Throwable decompiledCaughtException = null;
        Exception var6 = null;
        RuntimeException var6_ref = null;
        String var7 = null;
        String var8 = null;
        String var9 = null;
        String var10 = null;
        String var11 = null;
        try {
          try {
            if (!this.allowAppletStartup(76)) {
              return;
            }
            this.field_x = this.getCodeBase().getHost();
            var11 = this.field_x.toLowerCase();
            stackIn_8_1 = (var11.equals("jagex.com")) || (var11.endsWith(".jagex.com"));
            this.field_o = stackIn_8_1;
            this.field_y = Integer.parseInt(this.getParameter("gameport1"));
            this.field_m = Integer.parseInt(this.getParameter("gameport2"));
            var7 = this.getParameter("servernum");
            if (var7 != null) {
              this.field_z = Integer.parseInt(var7);
            }
            this.field_C = Integer.parseInt(this.getParameter("gamecrc"));
            this.field_w = Long.parseLong(this.getParameter("instanceid"));
            this.field_n = this.getParameter("member").equals("yes");
            var8 = this.getParameter("lang");
            if (var8 != null) {
              this.field_v = Integer.parseInt(var8);
            }
            if (this.field_v >= 5) {
              this.field_v = 0;
            }
            var9 = this.getParameter("affid");
            if (var9 != null) {
              this.field_r = Integer.parseInt(var9);
            }
            ml.field_g = Boolean.valueOf(this.getParameter("simplemode")).booleanValue();
            this.startApplet((byte) 80, param4, param1, 32, param0, param2, this.field_C);
            if (param3 != -14) {
              this.readSessionCookieUpdate(107);
            }
          } catch (java.lang.Exception decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (Exception) (Object) decompiledCaughtException;
            var10 = (String) null;
            hi.a((Throwable) ((Object) var6), (String) null, 1);
            this.showErrorPage("crash", param3 ^ 13);
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter1) {
          decompiledCaughtException = decompiledCaughtParameter1;
          var6_ref = (RuntimeException) (Object) decompiledCaughtException;
          stackIn_27_0 = var6_ref;
          stackIn_27_1 = new StringBuilder().append("ab.IA(").append(param0).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(',');
          if (param4 == null) {
            stackIn_28_2 = "null";
          } else {
            stackIn_28_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_27_0), ((StringBuilder) (Object) stackIn_27_1).append(stackIn_28_2).append(')').toString());
        }
    }

    final static Archive a(int param0, int param1, int param2, boolean param3, boolean param4, boolean param5) {
        try {
          Object var6 = null;
          Object var7 = null;
          CachedArchiveSource var8 = null;
          Archive stackIn_16_0 = null;
          Throwable decompiledCaughtException = null;
          try {
            var6 = null;
            var7 = null;
            if (null != NodeHashTableIterator.field_a.field_c) {
              hc.field_c = new BufferedCacheFile(NodeHashTableIterator.field_a.field_c, 5200, 0);
              NodeHashTableIterator.field_a.field_c = null;
              var6 = new SectorCacheStore(255, hc.field_c, new BufferedCacheFile(NodeHashTableIterator.field_a.field_s, 12000, 0), 2097152);
            }
            if (hc.field_c != null) {
              if (null == tk.field_p) {
                tk.field_p = new BufferedCacheFile[NodeHashTableIterator.field_a.field_v.length];
              }
              if (tk.field_p[param1] == null) {
                tk.field_p[param1] = new BufferedCacheFile(NodeHashTableIterator.field_a.field_v[param1], 12000, 0);
                NodeHashTableIterator.field_a.field_v[param1] = null;
              }
              var7 = new SectorCacheStore(param1, hc.field_c, tk.field_p[param1], 2097152);
            }
            var8 = d.field_b.getOrCreateArchiveSource(-65, (SectorCacheStore) (var7), param3, (SectorCacheStore) (var6), param1);
            if (param5) {
              var8.prefetchAllGroups((byte) 0);
            }
            if (param0 != 2097152) {
              field_A = (int[]) null;
            }
            stackIn_16_0 = new Archive(var8, param4, param2);
            return stackIn_16_0;
          } catch (java.io.IOException decompiledCaughtParameter0) {
            decompiledCaughtException = decompiledCaughtParameter0;
            var6 = (IOException) (Object) decompiledCaughtException;
            throw new RuntimeException(((IOException) (var6)).toString());
          }
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    final int reconnectAndResendRequests(int param0) {
        if (param0 != 0) {
          return -59;
        }
        int var2 = this.attemptReconnect(-1);
        if (var2 == 0 ||
          var2 == 1) {
          if (AccountRequestState.field_c[1]) {
            gh.a(2, 9543);
          }
          if (AccountRequestState.field_c[2]) {
            FullscreenFocusCanvas.a(3, (byte) -100);
          }
          if (AccountRequestState.field_c[3]) {
            hi.a(4, -5887);
          }
          if (AccountRequestState.field_c[4]) {
            SecondaryNodeDeque.a(5, 18897);
          }
          if (AccountRequestState.field_c[5]) {
            ProgressMessageDialog.a((byte) -77, 6);
          }
          if (AccountRequestState.field_c[6]) {
            SpriteState.b(36951, 7);
          }
          if (AccountRequestState.field_c[8]) {
            ff.a((byte) -89);
          }
        }
        return var2;
    }

    final void dispatchCommonPacket(boolean param0) {
        int stackIn_32_0 = 0;
        boolean stackIn_33_1 = false;
        int var2;
        hf var3;
        int var4;
        var4 = SolKnight.field_L ? 1 : 0;
        var2 = ob.field_h;
        if (64 > var2 &&
          AccountRequestState.field_c[var2]) {
          if (var2 == 0) {
            return;
          }
          regionExit1: {
            switch (var2) {
              case 3:
                SpriteState.f(0);
                break;
              case 4:
                ImageProducerRasterBuffer.c(1811357826);
                break;
              case 6:
                td.a(-126);
                break;
              case 8:
                DefaultTextWidgetRenderer.a(wh.field_c, AlphaWidgetContainer.field_N, (byte) -110, AlphaWidgetContainer.field_O);
                break;
              case 16:
                WidgetContainer.a(-106);
                break;
              default:
                if (var2 != 11 &&
                  12 != var2) {
                  switch (var2) {
                    case 13:
                      TextHotspotBounds.d(117);
                      break regionExit1;
                    case 17:
                      this.l(-73);
                      break regionExit1;
                    case 18:
                      u.a(2);
                      break regionExit1;
                    default:
                      hi.a((Throwable) null, "MGS1: " + oc.a(false), 1);
                      je.a(false);
                      break regionExit1;
                  }
                }
                stackIn_32_0 = 112;
                stackIn_33_1 = (12 == var2);
                var3 = vd.a(stackIn_32_0, stackIn_33_1);
                al.a((byte) -70, var3);
                break;
              case 7:
                this.readSessionCookieUpdate(31156);
                break;
              case 5:
                dd.a(true);
                break;
              case 2:
                pg.c((byte) -117);
                break;
              case 1:
                TextLineMetrics.b(873698625);
                break;
            }
          }
          if (!param0) {
            field_A = (int[]) null;
          }
          return;
        }
        hi.a((Throwable) null, "MGS2: " + oc.a(false), 1);
        je.a(!param0);
    }

    final static String a(Archive param0, String param1, String param2, String param3, boolean param4) {
        RuntimeException var5 = null;
        String stackIn_2_0 = null;
        String stackIn_6_0 = null;
        String stackIn_8_0 = null;
        RuntimeException stackIn_11_0 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        StringBuilder stackIn_17_1 = null;
        String stackIn_18_2 = null;
        StringBuilder stackIn_20_1 = null;
        String stackIn_21_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param4) {
            stackIn_2_0 = (String) null;
            return stackIn_2_0;
          }
          if (!param0.ensureIndexLoaded((byte) -121)) {
            stackIn_6_0 = (String) (param2);
            return stackIn_6_0;
          }
          stackIn_8_0 = param1 + " - " + param0.getGroupLoadPercentByName(-1, param3) + "%";
          return stackIn_8_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_11_0 = var5;
          stackIn_11_1 = new StringBuilder().append("ab.MA(");
          if (param0 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param1 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          stackIn_17_1 = ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',');
          if (param2 == null) {
            stackIn_18_2 = "null";
          } else {
            stackIn_18_2 = "{...}";
          }
          stackIn_20_1 = ((StringBuilder) (Object) stackIn_17_1).append(stackIn_18_2).append(',');
          if (param3 == null) {
            stackIn_21_2 = "null";
          } else {
            stackIn_21_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_11_0), ((StringBuilder) (Object) stackIn_20_1).append(stackIn_21_2).append(',').append(param4).append(')').toString());
        }
    }

    private final int processAccountUiActions(boolean param0, boolean param1, int param2) {
        try {
          Throwable decompiledCaughtException = null;
          int var4 = 0;
          int var5_int = 0;
          Exception var5 = null;
          String var7 = null;
          int var8 = 0;
          String var9 = null;
          String var10 = null;
          Boolean var11 = null;
          PacketBuffer var12 = null;
          int var5_intLifetime1;
          int var5_intLifetime2;
          var8 = SolKnight.field_L ? 1 : 0;
          var4 = GuestPlayConfirmationForm.a(vd.field_b, AgeValidator.field_n, false, param0);
          if (var4 == 0) {
            throw new IllegalStateException();
          }
          if (var4 == 1) {
            var5_int = SingleChildWidgetContainer.a(NameSuggestionsPanel.h(0), ih.a(true), -120);
            if (var5_int != -1) {
              fb.a(12239, LabeledWidgetContainer.field_O, var5_int, DiskArchiveRequest.field_v);
              LabeledWidgetContainer.field_O = null;
              DiskArchiveRequest.field_v = null;
            }
            var11 = sf.d(-123);
            if (var11 != null) {
              qc.a(var11.booleanValue(), -128);
            }
          }
          if (2 == var4) {
            var5_intLifetime1 = ViewportSizingController.pollAccountCreation(WhirlpoolHasher.a((byte) 84), 140, rg.a(0), ta.a((byte) -23), this.field_r, RandomAccessCacheFile.b(-1), lc.b(false));
            if (-1 != var5_intLifetime1) {
              ff.a(var5_intLifetime1, -114, LabeledWidgetContainer.field_O, DiskArchiveRequest.field_v);
              LabeledWidgetContainer.field_O = null;
              DiskArchiveRequest.field_v = null;
            }
          }
          if (var4 == 3) {
            if (bf.field_e != -1 &&
              bf.field_e != 0) {
              bf.field_e = -1;
              ti.a((byte) -126);
            }
            if (!param1) {
              var5_intLifetime2 = MusicPatch.a(rg.a(0), this.field_r, false, this.field_o, WhirlpoolHasher.a((byte) 84), 0);
              if (-1 != var5_intLifetime2) {
                if (0 != var5_intLifetime2) {
                  dd.a((byte) 83, DiskArchiveRequest.field_v, var5_intLifetime2);
                  DiskArchiveRequest.field_v = null;
                } else {
                  d.field_c = ValidationStatusIcon.field_P;
                  MidiNoteMask.f(0);
                  MusicPatchPcmStream.field_l = false;
                  fj.field_i = 10;
                }
              }
            } else {
              MidiNoteMask.field_i = false;
            }
          }
          if (var4 == 4) {
            if (!AgeValidator.field_m) {
              fj.field_i = 10;
              MusicPatchPcmStream.field_l = true;
            } else {
              gd.a(-1, ia.g(84));
            }
          }
          if (var4 == 5) {
            he.openQuitPage(-1, ia.g(-16));
          }
          if (6 == var4 &&
            kk.field_c) {
            fj.field_i = 10;
          }
          if (var4 == 7) {
            pl.openServerListPage(ia.g(-41), -15071);
          }
          if (var4 == 8) {
            gd.a(-1, ia.g(-48));
          }
          if (var4 == 9) {
            WidgetContainer.openSupportPage(ia.g(-92), -1);
          }
          if (var4 == 10) {
            id.field_c.writeCipheredByte(17, -2147483648);
          }
          if (param2 <= 69) {
            return 57;
          }
          if (11 == var4) {
            di.reloadAppletPage(ia.g(-84), 63);
          }
          if (var4 == 12) {
            RichTextWidget.a(ia.g(-20), 117, AlphaWidgetContainer.d((byte) 18));
          }
          if (var4 == 13) {
            try {
              if (null == wi.field_j) {
                wi.field_j = new AsyncUrlDownload(wh.field_c, new java.net.URL(this.getCodeBase(), "countrylist.ws"), 5000);
              }
              if (wi.field_j.pollDownloadCompletion((byte) -106)) {
                var12 = wi.field_j.getDownloadedResponse(true);
                if (var12 != null) {
                  var7 = vd.decodeCp1252String(var12.payload, 0, var12.position, 160);
                  GameApplet.a(var7, false);
                } else {
                  var9 = (String) null;
                  GameApplet.a((String) null, false);
                }
                wi.field_j = null;
              }
            } catch (java.lang.Exception decompiledCaughtParameter0) {
              decompiledCaughtException = decompiledCaughtParameter0;
              var5 = (Exception) (Object) decompiledCaughtException;
              hi.a((Throwable) ((Object) var5), "S1", 1);
              var10 = (String) null;
              GameApplet.a((String) null, false);
              wi.field_j = null;
            }
          }
          if (15 == var4) {
            fj.field_i = 10;
          }
          if (var4 == 16) {
            return 1;
          }
          if (var4 != 17) {
            return 0;
          }
          return 2;
        } catch (RuntimeException | Error decompiledUncheckedException) {
          throw decompiledUncheckedException;
        } catch (Throwable decompiledCheckedException) {
          throw new RuntimeException(decompiledCheckedException);
        }
    }

    public static void clearStaticReferences(byte param0) {
        field_q = null;
        if (param0 >= -7) {
          return;
        }
        field_p = null;
        field_A = null;
        field_s = (int[][]) null;
    }

    final void initializeFramework(int param0, boolean param1, int param2, int param3, boolean param4, int param5, int param6, int param7) {
        java.awt.Frame var10 = new java.awt.Frame("Jagex");
        var10.pack();
        var10.dispose();
        this.setBackground(java.awt.Color.black);
        vd.field_b = this.field_v;
        aa.a((byte) 30, vd.field_b);
        ff.a(this.field_z, wh.field_c, param1, (byte) 110, this.field_C, this.field_m, this.field_y, 5000, this.field_x, this.field_n, param5, 5000, vd.field_b, this.field_w);
        ArchiveRequest.a(-11400, this.field_C, this.field_y, wh.field_c, this.field_m, this.field_z, param5, vd.field_b, this.field_x);
        Archive.initializePunctuationKeyMappings(0);
        ah.field_d = ResizableModalDialog.createMouseWheelInput(0);
        DropTargetWidgetContainer.a((byte) -63, EmailFormatValidator.field_q);
        if (!param4) {
          this.field_m = -97;
        }
        AccountRequestState.field_g = param2;
        og.field_c = param7;
        vd.field_c = param0;
        aj.field_u = param6;
        bl.field_k = param3;
        this.initializePacketLengths((byte) 119);
        id.a(-114);
    }

    private final void enablePacketFour(byte param0) {
        AccountRequestState.field_c[4] = true;
        if (param0 < 6) {
          this.reconnectAndResendRequests(122);
        }
    }

    final void startWithDefaultSize(String param0, int param1, int param2) {
        try {
          this.readAppletParameters(param1, 640, 480, -14, param0);
          if (param2 != 8) {
            this.enablePacketOne(-48);
          }
        } catch (RuntimeException runtimeException) {
          throw MusicPatch.wrapClientException((Throwable) ((Object) runtimeException), "ab.NA(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    final void a(byte param0, boolean param1, boolean param2, boolean param3, boolean param4) {
        this.enableDefaultPacketHandlers(false, false);
        if (param4) {
          this.enablePacketOne(-13072);
        }
        if (param0 != -38) {
          this.field_n = true;
        }
        if (param1) {
          this.enablePacketTwo(false);
        }
        if (param3) {
          this.enablePacketFour((byte) 124);
        }
        if (param2) {
          this.enablePacketHandler(param0 ^ -33);
        }
    }

    private final void enableDefaultPacketHandlers(boolean param0, boolean param1) {
        AccountRequestState.field_c[8] = param1;
        AccountRequestState.field_c[7] = true;
        if (param0) {
          return;
        }
        AccountRequestState.field_c[18] = true;
        AccountRequestState.field_c[17] = true;
        AccountRequestState.field_c[16] = true;
        AccountRequestState.field_c[3] = true;
        AccountRequestState.field_c[0] = true;
    }

    private final void initializePacketLengths(byte param0) {
        AccountRequestState.field_b[18] = 1;
        AccountRequestState.field_b[3] = -1;
        AccountRequestState.field_b[16] = -1;
        AccountRequestState.field_b[5] = -1;
        AccountRequestState.field_b[11] = -1;
        AccountRequestState.field_b[7] = -1;
        AccountRequestState.field_b[4] = -1;
        AccountRequestState.field_b[2] = -2;
        AccountRequestState.field_b[9] = -1;
        AccountRequestState.field_b[1] = 16;
        AccountRequestState.field_b[6] = -2;
        AccountRequestState.field_b[13] = -1;
        if (param0 < 64) {
          return;
        }
        AccountRequestState.field_b[10] = -1;
        AccountRequestState.field_b[17] = -1;
        AccountRequestState.field_b[8] = -2;
        AccountRequestState.field_b[12] = -1;
    }

    private final void readSessionCookieUpdate(int param0) {
        if (param0 != 31156) {
          this.enablePacketOne(80);
        }
        String var2 = bk.a(0);
        MusicPatchEnvelope.writeAppletSessionCookie(ia.g(-22), var2, -3603);
    }

    final int pollAccountUiActions(boolean param0, boolean param1) {
        if (param0) {
          return 74;
        }
        return this.processAccountUiActions(param1, true, 120);
    }

    private final void enablePacketTwo(boolean param0) {
        if (param0) {
          return;
        }
        AccountRequestState.field_c[2] = true;
    }

    final void serviceFramework(int param0, boolean param1) {
        int stackIn_23_0 = 0;
        boolean stackIn_101_0 = false;
        int stackIn_103_1 = 0;
        boolean stackIn_104_2 = false;
        int stackIn_138_0 = 0;
        int var3;
        java.awt.Dimension var4;
        int var5;
        java.awt.Container var6;
        int var3Lifetime1;
        int var3Lifetime2;
        var5 = SolKnight.field_L ? 1 : 0;
        if (null != MusicPatch.field_l) {
          if (null == dj.field_k) {
            var6 = GameKeyHandler.a((byte) 60);
            var4 = var6.getSize();
            MusicPatch.field_l.setRequestedSize(var4.height, var4.width, param0 ^ 25192);
          }
          MusicPatch.field_l.updateViewport(param0 ^ -3);
        }
        MidiPcmStream.f(-11214);
        jh.b(param0 ^ -405);
        if (!bl.a((byte) -81) &&
          11 != fj.field_i) {
          DialogMessagePane.e(false);
        }
        if (null != ah.field_d) {
          AgeValidator.field_n = ah.field_d.pollRotation(9408);
        }
        if (DebouncedFieldValidator.c((byte) -63)) {
          var3 = 1200 * l.a((byte) 99);
          if (this.field_B ||
            !(var3 >= DelegatingCanvas.b(param0 ^ -3)) &&
            !(de.a(-122) <= var3)) {
            this.field_B = false;
            je.a(false);
            sf.b(false);
            dd.a((byte) 27, MatchingFieldValidator.field_k, 2);
            ValidationStatusWidget.d(true);
            MidiNoteMask.field_i = true;
            RichTextWidget.field_I = 15000L + je.correctedCurrentTimeMillis(1);
          }
        }
        if (bf.field_e == -1 ||
          bf.field_e == 0) {
          stackIn_23_0 = (bf.field_e != -1) ? 0 : 1;
          var3Lifetime1 = stackIn_23_0;
          bf.field_e = LabeledWidgetContainer.a((byte) 107);
          if (var3Lifetime1 != 0 &&
            0 == bf.field_e &&
            11 == fj.field_i &&
            !qc.a(param0 + 37)) {
            MidiNoteMask.f(0);
          }
          if (bf.field_e != -1 &&
            bf.field_e != 0) {
            RichTextWidget.field_I = 15000L + je.correctedCurrentTimeMillis(1);
          }
        }
        if (bf.field_e != -1 &&
          bf.field_e != 0) {
          if (RichTextWidget.field_R < 10) {
            if (bf.field_e == 3) {
              this.showErrorPage("js5crc", -1);
            } else {
              if (bf.field_e == 4) {
                this.showErrorPage("js5io", param0 ^ 2);
              } else {
                if (bf.field_e == 2) {
                  this.showErrorPage("js5connect_full", -1);
                } else {
                  if (bf.field_e != 5) {
                    this.showErrorPage("js5connect", -1);
                  } else {
                    this.showErrorPage("outofdate", -1);
                  }
                }
              }
            }
          } else {
            if (10 <= fj.field_i) {
              sf.b(false);
              if (bf.field_e != 3) {
                if (bf.field_e != 4) {
                  if (bf.field_e != 2) {
                    if (5 == bf.field_e) {
                      dd.a((byte) -115, SecondaryNodeDequeIterator.field_c, 5);
                    } else {
                      dd.a((byte) 57, cd.field_c, 256);
                    }
                  } else {
                    dd.a((byte) 51, eb.field_c, 256);
                  }
                } else {
                  dd.a((byte) 89, MatchingFieldValidator.field_m, 256);
                }
              } else {
                dd.a((byte) 115, bl.field_m, 256);
              }
              MidiNoteMask.field_i = true;
            }
          }
        }
        if ((bf.field_e != -1 &&
          0 != bf.field_e ||
          qc.a(34)) &&
          RichTextWidget.field_I <= je.correctedCurrentTimeMillis(1)) {
          MidiNoteMask.field_i = false;
          if (bf.field_e != -1 &&
            bf.field_e != 0) {
            bf.field_e = -1;
            ti.a((byte) 77);
          }
        }
        if (bf.field_e == 0 &&
          !qc.a(34)) {
          ib.field_o = false;
        }
        if (RichTextWidget.field_R == 0 &&
          tk.c(false)) {
          RichTextWidget.field_R = 1;
        }
        if (RichTextWidget.field_R == 1) {
          if (vd.field_b != 0) {
            DefaultTextWidgetRenderer.field_c = IsaacRandom.a(og.field_c, 82);
          }
          MusicPatchPcmStream.field_o = InteractiveWidget.a(vd.field_c, (byte) -30, 1, false, true);
          DelegatingCanvas.field_c = InteractiveWidget.a(AccountRequestState.field_g, (byte) -126, 1, false, true);
          AccountCreationResultPanel.field_ub = InteractiveWidget.a(aj.field_u, (byte) 52, 1, false, true);
          pl.field_d = MusicPatchPcmStream.field_o;
          ai.field_b = DelegatingCanvas.field_c;
          RichTextWidget.field_R = 2;
        }
        if (RichTextWidget.field_R == 2) {
          if (DefaultTextWidgetRenderer.field_c != null &&
            DefaultTextWidgetRenderer.field_c.ensureIndexLoaded((byte) -121)) {
            if (!DefaultTextWidgetRenderer.field_c.hasGroupName(param0 - 95, "")) {
              DefaultTextWidgetRenderer.field_c = null;
            } else {
              if (DefaultTextWidgetRenderer.field_c.tryLoadGroupByName(2, "")) {
                DialogMessagePane.loadSharedInterfaceText(26708, DefaultTextWidgetRenderer.field_c);
                DefaultTextWidgetRenderer.field_c = null;
                mh.a(8192);
              }
            }
          }
          if (null == DefaultTextWidgetRenderer.field_c) {
            RichTextWidget.field_R = 3;
          }
        }
        if (3 == RichTextWidget.field_R &&
          InteractiveWidget.areStartupUiAssetsReady(DelegatingCanvas.field_c, -16925, MusicPatchPcmStream.field_o, AccountCreationResultPanel.field_ub) &&
          td.a(-3, AccountCreationResultPanel.field_ub)) {
          ProxyAuthenticationRequiredException.b(32);
          GzipDecompressor.a(-15617);
          pe.field_m = AlphaWidgetContainer.field_J;
          kk.field_c = false;
          d.a(DelegatingCanvas.field_c, AgeValidator.field_m, (byte) -110, AccountCreationResultPanel.field_ub, MusicPatchPcmStream.field_o);
          if (bl.field_p ||
            null != StandardContentDialog.field_hb) {
            stackIn_101_0 = !(bl.field_p);
            stackIn_103_1 = param0 + 17075;
            stackIn_104_2 = !(bl.field_p);
            hf.a(stackIn_101_0, stackIn_103_1, stackIn_104_2, StandardContentDialog.field_hb);
          }
          if (ml.field_g) {
            ProxySocketConnector.f(4);
          }
          if (ce.field_c == null) {
            ce.field_c = rh.a(0);
            GameKeyHandler.field_c = AccountCreationResultPanel.i((byte) 123);
          }
          IsaacRandom.a(AccountCreationResultPanel.field_ub, GameKeyHandler.field_c, param0 ^ -4, ce.field_c);
          DelegatingCanvas.field_c = null;
          AccountCreationResultPanel.field_ub = null;
          MusicPatchPcmStream.field_o = null;
          de.a((java.applet.Applet) (this), param0 + 3);
          mh.a(8192);
          RichTextWidget.field_R = 10;
        }
        if (param0 != -3) {
          this.field_z = 90;
        }
        if (10 == RichTextWidget.field_R) {
          if (vd.field_b != 0) {
            wc.field_b = IsaacRandom.a(bl.field_k, 117);
          }
          RichTextWidget.field_R = 11;
        }
        boolean decompiledFrameRemainder0 = true;
        if (RichTextWidget.field_R == 11) {
          if (null != wc.field_b && (!wc.field_b.ensureIndexLoaded((byte) -121) ||
            !wc.field_b.tryLoadAllGroups(true))) {
            TextFieldValidator.a((byte) 102, ClientException.a(uf.field_r, wa.field_a, wc.field_b, (byte) -94), 0.0f);
            decompiledFrameRemainder0 = false;
          }
          else {
            RasterBuffer.field_c = true;
            RichTextWidget.field_R = 12;
          }
        }
        if (12 == RichTextWidget.field_R &&
          !RasterBuffer.field_c) {
          RichTextWidget.field_R = 13;
        }
        if (RichTextWidget.field_R == 13) {
          var3Lifetime2 = 1;
          if (null != FullscreenNoticeType.field_a) {
            stackIn_138_0 = (!FullscreenNoticeType.field_a.a((byte) 125)) ? 0 : 1;
            var3Lifetime2 = stackIn_138_0;
            TextFieldValidator.a((byte) 102, FullscreenNoticeType.field_a.field_a, FullscreenNoticeType.field_a.field_c);
          }
          if (var3Lifetime2 != 0) {
            RichTextWidget.field_R = 20;
          }
        }
        if (!param1 &&
          BitPacketBuffer.field_p) {
          IntrusiveDeque.a((byte) 86, EmailFormatValidator.field_q);
          this.a(true);
          DropTargetWidgetContainer.a((byte) -69, EmailFormatValidator.field_q);
        }
        if (AccountRequestState.field_c[8]) {
          ArchiveSource.b(param0 + 11);
        }
    }

    final static uh a(BitPacketBuffer param0, int param1) {
        int var7 = 0;
        uh stackIn_5_0 = null;
        uh stackIn_25_0 = null;
        RuntimeException stackIn_28_0 = null;
        StringBuilder stackIn_28_1 = null;
        String stackIn_29_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        uh var5 = null;
        int var6 = 0;
        int var8 = 0;
        var8 = SolKnight.field_L ? 1 : 0;
        try {
          var2_int = param0.readBits((byte) 48, 8);
          if (var2_int > 0) {
            throw new IllegalStateException("" + var2_int);
          }
          if (param1 != -14945) {
            stackIn_5_0 = (uh) null;
            return stackIn_5_0;
          }
          var3 = wa.a(param0, (byte) -119) ? 1 : 0;
          var4 = wa.a(param0, (byte) -114) ? 1 : 0;
          var5 = new uh();
          var5.field_y = (short)param0.readBits((byte) 48, 16);
          var5.field_n = InteractiveWidget.a(param1 ^ 14944, param0, 16, var5.field_n);
          var5.field_q = InteractiveWidget.a(-1, param0, 16, var5.field_q);
          var5.field_z = InteractiveWidget.a(-1, param0, 16, var5.field_z);
          var5.field_F = (short)param0.readBits((byte) 48, 16);
          var5.field_K = InteractiveWidget.a(-1, param0, 16, var5.field_K);
          var5.field_o = InteractiveWidget.a(-1, param0, 16, var5.field_o);
          var5.field_w = InteractiveWidget.a(-1, param0, 16, var5.field_w);
          if (var3 != 0) {
            var5.field_b = (short)param0.readBits((byte) 48, 16);
            var5.field_B = InteractiveWidget.a(-1, param0, 16, var5.field_B);
            var5.field_v = InteractiveWidget.a(-1, param0, 16, var5.field_v);
            var5.field_J = InteractiveWidget.a(-1, param0, 16, var5.field_J);
            var5.field_D = InteractiveWidget.a(param1 + 14944, param0, 16, var5.field_D);
            var5.field_C = InteractiveWidget.a(-1, param0, 16, var5.field_C);
            var5.field_g = InteractiveWidget.a(-1, param0, 16, var5.field_g);
          }
          if (var4 != 0) {
            param0.readBits((byte) 48, 16);
            var5.field_c = InteractiveWidget.a(param1 + 14944, param0, 16, var5.field_c);
            var5.field_H = InteractiveWidget.a(param1 + 14944, param0, 16, var5.field_H);
            var5.field_A = InteractiveWidget.a(-1, param0, 16, var5.field_A);
            var5.field_a = InteractiveWidget.a(param1 ^ 14944, param0, 16, var5.field_a);
            var5.field_e = InteractiveWidget.a(param1 + 14944, param0, 16, var5.field_e);
          }
          if (wa.a(param0, (byte) -121)) {
            var5.field_s = InteractiveWidget.a(-1, param0, 16, var5.field_s);
          }
          if (wa.a(param0, (byte) -127)) {
            var5.field_k = RadialSelectorWidget.a((byte) 63, var5.field_k, param0, 16);
            var6 = 0;
            for (var7 = 0; var5.field_k.length > var7; var7++) {
              if (var6 < (var5.field_k[var7] & 255)) {
                var6 = var5.field_k[var7] & 255;
              }
            }
            if (0 != var6) {
              var5.field_j = (byte)(1 + var6);
            } else {
              var5.field_k = null;
            }
          }
          stackIn_25_0 = var5;
          return stackIn_25_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_28_0 = var2;
          stackIn_28_1 = new StringBuilder().append("ab.EA(");
          if (param0 == null) {
            stackIn_29_2 = "null";
          } else {
            stackIn_29_2 = "{...}";
          }
          throw MusicPatch.wrapClientException((Throwable) ((Object) stackIn_28_0), ((StringBuilder) (Object) stackIn_28_1).append(stackIn_29_2).append(',').append(param1).append(')').toString());
        }
    }

    private final int attemptReconnect(int param0) {
        int var2;
        if (this.field_c) {
          return -1;
        }
        if (!qc.a(param0 + 35)) {
          return -1;
        }
        if (MidiNoteMask.field_i) {
          return -1;
        }
        var2 = MusicPatch.a(rg.a(0), this.field_r, true, this.field_o, WhirlpoolHasher.a((byte) 84), 0);
        if (var2 == -1) {
          return -1;
        }
        if (~var2 != param0 &&
          var2 != 1) {
          if (!rh.field_f) {
            this.showErrorPage("reconnect", -1);
          }
          sf.b(false);
          dd.a((byte) 8, DiskArchiveRequest.field_v, var2);
          MidiNoteMask.field_i = true;
          RichTextWidget.field_I = je.correctedCurrentTimeMillis(param0 ^ -2) + 15000L;
          return var2;
        }
        if (11 == fj.field_i &&
          bf.field_e == 0) {
          MidiNoteMask.f(0);
        }
        return var2;
    }

    protected NetworkGameClient() {
    }

    private final void l(int param0) {
        int var2 = AlphaWidgetContainer.field_N.readUnsignedByte(255);
        int var3 = 0 != (1 & var2) ? 1 : 0;
        if (param0 >= -10) {
          field_u = false;
        }
        int var4 = AlphaWidgetContainer.field_O - 1;
        byte[] var5 = new byte[var4];
        AlphaWidgetContainer.field_N.readCipheredBytes(70, var4, 0, var5);
        LabeledWidgetContainer.a((byte) -122, ia.g(-107), Archive.decodeCp1252(true, var5), var3 != 0);
    }

    static {
        field_q = "abcdefghijklmnopqrstuvwxyzABCDEFGHIJKLMNOPQRSTUVWXYZ0123456789!#$%&'*+-/=?^_{}~";
        field_p = "Logging in...";
        field_s = new int[10][];
        field_A = new int[8192];
        field_u = false;
        field_t = false;
    }
}
