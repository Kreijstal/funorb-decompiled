/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class AccountNameNormalizationSupport {
    static boolean field_b;
    static boolean field_a;
    static String field_f;
    static RgbSprite field_c;
    static RgbSprite field_d;
    static RgbSprite field_e;

    final static char normalizeAccountNameCharacter(byte param0, char param1) {
        int var2;
        int var3;
        int var2Lifetime1;
        var3 = HostileSpawn.field_I ? 1 : 0;
        if (param0 == -115) {
          var2 = param1;
          if (32 != var2) {
            if (var2 == 160) {
              return '_';
            }
            if (var2 != 95) {
              if (var2 == 45) {
                return '_';
              }
              if (var2 != 91 &&
                var2 != 93) {
                if (var2 == 35) {
                  return param1;
                }
                if (var2 != 224 &&
                  var2 != 225) {
                  if (var2 == 226) {
                    return 'a';
                  }
                  if (228 != var2 &&
                    var2 != 227 &&
                    var2 != 192 &&
                    var2 != 193 &&
                    194 != var2 &&
                    var2 != 196 &&
                    195 != var2) {
                    if (var2 != 232 &&
                      var2 != 233 &&
                      var2 != 234 &&
                      var2 != 235 &&
                      var2 != 200 &&
                      var2 != 201 &&
                      202 != var2 &&
                      var2 != 203) {
                      if (237 != var2 &&
                        var2 != 238 &&
                        var2 != 239 &&
                        var2 != 205 &&
                        var2 != 206 &&
                        var2 != 207) {
                        if (242 != var2 &&
                          var2 != 243 &&
                          var2 != 244 &&
                          246 != var2 &&
                          var2 != 245) {
                          if (var2 == 210) {
                            return 'o';
                          }
                          if (var2 != 211 &&
                            var2 != 212 &&
                            var2 != 214 &&
                            var2 != 213) {
                            if (var2 != 249 &&
                              var2 != 250 &&
                              251 != var2 &&
                              var2 != 252 &&
                              var2 != 217) {
                              if (218 == var2) {
                                return 'u';
                              }
                              if (var2 == 219) {
                                return 'u';
                              }
                              if (var2 != 220) {
                                if (var2 == 231) {
                                  return 'c';
                                }
                                if (var2 == 199) {
                                  return 'c';
                                }
                                if (255 == var2) {
                                  return 'y';
                                }
                                if (var2 == 376) {
                                  return 'y';
                                }
                                if (var2 == 241) {
                                  return 'n';
                                }
                                if (209 == var2) {
                                  return 'n';
                                }
                                if (var2 == 223) {
                                  return 'b';
                                }
                                return Character.toLowerCase(param1);
                              }
                            }
                            return 'u';
                          }
                        }
                        return 'o';
                      }
                      return 'i';
                    }
                    return 'e';
                  }
                }
                return 'a';
              }
              return param1;
            }
          }
          return '_';
        }
        AccountNameNormalizationSupport.normalizeAccountNameCharacter((byte) -103, 'ﾻ');
        var2Lifetime1 = param1;
        if (32 != var2Lifetime1) {
          if (var2Lifetime1 == 160) {
            return '_';
          }
          if (var2Lifetime1 != 95 &&
            var2Lifetime1 != 45) {
            if (var2Lifetime1 != 91 &&
              var2Lifetime1 != 93 &&
              var2Lifetime1 != 35) {
              if (var2Lifetime1 != 224 &&
                var2Lifetime1 != 225 &&
                var2Lifetime1 != 226) {
                if (228 == var2Lifetime1) {
                  return 'a';
                }
                if (var2Lifetime1 != 227) {
                  if (var2Lifetime1 == 192) {
                    return 'a';
                  }
                  if (var2Lifetime1 == 193) {
                    return 'a';
                  }
                  if (194 == var2Lifetime1) {
                    return 'a';
                  }
                  if (var2Lifetime1 != 196 &&
                    195 != var2Lifetime1) {
                    if (var2Lifetime1 != 232 &&
                      var2Lifetime1 != 233) {
                      if (var2Lifetime1 == 234) {
                        return 'e';
                      }
                      if (var2Lifetime1 != 235 &&
                        var2Lifetime1 != 200) {
                        if (var2Lifetime1 == 201) {
                          return 'e';
                        }
                        if (202 != var2Lifetime1) {
                          if (var2Lifetime1 == 203) {
                            return 'e';
                          }
                          if (237 == var2Lifetime1) {
                            return 'i';
                          }
                          if (var2Lifetime1 != 238 &&
                            var2Lifetime1 != 239 &&
                            var2Lifetime1 != 205) {
                            if (var2Lifetime1 == 206) {
                              return 'i';
                            }
                            if (var2Lifetime1 != 207) {
                              if (242 != var2Lifetime1) {
                                if (var2Lifetime1 == 243) {
                                  return 'o';
                                }
                                if (var2Lifetime1 == 244) {
                                  return 'o';
                                }
                                if (246 == var2Lifetime1) {
                                  return 'o';
                                }
                                if (var2Lifetime1 != 245) {
                                  if (var2Lifetime1 == 210) {
                                    return 'o';
                                  }
                                  if (var2Lifetime1 != 211 &&
                                    var2Lifetime1 != 212 &&
                                    var2Lifetime1 != 214 &&
                                    var2Lifetime1 != 213) {
                                    if (var2Lifetime1 != 249 &&
                                      var2Lifetime1 != 250 &&
                                      251 != var2Lifetime1 &&
                                      var2Lifetime1 != 252 &&
                                      var2Lifetime1 != 217) {
                                      if (218 == var2Lifetime1) {
                                        return 'u';
                                      }
                                      if (var2Lifetime1 == 219) {
                                        return 'u';
                                      }
                                      if (var2Lifetime1 != 220) {
                                        if (var2Lifetime1 == 231) {
                                          return 'c';
                                        }
                                        if (var2Lifetime1 == 199) {
                                          return 'c';
                                        }
                                        if (255 == var2Lifetime1) {
                                          return 'y';
                                        }
                                        if (var2Lifetime1 == 376) {
                                          return 'y';
                                        }
                                        if (var2Lifetime1 == 241) {
                                          return 'n';
                                        }
                                        if (209 == var2Lifetime1) {
                                          return 'n';
                                        }
                                        if (var2Lifetime1 == 223) {
                                          return 'b';
                                        }
                                        return Character.toLowerCase(param1);
                                      }
                                    }
                                    return 'u';
                                  }
                                }
                              }
                              return 'o';
                            }
                          }
                          return 'i';
                        }
                      }
                    }
                    return 'e';
                  }
                }
              }
              return 'a';
            }
            return param1;
          }
        }
        return '_';
    }

    public static void clearStaticReferences(byte param0) {
        field_c = null;
        if (param0 > 104) {
          field_d = null;
          field_f = null;
          field_e = null;
          return;
        }
        field_e = (RgbSprite) null;
        field_d = null;
        field_f = null;
        field_e = null;
    }

    final static void enqueueAndSendIntegerRecordUpdate(PendingIntegerRecordUpdate param0, int param1, int param2) {
        try {
          AccountNameAvailabilityValidator.field_v.addLast(param0, 121);
          if (param2 > -94) {
            field_a = false;
          }
          LoginCredentialKind.writeIntegerRecordUpdate(1, param0, param1);
        } catch (RuntimeException runtimeException) {
          throw AccountCreationResultPanel.wrapClientException((Throwable) ((Object) runtimeException), "om.A(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ',' + param2 + ')');
        }
    }

    static {
        field_f = "That name is not available";
        field_b = false;
        field_a = false;
    }
}
