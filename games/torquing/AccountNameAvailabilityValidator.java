/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameAvailabilityValidator extends TextFieldValidator {
    static int[][] field_m;
    private boolean nameAvailable;
    static int field_l;
    static int[] field_o;
    private String checkedName;
    static int[] field_p;
    static java.awt.Frame field_q;

    public static void clearStaticReferences(byte param0) {
        field_p = null;
        if (param0 > -111) {
          String var2 = (String) null;
          AccountNameAvailabilityValidator.formatArchiveLoadingProgress((String) null, (ResourceArchive) null, (String) null, (byte) 10);
        }
        field_o = null;
        field_m = (int[][]) null;
        field_q = null;
    }

    final String getValidationMessage(byte param0, String param1) {
        String var3 = null;
        RuntimeException var3_ref = null;
        AccountServiceResult var4 = null;
        CharSequence var5 = null;
        String stackIn_3_0 = null;
        Object stackIn_11_0 = null;
        String stackIn_16_0 = null;
        RuntimeException stackIn_19_0 = null;
        StringBuilder stackIn_19_1 = null;
        String stackIn_20_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var5 = (CharSequence) ((Object) param1);
          var3 = ArchiveIndex.getDisplayNameValidationError(0, var5);
          if (var3 != null) {
            stackIn_3_0 = var3;
            return stackIn_3_0;
          }
          if (param0 != -121) {
            this.checkedName = (String) null;
          }
          if (!param1.equals(this.checkedName)) {
            var4 = LoginMethod.pollAccountNameCheck(1, param1);
            if (var4 == null) {
              return null;
            }
            if (var4.message != null) {
              stackIn_11_0 = null;
              return (String) (stackIn_11_0);
            }
            this.nameAvailable = var4.success;
            this.checkedName = param1;
          }
          if (this.nameAvailable) {
            return EmailLoginCredentials.field_d;
          }
          stackIn_16_0 = ShapeRasterTextureOperation.field_u;
          return stackIn_16_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_19_0 = var3_ref;
          stackIn_19_1 = new StringBuilder().append("il.H(").append(param0).append(',');
          if (param1 == null) {
            stackIn_20_2 = "null";
          } else {
            stackIn_20_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_19_0), ((StringBuilder) (Object) stackIn_19_1).append(stackIn_20_2).append(')').toString());
        }
    }

    final void invalidateCheckedName(int param0) {
        this.checkedName = null;
        if (param0 >= -38) {
          AccountNameAvailabilityValidator.setStartupLocaleText((byte) 36, 103);
        }
    }

    final static void setStartupLocaleText(byte param0, int param1) {
        AppletContextSupport.field_c = Level.field_d[param1];
        if (param0 != 52) {
          String var3 = (String) null;
          AccountNameAvailabilityValidator.formatArchiveLoadingProgress((String) null, (ResourceArchive) null, (String) null, (byte) -45);
        }
        Torquing.field_w = GameConnectionSetup.field_a[param1];
        DelegatingCanvas.field_b = ChatFilterCounts.field_a[param1];
    }

    AccountNameAvailabilityValidator(EditableTextField param0) {
        super(param0);
        this.nameAvailable = false;
    }

    final static String formatArchiveLoadingProgress(String param0, ResourceArchive param1, String param2, byte param3) {
        int var4_int = 0;
        RuntimeException var4 = null;
        String stackIn_3_0 = null;
        String stackIn_5_0 = null;
        RuntimeException stackIn_8_0 = null;
        StringBuilder stackIn_8_1 = null;
        String stackIn_9_2 = null;
        StringBuilder stackIn_11_1 = null;
        String stackIn_12_2 = null;
        StringBuilder stackIn_14_1 = null;
        String stackIn_15_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4_int = 17 % ((-22 - param3) / 48);
          if (!param1.ensureIndexLoaded(-12749)) {
            stackIn_3_0 = (String) (param0);
            return stackIn_3_0;
          }
          stackIn_5_0 = param2 + " - " + param1.getArchiveLoadPercent((byte) -32) + "%";
          return stackIn_5_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var4 = decompiledCaughtException;
          stackIn_8_0 = var4;
          stackIn_8_1 = new StringBuilder().append("il.J(");
          if (param0 == null) {
            stackIn_9_2 = "null";
          } else {
            stackIn_9_2 = "{...}";
          }
          stackIn_11_1 = ((StringBuilder) (Object) stackIn_8_1).append(stackIn_9_2).append(',');
          if (param1 == null) {
            stackIn_12_2 = "null";
          } else {
            stackIn_12_2 = "{...}";
          }
          stackIn_14_1 = ((StringBuilder) (Object) stackIn_11_1).append(stackIn_12_2).append(',');
          if (param2 == null) {
            stackIn_15_2 = "null";
          } else {
            stackIn_15_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_8_0), ((StringBuilder) (Object) stackIn_14_1).append(stackIn_15_2).append(',').append(param3).append(')').toString());
        }
    }

    final static void readHighscoreTableResponse(int param0) {
        int var8_int = 0;
        String[][] dupTemp$0 = null;
        long[][] dupTemp$1 = null;
        int[][] dupTemp$2 = null;
        int var19 = 0;
        int incrementValue$3 = 0;
        int incrementValue$4 = 0;
        int incrementValue$5 = 0;
        RuntimeException decompiledCaughtException = null;
        RuntimeException var1 = null;
        int var2 = 0;
        int var3 = 0;
        long var4 = 0L;
        HighscoreTableRequest var4_ref_bm = null;
        int var5 = 0;
        HighscoreSubmission var6 = null;
        int var6_int = 0;
        int var7 = 0;
        String[][] var8 = null;
        String[][] var9 = null;
        long[][] var10 = null;
        int[][] var11 = null;
        int var12 = 0;
        int var13 = 0;
        int var14 = 0;
        int var15 = 0;
        int var16 = 0;
        int var17 = 0;
        int var18 = 0;
        int var20 = 0;
        String var21 = null;
        long var22 = 0L;
        int var24 = 0;
        int var25 = 0;
        int var26 = 0;
        IsaacPacketBuffer var27 = null;
        int var3Lifetime1;
        int var25Lifetime1;
        int var25Lifetime2;
        var26 = Torquing.field_u;
        try {
          if (param0 != -30593) {
            field_l = -4;
          }
          var27 = ScaledVectorShape.field_d;
          var2 = var27.readUnsignedByte((byte) -101);
          if (0 == var2) {
            var3 = var27.readUnsignedShort(7088);
            var4_ref_bm = (HighscoreTableRequest) (CachedArchiveSource.field_d.beginBackward(0));
            while (var4_ref_bm != null) {
              if (var4_ref_bm.field_s != var3) {
                var4_ref_bm = (HighscoreTableRequest) (CachedArchiveSource.field_d.nextBackward(-24059));
                continue;
              }
              break;
            }
            if (var4_ref_bm == null) {
              TrackerModuleArchiveAccess.closeAccountSocket(true);
              return;
            }
            var5 = var27.readUnsignedByte((byte) -101);
            if (var5 != 0) {
              var6_int = var4_ref_bm.field_q;
              ArchiveFileKeyRequest.field_m[0].field_c = null;
              ArchiveFileKeyRequest.field_m[0].field_e = false;
              ArchiveFileKeyRequest.field_m[0].field_d = IntrusiveDequeCursor.field_e;
              var7 = var4_ref_bm.field_o;
              for (var8_int = 1; var8_int < var5; var8_int++) {
                ArchiveFileKeyRequest.field_m[var8_int].field_d = var27.readString((byte) 124);
                ArchiveFileKeyRequest.field_m[var8_int].field_e = false;
                if (var27.readUnsignedByte((byte) -101) != 1) {
                  ArchiveFileKeyRequest.field_m[var8_int].field_c = null;
                } else {
                  ArchiveFileKeyRequest.field_m[var8_int].field_c = var27.readString((byte) 123);
                }
              }
              dupTemp$0 = new String[3][var6_int];
              var4_ref_bm.field_p = dupTemp$0;
              var8 = dupTemp$0;
              var9 = new String[3][var6_int];
              dupTemp$1 = new long[3][var6_int];
              var4_ref_bm.field_m = dupTemp$1;
              var10 = dupTemp$1;
              dupTemp$2 = new int[3][var6_int * var7];
              var4_ref_bm.field_n = dupTemp$2;
              var11 = dupTemp$2;
              var12 = 0;
              var13 = 0;
              var14 = 0;
              var15 = 0;
              var16 = 0;
              var17 = 0;
              var18 = var27.readUnsignedByte((byte) -101);
              if (var18 > 0) {
                for (var19 = 0; var19 < var18; var19++) {
                  var20 = var27.readUnsignedByte((byte) -101);
                  var21 = ArchiveFileKeyRequest.field_m[var20].field_d;
                  var22 = var27.readLong(67);
                  var24 = var27.position;
                  if (var19 < var6_int) {
                    var8[0][var12] = var21;
                    var9[0][var12] = ArchiveFileKeyRequest.field_m[var20].field_c;
                    var10[0][var12] = var22;
                    var12++;
                    for (var25 = 0; var25 < var7; var25++) {
                      incrementValue$3 = var15;
                      var15++;
                      var11[0][incrementValue$3] = var27.readInt((byte) -33);
                    }
                  }
                  if (var21 != null &&
                    SpriteBase.matchesCurrentDisplayName(var21, -17310)) {
                    var8[1][var13] = IntrusiveDequeCursor.field_e;
                    var9[1][var13] = null;
                    var10[1][var13] = var22;
                    var27.position = var24;
                    var13++;
                    for (var25Lifetime1 = 0; var7 > var25Lifetime1; var25Lifetime1++) {
                      incrementValue$4 = var16;
                      var16++;
                      var11[1][incrementValue$4] = var27.readInt((byte) -76);
                    }
                  }
                  if (var6_int > var14 &&
                    !ArchiveFileKeyRequest.field_m[var20].field_e) {
                    ArchiveFileKeyRequest.field_m[var20].field_e = true;
                    var8[2][var14] = var21;
                    var9[2][var14] = ArchiveFileKeyRequest.field_m[var20].field_c;
                    var10[2][var14] = var22;
                    var14++;
                    var27.position = var24;
                    for (var25Lifetime2 = 0; var7 > var25Lifetime2; var25Lifetime2++) {
                      incrementValue$5 = var17;
                      var17++;
                      var11[2][incrementValue$5] = var27.readInt((byte) -55);
                    }
                  }
                }
              }
            }
            var4_ref_bm.field_k = true;
            var4_ref_bm.unlink(param0 ^ -30593);
            return;
          }
          if (1 == var2) {
            var3Lifetime1 = var27.readUnsignedShort(param0 + 37681);
            var4 = var27.readLong(68);
            var6 = (HighscoreSubmission) (VerticalCoordinateTextureOperation.field_t.beginBackward(0));
            while (var6 != null) {
              if (var3Lifetime1 != var6.field_q) {
                var6 = (HighscoreSubmission) (VerticalCoordinateTextureOperation.field_t.nextBackward(param0 + 6534));
                continue;
              }
              break;
            }
            if (var6 == null) {
              TrackerModuleArchiveAccess.closeAccountSocket(true);
              return;
            }
            var6.field_l = var4;
            var6.unlink(0);
            return;
          }
          ArchiveClientState.reportClientError("HS1: " + ArchiveSource.formatInboundPacketDiagnostics(-1), (Throwable) null, param0 ^ 20837);
          TrackerModuleArchiveAccess.closeAccountSocket(true);
          return;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var1 = decompiledCaughtException;
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) var1), "il.D(" + param0 + ')');
        }
    }

    final MeshVertexCapacitySupport getValidationStatus(int param0, String param1) {
        AccountServiceResult var3 = null;
        RuntimeException var3_ref = null;
        CharSequence var4 = null;
        MeshVertexCapacitySupport stackIn_3_0 = null;
        MeshVertexCapacitySupport stackIn_6_0 = null;
        MeshVertexCapacitySupport stackIn_13_0 = null;
        MeshVertexCapacitySupport stackIn_18_0 = null;
        RuntimeException stackIn_21_0 = null;
        StringBuilder stackIn_21_1 = null;
        String stackIn_22_2 = null;
        RuntimeException decompiledCaughtException = null;
        try {
          var4 = (CharSequence) ((Object) param1);
          if (!RadialSelectorWidget.isValidDisplayNameWithStandardSpacing(-21369, var4)) {
            stackIn_3_0 = VerticalCoordinateTextureOperation.field_u;
            return stackIn_3_0;
          }
          if (param0 <= 62) {
            stackIn_6_0 = (MeshVertexCapacitySupport) null;
            return stackIn_6_0;
          }
          if (!param1.equals(this.checkedName)) {
            var3 = LoginMethod.pollAccountNameCheck(1, param1);
            if (var3 != null &&
              null == var3.message) {
              this.nameAvailable = var3.success;
              this.checkedName = param1;
            } else {
              stackIn_13_0 = IsaacCipher.field_h;
              return stackIn_13_0;
            }
          }
          if (this.nameAvailable) {
            stackIn_18_0 = VerticalCoordinateTextureOperation.field_s;
          } else {
            stackIn_18_0 = VerticalCoordinateTextureOperation.field_u;
          }
          return stackIn_18_0;
        } catch (java.lang.RuntimeException decompiledCaughtParameter0) {
          decompiledCaughtException = decompiledCaughtParameter0;
          var3_ref = decompiledCaughtException;
          stackIn_21_0 = var3_ref;
          stackIn_21_1 = new StringBuilder().append("il.F(").append(param0).append(',');
          if (param1 == null) {
            stackIn_22_2 = "null";
          } else {
            stackIn_22_2 = "{...}";
          }
          throw RichTextWidget.wrapThrowable((Throwable) ((Object) stackIn_21_0), ((StringBuilder) (Object) stackIn_21_1).append(stackIn_22_2).append(')').toString());
        }
    }

    static {
        field_m = new int[][]{new int[]{1766, 1968, 0}, new int[]{1877, 0, 0}};
        field_l = -1;
        field_p = new int[3];
    }
}
