package genie.constants;

public class Wallets {

    private static final String[] wallets = {
        "0x07bb6ec1", "0xf16ffc1e", "0x351b7495", "0x00f02617", "0x79e215c2", "0x46d253e2",
    };

    public static String get(int index) {
        if (index < 0 || index >= wallets.length) {
            throw new IndexOutOfBoundsException("Index out of bounds: " + index);
        }
        return wallets[index];
    }
}
