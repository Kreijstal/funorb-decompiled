/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class CubicCurveRasterizer {
    static String[] field_b;
    static String field_e;
    static PalettedBitmapFont field_c;
    static String field_a;
    static String field_d;

    public static void clearStaticReferences(byte param0) {
        if (param0 == 39) {
          field_b = null;
          field_d = null;
          field_e = null;
          field_a = null;
          field_c = null;
          return;
        }
        field_d = (String) null;
        field_b = null;
        field_d = null;
        field_e = null;
        field_a = null;
        field_c = null;
    }

    final static void drawCubicCurve(int param0, int param1, int param2, int param3, int param4, int param5, int param6, int param7, int param8, int param9) {
        if (param1 == 7503) {
          if (RasterBuffer.field_e <= param2 &&
            param2 <= VoronoiTextureOperation.field_z &&
            RasterBuffer.field_e <= param5 &&
            VoronoiTextureOperation.field_z >= param5 &&
            param9 >= RasterBuffer.field_e &&
            VoronoiTextureOperation.field_z >= param9 &&
            RasterBuffer.field_e <= param0 &&
            VoronoiTextureOperation.field_z >= param0 &&
            Bzip2State.field_q <= param4 &&
            LevelCompletionUpdate.field_p >= param4) {
            if (param6 < Bzip2State.field_q) {
              RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
            } else {
              if (LevelCompletionUpdate.field_p < param6) {
                RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
              } else {
                if (param7 < Bzip2State.field_q) {
                  RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                } else {
                  if (param7 > LevelCompletionUpdate.field_p) {
                    RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                  } else {
                    if (param3 < Bzip2State.field_q) {
                      RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                    } else {
                      if (LevelCompletionUpdate.field_p < param3) {
                        RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                      } else {
                        IsaacPacketBuffer.drawUnclippedCubicCurve(param7, param3, 26905, param2, param5, param4, param9, param8, param6, param0);
                      }
                    }
                  }
                }
              }
            }
            return;
          }
          RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
          return;
        }
        CubicCurveRasterizer.clearStaticReferences((byte) 30);
        if (RasterBuffer.field_e > param2) {
          RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
        } else {
          if (param2 > VoronoiTextureOperation.field_z) {
            RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
          } else {
            if (RasterBuffer.field_e > param5) {
              RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
            } else {
              if (VoronoiTextureOperation.field_z < param5) {
                RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
              } else {
                if (param9 < RasterBuffer.field_e) {
                  RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                } else {
                  if (VoronoiTextureOperation.field_z < param9) {
                    RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                  } else {
                    if (RasterBuffer.field_e > param0) {
                      RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                    } else {
                      if (VoronoiTextureOperation.field_z < param0) {
                        RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                      } else {
                        if (Bzip2State.field_q > param4) {
                          RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                        } else {
                          if (LevelCompletionUpdate.field_p < param4) {
                            RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                          } else {
                            if (param6 < Bzip2State.field_q) {
                              RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                            } else {
                              if (LevelCompletionUpdate.field_p < param6) {
                                RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                              } else {
                                if (param7 < Bzip2State.field_q) {
                                  RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                                } else {
                                  if (param7 > LevelCompletionUpdate.field_p) {
                                    RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                                  } else {
                                    if (param3 < Bzip2State.field_q) {
                                      RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                                    } else {
                                      if (LevelCompletionUpdate.field_p < param3) {
                                        RasterBuffer.drawClippedCubicCurve(param7, param6, param3, param8, param2, param5, param9, param4, param0, -83);
                                      } else {
                                        IsaacPacketBuffer.drawUnclippedCubicCurve(param7, param3, 26905, param2, param5, param4, param9, param8, param6, param0);
                                      }
                                    }
                                  }
                                }
                              }
                            }
                          }
                        }
                      }
                    }
                  }
                }
              }
            }
          }
        }
    }

    static {
        field_a = "Back";
        field_e = "Create a free Account";
        field_d = "Achieved";
    }
}
