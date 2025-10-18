public class PackageDimensions {
    /**
     * Returns required package dimensions (L, W, H) in same units as inputs.
     * padding is applied on each side.
     */
    public static int[] requiredPackageDimensions(int length, int width, int height, int padding) {
        int packageLength = length + 2 * padding;
        int packageWidth = width + 2 * padding;
        int packageHeight = height + 2 * padding;
        return new int[] { packageLength, packageWidth, packageHeight };
    }

    public static void main(String[] args) {
        // Example input
        int length = 30; // item length
        int width = 20;
        int height = 10;
        int padding = 5; // padding each side

        int[] dims = requiredPackageDimensions(length, width, height, padding);
        System.out.printf("Package dims (L x W x H): %d x %d x %d%n", dims[0], dims[1], dims[2]);
    }
}
