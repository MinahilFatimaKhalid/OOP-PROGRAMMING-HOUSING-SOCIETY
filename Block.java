class Block {
    Plot[][] plots;
    String name;
    Park[] parks;
    Market market;
    Plot[] bigPlots;

    Block(String name, int streets, int parksCount) {
        this.name = name;
        this.parks = new Park[Math.max(0, parksCount)];
        for (int i = 0; i < parks.length; i++) parks[i] = new Park(i, Shape.RECTANGLE, 20, 10, 0, 0, "park" + (i + 1));
        this.market = new Market("Market-" + name, 20);

        int s = Math.max(0, streets);
        plots = new Plot[s][];
        for (int i = 0; i < s; i++) {
            plots[i] = new Plot[10 + i];
            for (int j = 0; j < plots[i].length; j++) {
                PlotType type = defaultTypeForRow(i);
                Shape shape = defaultShapeForRow(i);
                if (j == 4) {
                    plots[i][j] = new CornerPlot(i, j, true, PlotType.PARKING, Shape.RECTANGLE, 20, 10);
                } else if (j == 5) {
                    plots[i][j] = new Plot(i, j, true, PlotType.PARKING, Shape.RECTANGLE, 20, 10);
                } else {
                    plots[i][j] = new Plot(i, j, true, type, shape, 20, 10);
                }
            }
        }
    }

    private PlotType defaultTypeForRow(int row) {
        switch (row) {
            case 0: return PlotType.RES_5_MARLA;
            case 1: return PlotType.RES_10_MARLA;
            case 2: return PlotType.RES_1_KANAL;
            case 3: return PlotType.COMM_SHOP;
            default: return PlotType.COMM_OFFICE;
        }
    }

    private Shape defaultShapeForRow(int row) {
        return (row == 2) ? Shape.TRAPEZOID : Shape.RECTANGLE;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < plots.length; i++) {
            sb.append("street ").append(i + 1).append("\n");
            for (int j = 0; j < plots[i].length; j++) sb.append(plots[i][j]).append("\n");
        }
        sb.append("AMENITIES\n").append(market).append("\n");
        for (int i = 0; i < parks.length; i++) sb.append(parks[i]).append("\n");
        return sb.toString();
    }

    String chart() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < plots.length; i++) {
            for (int j = 0; j < plots[i].length; j++) sb.append(plots[i][j].chart());
            sb.append("\n");
        }
        sb.append("AMENITIES\n").append(market.chart()).append("\n");
        for (int i = 0; i < parks.length; i++) sb.append(parks[i].chart()).append("\n");
        return sb.toString();
    }

    int total() {
        int total = 0;
        for (int i = 0; i < plots.length; i++) total += plots[i].length;
        return total;
    }

    int totalAvailable() {
        int total = 0;
        for (int i = 0; i < plots.length; i++) for (int j = 0; j < plots[i].length; j++) if (plots[i][j].getIsAvailable()) total++;
        return total;
    }

    void bookPlot(String plotId) {
        Plot p = findPlotById(plotId);
        if (p != null) p.setIsAvailable(false);
    }

    void cancelBooking(String plotId) {
        Plot p = findPlotById(plotId);
        if (p != null) p.setIsAvailable(true);
    }

    private Plot findPlotById(String plotId) {
        String normalized = plotId.trim();
        for (int i = 0; i < plots.length; i++) for (int j = 0; j < plots[i].length; j++) if (plots[i][j].getId().equals(normalized)) return plots[i][j];
        return null;
    }

    String getName() { return name; }

    String firstAvailablePlot(PlotType type) {
        for (int i = 0; i < plots.length; i++) for (int j = 0; j < plots[i].length; j++) {
            Plot p = plots[i][j];
            if (p.getType() == type && p.getIsAvailable()) return String.format("%s plot > %s", name, p);
        }
        return null;
    }

    Plot[] largestArea() {
        Plot largest = null;
        for (int i = 0; i < plots.length; i++) for (int j = 0; j < plots[i].length; j++) {
            Plot p = plots[i][j];
            if (largest == null || p.calculateArea() > largest.calculateArea()) largest = p;
        }
        if (largest == null) return new Plot[0];
        int total = 0;
        for (int i = 0; i < plots.length; i++) for (int j = 0; j < plots[i].length; j++) if (plots[i][j].calculateArea() == largest.calculateArea()) total++;
        Plot[] result = new Plot[total];
        int idx = 0;
        for (int i = 0; i < plots.length; i++) for (int j = 0; j < plots[i].length; j++) if (plots[i][j].calculateArea() == largest.calculateArea()) result[idx++] = plots[i][j];
        this.bigPlots = result;
        return result;
    }
}


