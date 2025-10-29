class Market {
    private String name;
    Shop[] shops;
    private int count;

    Market(String name, int n) {
        this.name = name;
        this.count = Math.max(0, n);
        this.shops = new Shop[count];
        for (int i = 0; i < count; i++) shops[i] = new Shop(i, 0, true, Shape.RECTANGLE, 20, 10);
    }

    void bookShop(int r) {
        if (r >= 0 && r < count) shops[r].setIsAvailable(false);
    }

    void cancelBooking(int r) {
        if (r >= 0 && r < count) shops[r].setIsAvailable(true);
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < count; i++) sb.append(shops[i]).append("\n");
        sb.append(String.format("no of shops: %d    Available shops:%d", totalShops(), availableShops()));
        return sb.toString();
    }

    String chart() {
        StringBuilder sb = new StringBuilder(name + " ");
        for (int i = 0; i < count; i++) sb.append(shops[i].chart());
        return sb.toString();
    }

    int totalShops() { return count; }

    int availableShops() {
        int total = 0;
        for (int i = 0; i < count; i++) if (shops[i].getIsAvailable()) total++;
        return total;
    }
}

class Shop extends Plot {
    Shop(int r, int c, boolean isAvailable, Shape shape, double depth1, double width1) {
        super(r, c, isAvailable, PlotType.COMM_SHOP, shape, depth1, width1);
    }

    @Override
    String chart() { return getIsAvailable() ? "sO" : "sX"; }
}
