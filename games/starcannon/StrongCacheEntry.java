/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class StrongCacheEntry extends WeightedCacheEntry {
    static int[] field_s;
    static String field_t;
    static String field_q;
    private Object field_r;

    final static void decodePackedContactPreferences(boolean param0, int param1) {
        TextLayout.field_a = (55 & param1) >> 4;
        if (2 < TextLayout.field_a) {
          TextLayout.field_a = 2;
        }
        AccountSessionAndAchievementIconState.field_b = (param1 & 12) >> 2;
        if (AccountSessionAndAchievementIconState.field_b > 2) {
          AccountSessionAndAchievementIconState.field_b = 2;
        }
        TextLayout.field_b = param1 & 3;
        if (!param0) {
          StrongCacheEntry.clearDeclaredStaticReferences(96);
        }
        if (TextLayout.field_b > 2) {
          TextLayout.field_b = 2;
        }
    }

    final static int countSetBits(boolean param0, int param1) {
        param1 = (param1 & 1431655765) + ((param1 & -1431655766) >>> 1);
        param1 = ((param1 & -858993460) >>> 2) + (858993459 & param1);
        param1 = 252645135 & param1 + (param1 >>> 4);
        param1 = param1 + (param1 >>> 8);
        param1 = param1 + (param1 >>> 16);
        if (param0) {
          return 255 & param1;
        }
        ResourceArchive var3 = (ResourceArchive) null;
        StrongCacheEntry.setInterfaceResourceArchives((ResourceArchive) null, (ResourceArchive) null, 8);
        return 255 & param1;
    }

    final static int recordArchiveSocketFailureAndRotatePort(int param0, int param1) {
        int var2;
        int var3;
        var3 = StarCannon.field_A;
        AccountTextComparisonAndLayout.field_d = null;
        KeyboardInput.field_a = 0;
        AccountCreationResultPanel.field_sb = null;
        var2 = ReflectionCheckRequest.field_s;
        ReflectionCheckRequest.field_s = SecondaryNodeDequeIterator.field_b;
        if (param1 == 51) {
          SecondaryNodeQueueWithCursor.field_b.field_d = 2;
          SecondaryNodeQueueWithCursor.field_b.field_p = SecondaryNodeQueueWithCursor.field_b.field_p + 1;
          SecondaryNodeDequeIterator.field_b = var2;
          if (param0 <= SecondaryNodeQueueWithCursor.field_b.field_p &&
            param1 == 51) {
            return 2;
          }
          if (SecondaryNodeQueueWithCursor.field_b.field_p >= 2 &&
            param1 == 50) {
            return 5;
          }
        } else {
          if (50 != param1) {
            SecondaryNodeQueueWithCursor.field_b.field_d = 1;
            SecondaryNodeQueueWithCursor.field_b.field_p = SecondaryNodeQueueWithCursor.field_b.field_p + 1;
            SecondaryNodeDequeIterator.field_b = var2;
            if (param0 <= SecondaryNodeQueueWithCursor.field_b.field_p &&
              param1 == 51) {
              return 2;
            }
            if (SecondaryNodeQueueWithCursor.field_b.field_p >= 2 &&
              param1 == 50) {
              return 5;
            }
            if (SecondaryNodeQueueWithCursor.field_b.field_p >= 4) {
              return 1;
            }
            return -1;
          }
          SecondaryNodeQueueWithCursor.field_b.field_d = 5;
          SecondaryNodeQueueWithCursor.field_b.field_p = SecondaryNodeQueueWithCursor.field_b.field_p + 1;
          SecondaryNodeDequeIterator.field_b = var2;
          if (param0 <= SecondaryNodeQueueWithCursor.field_b.field_p) {
            if (param1 == 51) {
              return 2;
            }
            if (SecondaryNodeQueueWithCursor.field_b.field_p >= 2 &&
              param1 == 50) {
              return 5;
            }
            if (SecondaryNodeQueueWithCursor.field_b.field_p >= 4) {
              return 1;
            }
            return -1;
          }
          if (SecondaryNodeQueueWithCursor.field_b.field_p < 2) {
            if (SecondaryNodeQueueWithCursor.field_b.field_p >= 4) {
              return 1;
            }
            return -1;
          }
          if (param1 == 50) {
            return 5;
          }
        }
        if (SecondaryNodeQueueWithCursor.field_b.field_p < 4) {
          return -1;
        }
        return 1;
    }

    public static void clearDeclaredStaticReferences(int param0) {
        field_s = null;
        field_t = null;
        int var1 = 2 / ((-62 - param0) / 53);
        field_q = null;
    }

    final static void startLoginFromSavedCredentials(byte param0) {
        if (param0 != -80) {
          return;
        }
        IndexedSpriteState.setCredentialsAndStartLogin(true, MusicTrackData.field_D, LoginAccountCreationResources.field_c, param0 + 230);
        FullscreenStatusDialog.field_V = true;
    }

    StrongCacheEntry(Object param0, int param1) {
        super(param1);
        try {
          this.field_r = param0;
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ej.<init>(" + (param0 != null ? "{...}" : "null") + ',' + param1 + ')');
        }
    }

    final Object getValue(byte param0) {
        int var2 = -91 % ((26 - param0) / 56);
        return this.field_r;
    }

    final boolean isSoftReference(int param0) {
        if (param0 != 1) {
          this.isSoftReference(-86);
          return false;
        }
        return false;
    }

    final static void setInterfaceResourceArchives(ResourceArchive param0, ResourceArchive param1, int param2) {
        try {
          CalendarAndArchiveResources.field_a = param0;
          AccountRequestState.field_a = param1;
          if (param2 >= -73) {
            field_q = (String) null;
          }
        } catch (RuntimeException runtimeException) {
          throw ClientExceptionSupport.wrapClientException((Throwable) ((Object) runtimeException), "ej.J(" + (param0 != null ? "{...}" : "null") + ',' + (param1 != null ? "{...}" : "null") + ',' + param2 + ')');
        }
    }

    static {
        field_s = new int[8192];
        field_q = "Updates will sent to the email address you've given";
        field_t = "Play the game without logging in just yet";
    }
}
