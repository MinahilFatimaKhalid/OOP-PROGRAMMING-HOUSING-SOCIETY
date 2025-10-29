class Plot {
    String id;
    boolean isAvailable;
    double price;
    PlotType type;
    Shape shape;
    double depth1, depth2, width1, width2, front, back;

    Plot(int r, int c, boolean isAvailable, PlotType type, Shape shape, double depth1, double width1) {
        this.id = String.format("%d-%d", r, c);
        this.isAvailable = isAvailable;
        this.type = type;
        this.shape = shape;
        this.depth1 = depth1;
        this.width1 = width1;
        setPrice(type);
    }

    Plot(int r, int c, boolean isAvailable, PlotType type, Shape shape, double depth1, double width1, double depth2, double width2) {
        this(r, c, isAvailable, type, shape, depth1, width1);
        this.depth2 = depth2;
        this.width2 = width2;
    }

    Plot(int r, int c, boolean isAvailable, PlotType type, Shape shape, double depth1, double front, double back, boolean dummy) {
        this(r, c, isAvailable, type, shape, depth1, 0);
        this.front = front;
        this.back = back;
    }

    Shape getShape() { return shape; }
    PlotType getType() { return type; }
    boolean getIsAvailable() { return isAvailable; }
    void setIsAvailable(boolean available) { this.isAvailable = available; }
    String getId() { return id; }

    void setPrice(PlotType type) {
        switch (type) {
            case RES_5_MARLA: this.price = 4_000_000; break;
            case RES_10_MARLA: this.price = 7_500_000; break;
            case RES_1_KANAL: this.price = 14_000_000; break;
            case COMM_SHOP: this.price = 3_000_000; break;
            case COMM_OFFICE: this.price = 5_000_000; break;
            default: this.price = 200_000; break;
        }
    }

    double calculateArea() {
        if (shape == Shape.RECTANGLE) return width1 * depth1;
        if (shape == Shape.TRAPEZOID) return ((front + back) / 2.0) * depth1;
        if (shape == Shape.L_SHAPE) return (width1 * depth1) + (width2 * depth2);
        return 0;
    }

    @Override
    public String toString() {
        return String.format("%s %b %.2f %s %s", id, isAvailable, price, type, shape);
    }

    String chart() { return isAvailable ? "O" : "X"; }
}

class CornerPlot extends Plot {
    boolean hasSecondFrontage;

    CornerPlot(int r, int c, boolean isAvailable, PlotType type, Shape shape, double depth1, double width1) {
        super(r, c, isAvailable, type, shape, depth1, width1);
        this.price += (0.08 * this.price);
        this.hasSecondFrontage = true;
    }

    CornerPlot(int r, int c, boolean isAvailable, PlotType type, Shape shape, double depth1, double width1, double depth2, double width2) {
        super(r, c, isAvailable, type, shape, depth1, width1, depth2, width2);
        this.price += (0.08 * this.price);
        this.hasSecondFrontage = true;
    }

    String getHasSecondFrontage() { return hasSecondFrontage ? "yes" : "no"; }

    @Override
    public String toString() {
        return String.format("%s %b %.2f %s %s %s", getId(), getIsAvailable(), price, type, shape, getHasSecondFrontage());
    }
}

