class CityHousing {
    String name;
    Society[] societies;
    int count; // number of societies currently stored
    Plot[] bigPlots;

    CityHousing(String name, int n) {
        this.name = name;
        this.societies = new Society[Math.max(0, n)];
        this.count = n;
        for (int i = 0; i < n; i++) this.societies[i] = new Society("society" + (i + 1), 5);
        largestArea();
    }

    void addSociety(Society society) {
        Society[] bigger = new Society[count + 1];
        for (int i = 0; i < count; i++) bigger[i] = societies[i];
        bigger[count] = society;
        societies = bigger;
        count++;
    }

    void subtractSociety(String societyName) {
        int idx = -1;
        for (int i = 0; i < count; i++) if (societies[i].getName().equals(societyName)) { idx = i; break; }
        if (idx == -1) return;
        Society[] smaller = new Society[count - 1];
        for (int i = 0, j = 0; i < count; i++) {
            if (i == idx) continue;
            smaller[j++] = societies[i];
        }
        societies = smaller;
        count--;
    }

    int getCount() { return count; }

    void bookPlot(String societyName, String blockName, String plotId) {
        for (int i = 0; i < count; i++) if (societies[i].getName().equals(societyName)) societies[i].bookPlot(blockName, plotId);
    }

    void cancelBooking(String societyName, String blockName, String plotId) {
        for (int i = 0; i < count; i++) if (societies[i].getName().equals(societyName)) societies[i].cancelBooking(blockName, plotId);
    }

    String firstAvailable(PlotType type) {
        for (int i = 0; i < count; i++) {
            String res = societies[i].firstAvailablePlot(type);
            if (res != null) return name + " > " + res;
        }
        return null;
    }

    @Override
    public String toString() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < count; i++) sb.append(societies[i]).append("\n");
        return sb.toString();
    }

    Plot[] largestArea() {
        if (count == 0) return new Plot[0];
        Plot largest = null;
       
        Plot[][] candidates = new Plot[count][];
        for (int i = 0; i < count; i++) {
            candidates[i] = societies[i].largestArea();
        }
        for (int i = 0; i < count; i++) {
            if (candidates[i] == null || candidates[i].length == 0) continue;
            if (largest == null || candidates[i][0].calculateArea() > largest.calculateArea()) largest = candidates[i][0];
        }
        if (largest == null) return new Plot[0];
        int total = 0;
        for (int i = 0; i < count; i++) {
            if (candidates[i] == null) continue;
            for (Plot p : candidates[i]) if (p.calculateArea() == largest.calculateArea()) total++;
        }
        bigPlots = new Plot[total];
        int idx = 0;
        for (int i = 0; i < count; i++) {
            if (candidates[i] == null) continue;
            for (Plot p : candidates[i]) if (p.calculateArea() == largest.calculateArea()) bigPlots[idx++] = p;
        }
        return bigPlots;
    }

    String chart() {
        StringBuilder sb = new StringBuilder(name + "\n");
        for (int i = 0; i < count; i++) sb.append(societies[i].chart()).append("\n");
        return sb.toString();
    }
}
