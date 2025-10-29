class Society {
    String name;
    Block[] blocks;
    int count; // number of blocks

    Society(String name, int nBlocks) {
        this.name = name;
        this.count = Math.max(0, nBlocks);
        this.blocks = new Block[this.count];
        for (int i = 0; i < this.count; i++) blocks[i] = new Block("block" + (i + 1), 3, 2);
    }

    String getName() { return name; }

    void bookPlot(String blockName, String plotId) {
        Block b = findBlock(blockName);
        if (b != null) b.bookPlot(plotId);
    }

    void cancelBooking(String blockName, String plotId) {
        Block b = findBlock(blockName);
        if (b != null) b.cancelBooking(plotId);
    }

    Block findBlock(String blockName) {
        for (int i = 0; i < count; i++) if (blocks[i].getName().equals(blockName)) return blocks[i];
        return null;
    }

    String firstAvailablePlot(PlotType type) {
        for (int i = 0; i < count; i++) {
            String res = blocks[i].firstAvailablePlot(type);
            if (res != null) return name + " > " + res;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < count; i++) sb.append(blocks[i]).append("\n");
        return sb.toString();
    }

    Plot[] largestArea() {
        if (count == 0) return new Plot[0];
        Plot largest = null;
        for (int i = 0; i < count; i++) {
            Plot[] bLargest = blocks[i].largestArea();
            if (bLargest.length == 0) continue;
            if (largest == null || bLargest[0].calculateArea() > largest.calculateArea()) largest = bLargest[0];
        }
        if (largest == null) return new Plot[0];
        int total = 0;
        for (int i = 0; i < count; i++) {
            Plot[] bLargest = blocks[i].largestArea();
            for (Plot p : bLargest) if (p.calculateArea() == largest.calculateArea()) total++;
        }
        Plot[] result = new Plot[total];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            Plot[] bLargest = blocks[i].largestArea();
            for (Plot p : bLargest) if (p.calculateArea() == largest.calculateArea()) result[idx++] = p;
        }
        return result;
    }

    String chart() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < count; i++) sb.append(blocks[i].chart()).append("\n");
        return sb.toString();
    }

    int totalPlots() {
        int total = 0;
        for (int i = 0; i < count; i++) total += blocks[i].total();
        return total;
    }
}


