/*
 * Decompiled by CFR-JS 0.4.0.
 */
final class DelayedGamePacket extends IntrusiveNode {
    static AccountRequestState field_m;
    int field_k;
    static GameAppletShell field_j;
    byte[] field_h;
    long field_l;
    static AccountRequestState field_o;
    static int[][] field_i;
    static String field_n;

    public static void clearStaticReferences(int param0) {
        if (param0 >= 112) {
          field_o = null;
          field_m = null;
          field_i = (int[][]) null;
          field_n = null;
          return;
        }
        field_n = (String) null;
        field_o = null;
        field_m = null;
        field_i = (int[][]) null;
        field_n = null;
    }

    final static RgbSprite[] buildThinBorderFrameSprites(int param0, int param1, int param2, int param3, int param4) {
        if (param4 >= 82) {
          return DialogTransitionPhase.buildBorderedNineSliceSprites(1, 1, param0, 1, param2, 1, param3, 3, param1);
        }
        field_m = (AccountRequestState) null;
        return DialogTransitionPhase.buildBorderedNineSliceSprites(1, 1, param0, 1, param2, 1, param3, 3, param1);
    }

    DelayedGamePacket(long param0, int param1, byte[] param2) {
        try {
          this.field_h = param2;
          this.field_l = param0;
          this.field_k = param1;
        } catch (RuntimeException runtimeException) {
          throw ValidationStatusIcon.wrapClientException((Throwable) ((Object) runtimeException), "c.<init>(" + param0 + ',' + param1 + ',' + (param2 != null ? "{...}" : "null") + ')');
        }
    }

    static {
        field_j = null;
        field_m = new AccountRequestState();
        field_i = new int[][]{new int[]{321, 332, 363, 394, 435, 484, 508, 553, 584, 619}, new int[]{321, 332, 362, 393, 434, 483, 507, 553, 584, 618}, new int[]{319, 330, 360, 391, 432, 481, 505, 550, 581, 616}, new int[]{316, 326, 357, 388, 428, 477, 501, 546, 577, 611}, new int[]{311, 322, 352, 383, 423, 472, 496, 541, 572, 606}, new int[]{306, 316, 346, 377, 417, 465, 489, 534, 565, 599}, new int[]{300, 310, 339, 370, 410, 458, 481, 526, 557, 590}, new int[]{292, 303, 332, 362, 401, 449, 473, 517, 547, 581}, new int[]{285, 294, 323, 353, 392, 440, 463, 508, 537, 570}, new int[]{276, 286, 314, 343, 383, 430, 453, 497, 527, 559}, new int[]{268, 277, 305, 334, 373, 419, 443, 486, 516, 548}, new int[]{259, 268, 295, 324, 362, 409, 432, 475, 504, 536}, new int[]{250, 259, 286, 314, 352, 398, 421, 464, 493, 524}, new int[]{241, 249, 276, 304, 342, 387, 410, 453, 481, 513}, new int[]{232, 241, 267, 294, 332, 377, 400, 442, 470, 501}, new int[]{224, 232, 258, 285, 322, 367, 390, 432, 460, 490}, new int[]{216, 224, 250, 276, 313, 358, 380, 422, 450, 480}, new int[]{209, 217, 242, 268, 305, 349, 371, 413, 440, 470}, new int[]{202, 210, 235, 261, 297, 341, 364, 405, 432, 462}, new int[]{196, 204, 228, 255, 290, 334, 356, 398, 425, 454}, new int[]{191, 199, 223, 249, 285, 328, 350, 392, 418, 447}, new int[]{187, 194, 219, 244, 280, 323, 345, 386, 413, 442}, new int[]{184, 191, 215, 241, 276, 319, 341, 382, 409, 437}, new int[]{181, 188, 212, 238, 273, 317, 338, 379, 405, 434}, new int[]{180, 187, 211, 236, 271, 315, 337, 378, 404, 432}, new int[]{180, 186, 210, 236, 271, 314, 336, 377, 403, 432}, new int[]{180, 187, 211, 236, 271, 315, 337, 378, 404, 432}, new int[]{181, 188, 212, 238, 273, 317, 338, 379, 405, 434}, new int[]{184, 191, 215, 241, 276, 319, 341, 382, 409, 437}, new int[]{187, 194, 219, 244, 280, 323, 345, 386, 413, 442}, new int[]{191, 199, 223, 249, 285, 328, 350, 392, 418, 447}, new int[]{196, 204, 228, 255, 290, 334, 356, 398, 425, 454}, new int[]{202, 210, 235, 261, 297, 341, 364, 405, 432, 462}, new int[]{209, 217, 242, 268, 305, 349, 371, 413, 440, 470}, new int[]{216, 224, 250, 276, 313, 358, 380, 422, 450, 480}, new int[]{224, 232, 258, 285, 322, 367, 390, 432, 460, 490}, new int[]{232, 241, 267, 294, 332, 377, 400, 442, 470, 501}, new int[]{241, 249, 276, 304, 342, 387, 410, 453, 481, 513}, new int[]{250, 259, 286, 314, 352, 398, 421, 464, 493, 524}, new int[]{259, 268, 295, 324, 362, 409, 432, 475, 504, 536}, new int[]{268, 277, 305, 334, 373, 419, 443, 486, 516, 548}};
        field_o = new AccountRequestState();
        field_n = "BONUS";
    }
}
