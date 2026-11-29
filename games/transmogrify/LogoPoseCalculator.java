/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class LogoPoseCalculator {
    static PlatformTaskDispatcher field_b;
    static StandardContentDialog field_d;
    static String field_c;
    static ResourceArchive field_a;

    final static void computeLogoPartPose(int param0, int param1) {
        int var2;
        int var3;
        int var4;
        int var5;
        int var6;
        int var2Lifetime1;
        int var2Lifetime2;
        int var3Lifetime1;
        int var4Lifetime1;
        int var4Lifetime2;
        int var4Lifetime3;
        int var4Lifetime4;
        int var5Lifetime1;
        int var5Lifetime2;
        int var5Lifetime3;
        int var5Lifetime4;
        var6 = Transmogrify.field_A ? 1 : 0;
        if (param1 > -72) {
          LogoPoseCalculator.clearStaticReferences((byte) 92);
          var2 = 0;
          var3 = MusicPatch.field_l;
          regionExit1: {
            if (var3 < 5) {
              var2 = var3 * var3 * 8192 / 1100;
            } else {
              if (var3 >= 105) {
                if (var3 >= 120) {
                  var4 = 1;
                  var5 = 0;
                  if (param0 == 1) {
                    var5 = 1;
                  }
                  if (param0 == 3) {
                    var4 = -1;
                  }
                  if (4 == param0) {
                    var5 = 1;
                    var4 = 1;
                  }
                  if (param0 == 5) {
                    var4 = -1;
                    var5 = 1;
                  }
                  if (param0 == 6) {
                    var5 = -1;
                    var4 = 1;
                  }
                  if (7 == param0 ||
                    param0 == 8) {
                    var5 = -1;
                    var4 = -1;
                  }
                  break regionExit1;
                }
                var3 = -var3 + 120;
                var2 = -(8192 * (var3 * var3) / 3300) + 8192;
              } else {
                var2 = (16384 * var3 - 40960) / 220;
              }
            }
            var4 = 1;
            var5 = 0;
            if (param0 == 1) {
              var5 = 1;
            }
            if (param0 == 3) {
              var4 = -1;
            }
            if (4 == param0) {
              var5 = 1;
              var4 = 1;
            }
            if (param0 == 5) {
              var4 = -1;
              var5 = 1;
            }
            if (param0 == 6) {
              var5 = -1;
              var4 = 1;
            }
            if (7 == param0) {
              var5 = -1;
              var4 = -1;
            } else {
              if (param0 == 8) {
                var5 = -1;
                var4 = -1;
              }
            }
          }
          if (11 == param0) {
            var4 = -1;
          }
          if (12 == param0) {
            var5 = -1;
            var4 = -1;
          }
          if (param0 == 13) {
            var4 = 1;
            var5 = -1;
          }
          if (14 == param0) {
            var5 = 1;
            var4 = -1;
          }
          if (param0 == 15) {
            var5 = 1;
            var4 = 1;
          }
          GzipDecompressor.field_a = InputValidationIssue.buildRotationTransform(var2 * var4, -110, var2 * var5);
          return;
        }
        var2Lifetime1 = 0;
        var3Lifetime1 = MusicPatch.field_l;
        if (var3Lifetime1 < 5) {
          var2Lifetime1 = var3Lifetime1 * var3Lifetime1 * 8192 / 1100;
          var4Lifetime1 = 1;
          var5Lifetime1 = 0;
          if (param0 == 1) {
            var5Lifetime1 = 1;
          }
          if (param0 == 3) {
            var4Lifetime1 = -1;
          }
          if (4 == param0) {
            var5Lifetime1 = 1;
            var4Lifetime1 = 1;
          }
          if (param0 == 5) {
            var4Lifetime1 = -1;
            var5Lifetime1 = 1;
          }
          if (param0 == 6) {
            var5Lifetime1 = -1;
            var4Lifetime1 = 1;
          }
          if (7 == param0 ||
            param0 == 8) {
            var5Lifetime1 = -1;
            var4Lifetime1 = -1;
          }
          if (11 == param0) {
            var4Lifetime1 = -1;
          }
          if (12 == param0) {
            var5Lifetime1 = -1;
            var4Lifetime1 = -1;
          }
          if (param0 == 13) {
            var4Lifetime1 = 1;
            var5Lifetime1 = -1;
          }
          if (14 == param0) {
            var5Lifetime1 = 1;
            var4Lifetime1 = -1;
          }
          if (param0 == 15) {
            var5Lifetime1 = 1;
            var4Lifetime1 = 1;
          }
          GzipDecompressor.field_a = InputValidationIssue.buildRotationTransform(var2Lifetime1 * var4Lifetime1, -110, var2Lifetime1 * var5Lifetime1);
          return;
        }
        if (var3Lifetime1 < 105) {
          var2Lifetime1 = (16384 * var3Lifetime1 - 40960) / 220;
          var4Lifetime2 = 1;
          var5Lifetime2 = 0;
          if (param0 == 1) {
            var5Lifetime2 = 1;
          }
          if (param0 == 3) {
            var4Lifetime2 = -1;
          }
          if (4 == param0) {
            var5Lifetime2 = 1;
            var4Lifetime2 = 1;
          }
          if (param0 == 5) {
            var4Lifetime2 = -1;
            var5Lifetime2 = 1;
          }
          if (param0 == 6) {
            var5Lifetime2 = -1;
            var4Lifetime2 = 1;
          }
          if (7 == param0) {
            var5Lifetime2 = -1;
            var4Lifetime2 = -1;
          } else {
            if (param0 == 8) {
              var5Lifetime2 = -1;
              var4Lifetime2 = -1;
            }
          }
          if (11 == param0) {
            var4Lifetime2 = -1;
          }
          if (12 == param0) {
            var5Lifetime2 = -1;
            var4Lifetime2 = -1;
          }
          if (param0 == 13) {
            var4Lifetime2 = 1;
            var5Lifetime2 = -1;
          }
          if (14 == param0) {
            var5Lifetime2 = 1;
            var4Lifetime2 = -1;
          }
          if (param0 == 15) {
            var5Lifetime2 = 1;
            var4Lifetime2 = 1;
          }
          GzipDecompressor.field_a = InputValidationIssue.buildRotationTransform(var2Lifetime1 * var4Lifetime2, -110, var2Lifetime1 * var5Lifetime2);
          return;
        }
        if (var3Lifetime1 >= 120) {
          var4Lifetime3 = 1;
          var5Lifetime3 = 0;
          if (param0 == 1) {
            var5Lifetime3 = 1;
          }
          if (param0 == 3) {
            var4Lifetime3 = -1;
          }
          if (4 == param0) {
            var5Lifetime3 = 1;
            var4Lifetime3 = 1;
          }
          if (param0 == 5) {
            var4Lifetime3 = -1;
            var5Lifetime3 = 1;
          }
          if (param0 == 6) {
            var5Lifetime3 = -1;
            var4Lifetime3 = 1;
          }
          if (7 == param0 ||
            param0 == 8) {
            var5Lifetime3 = -1;
            var4Lifetime3 = -1;
          }
          if (11 == param0) {
            var4Lifetime3 = -1;
          }
          if (12 == param0) {
            var5Lifetime3 = -1;
            var4Lifetime3 = -1;
          }
          if (param0 == 13) {
            var4Lifetime3 = 1;
            var5Lifetime3 = -1;
          }
          if (14 == param0) {
            var5Lifetime3 = 1;
            var4Lifetime3 = -1;
          }
          if (param0 == 15) {
            var5Lifetime3 = 1;
            var4Lifetime3 = 1;
          }
          GzipDecompressor.field_a = InputValidationIssue.buildRotationTransform(var2Lifetime1 * var4Lifetime3, -110, var2Lifetime1 * var5Lifetime3);
          return;
        }
        var3Lifetime1 = -var3Lifetime1 + 120;
        var2Lifetime2 = -(8192 * (var3Lifetime1 * var3Lifetime1) / 3300) + 8192;
        var4Lifetime4 = 1;
        var5Lifetime4 = 0;
        if (param0 == 1) {
          var5Lifetime4 = 1;
        }
        if (param0 == 3) {
          var4Lifetime4 = -1;
        }
        if (4 == param0) {
          var5Lifetime4 = 1;
          var4Lifetime4 = 1;
        }
        if (param0 == 5) {
          var4Lifetime4 = -1;
          var5Lifetime4 = 1;
        }
        if (param0 == 6) {
          var5Lifetime4 = -1;
          var4Lifetime4 = 1;
        }
        if (7 == param0 ||
          param0 == 8) {
          var5Lifetime4 = -1;
          var4Lifetime4 = -1;
        }
        if (11 == param0) {
          var4Lifetime4 = -1;
        }
        if (12 == param0) {
          var5Lifetime4 = -1;
          var4Lifetime4 = -1;
        }
        if (param0 == 13) {
          var4Lifetime4 = 1;
          var5Lifetime4 = -1;
        }
        if (14 == param0) {
          var5Lifetime4 = 1;
          var4Lifetime4 = -1;
        }
        if (param0 == 15) {
          var5Lifetime4 = 1;
          var4Lifetime4 = 1;
        }
        GzipDecompressor.field_a = InputValidationIssue.buildRotationTransform(var2Lifetime2 * var4Lifetime4, -110, var2Lifetime2 * var5Lifetime4);
        return;
    }

    final static GameLoadRequest queueGameLoadRequest(byte param0, int param1) {
        GameLoadRequest var2 = new GameLoadRequest();
        if (param0 == 12) {
          LabeledWidgetContainer.field_G.addLast(var2, -103);
          Bzip2State.writeServiceSubtypeAndId(param0 - 10, param1);
          return var2;
        }
        field_a = (ResourceArchive) null;
        LabeledWidgetContainer.field_G.addLast(var2, -103);
        Bzip2State.writeServiceSubtypeAndId(param0 - 10, param1);
        return var2;
    }

    public static void clearStaticReferences(byte param0) {
        field_b = null;
        field_a = null;
        field_d = null;
        if (param0 == 108) {
          field_c = null;
          return;
        }
        LogoPoseCalculator.queueGameLoadRequest((byte) -80, 25);
        field_c = null;
    }

    static {
    }
}
