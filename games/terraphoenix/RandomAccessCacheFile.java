/*
 * Decompiled by CFR-JS 0.4.0.
 */
import java.io.*;

final class RandomAccessCacheFile {
    private RandomAccessFile field_d;
    static EmailValidationError field_f;
    static String field_c;
    static String[] field_g;
    private long field_a;
    private long field_e;
    static int field_b;

    final void close(int param0) throws IOException {
        if (null != this.field_d) {
          this.field_d.close();
          this.field_d = null;
        }
        if (param0 <= 113) {
          String var3 = (String) null;
          RandomAccessCacheFile.hasSecondaryContactNamed(false, (String) null);
        }
    }

    protected final void finalize() throws Throwable {
        if (this.field_d != null) {
          System.out.println("");
          this.close(122);
        }
    }

    final int read(byte[] param0, int param1, int param2, int param3) throws IOException {
        int var5_int = 0;
        RuntimeException var5 = null;
        String var6 = null;
        int stackIn_6_0 = 0;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5_int = this.field_d.read(param0, param2, param1);
          if (var5_int > 0) {
            this.field_a = this.field_a + (long)var5_int;
          }
          if (param3 != 12955) {
            var6 = (String) null;
            RandomAccessCacheFile.updateTooltipState((byte) 62, (String) null);
          }
          stackIn_6_0 = var5_int;
          return stackIn_6_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var5 = decompiledCaughtException;
          stackIn_9_0 = var5;
          stackIn_9_1 = new StringBuilder().append("b.A(");
          if (param0 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(',').append(param1).append(',').append(param2).append(',').append(param3).append(')').toString());
        }
    }

    final static boolean hasSecondaryContactNamed(boolean param0, String param1) {
        RuntimeException var2 = null;
        boolean stackIn_6_0 = false;
        RuntimeException stackIn_9_0 = null;
        StringBuilder stackIn_9_1 = null;
        String stackIn_10_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          if (param0) {
            stackIn_6_0 = (ValidationStatusIcon.findSecondaryContactByName((byte) 104, param1) != null);
            return stackIn_6_0;
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_9_0 = var2;
          stackIn_9_1 = new StringBuilder().append("b.E(").append(param0).append(',');
          if (param1 == null) {
            stackIn_10_2 = "null";
          } else {
            stackIn_10_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_9_0), ((StringBuilder) (Object) stackIn_9_1).append(stackIn_10_2).append(')').toString());
        }
    }

    final long length(byte param0) throws IOException {
        int var2 = -104 % ((-19 - param0) / 37);
        return this.field_d.length();
    }

    public static void clearStaticReferences(int param0) {
        if (param0 != 1) {
          field_c = (String) null;
        }
        field_f = null;
        field_c = null;
        field_g = null;
    }

    final void seek(long param0, byte param1) throws IOException {
        this.field_d.seek(param0);
        this.field_a = param0;
        if (param1 < 64) {
          String var5 = (String) null;
          RandomAccessCacheFile.hasSecondaryContactNamed(true, (String) null);
        }
    }

    final static boolean isPendingReflectionCheckReady(byte param0) {
        int var2 = 0;
        ReflectionCheckRequest var1 = null;
        RuntimeException var1_ref = null;
        int var3 = 0;
        ReflectionCheckRequest var4 = null;
        RuntimeException decompiledCaughtException = null;
        var3 = Terraphoenix.field_V;
        try {
          var4 = (ReflectionCheckRequest) (RichTextLayout.field_k.beginBackward(9272));
          var1 = var4;
          if (param0 > -86) {
            RandomAccessCacheFile.isPendingReflectionCheckReady((byte) -125);
          }
          if (var1 == null) {
            return false;
          }
          for (var2 = 0; var1.field_p > var2; var2++) {
            if (var4.field_s[var2] != null &&
              var4.field_s[var2].status == 0) {
              return false;
            }
            if (null != var4.field_j[var2] &&
              var4.field_j[var2].status == 0) {
              return false;
            }
          }
          return true;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1_ref = decompiledCaughtException;
          throw WeightedObjectCache.wrapException((Throwable) ((Object) var1_ref), "b.D(" + param0 + ')');
        }
    }

    final static void updateTooltipState(byte param0, String param1) {
        int stackIn_18_0 = 0;
        RuntimeException stackIn_43_0 = null;
        StringBuilder stackIn_43_1 = null;
        String stackIn_44_2 = null;
        RuntimeException decompiledCaughtException = null;
        int var2_int = 0;
        RuntimeException var2 = null;
        int var3 = 0;
        int var2_intLifetime1;
        var3 = Terraphoenix.field_V;
        try {
          SquadMemberProfile.field_j = SquadMemberProfile.field_j + 1;
          if (BufferedSocket.field_k == -1 &&
            -1 == BrowserCookieSupport.field_a) {
            BufferedSocket.field_k = DisplayMode.field_j;
            BrowserCookieSupport.field_a = MouseWheelInput.field_b;
          }
          boolean decompiledFrameRemainder0 = true;
          if (param1 != null) {
            decompiledFrameRemainder0 = !(param1.equals(CampaignSaveRequest.field_j));
          } else {
            decompiledFrameRemainder0 = (null == CampaignSaveRequest.field_j);
          }
          if (decompiledFrameRemainder0) {
            if (!ArchiveProvider.field_c) {
              if (MusicPatch.field_l <= SquadMemberProfile.field_j) {
                stackIn_18_0 = (MusicPatch.field_l + TooltipTheme.field_h > SquadMemberProfile.field_j) ? 1 : 0;
              } else {
                stackIn_18_0 = 0;
              }
            } else {
              stackIn_18_0 = 0;
            }
            boolean decompiledFrameRemainder1 = true;
            var2_int = stackIn_18_0;
            if (param1 != null && (ArchiveProvider.field_c ||
              var2_int != 0)) {
              SquadMemberProfile.field_j = MusicPatch.field_l;
              decompiledFrameRemainder1 = false;
            }
            else {
              SquadMemberProfile.field_j = 0;
            }
            if (param1 == null) {
              if (var2_int != 0) {
                ArchiveProvider.field_c = true;
              }
            } else {
              ArchiveProvider.field_c = false;
            }
            CheckboxWidgetRenderer.field_m = BufferedSocket.field_k;
            EquipmentCategoryLabels.field_b = BrowserCookieSupport.field_a;
          }
          if (!ArchiveProvider.field_c &&
            MusicPatch.field_l > SquadMemberProfile.field_j &&
            ClientScreenState.field_l) {
            SquadMemberProfile.field_j = 0;
            EquipmentCategoryLabels.field_b = BrowserCookieSupport.field_a;
            CheckboxWidgetRenderer.field_m = BufferedSocket.field_k;
          }
          CampaignSaveRequest.field_j = param1;
          BrowserCookieSupport.field_a = -1;
          var2_intLifetime1 = 92 / ((param0 + 28) / 44);
          if (ArchiveProvider.field_c &&
            SquadMemberProfile.field_j == PacketBuffer.field_l) {
            SquadMemberProfile.field_j = 0;
            ArchiveProvider.field_c = false;
          }
          BufferedSocket.field_k = -1;
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_43_0 = var2;
          stackIn_43_1 = new StringBuilder().append("b.B(").append(param0).append(',');
          if (param1 == null) {
            stackIn_44_2 = "null";
          } else {
            stackIn_44_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_43_0), ((StringBuilder) (Object) stackIn_43_1).append(stackIn_44_2).append(')').toString());
        }
    }

    final void write(int param0, byte[] param1, int param2, byte param3) throws IOException {
        if (param3 >= -62) {
          return;
        }
        try {
          if (this.field_e < ((long)param0 + this.field_a)) {
            this.field_d.seek(this.field_e);
            this.field_d.write(1);
            throw new EOFException();
          }
          this.field_d.write(param1, param2, param0);
          this.field_a = this.field_a + (long)param0;
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "b.C(" + param0 + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ',' + param3 + ')');
        }
    }

    final static void decodeIndexedSpriteSheet(byte[] param0, byte param1) {
        byte dupTemp$0 = 0;
        byte dupTemp$1 = 0;
        int stackIn_24_0 = 0;
        int stackIn_24_1 = 0;
        int stackIn_38_0 = 0;
        int stackIn_39_1 = 0;
        int stackIn_49_0 = 0;
        int stackIn_50_1 = 0;
        RuntimeException stackIn_55_0 = null;
        StringBuilder stackIn_55_1 = null;
        String stackIn_56_2 = null;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var2 = null;
        int var3 = 0;
        int var4 = 0;
        int var5 = 0;
        int var6 = 0;
        int var7 = 0;
        byte[] var8 = null;
        byte[] var9 = null;
        int var10 = 0;
        int var11 = 0;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        String var16 = null;
        PacketBuffer var17 = null;
        PacketBuffer var18 = null;
        byte[] var19 = null;
        byte[] var20 = null;
        byte[] var21 = null;
        byte[] var22 = null;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var4Lifetime5;
        var15 = Terraphoenix.field_V;
        try {
          var17 = new PacketBuffer(param0);
          var18 = var17;
          var18.position = -2 + param0.length;
          LoginMethodPreference.field_b = var18.readUnsignedShort(-25578);
          DebriefDiscardText.field_c = new byte[LoginMethodPreference.field_b][];
          MidiNoteMask.field_m = new int[LoginMethodPreference.field_b];
          DropTargetWidgetContainer.field_K = new int[LoginMethodPreference.field_b];
          ConfirmedEmailAvailabilityValidator.field_s = new int[LoginMethodPreference.field_b];
          RasterStateSnapshot.field_k = new boolean[LoginMethodPreference.field_b];
          ClientStartupAndLoginServices.field_b = new byte[LoginMethodPreference.field_b][];
          ArchiveRequest.field_p = new int[LoginMethodPreference.field_b];
          var18.position = param0.length + (-7 - LoginMethodPreference.field_b * 8);
          PasswordFieldStyle.field_A = var18.readUnsignedShort(-25578);
          MidiNoteMask.field_j = var18.readUnsignedShort(-25578);
          if (param1 > -58) {
            var16 = (String) null;
            RandomAccessCacheFile.updateTooltipState((byte) 57, (String) null);
          }
          var3 = (255 & var18.readUnsignedByte(-16384)) + 1;
          for (var4 = 0; var4 < LoginMethodPreference.field_b; var4++) {
            ConfirmedEmailAvailabilityValidator.field_s[var4] = var17.readUnsignedShort(-25578);
          }
          for (var4Lifetime1 = 0; LoginMethodPreference.field_b > var4Lifetime1; var4Lifetime1++) {
            DropTargetWidgetContainer.field_K[var4Lifetime1] = var18.readUnsignedShort(-25578);
          }
          for (var4Lifetime2 = 0; LoginMethodPreference.field_b > var4Lifetime2; var4Lifetime2++) {
            MidiNoteMask.field_m[var4Lifetime2] = var18.readUnsignedShort(-25578);
          }
          for (var4Lifetime3 = 0; var4Lifetime3 < LoginMethodPreference.field_b; var4Lifetime3++) {
            ArchiveRequest.field_p[var4Lifetime3] = var18.readUnsignedShort(-25578);
          }
          var18.position = -((-1 + var3) * 3) + (-7 + param0.length) - LoginMethodPreference.field_b * 8;
          ProxyAuthenticationRequiredException.field_a = new int[var3];
          for (var4Lifetime4 = 1; var4Lifetime4 < var3; var4Lifetime4++) {
            ProxyAuthenticationRequiredException.field_a[var4Lifetime4] = var18.readUnsignedMedium((byte) -113);
            if (ProxyAuthenticationRequiredException.field_a[var4Lifetime4] == 0) {
              ProxyAuthenticationRequiredException.field_a[var4Lifetime4] = 1;
            }
          }
          var18.position = 0;
          for (var4Lifetime5 = 0; LoginMethodPreference.field_b > var4Lifetime5; var4Lifetime5++) {
            var5 = MidiNoteMask.field_m[var4Lifetime5];
            var6 = ArchiveRequest.field_p[var4Lifetime5];
            var7 = var6 * var5;
            var21 = new byte[var7];
            var19 = var21;
            var8 = var19;
            ClientStartupAndLoginServices.field_b[var4Lifetime5] = var21;
            var22 = new byte[var7];
            var20 = var22;
            var9 = var20;
            DebriefDiscardText.field_c[var4Lifetime5] = var22;
            var10 = 0;
            var11 = var18.readUnsignedByte(-16384);
            stackIn_24_0 = 0;
            stackIn_24_1 = var11 & 1;
            if (stackIn_24_0 == stackIn_24_1) {
              for (var12 = 0; var12 < var7; var12++) {
                var8[var12] = var18.readByte(2);
              }
              if (0 != (2 & var11)) {
                for (var12 = 0; var12 < var7; var12++) {
                  dupTemp$0 = var18.readByte(2);
                  var9[var12] = dupTemp$0;
                  var13 = dupTemp$0;
                  stackIn_49_0 = var10;
                  if (var13 == -1) {
                    stackIn_50_1 = 0;
                  } else {
                    stackIn_50_1 = 1;
                  }
                  var10 = stackIn_49_0 | stackIn_50_1;
                }
              }
            } else {
              for (var12 = 0; var5 > var12; var12++) {
                for (var13 = 0; var6 > var13; var13++) {
                  var8[var12 + var13 * var5] = var18.readByte(2);
                }
              }
              if (0 != (var11 & 2)) {
                for (var12 = 0; var12 < var5; var12++) {
                  for (var13 = 0; var13 < var6; var13++) {
                    dupTemp$1 = var18.readByte(2);
                    var9[var12 + var13 * var5] = dupTemp$1;
                    var14 = dupTemp$1;
                    stackIn_38_0 = var10;
                    if (var14 == -1) {
                      stackIn_39_1 = 0;
                    } else {
                      stackIn_39_1 = 1;
                    }
                    var10 = stackIn_38_0 | stackIn_39_1;
                  }
                }
              }
            }
            RasterStateSnapshot.field_k[var4Lifetime5] = var10 != 0;
          }
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var2 = decompiledCaughtException;
          stackIn_55_0 = var2;
          stackIn_55_1 = new StringBuilder().append("b.I(");
          if (param0 == null) {
            stackIn_56_2 = "null";
          } else {
            stackIn_56_2 = "{...}";
          }
          throw WeightedObjectCache.wrapException((Throwable) ((Object) stackIn_55_0), ((StringBuilder) (Object) stackIn_55_1).append(stackIn_56_2).append(',').append(param1).append(')').toString());
        }
    }

    RandomAccessCacheFile(File param0, String param1, long param2) throws IOException {
        int var5_int = 0;
        try {
          if (param2 == -1L) {
            param2 = 9223372036854775807L;
          }
          if (param2 < param0.length()) {
            param0.delete();
          }
          this.field_d = new RandomAccessFile(param0, param1);
          this.field_e = param2;
          this.field_a = 0L;
          var5_int = this.field_d.read();
          if (var5_int != -1 &&
            !param1.equals("r")) {
            this.field_d.seek(0L);
            this.field_d.write(var5_int);
          }
          this.field_d.seek(0L);
        } catch (RuntimeException runtimeException) {
          throw WeightedObjectCache.wrapException((Throwable) ((Object) runtimeException), "b.<init>(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_c = "Terra Phoenix";
        field_g = new String[]{"Sniper", "Squaddie", "Veteran", "Commando", "Officer", "Soldier's Soldier", "Grenadier", "Demolitions", "Secret Agent", "Reconstruction", "Hunter", "Dominator", "Defender of Civilisation", "Technophobe", "Who Dares, Wins", "Squiddie Basher", "Zombie Basher"};
        field_f = new EmailValidationError();
    }
}
