/*
 * Decompiled by CFR-JS 0.4.0.
 */
interface HardwareVertexBuffer extends HardwareBuffer {
    public abstract void releaseBuffer(int param0);

    public abstract jaclib.memory.Buffer lockVertexBuffer(boolean param0, byte param1);

    public abstract boolean unlockVertexBuffer(byte param0);

    public abstract boolean allocateVertexBuffer(int param0, int param1, int param2);
}
