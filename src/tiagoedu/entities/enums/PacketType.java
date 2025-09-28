package tiagoedu.entities.enums;

public enum PacketType {

    CONNECTION(1),
    MESSAGE(2);

    private int i;

    PacketType(int i) {
        this.i = i;
    }

    public int getInt() {
        return i;
    }

    public static PacketType fromInt(int i) {
        for (PacketType packetType : PacketType.values()) {
            if (packetType.i == i) {
                return packetType;
            }
        }
        return null;
    }
}
