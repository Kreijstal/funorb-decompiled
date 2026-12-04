/*
 * Decompiled by CFR-JS 0.4.0.
 */
public class dxVertexLayout extends HardwareVertexLayout {
    jagdx.IDirect3DVertexDeclaration field_d;

    dxVertexLayout(HardwareDirect3DRenderer param0, PackedVertexAttributeLayout[] param1) {
        jagdx.VertexElementCollection var10 = new jagdx.VertexElementCollection(param0.field_Ic);
        int var4 = 0;
        for (int var5 = 0; param1.length > var5; var5++) {
          int var6 = 0;
          PackedVertexAttributeLayout var7 = param1[var5];
          for (int var8 = 0; var8 < var7.getVertexAttributeCount((byte) 90); var8++) {
            VertexAttributeFormat var9 = var7.getVertexAttribute(var8, -128);
            if (VertexAttributeFormat.field_b == var9) {
              var10.addElement(var5, 2, 0, 0, 0, var6);
            } else if (var9 == VertexAttributeFormat.field_m) {
              var10.addElement(var5, 2, 0, 3, 0, var6);
            } else if (VertexAttributeFormat.field_c == var9) {
              var10.addElement(var5, 4, 0, 10, 0, var6);
            } else if (var9 == VertexAttributeFormat.field_k) {
              int incrementValue$0 = var4;
              var4++;
              var10.addElement(var5, 0, 0, 5, incrementValue$0, var6);
            } else if (VertexAttributeFormat.field_j == var9) {
              int incrementValue$1 = var4;
              var4++;
              var10.addElement(var5, 1, 0, 5, incrementValue$1, var6);
            } else if (VertexAttributeFormat.field_g == var9) {
              int incrementValue$3 = var4;
              var4++;
              var10.addElement(var5, 2, 0, 5, incrementValue$3, var6);
            } else if (VertexAttributeFormat.field_n == var9) {
              int incrementValue$2 = var4;
              var4++;
              var10.addElement(var5, 3, 0, 5, incrementValue$2, var6);
            }
            var6 = var6 + var9.field_l;
          }
        }
        var10.finish();
        this.field_d = param0.field_Rc.createOrReplaceVertexDeclaration(var10, (jagdx.IDirect3DVertexDeclaration) null);
    }
}
